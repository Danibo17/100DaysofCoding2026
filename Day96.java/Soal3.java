import java.util.Scanner;
 public class Soal3 {
     
     public static int hitungLuas(int sisi) {
         return sisi * sisi;
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan sisi persegi pertama: ");
         int sisi1 = input.nextInt();
         
         System.out.print("Masukkan sisi persegi kedua: ");
         int sisi2 = input.nextInt();
         
         System.out.print("Masukkan sisi persegi ketiga: ");
         int sisi3 = input.nextInt();
         
         int luas1 = hitungLuas(sisi1);
         int luas2 = hitungLuas(sisi2);
         int luas3 = hitungLuas(sisi3);
         
         int totalLuas = luas1 + luas2 + luas3;
         
         System.out.println("===== HASIL PERHITUNGAN =====");
         System.out.println("Luas Persegi Pertama: " + luas1 + " cm2");
         System.out.println("Luas Persegi Kedua  : " + luas2 + " cm2");
         System.out.println("Luas Persegi Ketiga : " + luas3 + " cm2");
         System.out.println("Total Luas          : " + totalLuas + " cm2");
     }
 }
