import java.io.*;

public class Main {
    public static void main(String[] args) {

        // ==== 1. Membuat file data.txt dan menulis teks di dalamnya ====
        try {
            FileWriter writer = new FileWriter("data.txt");
            writer.write("Hello, this is a test.\n");
            writer.write("This text is written into data.txt.\n");
            writer.close();
            System.out.println("File 'data.txt' berhasil dibuat dan ditulis.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membuat/menulis file: " + e.getMessage());
        }

        // ==== 2. Membaca isi file data.txt dan menampilkannya ====
        try {
            BufferedReader reader = new BufferedReader(new FileReader("data.txt"));
            String line;

            System.out.println("\nIsi file data.txt:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: file 'data.txt' tidak ditemukan.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
        }
    }
}
