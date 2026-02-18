package principal;

import java.util.Scanner;

import entitie.Order;

import entities.enums.OrderStatus;

import java.time.LocalDateTime;

public class App {

    public static void main(String[] args) throws Exception{

        Scanner sc = new Scanner(System.in);
        System.out.println("______ORDER______");

        System.out.print("ID: ");
        Integer id = sc.nextInt();

        Order order = new Order(id, LocalDateTime.now(),OrderStatus.PEDING_PAYMENT);
        System.out.print(order.toString());

        sc.close();
    }
}
