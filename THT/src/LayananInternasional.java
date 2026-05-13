public class LayananInternasional extends LayananEkspedisi { //subclass yang mewarisi dari LayananEkspedisi dengan tambahan atribut negara tujuan dan nilai barang dalam USD, serta method untuk mencetak manifest internasional
    String negaraTujuan; //atribut tambahan untuk menyimpan negara tujuan pengiriman
    double nilaiBarangUSD; // dan double nilaiBarangUSD

    public LayananInternasional(String nomorResi, double beratAktualKg, double panjang, double lebar, double tinggi, String negaraTujuan, double nilaiBarangUSD) {
        super(nomorResi, beratAktualKg, panjang, lebar, tinggi); //memanggil constructor dari superclass LayananEkspedisi untuk menginisialisasi atribut yang diwarisi
        this.negaraTujuan = negaraTujuan;
        this.nilaiBarangUSD = nilaiBarangUSD;
    }

    @Override
    public double hitungOngkir() { //metode polymorphism untuk menghitung ongkir dengan tarif dasar 200.000 per kg berat efektif, dan akan dikenakan pajak bea cukai 
                                   // sebesar 20% dari nilai ongkir dasar tersebut, jika nilai barang dalam USD lebih dari 50.
        double ongkirDasar = hitungBeratEfektif() * 200000; //tarif dasar untuk layanan internasional adalah Rp 200.000 per kg berat efektif

        if (nilaiBarangUSD > 50) { // logika untuk menentukan apakah akan dikenakan pajak bea cukai atau tidak
            double pajak = ongkirDasar * 0.20; //pajak bea cukai sebesar 20% dari nilai ongkir dasar
            return ongkirDasar + pajak; //mengembalikan total ongkir yang harus dibayar, yaitu ongkir dasar ditambah pajak bea cukai jika berlaku
        }
        return ongkirDasar; //jika nilai barang dalam USD tidak lebih dari 50, maka hanya mengembalikan ongkir dasar tanpa pajak bea cukai
    }

    public void cetakManifest() { //metode spesifik untuk layanan internasional yang mencetak manifest internasional dengan informasi negara tujuan dan deklarasi nilai barang dalam USD
        System.out.println(
            "Manifest Internasional ke " +
            negaraTujuan +
            " - Deklarasi Nilai: $" +
            nilaiBarangUSD
        );
    }
}