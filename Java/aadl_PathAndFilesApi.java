import java.io.*;
import java.nio.file.*;
import java.util.*;
public class aadl_PathAndFilesApi
{
    public static void main(String[] args)
    {
        Path p1;
        p1 = Path.of("projects", "java", "notes.txt");
        System.out.println("Path: " + p1);
        System.out.println("File name: " + p1.getFileName());
        System.out.println("Parent: " + p1.getParent());
        System.out.println("Name count: " + p1.getNameCount());
        System.out.println("Is absolute: " + p1.isAbsolute());
        Path messy;
        messy = Path.of("projects", "..", "projects", "java");
        System.out.println("Before normalize: " + messy);
        System.out.println("After normalize: " + messy.normalize());
        System.out.println("Resolved: " + Path.of("projects").resolve("java").resolve("Main.java"));
        try
        {
            Path dir;
            dir = Files.createTempDirectory("nioDemo");
            Path file;
            file = dir.resolve("notes.txt");
            System.out.println("File exists before writing: " + Files.exists(file));
            Files.writeString(file, "First line\nSecond line\n");
            Files.writeString(file, "Third line\n", StandardOpenOption.APPEND);
            System.out.println("File exists after writing: " + Files.exists(file));
            System.out.println("Size in bytes: " + Files.size(file));
            System.out.println("Is directory: " + Files.isDirectory(file));
            String content;
            content = Files.readString(file);
            System.out.print("Content:\n" + content);
            List<String> lines;
            lines = Files.readAllLines(file);
            System.out.println("Line count: " + lines.size());
            Path copy;
            copy = dir.resolve("copy.txt");
            Files.copy(file, copy);
            Path moved;
            moved = dir.resolve("moved.txt");
            Files.move(copy, moved);
            System.out.println("copy.txt still exists: " + Files.exists(copy));
            System.out.println("moved.txt exists: " + Files.exists(moved));
            System.out.println("Files in the folder:");
            try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir))
            {
                List<String> names;
                names = new ArrayList<String>();
                for (Path entry : stream)
                {
                    names.add(entry.getFileName().toString());
                }
                Collections.sort(names);
                for (String name : names)
                {
                    System.out.println("  " + name);
                }
            }
            Files.delete(file);
            Files.delete(moved);
            Files.delete(dir);
            System.out.println("Folder exists after cleanup: " + Files.exists(dir));
            Files.delete(file);
        }
        catch (NoSuchFileException e)
        {
            System.out.println("That file does not exist anymore");
        }
        catch (IOException e)
        {
            System.out.println("An IO exception occurred");
        }
    }
}
