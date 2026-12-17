import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextReader {
  public static String readText(Path path) throws IOException {
    return Files.readString(path);
  }
}
