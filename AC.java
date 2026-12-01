import java.util.Scanner;

class AC extends SmartDevice {
   private int temperature = 24;

   public AC(int var1, String var2) {
      super(var1, var2);
   }

   public void configure(Scanner var1) {
      System.out.print("Enter temperature (16-30): ");
      int var2 = var1.nextInt();
      if (var2 >= 16 && var2 <= 30) {
         this.temperature = var2;
         System.out.println("Temperature updated!");
      } else {
         System.out.println("Invalid temperature!");
      }

   }

   public void showStatus() {
      System.out.println("ID: " + this.id + " | Name: " + this.name + " | Status: " + (this.isOn ? "ON" : "OFF") + " | Temperature: " + this.temperature + " C");
   }
}
