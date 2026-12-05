import java.util.Scanner;
 public class Soal2 {
     
     public static int hitungTotal(int harga, int jumlah) {
         return harga * jumlah;
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan nama barang: ");
         String namaBarang = input.nextLine();
         
         System.out.print("Masukkan harga satuan: ");
         int hargaSatuan = input.nextInt();
         
         System.out.print("Masukkan jumlah barang yang dibeli: ");
         int jumlah = input.nextInt();
         
         int total = hitungTotal(hargaSatuan, jumlah);
         
         System.out.println("===== TOTAL BELANJA =====");
         System.out.println("Nama Barang : " + namaBarang);
         System.out.println("Harga Satuan: Rp" + hargaSatuan);
         System.out.println("Jumlah      : " + jumlah);
         System.out.println("Total Belanja: Rp" + total);
     }
 }
