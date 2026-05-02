public class MainGateway {
    public static void main(String[] args) {
        // Membuat Array Polimorfik (Upcasting)
        // Upcasting: Menyimpan objek anak ke dalam tipe induk
        Payment[] payments = { new EWallet(), new CreditCard() };

        System.out.println("=== Simulasi Payment Gateway UnpriShop ===\n");

        for (Payment p : payments) {
            // Memanggil method yang di-override (Polimorfisme Dinamis)
            p.process(100000);

            // Pengecekan tipe asli objek menggunakan instanceof
            if (p instanceof EWallet) {
                // Downcasting: Mengubah kembali tipe induk ke tipe spesifik anak
                EWallet wallet = (EWallet) p; 
                wallet.inputPin();
            }
            System.out.println("------------------------------------------");
        }
    }
}