package laptop;

public class Laptop {
    private String brandname;
    private String modelname;
    private String color;
    private double price;
    private int ramsize;
    private int storagecapacity;
    //methods using getter
    public String getBrand(){
        return brandname;
    }
    //methods using setter
    public void setBrand(String brandname){
        this.brandname= brandname;
    }
    //methods using getter
    public String getModel(){
        return modelname ;
    }
    //methods using setter
    public void setModel(String modelname){
        this.modelname = modelname;
    }
    //methods using getter
    public String getColor(){
        return color;
    }
    //methods using setter
    public void setColor(String color){
        this.color = color;
    }
    ////methods using getter
    public double getPrice() {
        return price;
    }
    //methods using setter
    public void setPrice(double price){
        this.price = price;
    }
    //methods using getter
    public int getRamSize(){
        return ramsize;
//methods using setter
    }
    public void setRamSize(int ramsize){
        this.ramsize= ramsize;
    }
    //methods using getter
    public int getStorage(){
        return storagecapacity;
    }
    //methods using setter
    public void setStorage(int storagecapacity){
        this.storagecapacity= storagecapacity;
    }

    public String toString(){
        return "Laptop Details:\n"+
                "Brand Name :"+brandname+"\n"+
                "Model Name :"+modelname+"\n"+
                "Color :"+color+ "\n"+
                "Price :"+price+"\n"+
                "Ram Size :"+ramsize+"\n"+
                "Storage Capacity : " +storagecapacity ;
    }
}
