package laptop;

public class LaptopDetails {
    public static void main(String[] args){
        Laptop lap1 = new Laptop();
        lap1.setBrand("dell");
        lap1.setModel("inspiron15");
        lap1.setColor("black");
        lap1.setPrice(50000);
        lap1.setStorage(64);
        lap1.setRamSize(16);

        System.out.println("Laptop Constructor :" +lap1);


    }
}
