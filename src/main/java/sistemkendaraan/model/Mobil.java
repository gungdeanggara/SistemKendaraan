package sistemkendaraan.model;

public class Mobil extends Kendaraan {
    private String No_Plat;

    public void PerbaruiKondisi() {
        System.out.println("Kondisi mobil diperbarui.");
    }

    public void LihatStatus() {
        System.out.println("Status mobil diperiksa.");
    }

    public void getDetailMobil() {
        getDetailKendaraan();
        System.out.println("Nomor Plat: " + No_Plat);
    }

    public String getNo_Plat() {
        return No_Plat;
    }

    public void setNo_Plat(String No_Plat) {
        this.No_Plat = No_Plat;
    }
}
