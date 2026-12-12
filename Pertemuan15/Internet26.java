package Pertemuan15;

import java.util.Scanner;

public class Internet26 {
    public static void main(String[] args) {
        Scanner risqi = new Scanner(System.in);
        double hasilUji[] = new double[5];
        int jumlahGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("uji ke-" + (i+1) + " (mbps) : ");
            hasilUji[i] = risqi.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;

            }
        }
        double rata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rata);

        System.out.println("jumlah gagal : " + jumlahGagal);
        System.out.println("rata rata berhasil : " + rata);
        System.out.println("status : " + status );   
    }
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length-jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total/jumlahBerhasil;
    }
    public static String tentukanStatus (double rata) {
        if (rata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
        
    }
}
