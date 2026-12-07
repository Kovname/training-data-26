import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Варіант 10 (Куций В. В., КІ-26): Stream API реалізація операцій з LinkedHashMap і TreeMap для record Potato.
 */
public class BasicDataOperationsUsingMap {
    private static final Potato KEY_TO_SEARCH_AND_DELETE = new Potato("Адрета", 80);
    private static final Potato KEY_TO_ADD = new Potato("Мелодія", 95);

    private static final String VALUE_TO_SEARCH_AND_DELETE = "Поділля";
    private static final String VALUE_TO_ADD = "Волинь";

    private LinkedHashMap<Potato, String> linkedHashMap;
    private TreeMap<Potato, String> treeMap;
    private boolean linkedHashMapSorted = false;

    public record Potato(String variety, Integer ripeningDays) implements Comparable<Potato> {
        public Potato {
            Objects.requireNonNull(variety, "variety не може бути null");
            Objects.requireNonNull(ripeningDays, "ripeningDays не може бути null");
        }

        @Override
        public int compareTo(Potato other) {
            int varietyComparison = this.variety.compareTo(other.variety);
            if (varietyComparison != 0) {
                return varietyComparison;
            }
            return other.ripeningDays.compareTo(this.ripeningDays);
        }

        @Override
        public String toString() {
            return "Potato{variety='" + variety + "', ripeningDays=" + ripeningDays + ", hashCode=" + hashCode() + "}";
        }
    }

    BasicDataOperationsUsingMap(LinkedHashMap<Potato, String> linkedHashMap, TreeMap<Potato, String> treeMap) {
        this.linkedHashMap = linkedHashMap;
        this.treeMap = treeMap;
    }

    public void executeDataOperations() {
        System.out.println("========= Операції з LinkedHashMap =========");
        System.out.println("Початковий розмір LinkedHashMap: " + linkedHashMap.size());

        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        printLinkedHashMap();
        sortLinkedHashMap();
        printLinkedHashMap();

        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        addEntryToLinkedHashMap();
        removeByKeyFromLinkedHashMap();
        removeByValueFromLinkedHashMap();

        System.out.println("Кінцевий розмір LinkedHashMap: " + linkedHashMap.size());

        System.out.println("\n\n========= Операції з TreeMap =========");
        System.out.println("Початковий розмір TreeMap: " + treeMap.size());

        findByKeyInTreeMap();
        findByValueInTreeMap();
        findMinMaxKeyInTreeMap();

        printTreeMap();

        addEntryToTreeMap();
        removeByKeyFromTreeMap();
        removeByValueFromTreeMap();

        System.out.println("Кінцевий розмір TreeMap: " + treeMap.size());
    }

