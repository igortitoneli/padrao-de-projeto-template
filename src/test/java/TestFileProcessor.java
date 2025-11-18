import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestFileProcessor {

    @Test
    public void deveTransformarParaUpperCase() {
        FileProcessor fileProcessor = new UpperCaseFileProcessor();
        String fileName = "MeuArquivo.txt";
        String data = fileProcessor.process(fileName);
        assertEquals("DADOS DO ARQUIVO " + fileName.toUpperCase(), data);
    }

    @Test
    public void deveTransformarParaLowerCase() {
        FileProcessor fileProcessor = new LowerCaseFileProcessor();
        String fileName = "MeuArquivo.txt";
        String data = fileProcessor.process(fileName);
        assertEquals("dados do arquivo " + fileName.toLowerCase(), data);
    }
}
