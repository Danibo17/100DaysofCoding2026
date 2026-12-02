import java.util.Scanner;
 public class Soal3 {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukkan angka pertama: ");
         double a1 = input.nextDouble();
         System.out.print("Masukkan angka kedua: ");
         double a2 = input.nextDouble();
         System.out.print("Masukkan angka ketiga: ");
         double a3 = input.nextDouble();
         
         System.out.println("\nAngka " + a1);
         System.out.println("Ceil : " + Math.ceil(a1));
         System.out.println("Floor : " + Math.floor(a1));
         System.out.println("Round : " + Math.round(a1));
         
         System.out.println("\nAngka " + a2);
         System.out.println("Ceil : " + Math.ceil(a2));
         System.out.println("Floor : " + Math.floor(a2));
         System.out.println("Round : " + Math.round(a2));
         
         System.out.println("\nAngka " + a3);
         System.out.println("Ceil : " + Math.ceil(a3));
         System.out.println("Floor : " + Math.floor(a3));
         System.out.println("Round : " + Math.round(a3));
         
     }
 }
