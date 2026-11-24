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

public abstract class CsvRepository<T> {
    protected static final String Separator = ",";

    private final Path filePath;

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
            throw new UncheckedIOException("CCannot write file " + filePath, e);
        }
    }

    public void add(T item) {
        try {
            Files.write(filePath, List.of(format(item)), StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        }
        catch (IOException e) {
            throw new UncheckedIOException("Cannot write file " + filePath, e);
        }
    }
    
    protected abstract String header();

    protected abstract T parse(String[] fields);

    protected abstract String format(T item);
}
