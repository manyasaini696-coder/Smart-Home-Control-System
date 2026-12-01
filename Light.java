// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

class Light extends SmartDevice {
   private int brightness = 50;

   public Light(int var1, String var2) {
      super(var1, var2);
   }

   public void configure(Scanner var1) {
      System.out.print("Enter brightness (0-100): ");
      int var2 = var1.nextInt();
      if (var2 >= 0 && var2 <= 100) {
         this.brightness = var2;
         System.out.println("Brightness updated!");
      } else {
         System.out.println("Invalid brightness!");
      }

   }

   public void showStatus() {
      System.out.println("ID: " + this.id + " | Name: " + this.name + " | Status: " + (this.isOn ? "ON" : "OFF") + " | Brightness: " + this.brightness + "%");
   }
}
