package Pertemuan15;
import java.util.Scanner;
public class NilaiMhs26 {
    public static void main(String[] args) {
        Scanner risqi = new Scanner(System.in);
        int jmlMhs = 0; int jmlLulus = 0; int jmlTidakLulus = 0;
        double kuis,uts,uas,rataTugas,na;
        String lanjut,nama;

        do {
            System.out.print("masukkan nama mahasiswa: ");
            nama = risqi.nextLine();

            kuis = inputNilaiValid(risqi, "Nilai Kuis");
            uts = inputNilaiValid(risqi, "Nilai UTS");
            uas = inputNilaiValid(risqi, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilaiValid(risqi,"nilai tugas ke-" + i);
            }
            rataTugas = totalTugas / 5.0;

            na = hitungNa(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("mahasiswa:| nilai Akhir: | status: ", nama, na, status);

            jmlMhs++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            System.out.print("tambah mahasiswa? (y/t): ");
            lanjut = risqi.nextLine();

            } while (!lanjut.equalsIgnoreCase("t"));

            System.out.println("=== REKAP KELAS ===");
            System.out.println("jumlah mahasiswa   : " + jmlMhs);
            System.out.println("jumlah lulus       : " + jmlLulus);
            System.out.println("jumlah tidak lulus : " + jmlTidakLulus);

        }

        public static double inputNilaiValid(Scanner input, String jenisNilai) {
            double nilai;
            do {
                System.out.print("masukkan " + jenisNilai + ": ");
                nilai = input.nextDouble();
                if (nilai < 0 || nilai > 100) {
                    System.out.println("nilai tidak valid,masukkan ulang");
                }
            } while (nilai < 0 || nilai > 100);
            input.nextLine();
            return nilai;
        }

        public static double hitungNa(double kuis, double uts, double uas, double rataTugas) {
             return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);

        }
        public static String tentukanStatus(double na) {
            if (na > 50) {
                return "LULUS";
            } else {
                return "TIDAK LULUS";
            }
        }
    }   

