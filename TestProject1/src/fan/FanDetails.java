package fan;

public class FanDetails {
    public static void  main(String[] args) {
        Fan fan1 = new Fan();
        fan1.setBrand("Usha");
        fan1.setColor("Red");
        fan1.setModel("supercool1999");
        fan1.setPrice(1999);
        fan1.setSpeed("6");
        fan1.setWarranty("2yr");
        System.out.println("Fan Constructor :" +fan1);

        fan1.switchOnFan();
        fan1.switchOnFan();
        if(!fan1.isSwitchedOn()) {
            fan1.switchOnFan();
        }
        if(fan1.isSwitchedOn()) {
            fan1.switchOffFan();
        }
        fan1.increase();
        fan1.increase();

        fan1.decrease();
        fan1.decrease();



    }
}
