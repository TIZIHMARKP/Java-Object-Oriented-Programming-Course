package encapsulation;


public class Student {

    // defining attributes (properties)
    private String name;
    private int age;
    private String address;

    // constructors. It is special type of method to initialise any classes objects
    public Student(String name, int age, String address){
        this.name = name;
        this.age = age;
        this.address = address;
    }

    // setters
    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public void setAddress(String address){
        this.address = address;
    }

    // getters
    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getAddress(){
        return address;
    }

    @Override
    public String toString(){
        return ("Student name is " + this.getName() +
                ", age is: " + this.getAge() + "and address is: " +
                this.getAddress()
        );
    }

    public static void main(String[] args){
        Student mark = new Student("Tizih", 25, "23 Bambili Bamenda Cameroon");
        System.out.println(mark.toString());

        System.out.println(mark.getName());
        System.out.println(mark.getAge());
        System.out.println(mark.getAddress());
    }


}
