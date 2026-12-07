import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Клас BasicDataOperationsUsingSet (Stream API) для HashSet<Double>. */
public class BasicDataOperationsUsingSet {
    Double valueToSearch;
    int sourceValueCount;
    Set<Double> valueSet;

    BasicDataOperationsUsingSet(Double valueToSearch, Double[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.sourceValueCount = valueArray.length;
        this.valueSet = new HashSet<>(Arrays.asList(valueArray));
    }

    public void executeDataAnalysis() {
        findInSet();
        locateMinMaxInSet();
        analyzeDuplicates();

        Double[] sortedSetValues = valueSet.stream()
                .sorted()
                .toArray(Double[]::new);
        DataFileHandler.writeArrayToFile(sortedSetValues, BasicDataOperations.SORTED_FILE_PREFIX + ".set.data");
    }

    private void findInSet() {
        String operationName = "пошук елемента '" + valueToSearch + "' в HashSet<Double>";
        long timeStart = System.nanoTime();
        boolean elementExists = valueSet.stream()
                .anyMatch(value -> value.equals(valueToSearch));
        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в HashSet");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в HashSet.");
        }
    }

    private void locateMinMaxInSet() {
        if (valueSet == null || valueSet.isEmpty()) {
            System.out.println("HashSet є пустим або не ініціалізованим.");
            return;
        }
        long timeStart = System.nanoTime();
        Double minValue = valueSet.stream().min(Double::compareTo).orElseThrow();
        Double maxValue = valueSet.stream().max(Double::compareTo).orElseThrow();
        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в HashSet<Double>");
        System.out.println("Найменше значення в HashSet: " + minValue);
        System.out.println("Найбільше значення в HashSet: " + maxValue);
    }

    private void analyzeDuplicates() {
        System.out.println("Кiлькiсть вхiдних значень: " + sourceValueCount);
        System.out.println("Кiлькiсть елементiв в HashSet: " + valueSet.size());
        System.out.println("Повторних входжень, вiдкинутих HashSet: " + (sourceValueCount - valueSet.size()));
    }
}
