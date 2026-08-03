package ImageEditor;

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

class ImageClick {

    public void click(Image image) {
        System.out
                .println(
                        "Image details: \n" + image.getName() + "\n" + image.getMetadata() + "\n" + image.getContent());
    }
}

interface OperationImage {
    void apply(Image image);
}

class CropImage implements OperationImage {

    public void apply(Image image) {
        System.out.println("Image :" + image.getName() + " has been cropped.");
    }
}

class SharpenImage implements OperationImage {

    public void apply(Image image) {
        System.out.println("Image :" + image.getName() + " has been sharpen.");
    }
}

class ApplyColourToImage implements OperationImage {
    String color;

    public ApplyColourToImage(String color) {
        this.color = color;
    }

    public void apply(Image image) {
        System.out.println(color + " colour has been applied to image " + image.getName());
    }
}

interface ImageStorage {
    void save(Image image);
}

class SQLDbStorage implements ImageStorage {

    public void save(Image image) {
        System.out.println("Image: " + image + " stored in SQL Database..");
    }
}

public class ImageEditor {
    public static void main(String[] args) {
        Image image = new Image("Flower.png", "Flowers, blossoms", "32*24 pixel");
        ImageClick img = new ImageClick();

        img.click(image);

        OperationImage crop = new CropImage();
        OperationImage sharpen = new SharpenImage();
        OperationImage applyColor = new ApplyColourToImage("green");

        crop.apply(image);
        sharpen.apply(image);
        applyColor.apply(image);

        ImageStorage SQL = new SQLDbStorage();
        SQL.save(image);
    }
}
