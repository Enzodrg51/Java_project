package Storage;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Generic base class for objects stored in a CSV file
 * @param <T> the type of object stored in the file
 * @author Enzo DORIGO/Antoine DOUINE
 */
public abstract class CsvRepository<T> {
    /** Separator between the fields of a CSV line */
    protected static final String Separator = ",";
    /** Path of the CSV file managed by this repository */
    private final Path filePath;

    /**
     * Creates a repository for a CSV file. If the file does not exist, it is created with its header line
     * @param filePath the path of the file
     * @throws UncheckedIOException if the file or its folder cannot be created
     */
    public CsvRepository(String filePath) {
        this.filePath = Paths.get(filePath);
        try {
            if (Files.notExists(this.filePath)) {
                if (this.filePath.getParent() != null) {
                    Files.createDirectories(this.filePath.getParent());
                }
                Files.write(this.filePath, List.of(header()), StandardCharsets.UTF_8);
            }
        }
        catch (IOException e) {
            throw new UncheckedIOException("Cannot create file " + filePath, e);
        }
    }

    /**
     * Reads all the objects stored in the file
     * @return the list of all the objects in the file
     * @throws UncheckedIOException if the file cannot be read
     */
    public List<T> findAll() {
        List<T> items = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i).trim();
                if (!line.isEmpty()) {
                    items.add(parse(line.split(Separator, -1)));
                }
            }
        }
        catch (IOException e) {
            throw new UncheckedIOException("Cannot read file " + filePath, e);
        }
        return items;
    }

    /**
     * Replaces the whole content of the file with the given objects
     * @param items the objects to write in the file
     * @throws UncheckedIOException if the file cannot be written
     */
    public void saveAll(List<T> items) {
        List<String> lines = new ArrayList<>();
        lines.add(header());
        for (T item : items) {
            lines.add(format(item));
        }
        try {
            Files.write(filePath, lines, StandardCharsets.UTF_8);
        }
        catch (IOException e) {
            throw new UncheckedIOException("Cannot write file " + filePath, e);
        }
    }

    /** 
     * Adds one object at the end of the file, without rewriting the rest of it
     * @param item the object to add
     * @throws UncheckedIOException if the file cannot be written
     */
    public void add(T item) {
        try {
            Files.write(filePath, List.of(format(item)), StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        }
        catch (IOException e) {
            throw new UncheckedIOException("Cannot write file " + filePath, e);
        }
    }
    
    /**
     * Returns the header line of the file which names its columns
     * @return the header line
     */
    protected abstract String header();

    /**
     * Converts the fields of one line into an object
     * @param fields the values of one line
     * @return the object build from these values
     */
    protected abstract T parse(String[] fields);

    /**
     * Converts an object into one line
     * @param item the object to convert
     * @return the CSV line, without line break
     */
    protected abstract String format(T item);
}
