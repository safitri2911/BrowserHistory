import java.util.LinkedList;
import java.util.Scanner;

public class BrowserHistory {

    private LinkedList<String> history = new LinkedList<>();

    // Menambahkan website baru ke history
    public void browse(String website) {
        history.addFirst(website);
        System.out.println("Berhasil membuka: " + website);
    }

    // Kembali ke website sebelumnya dan hapus website terakhir
    public void back() {
        if (history.size() > 1) {
            history.removeFirst();
            System.out.println("Kembali ke: " + history.getFirst());
        } else if (history.size() == 1) {
            System.out.println("Hanya ada satu halaman, tidak bisa kembali.");
        } else {
            System.out.println("History kosong.");
        }
    }

    // Menampilkan semua history dari yang terbaru
    public void view() {
        if (history.isEmpty()) {
            System.out.println("History kosong.");
        } else {
            System.out.println("\nHistory Browser (dari yang terbaru):");
            history.forEach(site -> System.out.println("- " + site));
        }
    }

    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Simulasi Browser History ===");

        while (true) {
            System.out.print("\nPerintah (browse/view/back/exit): ");
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "browse" -> {
                    System.out.print("Masukkan website: ");
                    browser.browse(scanner.nextLine());
                }
                case "view" -> browser.view();
                case "back" -> browser.back();
                case "exit" -> {
                    System.out.println("Keluar dari program.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Perintah tidak valid. Gunakan browse/view/back/exit.");
            }
        }
    }
}
