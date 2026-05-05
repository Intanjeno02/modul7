import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<PerangkatPintar> perangkatPintarList = new ArrayList<>();
        perangkatPintarList.add(new LampuPintar());
        perangkatPintarList.add(new AcPintar());
        
        for (PerangkatPintar perangkat : perangkatPintarList) {
            if (perangkat instanceof AcPintar) {
                AcPintar ac = (AcPintar) perangkat;
                ac.aturSuhu(20);
            } 
            perangkat.aktifkan();
        }

        PerangkatPintar alat1 = new LampuPintar();
        alat1.aturKecerahan(75, "Putih");
    }
}

//analisis nomer 3
//hasil output berbeda karna adanya overriding 
//pada class turunan yang menimpa method parentnya.
//jadi walaupun pke referensi tetap aja yang dijalain itu method aslinya.

//analisis nomer 5
// pada baris 18 mengalami eror karena referensi alat1 itu PerangkatPintar bukan LmapuPintar
//pada class PerangkatPintar itu dia ga punya method buat aturKecerahan
//jadi pas compile si alat1 itu ga tau method itu buat siapa, makanya error.
//harusnya referensi alat1 itu LampuPintar, jadi
//LampuPintar alat1 = new LampuPintar();