public class Literals {
    public static void main(String[] args) {
        int price = 1_00_000;
        System.out.println("price: " + price);

        int ten = 10;
        int octal = 010;
        int hex = 0x10;
        int binary = 0b10;
        System.out.println(ten + " " + octal + " " + hex + " " + binary);

        System.out.println("Name:\tAsha\nCity:\tDelhi");
        System.out.println("She said \"Hi\"");
        System.out.println("C:\\new");
    }
}