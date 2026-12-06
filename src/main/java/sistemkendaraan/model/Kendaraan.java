package sistemkendaraan.model;

public class Kendaraan {
    private String Merek;
    private String Warna;
    private String Jenis;
    private String Tahun_Produksi;

    public void NyalakanMesin() {
        System.out.println("Mesin kendaraan dinyalakan.");
    }

    public void getDetailKendaraan() {
        System.out.println("Merek: " + Merek);
        System.out.println("Warna: " + Warna);
        System.out.println("Jenis: " + Jenis);
        System.out.println("Tahun Produksi: " + Tahun_Produksi);
    }

    public String getMerek() {
        return Merek;
    }

    public void setMerek(String Merek) {
        this.Merek = Merek;
    }

    public String getWarna() {
        return Warna;
    }

    public void setWarna(String Warna) {
        this.Warna = Warna;
    }

    public String getJenis() {
        return Jenis;
    }

    public void setJenis(String Jenis) {
        this.Jenis = Jenis;
    }

    public String getTahun_Produksi() {
        return Tahun_Produksi;
    }

    public void setTahun_Produksi(String Tahun_Produksi) {
        this.Tahun_Produksi = Tahun_Produksi;
    }
}
