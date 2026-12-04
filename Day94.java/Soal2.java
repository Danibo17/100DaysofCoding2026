import java.util.Scanner;
 public class Soal2 {
     
     public static void tampilkanKategoriUsia(String nama, int umur) {
         System.out.println("===== KATEGORI USIA =====");
         System.out.println("Nama  : " + nama);
         System.out.println("Umur  : " + umur + " tahun");
         
         String kategori;
         if (umur < 13) {
             kategori = "Anak-anak";
         } else if (umur >= 13 && umur <= 17) {
             kategori = "Remaja";
         } else if (umur >= 18 && umur <= 59) {
             kategori = "Dewasa";
         } else {
             kategori = "Lansia";
         }
         
         System.out.println("Kategori : " + kategori);
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan nama: ");
         String nama = input.nextLine();
         
         System.out.print("Masukkan umur: ");
         int umur = input.nextInt();
         
         tampilkanKategoriUsia(nama, umur);
     }
 }
