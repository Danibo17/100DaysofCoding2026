import java.util.Scanner;
 public class Soal3 {
     
     public static void tampilkanPembelian(String namaBarang, int jumlah, int hargaSatuan) {
         System.out.println("===== INFORMASI PEMBELIAN =====");
         System.out.println("Nama Barang : " + namaBarang);
         System.out.println("Jumlah      : " + jumlah);
         System.out.println("Harga Satuan: Rp" + hargaSatuan);
         
         int totalHarga = jumlah * hargaSatuan;
         System.out.println("Total Harga : Rp" + totalHarga);
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan nama barang: ");
         String namaBarang = input.nextLine();
         
         System.out.print("Masukkan jumlah pembelian: ");
         int jumlah = input.nextInt();
         
         System.out.print("Masukkan harga satuan: ");
         int hargaSatuan = input.nextInt();
         
         tampilkanPembelian(namaBarang, jumlah, hargaSatuan);
     }
 }
