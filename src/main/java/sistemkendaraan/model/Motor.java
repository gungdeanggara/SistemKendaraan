package sistemkendaraan.model;

public class Motor extends Kendaraan {
    private String No_Plat;

    public void Bejakan() {
        System.out.println("Fungsi Bejakan pada motor dijalankan.");
    }

    public void Berhenti() {
        System.out.println("Motor berhenti.");
    }

    public void getDetailMotor() {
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
