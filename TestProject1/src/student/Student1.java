package student;

public class Student1 {
    private int id;
    private String name;
    private String branch;
    private String dob;
    private String number;
    int age;

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }
    public String getDob() {
        return dob;
    }
    public void setDob(String dob) {
        this.dob = dob;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }


    public String toString() {
        return "Student Details:\n" +
                "ID: " + id + "\n" +
                "Name: " + name + "\n" +
                "Branch: " + branch + "\n" +
                "Date of Birth: " + dob + "\n" +
                "Mobile Number: " + number + "\n" +
                "Age: " + age;
    }

}

