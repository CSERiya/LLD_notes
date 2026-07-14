import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

interface DocumentElement {
    public abstract String render();
}

class TextElement implements DocumentElement {
    private String text;

    public TextElement(String text) {
        this.text = text;
    }

    @Override
    public String render() {
        return text;
    }
}

class ImageElement implements DocumentElement {
    private String Imagepath;

    public ImageElement(String Imagepath) {
        this.Imagepath = Imagepath;
    }

    @Override
    public String render() {
        return "[Image: " + Imagepath + "]";
    }
}

class NewLineElement implements DocumentElement {
    @Override
    public String render() {
        return "\n";
    }
}

class TabSpaceElement implements DocumentElement {
    @Override
    public String render() {
        return "\t";
    }
}

class Document {
    private List<DocumentElement> docelement = new ArrayList<>();

    public void addElement(DocumentElement element) {
        docelement.add(element);
    }

    public String render() {
        StringBuilder res = new StringBuilder();
        for (DocumentElement element : docelement) {
            res.append(element.render());
        }
        return res.toString();
    }
}

interface persistence {
    void save(String data);
}

class DBstorage implements persistence {
    @Override
    public void save(String data) {
        System.out.print("Data Saved to DB");
    }
}

class FileStorage implements persistence {
    @Override
    public void save(String data) {
        try {
            FileWriter writer = new FileWriter("document1.txt");
            writer.write(data);
            writer.close();
            System.out.print("Document saved to document1.txt");
        } catch (IOException e) {
            System.out.println("Error: Unable to open file for writing");
        }
    }
}

class DocumentEditor {
    private Document doc;
    private persistence db;
    private String renderedDoc = "";

    public DocumentEditor(Document doc, persistence db) {
        this.doc = doc;
        this.db = db;
    }

    public void addText(String text) {
        doc.addElement(new TextElement(text));
    }

    public void addImage(String Imagepath) {
        doc.addElement(new ImageElement(Imagepath));
    }

    public void addNewLine() {
        doc.addElement(new NewLineElement());
    }

    public void addTabSpace() {
        doc.addElement(new TabSpaceElement());
    }

    public String renderDocument() {
        if (renderedDoc.isEmpty())
            renderedDoc = doc.render();
        return renderedDoc;
    }

    public void saveDocument() {
        db.save(renderedDoc);
    }
}

public class OptimizedDesign {
    public static void main(String[] args) {
        Document doc = new Document();
        persistence db = new FileStorage();

        DocumentEditor editor = new DocumentEditor(doc, db);

        editor.addText("Hello world!");
        editor.addNewLine();
        editor.addText("This is a real-world document editor app.");
        editor.addNewLine();
        editor.addTabSpace();
        editor.addText("You can add, edit and delete your text, images here and save them for lifetime.");
        editor.addNewLine();
        editor.addImage("image.png");

        System.out.println(editor.renderDocument());

        editor.saveDocument();
    }
}
