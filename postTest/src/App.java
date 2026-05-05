import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<MetodePembayaran> daftarPembayaran = new ArrayList<>();
        daftarPembayaran.add(new EWallet());
        daftarPembayaran.add(new KartuKredit());

        for (MetodePembayaran metode : daftarPembayaran) {
            if (metode instanceof EWallet) {
                EWallet ewallete = (EWallet) metode;
                ewallete.bayar(50000, "081213303499");
            } else if (metode instanceof KartuKredit) {
                KartuKredit kartuKredit = (KartuKredit) metode;
                kartuKredit.verifikasiPIN();
                kartuKredit.bayar(200000);
            } else {
                metode.bayar(100000);
            }
        }


    }
}
