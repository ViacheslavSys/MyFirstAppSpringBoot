package ru.syskov.MyFirstAppSpringBoot.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {

    private ArrayList<String> arrayList = null;
    private HashMap<Integer, String> hashMap = null;
    private int mapCounter = 1;

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name",
            defaultValue = "Word") String name) {
        return String.format("Hello %s!", name);
    }

    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam(value = "s") String s) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(s);
        return "'" + s + "' добавлен в ArrayList\uD83D\uDE0A";
    }

    @GetMapping("/show-array")
    public String showArrayList() {
        if (arrayList == null || arrayList.isEmpty()) {
            return "ArrayList пуст";
        }
        return "Элементы ArrayList: " + arrayList.toString();
    }

    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam(value = "s") String s) {
        if (hashMap == null) {
            hashMap = new HashMap<Integer, String>();
        }
        hashMap.put(mapCounter++, s);
        return "'" + s + "' добавлен в HashMap с ключом " + (mapCounter - 1) + "\uD83D\uDE0A";
    }

    @GetMapping("/show-map")
    public String showHashMap() {
        if (hashMap == null || hashMap.isEmpty()) {
            return "HashMap пуст";
        }
        StringBuilder result = new StringBuilder("Элементы HashMap:\n");
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            result.append("Ключ: ").append(entry.getKey())
                    .append(", Значение: ").append(entry.getValue())
                    .append("\n");
        }
        return result.toString();
    }

    @GetMapping("/show-all-length")
    public String showAllLength() {
        int arraySize = (arrayList != null) ? arrayList.size() : 0;
        int mapSize = (hashMap != null) ? hashMap.size() : 0;

        return "Количество элементов в ArrayList: " + arraySize +
                "\nКоличество элементов в HashMap: " + mapSize;
    }
}
