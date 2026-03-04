public class Tugas {

    public static void main(String[] args) {

        // Polymorphism (parent sebagai tipe referensi)
        Car car1 = new ElectricCar("Honda", "Brio", "Kuning", 0);
        Car car2 = new GasCar("Toyota", "Avanza", "Hitam", 0);

        // Menjalankan method
        car1.startEngine();
        car1.displayInfo();

        System.out.println();

        car2.startEngine();
        car2.displayInfo();
    }
}

// Abstraction (Blueprint, tidak bisa dibuat objek langsung)
abstract class Car {
   
    protected String brand;
    protected String type;
    protected String color;
    protected int speed;
    // protected cuma anak kelas & teman se-paket bisa akses

    // public bisa dipakai siapa saja, di mana saja.
    public Car(String brand, String type, String color, int speed) {
        this.brand = brand;
        this.type = type;
        this.color = color;
        this.speed = speed;
    }

    // Encapsulation (setter dengan validasi)
    // Setter → ubah / set nilai variabel
    public void setSpeed(int speed) {
        if (speed >= 0) {
            
            this.speed = speed;
        }
    }
    // Getter → ambil / lihat nilai variabel
    public int getSpeed() {
        return speed;
    }

    // displayInfo -> cetak data properti objek.
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Speed: " + speed);
    }

    // Method abstract
    abstract void startEngine();
}

// Inheritance A
class ElectricCar extends Car {
//  extends -> mewarisi properti & method dari class lain
    public ElectricCar(String brand, String type, String color, int speed) {
        super(brand, type, color, speed);
        
    }

    @Override // menggantikan method dari orang tua
    void startEngine() {
        speed = 50;
        System.out.println("Ini Electric Car");
    }
}

// Inheritance B
class GasCar extends Car {

    public GasCar(String brand, String type, String color, int speed) {
        super(brand, type, color, speed);
    }

    @Override
    void startEngine() {
        speed = 70;
        System.out.println("Ini Gas Car.");
    }
}