package sistemkendaraan.model;

public class Pesawat extends Kendaraan {
    private String No_Pesawat;

    public void JadwalTerbang() {
        System.out.println("Jadwal terbang pesawat diperiksa.");
    }

    public void CekStatus() {
        System.out.println("Status pesawat diperiksa.");
    }

    public void Mendarat() {
        System.out.println("Pesawat mendarat.");
    }

    public void getDetailPesawat() {
        getDetailKendaraan();
        System.out.println("Nomor Pesawat: " + No_Pesawat);
    }

    public String getNo_Pesawat() {
        return No_Pesawat;
    }

    public void setNo_Pesawat(String No_Pesawat) {
        this.No_Pesawat = No_Pesawat;
    }
}
