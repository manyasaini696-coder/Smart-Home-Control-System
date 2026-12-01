import java.util.Scanner;

class Fan extends SmartDevice {
   private int speed = 1;

   public Fan(int var1, String var2) {
      super(var1, var2);
   }

   public void configure(Scanner var1) {
      System.out.print("Enter fan speed (1-5): ");
      int var2 = var1.nextInt();
      if (var2 >= 1 && var2 <= 5) {
         this.speed = var2;
         System.out.println("Fan speed updated!");
      } else {
         System.out.println("Invalid speed!");
      }

   }

   public void showStatus() {
      System.out.println("ID: " + this.id + " | Name: " + this.name + " | Status: " + (this.isOn ? "ON" : "OFF") + " | Speed: " + this.speed);
   }
}
