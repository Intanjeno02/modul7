public class LayananEkspedisi{ //superclass dengan isian atribut dan method
    protected String nomorResi; //atribut yang dipakai untuk nyimpen variabel
    protected double beratAktualKg;
    protected double panjang;
    protected double lebar;
    protected double tinggi;

    public LayananEkspedisi(String nomorResi, double beratAktualKg, double panjang, double lebar, double tinggi) { //constructor untuk nyimpen variabel yang dipakai di main
        this.nomorResi = nomorResi; //this untuk menginisialisasi variabel yang ada di kelas dengan parameter yang dikirim dari main
        this.beratAktualKg = beratAktualKg;
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    public double hitungBeratEfektif() { //method untuk menghitung berat efektif dengan rumus berat volumetrik

    double beratVolumetrik = (panjang * lebar * tinggi) / 6000; //rumus berat volumetrik yang umum digunakan dalam ekspedisi

    return (beratAktualKg > beratVolumetrik) ? beratAktualKg : beratVolumetrik; //menggunakan ternary operator untuk menentukan berat efektif, yaitu yang lebih besar antara berat aktual dan berat volumetrik
}

    public void cetakResi() { //method untuk mencetak resi dengan nomor resi dan berat efektif
        System.out.println("Nomor Resi: " + nomorResi);
        System.out.println("Berat Efektif (kg): " + hitungBeratEfektif());
    }

    public double hitungOngkir() { //metode polymorphism untuk menghitung ongkir yang akan dioverride di subclass
        return 0.0; //dan mengembalikan nilai 0.0 sebagai default, karena setiap layanan ekspedisi akan memiliki perhitungan ongkir yang berbeda sesuai dengan jenis layanannya
    }

}