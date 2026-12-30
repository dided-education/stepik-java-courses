package oop.module02.theme04.step10;

public class Main {
    public static void main(String[] args) {

        Product[] products = new Product[]{new Product(), new Clothes(), new Electronics()};
        for (var product : products) {
            product.getDiscount();
        }
    }
}

class Product {
    protected void getDiscount() {
        System.out.println("0%");
    }
}

class Clothes extends Product {
    @Override
    protected void getDiscount() {
        System.out.println("10%");
    }
}

class Electronics extends Product {
    @Override
    protected void getDiscount() {
        System.out.println("5%");
    }
}
