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
                    Files.createDirectories(this.filePath);
                }
                Files.write(this.filePath, List.of(header()), StandardCharsets.UTF_8);
            }
        }
        catch (IOException e) {
            throw new UncheckedIOException("Cannot create file " + filePath, e);
        }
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

    protected abstract String header();

    protected abstract T parse(String[] fields);

    protected abstract String format(T item);
}
