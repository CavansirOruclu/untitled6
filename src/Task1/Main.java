package Task1;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("kitab", "book");
        map.put("qələm", "pen");
        map.put("masa", "table");
        map.put("alma", "apple");
        map.put("qaychi", "scissors");

        Scanner sc = new Scanner(System.in);
        System.out.print("bir söz daxil edin: ");
        String word = sc.nextLine();

        if (map.containsKey(word)) {
            System.out.println("Tərcümə: " + map.get(word));
        } else {
            System.out.println("Bu söz lüğətdə tapılmadı");
        }

        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() +  entry.getValue());
        }
    }
}

