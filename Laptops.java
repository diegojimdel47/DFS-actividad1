public class Laptops {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.brand = "HP";
        l1.name = "Gaming Victus 15";
        l1.cpu = "Intel core i5";
        l1.ram = "16 GB";
        l1.storage = "512 GB";
        l1.gpu = "RTX 4050";

        Laptop l2 = new Laptop();
        l2.brand = "Acer";
        l2.name = "Nitro Lite 16";
        l2.cpu = "Intel core i5";
        l2.ram = "8 GB";
        l2.storage = "512 GB";
        l2.gpu ="RTX 4050";

        Laptop l3 = new Laptop();
        l3.brand = "Dell";
        l3.name = "G15 5511";
        l3.cpu = "Intel core i7";
        l3.ram = "16 GB";
        l3.storage = "512 GB";
        l3.gpu = "RTX 3060";

        l1.showInfo();
        l1.turnOn();
        l2.showInfo();
        l2.turnOff();
        l3.showInfo();
        l3.turnOn();
        l3.turnOff();
    }
}

class Laptop {
    String brand;
    String name;
    String cpu;
    String ram;
    String storage;
    String gpu;
    Boolean on;
    
    public void showInfo() { 
        System.out.println("Marca: " + brand);
        System.out.println("Nombre: " + name);
        System.out.println("CPU: " + cpu);
        System.out.println("Ram: " + ram);
        System.out.println("Almacenaminto: " + storage);
        System.out.println("GPU: " + gpu);
        System.out.println("------------------------");
    }

    public void turnOn() {
        on = true;
        System.out.println("|La laptop esta encendida|\n");
    }

    public void turnOff() {
        on = false;
        System.out.println("|La laptop esta apagada|\n");
    }
}