public class LayananExpress extends LayananEkspedisi { //subclass yang mewarisi dari LayananEkspedisi dengan tambahan method untuk klaim asuransi

    public LayananExpress(String nomorResi, double beratAktualKg, double panjang, double lebar, double tinggi) {
        super(nomorResi, beratAktualKg, panjang, lebar, tinggi); //memanggil constructor dari superclass LayananEkspedisi untuk menginisialisasi atribut yang diwarisi
    }

    @Override //override method hitungOngkir untuk menghitung ongkir dengan tarif dasar 30.000 per kg berat efektif
    public double hitungOngkir() { //metode polymorphism untuk menghitung ongkir yang akan dioverride di subclass
        return hitungBeratEfektif() * 30000; //tarif dasar untuk layanan express adalah Rp 30.000 per kg berat efektif
    }

    public void klaimAsuransi(double nilaiBarang) { //method untuk klaim asuransi dengan logika jika nilai barang lebih dari 1 juta maka klaim asuransi VIP diproses prioritas, jika tidak maka klaim asuransi standar diproses dalam 7 hari kerja
        if(nilaiBarang > 1000000) { 
            System.out.println("Klaim Asuransi VIP Rp" + nilaiBarang + "untuk resi" + nomorResi + "sedang diproses prioritas." );
            return; //return untuk menghentikan eksekusi method setelah mencetak klaim asuransi VIP, sehingga tidak akan mencetak klaim asuransi standar
        }
        else {
            System.out.println("Klaim asuransi standar diproses dalam 7 hari kerja.");
        }
    }
    
}
