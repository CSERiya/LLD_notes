import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

class DocumentEditor {
    private List<String> docElements;
    private String renderedDoc;

    public DocumentEditor() {
        docElements = new ArrayList<>();
        renderedDoc = "";
    }

    public void addText(String text) {
        docElements.add(text);
    }

    public void addImage(String Imagepath) {
        docElements.add(Imagepath);
    }

    public String renderDoc() {
        if (renderedDoc.isEmpty()) {
            StringBuilder res = new StringBuilder();
            for (String element : docElements) {
                if (element.length() > 4 && (element.endsWith(".jpg") || element.endsWith(".png"))) {
                    res.append("[Image: ").append(element).append("]\n");
                } else {
                    res.append(element).append("\n");
                }
            }
            renderedDoc = res.toString();
        }
        return renderedDoc;
    }

    public void saveToFile() {
        try {
            FileWriter writer = new FileWriter("document.txt");
            writer.write(renderedDoc);
            writer.close();
            System.out.println("Document saved to document.txt");
        } catch (IOException e) {
            System.out.println("Error: Unable to open file for writing.");
        }
    }
}

public class InitialDesign {
    public static void main(String[] args) {
        DocumentEditor editor = new DocumentEditor();

        editor.addImage("picture.jpg");
        editor.addText("Hello world!");
        editor.addText("This is a document editor! How can I help you...");

        System.out.println(editor.renderDoc());

        editor.saveToFile();
    }

}