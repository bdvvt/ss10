package example.btvn5;

public class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age){
        this.name = name;
        this.age =age;
    }

    public void  showInfo(){
        System.out.println("Name " + name + " age " + age);
    }
    public  void  makeSound(){
        System.out.println("Some generic animal sound");
    }
    public void eat(){
        System.out.println(name + " is eating.");
    }
    public void eat(String food){
        System.out.println(name + " is eating." + food + ".");
    }
}
