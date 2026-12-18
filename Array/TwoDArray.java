// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

class TwoDArray {
   TwoDArray() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter number of rows: ");
      int var2 = var1.nextInt();
      System.out.print("Enter number of columns: ");
      int var3 = var1.nextInt();
      int[][] var4 = new int[var2][var3];
      System.out.println("Enter the array elements:");

      for(int var5 = 0; var5 < var2; ++var5) {
         for(int var6 = 0; var6 < var3; ++var6) {
            var4[var5][var6] = var1.nextInt();
         }
      }

      System.out.println("2D array:");

      for(int var7 = 0; var7 < var2; ++var7) {
         for(int var8 = 0; var8 < var3; ++var8) {
            System.out.print(var4[var7][var8] + " ");
         }

         System.out.println();
      }

      var1.close();
   }
}
