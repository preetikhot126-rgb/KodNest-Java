import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(30, "Ravi");
        hm.put(10, "Kiran");
        hm.put(20, "Anu");
        // No Guaranteed Order
        System.out.println(hm);
        System.out.println("Adv_For");
        for (Map.Entry<Integer, String> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}