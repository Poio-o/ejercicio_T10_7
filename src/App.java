
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Moneda> coins = new ArrayList<>();
        coins.add(new Moneda());
        for (int i = 1; i < 6; i++) {
            coins.add(new Moneda());
            while (!coins.get(i).position.equals(coins.get(i - 1).position) &&
                    !coins.get(i).value.equals(coins.get(i - 1).value)) {
                coins.remove(i);
                coins.add(new Moneda());
            }
        }
        for (Moneda moneda : coins) {
            System.out.println(moneda);
        }

    }
}
