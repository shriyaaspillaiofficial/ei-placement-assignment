import java.util.ArrayList;
import java.util.List;

// Component Interface (Both File and Folder)
interface FileSystemComponent {
    void showDetails();
}

// Leaf (Individual File)
class File implements FileSystemComponent {
    private String name;

    public File(String name) {
        this.name = name;
    }

    @Override
    public void showDetails() {
        System.out.println("   File: " + name);
    }
}

// Composite (Folder, can contain other components)
class Folder implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> components = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void addComponent(FileSystemComponent component) {
        components.add(component);
    }

    @Override
    public void showDetails() {
        System.out.println("Folder: " + name);
        for (FileSystemComponent component : components) {
            component.showDetails();
        }
    }
}

public class CompositePatternDemo {
    public static void main(String[] args) {
        // Create files (Leaves)
        File file1 = new File("Document.txt");
        File file2 = new File("Image.jpg");
        File file3 = new File("Report.pdf");

        // Create a sub-folder (Composite)
        Folder docsFolder = new Folder("Documents");
        docsFolder.addComponent(file1);
        docsFolder.addComponent(file3);

        // Create the root folder (Composite)
        Folder rootFolder = new Folder("Root Directory");
        rootFolder.addComponent(file2);
        rootFolder.addComponent(docsFolder); // Adding a Folder (Composite) to a Folder (Composite)

        // Treat the root folder and the individual file uniformly
        System.out.println("--- Showing Details of the Entire File System (Root Folder) ---");
        rootFolder.showDetails();

        System.out.println("\n--- Showing Details of an Individual File ---");
        file2.showDetails();
    }
}