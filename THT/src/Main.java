import java.util.ArrayList; //import class ArrayList dari package java.util untuk digunakan dalam menyimpan daftar layanan ekspedisi yang dibuat di main

public class Main { //kelas utama yang berisi method main untuk menjalankan program dan menguji semua kelas layanan ekspedisi yang sudah dibuat, dengan membuat objek dari setiap jenis layanan, menyimpan dalam ArrayList, dan mencetak informasi resi serta menghitung total pendapatan perusahaan berdasarkan ongkir yang dihitung dari setiap layanan ekspedisi

    public static void main(String[] args) {
        ArrayList<LayananEkspedisi> daftarLayanan = new ArrayList<>();

        daftarLayanan.add( //menambahkan objek layanan ekspedisi ke dalam ArrayList daftarLayanan dengan menggunakan method add, dan setiap objek yang ditambahkan adalah instance dari subclass LayananReguler, LayananExpress, dan LayananInternasional dengan parameter yang sesuai untuk menginisialisasi atribut yang diwarisi dari superclass LayananEkspedisi
            new LayananReguler("REG-11", 2, 50, 50, 50
            )
        );

        daftarLayanan.add( //menambahkan objek layanan ekspedisi ke dalam ArrayList daftarLayanan dengan menggunakan method add, dan setiap objek yang ditambahkan adalah instance dari subclass LayananReguler, LayananExpress, dan LayananInternasional dengan parameter yang sesuai untuk menginisialisasi atribut yang diwarisi dari superclass LayananEkspedisi
            new LayananExpress("EXP-22", 5, 10, 10, 10
            )
        );

        daftarLayanan.add( //menambahkan objek layanan ekspedisi ke dalam ArrayList daftarLayanan dengan menggunakan method add, dan setiap objek yang ditambahkan adalah instance dari subclass LayananReguler, LayananExpress, dan LayananInternasional dengan parameter yang sesuai untuk menginisialisasi atribut yang diwarisi dari superclass LayananEkspedisi
            new LayananInternasional("INT-33", 3, 20, 20, 20, "Korea", 100
            )
        );

        double totalPendapatanPerusahaan = 0.0; //variabel untuk menyimpan total pendapatan perusahaan yang dihitung dari ongkir yang dihitung dari setiap layanan ekspedisi, dengan tipe data double untuk mengakomodasi nilai ongkir yang mungkin memiliki desimal

        for (LayananEkspedisi layanan : daftarLayanan) { //perulangan for-each untuk iterasi setiap objek layanan ekspedisi yang ada di dalam ArrayList daftarLayanan, dengan tipe data LayananEkspedisi untuk variabel layanan yang akan merepresentasikan setiap objek layanan ekspedisi yang sedang diproses dalam perulangan
            layanan.cetakResi(); //memanggil method cetakResi yang sudah didefinisikan di superclass LayananEkspedisi untuk mencetak informasi nomor resi dan berat efektif dari setiap layanan ekspedisi yang sedang diproses dalam perulangan
            totalPendapatanPerusahaan += layanan.hitungOngkir(); //menghitung ongkir untuk setiap layanan ekspedisi dengan memanggil method hitungOngkir yang sudah dioverride di setiap subclass, dan menambahkan hasilnya ke variabel totalPendapatanPerusahaan untuk menghitung total pendapatan perusahaan dari semua layanan ekspedisi yang diproses dalam perulangan

            if (layanan instanceof LayananReguler) { //logika untuk menentukan jenis layanan ekspedisi yang sedang diproses dalam perulangan dengan menggunakan operator instanceof untuk memeriksa apakah objek layanan adalah instance dari subclass LayananReguler, jika true maka akan dilakukan casting ke tipe data LayananReguler untuk dapat mengakses method hitungOngkir dengan parameter tambahan untuk menghitung ongkir dengan diskon member dan tambahan biaya jarak tempuh
                LayananReguler reguler = (LayananReguler) layanan; //casting objek layanan ke tipe data LayananReguler untuk dapat mengakses method hitungOngkir dengan parameter tambahan yang sudah dioverride di subclass LayananReguler untuk menghitung ongkir dengan diskon member dan tambahan biaya jarak tempuh, dengan asumsi pelanggan adalah member dan jarak tempuh pengiriman adalah 25 km, sehingga dapat memberikan informasi yang lebih lengkap tentang ongkir yang harus dibayar oleh pelanggan untuk layanan reguler

                System.out.println( //logika untuk mencetak ongkir dengan diskon member dan tambahan biaya jarak tempuh untuk layanan reguler dengan memanggil method hitungOngkir dengan parameter tambahan yang sudah dioverride di subclass LayananReguler, dengan asumsi pelanggan adalah member dan jarak tempuh pengiriman adalah 25 km, sehingga dapat memberikan informasi yang lebih lengkap tentang ongkir yang harus dibayar oleh pelanggan untuk layanan reguler
                    "Ongkir Member + Jarak : Rp " + //mencetak ongkir dengan diskon member dan tambahan biaya jarak tempuh untuk layanan reguler dengan memanggil method hitungOngkir dengan parameter tambahan yang sudah dioverride di subclass LayananReguler, dengan asumsi pelanggan adalah member dan jarak tempuh pengiriman adalah 25 km, sehingga dapat memberikan informasi yang lebih lengkap tentang ongkir yang harus dibayar oleh pelanggan untuk layanan reguler
                    reguler.hitungOngkir(true, 25) //memanggil method hitungOngkir dengan parameter tambahan yang sudah dioverride di subclass LayananReguler, dengan asumsi pelanggan adalah member (true) dan jarak tempuh pengiriman adalah 25 km, sehingga dapat menghitung ongkir yang lebih spesifik untuk layanan reguler dengan mempertimbangkan status member dan jarak tempuh pengiriman
                );

            }

            else if (layanan instanceof LayananExpress) {
                LayananExpress express = (LayananExpress) layanan; //casting objek layanan ke tipe data LayananExpress untuk dapat mengakses method klaimAsuransi yang sudah didefinisikan di subclass LayananExpress untuk menguji logika klaim asuransi yang sudah didefinisikan di subclass LayananExpress, yaitu jika nilai barang lebih dari 1 juta maka klaim asuransi VIP diproses prioritas, jika tidak maka klaim asuransi standar diproses dalam 7 hari kerja untuk layanan express, sehingga dapat memberikan informasi yang lebih lengkap tentang proses klaim asuransi untuk layanan express yang sedang diproses dalam perulangan
                express.klaimAsuransi(1500000); //memanggil method klaimAsuransi dengan parameter nilai barang sebesar 1.500.000 untuk layanan express, sehingga dapat menguji logika klaim asuransi yang sudah didefinisikan di subclass LayananExpress, yaitu jika nilai barang lebih dari 1 juta maka klaim asuransi VIP diproses prioritas, jika tidak maka klaim asuransi standar diproses dalam 7 hari kerja

            }

            else if (layanan instanceof LayananInternasional) {
                LayananInternasional internasional = (LayananInternasional) layanan; //casting objek layanan ke tipe data LayananInternasional untuk dapat mengakses method cetakManifest yang sudah didefinisikan di subclass LayananInternasional untuk mencetak manifest internasional dengan informasi negara tujuan dan deklarasi nilai barang dalam USD untuk layanan internasional, sehingga dapat memberikan informasi yang lebih lengkap tentang pengiriman internasional yang sedang diproses dalam perulangan
                internasional.cetakManifest(); //memanggil method cetakManifest yang sudah didefinisikan di subclass LayananInternasional untuk mencetak manifest internasional dengan informasi negara tujuan dan deklarasi nilai barang dalam USD untuk layanan internasional, sehingga dapat memberikan informasi yang lebih lengkap tentang pengiriman internasional yang sedang diproses dalam perulangan
            }
        }

        System.out.println(
            "Total Pendapatan Perusahaan : Rp " + totalPendapatanPerusahaan //mencetak total pendapatan perusahaan yang dihitung dari ongkir yang dihitung dari setiap layanan ekspedisi, dengan membagi totalPendapatanPerusahaan dengan 1 untuk menghilangkan desimal jika total pendapatan adalah bilangan bulat, sehingga dapat memberikan informasi yang lebih jelas tentang total pendapatan perusahaan dari semua layanan ekspedisi yang diproses dalam perulangan
        );
    }
}