package application;

import entities.Product;
import model.services.ProductService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        list.add(new Product("Janela", 800.0));
        list.add(new Product("Espelho", 95.0));
        list.add(new Product("Balde", 60.0));
        list.add(new Product("Porta", 1010.0));

        ProductService ps = new ProductService();

        double sum = ps.filteredSum(list, p -> p.getName().charAt(0) == 'J');

        System.out.println("Sum = " + String.format("%.2f", sum));



        sc.close();
    }
}