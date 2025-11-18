import java.io.File;

public class UpperCaseFileProcessor extends FileProcessor {
    public String transform(String data) {
        return data.toUpperCase();
    }
}
