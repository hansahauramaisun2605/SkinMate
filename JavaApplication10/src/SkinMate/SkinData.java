package SkinMate;
import java.util.ArrayList;

public class SkinData {
    static String user = "";
    static int skor =0;
    static String hasil = "";
    static String saran ="";
    
    static String[] soal = {
        
    };
    static ArrayList<Integer> jawab = new ArrayList();
    
    static void reset() {
        skor = 0;
        hasil = "";
        saran = "";
        jawab.clear();
}
    static void hitung() {
        skor = 0;
        for (int nilai : jawab) {
            skor += nilai;
        }
        if (skor <= 6) {
            hasil = "Kulit Kering";
            saran = "Gunakan pelembap yang bertekstur cream atau lotion dan hindari sabun yang keras.";
        }else if (skor <= 12) {
            hasil = "Kulit Normal";
            saran = "Pertahankan rutinitas perawatan kulit yang seimbang.";
        }else if (skor <= 18) {
            hasil = "Kulit Kombinasi";
            saran = "Gunakan produk ringan di area T-zone dan pelembap di area kering.";
        }else {
            hasil = "Kulit Berminyak";
            saran = "Gunakan pembersih lembut dan produk non-comedogenic.";
    
    
   }
}
}
    

    
    
    

