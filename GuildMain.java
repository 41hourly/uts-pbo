// File 6: Entry Point untuk pengujian sistem militer
public class GuildMain {
    public static void main(String[] args) {
        // Upcasting array ke tipe abstract Agent (Polymorphism)
        Agent[] agents = {
            new Hacker("Aero", 100),
            new Cyborg("Steel", 150)
        };

        System.out.println("=== SISTEM PERTAHANAN NEO-MEDAN AKTIF ===");

        for (Agent a : agents) {
            a.ultimateSkill();

            // Pengecekan tipe objek secara dinamis (instanceof)
            if (a instanceof Hackable) {
                // Melakukan Downcasting untuk mengakses method interface
                ((Hackable) a).bypassFirewall();
            }
            System.out.println("---------------------------------------");
        }

        // Simulasi serangan musuh menggunakan Try-Catch
        try {
            System.out.println("Menerima serangan balik dari Virus AI...");
            // Mengatur HP ke nilai negatif untuk memicu exception
            agents[1].setHp(-50); 
        } catch (DeadAgentException e) {
            // Menangkap dan menampilkan pesan error kustom (Exception Handling)
            System.err.println("NOTIFIKASI SISTEM: " + e.getMessage());
        }
    }
}
