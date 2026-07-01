import java.util.Map;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class PhoneBook {
    private Map<String, String> contacts = new HashMap<>();
    public int add(String name, String number) {
        if (!contacts.containsKey(name)) {
            contacts.put(name, number);
        }
        return contacts.size();
    }
    public String findByNumber(String number) {
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            if (entry.getValue().equals(number)) {
                return entry.getKey();
            }
        }
        return null;
    }
    public String findByName(String name) {
        if (name == null) {
            return null;
        }
        return contacts.get(name);
    }
    public List<String> printAllNames() {
        return new ArrayList<>(); // Заглушка
    }

}