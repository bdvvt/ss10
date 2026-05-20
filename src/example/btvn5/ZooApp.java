package example.btvn5;

import java.util.Scanner;

public class ZooApp {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        Dog dog = new Dog("buddy",3,true);
        Cat cat = new Cat("mimi",2,true);
        Elephant elephant = new Elephant("Dumbo", 10, false);

        int choice;
        do {
            System.out.println("\n===== ZOO MANAGEMENT MENU =====");
            System.out.println("1. Hiển thị thông tin động vật");
            System.out.println("2. Kiểm tra Overriding: makeSound()");
            System.out.println("3. Kiểm tra Overloading: eat()");
            System.out.println("4. Kiểm tra đa hình runtime");
            System.out.println("5. Phương thức đặc trưng từng loài");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("\n--- THÔNG TIN ĐỘNG VẬT ---");
                    dog.showInfo();
                    System.out.println("Has fur " + dog.hasFur);
                    cat.showInfo();
                    System.out.println("Has fur" + cat.hasFur);
                    elephant.showInfo();
                    System.out.println("Has fur" + elephant.hasFur);
                    break;
                case 2:
                    System.out.println("\n--- OVERRIDING: makeSound() ---");
                    dog.makeSound();
                    cat.makeSound();
                    elephant.makeSound();
                    break;
                case 3:
                    System.out.println("\n--- OVERLOADING: eat() ---");
                    dog.eat("meat");
                    cat.eat("fish");
                    elephant.eat("grass");
                    break;
                case 4:
                    System.out.println("\n--- POLYMORPHISM RUNTIME ---");
                    Animal a1 = new Dog("buddy", 3, true);
                    Animal a2 = new Cat("mimi", 2, true);
                    Animal a3 = new Elephant("Dumbo", 10, false);

                    a1.makeSound();
                    a2.makeSound();
                    a3.makeSound();
                    break;
                case 5:
                    System.out.println("\n--- PHƯƠNG THỨC RIÊNG ---");
                    dog.fetchBall();
                    cat.climbTree();
                    elephant.sprayWater();
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
        sc.close();
    }
}
