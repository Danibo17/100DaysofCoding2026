import java.util.Scanner;
 public class Soal2 {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan jumlah orang: ");
         int orang = input.nextInt();
         
         double mobilDibutuhkan = Math.ceil(orang / 4.0);
         
         System.out.println("Jumlah mobil yang dibutuhkan: " + mobilDibutuhkan);
         
     }
 }
