public class App {
    public static void main(String[] args) throws Exception {

        Data_HP hp1 = new HP_Flagship("Iphone", "Iphone 17", 30000000, "200MP");
        Data_HP hp2 = new HP_LowEnd("Nokia", "Nokia C20", 1200000);
        Data_HP hp3 = new HP_Gaming("Asus", "ROG Phone 7", 15000000, "Snapdragon 8 Gen 2");
        hp1.tampilSpec();
        hp2.tampilSpec();
        hp3.tampilSpec();
    }
}

abstract class Data_HP {
    private String brand;
    private String model;
    private long harga;

    Data_HP(String brand, String model, long harga) {
        this.brand = brand;
        this.model = model;
        this.harga = harga;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public long getHarga() {
        return harga;
    }

    public abstract void tampilSpec();
}

class HP_Flagship extends Data_HP {
    private String kamera;

    HP_Flagship(String brand, String model, long harga, String kamera) {
        super(brand, model, harga);
        this.kamera = kamera;
    }

    @Override
    public void tampilSpec() {
        System.out.println("===== HP Flagship =====");
        System.out.println("Brand : " + getBrand());
        System.out.println("Model : " + getModel());
        System.out.println("Harga : " + getHarga());
        System.out.println("Kamera : " + kamera);
        System.out.println("=======================");
    }
}

class HP_LowEnd extends Data_HP {

    HP_LowEnd(String brand, String model, long harga) {
        super(brand, model, harga);
    }

    @Override
    public void tampilSpec() {
        System.out.println("===== HP Low End =====");
        System.out.println("Brand : " + getBrand());
        System.out.println("Model : " + getModel());
        System.out.println("Harga : " + getHarga());
        System.out.println("======================");
    }
}

class HP_Gaming extends Data_HP {
    private String processor;

    HP_Gaming(String brand, String model, long harga, String processor) {
        super(brand, model, harga);
        this.processor = processor;
    }

    @Override
    public void tampilSpec() {
        System.out.println("===== HP Gaming =====");
        System.out.println("Brand : " + getBrand());
        System.out.println("Model : " + getModel());
        System.out.println("Harga : " + getHarga());
        System.out.println("Processor : " + processor);
        System.out.println("=====================");
    }
}


