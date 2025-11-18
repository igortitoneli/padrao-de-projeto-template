public abstract class FileProcessor {

    public String process(String fileName) {
        this.open(fileName);
        String data = this.read(fileName);
        data = this.transform(data);
        this.save(fileName, data);
        return data;
    }

    protected boolean open(String fileName) { return true; }
    protected String read(String fileName) { return "Dados do arquivo " + fileName; }
    protected abstract String transform(String data);
    protected boolean save(String fileName, String data) { return true; }
}