    private void printLinkedHashMap() {
        System.out.println("\n=== Пари ключ-значення в LinkedHashMap ===");
        long timeStart = System.nanoTime();
        linkedHashMap.entrySet().forEach(entry ->
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue()));
        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в LinkedHashMap");
    }

    private void sortLinkedHashMap() {
        long timeStart = System.nanoTime();
        linkedHashMap = linkedHashMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        linkedHashMapSorted = true;
        PerformanceTracker.displayOperationTime(timeStart, "сортування LinkedHashMap за ключами");
    }

    void findByKeyInLinkedHashMap() {
        long timeStart = System.nanoTime();
        boolean found = linkedHashMap.containsKey(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в LinkedHashMap");
        if (found) {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Фермерське господарство: " + linkedHashMap.get(KEY_TO_SEARCH_AND_DELETE));
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в LinkedHashMap.");
        }
    }

    void findByValueInLinkedHashMap() {
        long timeStart = System.nanoTime();
        Optional<Map.Entry<Potato, String>> foundEntry = linkedHashMap.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .findFirst();
        PerformanceTracker.displayOperationTime(timeStart, "пошук за значенням в LinkedHashMap");
        foundEntry.ifPresentOrElse(
                entry -> System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Картопля: " + entry.getKey()),
                () -> System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в LinkedHashMap."));
    }

    void findMinMaxKeyInLinkedHashMap() {
        if (linkedHashMap.isEmpty()) {
            System.out.println("LinkedHashMap порожня: ключів немає.");
            return;
        }
        long timeStart = System.nanoTime();
        Potato minKey;
        Potato maxKey;
        if (linkedHashMapSorted) {
            minKey = linkedHashMap.firstEntry().getKey();
            maxKey = linkedHashMap.lastEntry().getKey();
        } else {
            minKey = linkedHashMap.keySet().stream().min(Potato::compareTo).orElseThrow();
            maxKey = linkedHashMap.keySet().stream().max(Potato::compareTo).orElseThrow();
        }
        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в LinkedHashMap");
        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    void addEntryToLinkedHashMap() {
        long timeStart = System.nanoTime();
        linkedHashMap.put(KEY_TO_ADD, VALUE_TO_ADD);
        linkedHashMapSorted = false;
        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до LinkedHashMap");
        System.out.println("Додано новий запис: картопля='" + KEY_TO_ADD + "', господарство='" + VALUE_TO_ADD + "'");
    }

    void removeByKeyFromLinkedHashMap() {
        long timeStart = System.nanoTime();
        String removedValue = linkedHashMap.remove(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з LinkedHashMap");
        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Господарство було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    void removeByValueFromLinkedHashMap() {
        long timeStart = System.nanoTime();
        List<Potato> keysToRemove = linkedHashMap.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .map(Map.Entry::getKey)
                .toList();
        keysToRemove.forEach(linkedHashMap::remove);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з LinkedHashMap");
        System.out.println("Видалено " + keysToRemove.size() + " записів з господарством '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    private void printTreeMap() {
        System.out.println("\n=== Пари ключ-значення в TreeMap ===");
        long timeStart = System.nanoTime();
        treeMap.entrySet().forEach(entry ->
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue()));
        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в TreeMap");
    }

    void findByKeyInTreeMap() {
        long timeStart = System.nanoTime();
        boolean found = treeMap.containsKey(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в TreeMap");
        if (found) {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Фермерське господарство: " + treeMap.get(KEY_TO_SEARCH_AND_DELETE));
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в TreeMap.");
        }
    }

    void findByValueInTreeMap() {
        long timeStart = System.nanoTime();
        Optional<Map.Entry<Potato, String>> foundEntry = treeMap.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .findFirst();
        PerformanceTracker.displayOperationTime(timeStart, "пошук за значенням в TreeMap");
        foundEntry.ifPresentOrElse(
                entry -> System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Картопля: " + entry.getKey()),
                () -> System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в TreeMap."));
    }

    void findMinMaxKeyInTreeMap() {
        if (treeMap.isEmpty()) {
            System.out.println("TreeMap порожня: ключів немає.");
            return;
        }
        long timeStart = System.nanoTime();
        Potato minKey = treeMap.firstEntry().getKey();
        Potato maxKey = treeMap.lastEntry().getKey();
        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в TreeMap");
        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    void addEntryToTreeMap() {
        long timeStart = System.nanoTime();
        treeMap.put(KEY_TO_ADD, VALUE_TO_ADD);
        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до TreeMap");
        System.out.println("Додано новий запис: картопля='" + KEY_TO_ADD + "', господарство='" + VALUE_TO_ADD + "'");
    }

    void removeByKeyFromTreeMap() {
        long timeStart = System.nanoTime();
        String removedValue = treeMap.remove(KEY_TO_SEARCH_AND_DELETE);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з TreeMap");
        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Господарство було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    void removeByValueFromTreeMap() {
        long timeStart = System.nanoTime();
        List<Potato> keysToRemove = treeMap.entrySet().stream()
                .filter(entry -> VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue()))
                .map(Map.Entry::getKey)
                .toList();
        keysToRemove.forEach(treeMap::remove);
        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з TreeMap");
        System.out.println("Видалено " + keysToRemove.size() + " записів з господарством '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    public static void main(String[] args) {
        Map<Potato, String> potatoes = Map.of(
            new Potato("Белла Роса", 60), "Поділля",
            new Potato("Тирас", 70), "Полісся",
            new Potato("Адрета", 80), "Слобожанщина",
            new Potato("Белла Роса", 65), "Галичина",
            new Potato("Санте", 85), "Поділля",
            new Potato("Бриз", 75), "Волинь",
            new Potato("Тирас", 68), "Буковина",
            new Potato("Повінь", 110), "Таврія",
            new Potato("Королева Анна", 90), "Закарпаття",
            new Potato("Гала", 72), "Черкащина"
        );

        LinkedHashMap<Potato, String> linkedHashMap = new LinkedHashMap<>(potatoes);
        TreeMap<Potato, String> treeMap = new TreeMap<>(potatoes);

        BasicDataOperationsUsingMap operations = new BasicDataOperationsUsingMap(linkedHashMap, treeMap);
        operations.executeDataOperations();
    }
}
