class Products{
    //I want product class with some features in this class and inherited in next class
    String name;
    double price;
    Category cat;
    String brand;
    Double rating;
}
class Laptop extends Products{
    String processor;
    int ram;
    int storage;
}

class Mobile extends Products{
    String processor;
    int ram;
    int storage;
}

class TV extends Products{
    int stars;
    int screenSize;
}
class cloth extends Products{
    String size;
    String color;
    String material;
}



class ProductCreation {
    // Laptop products
    static Laptop createLaptop1() {
        Laptop l = new Laptop();
        l.name = "Dell XPS 13";
        l.price = 999.99;
        l.processor = "Intel i7";
        l.ram = 16;
        l.storage = 512;
        l.rating = 4.8;
        return l;
    }

    static Laptop createLaptop2() {
        Laptop l = new Laptop();
        l.name = "MacBook Pro";
        l.price = 1299.99;
        l.processor = "Apple M1";
        l.ram = 8;
        l.storage = 256;
        l.rating = 4.9;
        return l;
    }

    static Laptop createLaptop3() {
        Laptop l = new Laptop();
        l.name = "HP Pavilion";
        l.price = 549.99;
        l.processor = "AMD Ryzen 5";
        l.ram = 8;
        l.storage = 256;
        l.rating = 4.3;
        return l;
    }

    static Laptop createLaptop4() {
        Laptop l = new Laptop();
        l.name = "Lenovo ThinkPad";
        l.price = 899.99;
        l.processor = "Intel i5";
        l.ram = 16;
        l.storage = 512;
        l.rating = 4.6;
        return l;
    }

    static Laptop createLaptop5() {
        Laptop l = new Laptop();
        l.name = "ASUS VivoBook";
        l.price = 649.99;
        l.processor = "Intel i7";
        l.ram = 8;
        l.storage = 512;
        l.rating = 4.4;
        return l;
    }

    // Mobile products
    static Mobile createMobile1() {
        Mobile m = new Mobile();
        m.name = "iPhone 14 Pro";
        m.price = 999.99;
        m.processor = "A16 Bionic";
        m.ram = 6;
        m.storage = 256;
        m.rating = 4.8;
        return m;
    }

    static Mobile createMobile2() {
        Mobile m = new Mobile();
        m.name = "Samsung Galaxy S23";
        m.price = 899.99;
        m.processor = "Snapdragon 8 Gen 2";
        m.ram = 8;
        m.storage = 256;
        m.rating = 4.7;
        return m;
    }

    static Mobile createMobile3() {
        Mobile m = new Mobile();
        m.name = "Google Pixel 7";
        m.price = 599.99;
        m.processor = "Google Tensor";
        m.ram = 8;
        m.storage = 128;
        m.rating = 4.6;
        return m;
    }

    static Mobile createMobile4() {
        Mobile m = new Mobile();
        m.name = "OnePlus 11";
        m.price = 699.99;
        m.processor = "Snapdragon 8 Gen 1";
        m.ram = 12;
        m.storage = 256;
        m.rating = 4.5;
        return m;
    }

    static Mobile createMobile5() {
        Mobile m = new Mobile();
        m.name = "Xiaomi 13";
        m.price = 499.99;
        m.processor = "Snapdragon 8 Gen 1";
        m.ram = 8;
        m.storage = 128;
        m.rating = 4.4;
        return m;
    }

    // TV products
    static TV createTV1() {
        TV t = new TV();
        t.name = "Sony Bravia XR";
        t.price = 1499.99;
        t.stars = 5;
        t.screenSize = 55;

        
        t.rating = 4.9;
        return t;
    }

    static TV createTV2() {
        TV t = new TV();
        t.name = "LG OLED";
        t.price = 1299.99;
        t.stars = 5;
        t.screenSize = 65;
        t.rating = 4.8;
        return t;
    }

    static TV createTV3() {
        TV t = new TV();
        t.name = "Samsung QLED";
        t.price = 899.99;
        t.stars = 4;
        t.screenSize = 55;
        t.rating = 4.6;
        return t;
    }

    static TV createTV4() {
        TV t = new TV();
        t.name = "TCL Roku TV";
        t.price = 399.99;
        t.stars = 4;
        t.screenSize = 43;
        t.rating = 4.3;
        return t;
    }

    static TV createTV5() {
        TV t = new TV();
        t.name = "Hisense 4K";
        t.price = 599.99;
        t.stars = 4;
        t.screenSize = 50;
        t.rating = 4.4;
        return t;
    }

    // Cloth products
    static cloth createCloth1() {
        cloth c = new cloth();
        c.name = "Cotton T-Shirt";
        c.price = 29.99;
        c.size = "M";
        c.color = "Blue";
        c.material = "100% Cotton";
        c.rating = 4.5;
        return c;
    }

    static cloth createCloth2() {
        cloth c = new cloth();
        c.name = "Denim Jeans";
        c.price = 79.99;
        c.size = "32";
        c.color = "Black";
        c.material = "Cotton Blend";
        c.rating = 4.7;
        return c;
    }

    static cloth createCloth3() {
        cloth c = new cloth();
        c.name = "Winter Jacket";
        c.price = 149.99;
        c.size = "L";
        c.color = "Grey";
        c.material = "Polyester";
        c.rating = 4.8;
        return c;
    }

    static cloth createCloth4() {
        cloth c = new cloth();
        c.name = "Casual Shorts";
        c.price = 49.99;
        c.size = "M";
        c.color = "Khaki";
        c.material = "Cotton";
        c.rating = 4.4;
        return c;
    }

    static cloth createCloth5() {
        cloth c = new cloth();
        c.name = "Polo Shirt";
        c.price = 59.99;
        c.size = "L";
        c.color = "Red";
        c.material = "Cotton Pique";
        c.rating = 4.6;
        return c;
    }
}