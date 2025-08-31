public class Nilai {

    //deklarasi var dalam class
    long NPM; //(pakai long karena bisa lebih panjang dari int)
    String Nama;
    double nilaiAbsen, nilaiTugas, nilaiUTS, nilaiUAS, nilaiAkhir;

    //method utk itung nilai akhir berdasarkan bobot masing masing  
    void nilai() {
        nilaiAkhir = (nilaiAbsen * 0.1) + (nilaiTugas * 0.2) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }

    //method utk cetak nilai ke layar
    void Cetaknilai() {
        System.out.println("NPM                 : " + NPM);
        System.out.println("Nama Lengkap        : " + Nama);
        System.out.println("Nilai Absen [10%]   : " + nilaiAbsen);
        System.out.println("Nilai Tugas [20%]   : " + nilaiTugas);
        System.out.println("Nilai UTS [30%]     : " + nilaiUTS);
        System.out.println("Nilai UAS [40%]     : " + nilaiUAS);
        System.out.println("====================================");
        System.out.println("Nilai Akhir         : " + nilaiAkhir);
    }
}
