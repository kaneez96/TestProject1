package fan;
public class Fan {
    String color;
    String speed;
    String model;
    int price;
    String warranty;
    String brand;
    boolean isSwitchOn = false;
    InputOutputDemo speeds;



    public InputOutputDemo getSpeeds() {
        return speeds;
    }
    public void setSpeeds(InputOutputDemo speeds) {
        this.speeds = speeds;
    }

    public String getColor() {
        return color;
    }
    public String getSpeed() {
        return speed;

    }
    public String getModel() {
        return model;
    }
    public int getPrice() {
        return price;
    }
    public String getWarranty() {
        return warranty;
    }

    public boolean isSwitchOn() {
        return isSwitchOn;
    }

    public String getBrand() {
        return brand;
    }

    public void setColor(String color) {

        this.color = color;
    }
    public void setSpeed(String speed) {
        this.speed = speed;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public void setWarranty(String warranty) {
        this.warranty = warranty;
    }
    public void setSwitchOn(boolean isSwitchOn) {
        this.isSwitchOn = isSwitchOn;
    }
    public void setBrand(String brand) {
        this.brand= brand;
    }



    public String toString() {
        return "Fan Details :\n" +
                "Color of Fan :" + color + "\n"
                + "Speed of Fan :" + speed + "\n"
                + "Model of Fan :" + model + "\n"
                + "Price of Fan :" + price + "\n"
                + "Warranty of Fan :" + warranty;

    }

    // function to start
    // switch on(){print 'fan is spinning with brand name '}
    public void switchOnFan() {


        isSwitchOn = true;

        speeds= InputOutputDemo.LOW;

        System.out.println("fan is  switched on ");



    }
    public void switchOffFan() {
//        if(isSwitchOn) {
        isSwitchOn = false;
        System.out.println("fan is switched off ");

//        }
//        else {
//            System.out.println("Fan  is already switched off ");
//        }

    }
    public boolean isSwitchedOn(){
        return isSwitchOn;
    }
    public void increase(){
        if(isSwitchOn) {
            speeds=speeds.increase();
            System.out.println("speeds increased to " + speeds);
        }else {

            isSwitchOn = true;
            speeds=speeds.increase();
            System.out.println("speeds increased to " + speeds);


        }

    }
    public void decrease(){

        speeds=speeds.decrease();
        System.out.println("speeds decreased to " + speeds);

    }


}