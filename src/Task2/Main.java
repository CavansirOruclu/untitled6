package Task2;

import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();

        int sum = 0 ;
        map.put("Cavanshir",90);
        map.put("Eli",88);
        map.put("Emin",87);
        map.put("Polad",91);
        map.put("Tahir",97);
        for (int bal : map.values()) {
            sum += bal;
        }
        double avarage = sum/map.size();
        System.out.println("Şagirdlerin ortalama balı :"+ avarage);

    }
}