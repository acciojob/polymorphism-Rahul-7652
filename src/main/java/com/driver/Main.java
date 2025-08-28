package com.driver;

public class Main {
    class Product {
        public int product(int x, int y){
            return x*y;
        }
        public int product (int x, int y, int z){
            return x*y*z;
        }
        public double product(double x, double y) {
            return x * y;
        }

    }

    public static void main(String[] args) {
        Main m =new Main();
        Product p = m.new Product();

        p.product(3,4);
        p.product(3,4,5);
        p.product(3,4);
    }
}
