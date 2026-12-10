import java.util.Scanner;
 public class Soal3 {
     double hitungRata(double n1, double n2, double n3) {
         return (n1 + n2 + n3) / 3;
     }
     
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan nilai 1: ");
         double nilai1 = input.nextDouble();
         
         System.out.print("Masukkan nilai 2: ");
         double nilai2 = input.nextDouble();
         
         System.out.print("Masukkan nilai 3: ");
         double nilai3 = input.nextDouble();
      
         RataRata obj = new RataRata();
         double rata = obj.hitungRata(nilai1, nilai2, nilai3);
         System.out.println("Rata-rata nilai = " + rata);
         
     }
 }
