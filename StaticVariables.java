class Mobile {
    String brand;
    int price;
    static String name; // static variable

    public  Mobile()
    {
        brand = "";
        price = 2000;
        System.out.println("In Instance Constructor");
    }

    // Used to initialize static members just before first object creation
    static
    {
        name = "Phone";
        System.out.println("In static block");
    }
    public void show()
    {
        System.out.println(brand + " : " + price + " : " + name);
    }

    // static Method
    public static void show1()
    {
        System.out.println("Static Method : " + name);
    }

    // static Method with instance obj as parameter
    public static void show1(Mobile obj)
    {
        System.out.println(obj.brand + " : " + obj.price + " : " + name);
    }
}

public class StaticVariables {
    public static void main(String[] args) {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        Mobile.name = "Smartphone";

//        Mobile obj2 = new Mobile();
//        obj2.brand = "Samsung";
//        obj2.price = 2000;
//
//        Mobile.name = "New SmartPhone";
//
//        obj1.show();
//        obj2.show();

//        // to load class without object creation;
//        Class.forName("Mobile");

        Mobile.show1();
        Mobile.show1(obj1);
    }
}
