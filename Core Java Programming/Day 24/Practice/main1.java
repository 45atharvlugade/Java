public class Laptop{
       String brand;
       double price;
}
class main1{
      public static void main(String... args){
             Laptop laptop = new Laptop();
             laptop.brand = "HP";
             laptop.price=23400.00;
             System.out.printf("Laptop Brand : %s\nLaptop Price=%.2f",laptop.brand,laptop.price);
      }
}