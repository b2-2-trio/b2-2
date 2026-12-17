import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextReader {
  // 수정: stacktrace 보존
  public static String readText(Path path) {
    try {
      return Files.readString(path);
    } catch (IOException e) {
      throw new RuntimeException(e.getMessage());
    }
  }
}
