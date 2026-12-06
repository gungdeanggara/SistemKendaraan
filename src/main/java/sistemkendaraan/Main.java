package sistemkendaraan;

import sistemkendaraan.model.Mobil;
import sistemkendaraan.model.Motor;
import sistemkendaraan.model.Pesawat;

public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();
        mobil.setMerek("Toyota");
        mobil.setWarna("Hitam");
        mobil.setJenis("SUV");
        mobil.setTahun_Produksi("2023");
        mobil.setNo_Plat("DK 1842 ABC");

        System.out.println("=== DATA MOBIL ===");
        mobil.getDetailMobil();
        mobil.NyalakanMesin();
        mobil.PerbaruiKondisi();
        mobil.LihatStatus();

        Motor motor = new Motor();
        motor.setMerek("Honda");
        motor.setWarna("Merah");
        motor.setJenis("Matic");
        motor.setTahun_Produksi("2022");
        motor.setNo_Plat("DK 2751 XYZ");

        System.out.println("\n=== DATA MOTOR ===");
        motor.getDetailMotor();
        motor.NyalakanMesin();
        motor.Bejakan();
        motor.Berhenti();

        Pesawat pesawat = new Pesawat();
        pesawat.setMerek("Boeing");
        pesawat.setWarna("Putih");
        pesawat.setJenis("Komersial");
        pesawat.setTahun_Produksi("2021");
        pesawat.setNo_Pesawat("PK-GAA");

        System.out.println("\n=== DATA PESAWAT ===");
        pesawat.getDetailPesawat();
        pesawat.NyalakanMesin();
        pesawat.JadwalTerbang();
        pesawat.CekStatus();
        pesawat.Mendarat();
    }
}
