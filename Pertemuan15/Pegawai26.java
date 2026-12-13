package Pertemuan15;
import java.util.Scanner;
public class Pegawai26 {
    public static void main(String[] args) {
         Scanner risqi = new Scanner(System.in);

         System.out.print("Masukkan jumlah pegawai: ");
         int jmlPegawai = risqi.nextInt();
         risqi.nextLine();

         String[] nama = new String[jmlPegawai];
         int[][] jam = new int[jmlPegawai][5];
         int[] totalHari = new int[5];

         for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("masukkan nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = risqi.nextLine();

            int totalPegawai = 0;
            for (int j = 0; j < 5; j++) {
                int tempJam;
                do {
                    System.out.print("jam kerja hari ke-" + (j + 1) + " : ");
                    tempJam = risqi.nextInt();
                    if (tempJam < 0 || tempJam > 12) {
                        System.out.println("jam tidak valid, ulangi");
                    }
                } while (tempJam < 0 || tempJam > 12);

                jam[i][j] = tempJam;
                totalPegawai += tempJam;
                totalHari[j] += tempJam;
            }
            risqi.nextLine();
            
            int maxJam = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(totalPegawai);
            System.out.println("nama : " + nama[i] + " || total: " + totalPegawai + " || terbanyak: " + maxJam + " || status: " + status); 
         }

         System.out.println("==REKAP TOTAL PER HARI==");
         int maxHari = totalHari[0];
         int hariTertinggi = 1;

         for (int j = 0; j < 5; j++) {
            System.out.println("total Hari " + (j + 1) + ": " + totalHari[j] + " jam");
            if (totalHari[j] > maxHari) {
                maxHari = totalHari[j];
                hariTertinggi = j + 1;
            }   
         }
         System.out.println("hari dengan total jam kerja tertinggi: Hari " + hariTertinggi);
        }
         public static int cariJamTerbanyak(int[] jamPegawai) {
         int max = jamPegawai[0];
         for (int k = 1; k < jamPegawai.length; k++) {
            if (jamPegawai[k] > max) {
                max = jamPegawai[k];
            }
         }
         return max;
    }
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40){
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}
