package AbstractionHomeTask;
public class Main {
    public static void main(String[] args) {
        Book book  = new Book("Sefiller",1250,"Khalil Huseynov");
        book.displayInfo();
        book.applyDiscount(20);

        System.out.println("\n");
        Electronic electronic = new Electronic("Iphone",1850,"Apple");
        electronic.displayInfo();
        electronic.applyDiscount(12);
        System.out.println("\n");

        Clothing cloth = new Clothing("Kofta",95,'L');
        cloth.displayInfo();
        cloth.applyDiscount(5);

        System.out.println("\n");
        Technology technology = new Technology("Laptop",524," 3 years");
        technology.displayInfo();
        technology.applyDiscount(15);
    }
}
