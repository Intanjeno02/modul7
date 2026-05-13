public class LayananReguler extends LayananEkspedisi { //subclass yang mewarisi dari LayananEkspedisi dengan tambahan method untuk menghitung ongkir dengan tarif dasar 15.000 per kg berat efektif, serta metode overload untuk menghitung ongkir dengan diskon member dan tambahan biaya jarak tempuh

    public LayananReguler(String nomorResi, double beratAktualKg, double panjang, double lebar, double tinggi) { //memanggil constructor dari superclass LayananEkspedisi untuk menginisialisasi atribut yang diwarisi
        super(nomorResi, beratAktualKg, panjang, lebar, tinggi); //super untuk memanggil constructor dari superclass LayananEkspedisi dengan parameter yang dikirim dari main, sehingga atribut nomorResi, beratAktualKg, panjang, lebar, dan tinggi dapat diinisialisasi dengan nilai yang sesuai saat objek LayananReguler dibuat di main
    }

    @Override //override method hitungOngkir untuk menghitung ongkir dengan tarif dasar 15.000 per kg berat efektif
    public double hitungOngkir() { //metode polymorphism untuk menghitung ongkir yang akan dioverride di subclass
        return hitungBeratEfektif() * 15000; //tarif dasar untuk layanan reguler adalah Rp 15.000 per kg berat efektif
    }

    public double hitungOngkir(boolean isMember, int jarakKm) { //metode overload untuk menghitung ongkir dengan diskon member dan tambahan biaya jarak tempuh, dengan parameter boolean isMember untuk menentukan apakah pelanggan adalah member atau bukan, dan int jarakKm untuk menentukan jarak tempuh pengiriman dalam kilometer
        double tarifDasar = hitungOngkir(); //memanggil method hitungOngkir() yang sudah dioverride untuk mendapatkan tarif dasar ongkir berdasarkan berat efektif, kemudian akan dihitung diskon member dan tambahan biaya jarak tempuh jika berlaku

        if (isMember) { //logika untuk menentukan apakah pelanggan adalah member atau bukan, jika isMember bernilai true maka pelanggan adalah member dan akan mendapatkan diskon 10% dari tarif dasar ongkir
            tarifDasar = tarifDasar - (tarifDasar * 0.10); //menghitung tarif ongkir setelah diskon member dengan mengurangi tarif dasar ongkir dengan 10% dari tarif dasar ongkir itu sendiri, sehingga pelanggan member akan membayar ongkir yang lebih murah dibandingkan pelanggan non-member
        }

        tarifDasar = tarifDasar + (jarakKm * 500); //menghitung tarif ongkir setelah ditambahkan biaya jarak tempuh dengan mengalikan jarak tempuh dalam kilometer dengan biaya tambahan per kilometer sebesar Rp 500, sehingga semakin jauh jarak tempuh pengiriman maka ongkir yang harus dibayar akan semakin besar
        return tarifDasar; //mengembalikan total ongkir yang harus dibayar setelah dihitung dengan tarif dasar, diskon member jika berlaku, dan tambahan biaya jarak tempuh, sehingga pelanggan dapat mengetahui berapa ongkir yang harus dibayar untuk pengiriman dengan layanan reguler
    }
}