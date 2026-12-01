import java.util.Scanner;

abstract class SmartDevice implements Controllable {
   protected int id;
   protected String name;
   protected boolean isOn;

   public SmartDevice(int var1, String var2) {
      this.id = var1;
      this.name = var2;
      this.isOn = false;
   }

   public int getId() {
      return this.id;
   }

   public String getName() {
      return this.name;
   }

   public void turnOn() {
      this.isOn = true;
      System.out.println(this.name + " turned ON.");
   }

   public void turnOff() {
      this.isOn = false;
      System.out.println(this.name + " turned OFF.");
   }

   public abstract void configure(Scanner var1);
}
