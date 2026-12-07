import java.util.Scanner;
 public class Soal3 {
    
     public static int jumlah(int n) {
         if (n == 1) {
             return 1;
         }
         return n + jumlah(n - 1);
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan angka: ");
         int angka = input.nextInt();
         
         System.out.println("Hasil penjumlahan = " + jumlah(angka));
         
     }
 }
