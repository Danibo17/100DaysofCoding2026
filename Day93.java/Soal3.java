import java.util.Scanner;
 public class Soal3 {
     public static void tampilkanNilai(String nama, int tugas, int uts, int uas) {
         System.out.println("===== NILAI MAHASISWA =====");
         System.out.println("Nama      : " + nama);
         System.out.println("Nilai Tugas: " + tugas);
         System.out.println("Nilai UTS : " + uts);
         System.out.println("Nilai UAS : " + uas);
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
         
         tampilkanNilai(nama, tugas, uts, uas);
         
     }
 }
