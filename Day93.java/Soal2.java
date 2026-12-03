import java.util.Scanner;
 public class Soal2 {
     public static void tampilkanBarang(String namaBarang, int jumlah, int harga) {
         System.out.println("===== DATA BARANG =====");
         System.out.println("Nama Barang: " + namaBarang);
         System.out.println("Jumlah     : " + jumlah);
         System.out.println("Harga      : Rp" + harga);
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan nama barang: ");
         String namaBarang = input.nextLine();
         
         System.out.print("Masukkan jumlah barang: ");
         int jumlah = input.nextInt();
         
         System.out.print("Masukkan harga satuan: ");
         int harga = input.nextInt();
         
         tampilkanBarang(namaBarang, jumlah, harga);
         
     }
 }
