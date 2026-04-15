import java.io.FileReader;
public class TestChecked{
    public static void main(String[] args) {
        try {
            FileReader fichier = new FileReader("test.txt");
            System.out.println("fichier ouvert avec succés.");
        } catch (Exception e) {
            System.out.println("Erreur! : fichier introvable!");
        }
    }
}