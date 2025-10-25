
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;

public class PenghitungHari {
    private int tahun;
    private int bulan;

    public PenghitungHari(int tahun, int bulan) {
        this.tahun = tahun;
        this.bulan = bulan;
    }

    public int getTahun() { return tahun; }
    public void setTahun(int tahun) { this.tahun = tahun; }

    public int getBulan() { return bulan; }
    public void setBulan(int bulan) { this.bulan = bulan; }

    // Hitung jumlah hari dalam bulan
    public int getJumlahHari() {
        YearMonth ym = YearMonth.of(tahun, bulan);
        return ym.lengthOfMonth();
    }

    // Dapatkan hari pertama dan terakhir
    public String getHariPertama() {
        LocalDate tanggal = LocalDate.of(tahun, bulan, 1);
        return tanggal.getDayOfWeek().toString();
    }

    public String getHariTerakhir() {
        LocalDate tanggal = LocalDate.of(tahun, bulan, getJumlahHari());
        return tanggal.getDayOfWeek().toString();
    }

    // Hitung selisih hari antar tanggal
    public long getSelisihHari(LocalDate tgl1, LocalDate tgl2) {
        return ChronoUnit.DAYS.between(tgl1, tgl2);
    }
}
