package IamgeEditor;

class Image {
    private String name;
    private String metadata;
    private String content;

    public Image(String name, String metadata, String content) {
        this.name = name;
        this.metadata = metadata;
        this.content = content;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public String getMetadata() {
        return this.metadata;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return this.content;
    }
}

interface Editor {

    void clickImage();

    void filterImage();

    void storeImage();
}

public class ImageEditor {
    public static void main(String[] args) {

    }
}
