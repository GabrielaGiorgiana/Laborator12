package lab12.lab12;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        CookingTasks t1 = new CookingTasks(Arrays.asList("Curata cartofi", "Taie ceapa"));
        CookingTasks t2 = new CookingTasks(Arrays.asList("Fierbe apa", "Pune sare"));
        CookingTasks t3 = new CookingTasks(Arrays.asList("Pregateste carnea", "Condimenteaza"));
        CookingTasks t4 = new CookingTasks(Arrays.asList("Aranjeaza masa", "Pregateste bautura"));


        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}