public class CetakNilai {
    public static void main(String[] args) {
        
        //pemanis aja
        System.out.println("==========================================");
        System.out.println("|                                        |");
        System.out.println("|    SELAMAT DATANG  DI SISKA UNSIKA     |");
        System.out.println("|                                        |");
        System.out.println("==========================================");
        System.out.println();

    //membuat objek dari class Nilai
    Nilai nilaiMHS = new Nilai();

    //inputan data mhs
    nilaiMHS.NPM = 2410631170038L;
    nilaiMHS.Nama = "Muhammad Rizky Dermawan";
    nilaiMHS.nilaiAbsen = 98;
    nilaiMHS.nilaiTugas = 80;
    nilaiMHS.nilaiUTS = 90;
    nilaiMHS.nilaiUAS = 88;

    nilaiMHS.nilai(); //itung nilai akhir di class Nilai
    nilaiMHS.Cetaknilai(); //cetak semua ke layar
    }

}
