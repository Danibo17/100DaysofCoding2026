import java.util.Scanner;
 public class Soal3 {
     
     public static double hitungRataRata(int tugas, int uts, int uas) {
         return (tugas + uts + uas) / 3.0;
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan nama mahasiswa: ");
         String nama = input.nextLine();
         
         System.out.print("Masukkan nilai tugas: ");
         int tugas = input.nextInt();
         
         System.out.print("Masukkan nilai UTS: ");
         int uts = input.nextInt();
         
         System.out.print("Masukkan nilai UAS: ");
         int uas = input.nextInt();
         
         double rataRata = hitungRataRata(tugas, uts, uas);
         
         System.out.println("===== HASIL NILAI MAHASISWA =====");
         System.out.println("Nama       : " + nama);
         System.out.println("Nilai Tugas: " + tugas);
         System.out.println("Nilai UTS  : " + uts);
         System.out.println("Nilai UAS  : " + uas);
         System.out.println("Rata-rata  : " + rataRata);
     }
 }
