import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** Клас BasicDataOperationsUsingList (Stream API) для LinkedList<Double> та Double[]. */
public class BasicDataOperationsUsingList {
    private boolean listSorted = false;
    private boolean arraySorted = false;
    private Double valueToSearch;
    private Double[] valueArray;
    private List<Double> valueList;

    BasicDataOperationsUsingList(Double valueToSearch, Double[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueArray = valueArray.clone();
        this.valueList = new LinkedList<>(Arrays.asList(valueArray));
    }

    public void executeDataOperations(Double lower, Double upper) {
        System.out.println("List: до сортування");
        analyzeCondition(valueList, listSorted, lower, upper);
        findInList();
        locateMinMaxInList();

        sortList();
        System.out.println("List: після сортування");
        analyzeCondition(valueList, listSorted, lower, upper);
        findInList();
        locateMinMaxInList();

        System.out.println("Масив: до сортування");
        analyzeCondition(valueArray, arraySorted, lower, upper);
        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        System.out.println("Масив: після сортування");
        analyzeCondition(valueArray, arraySorted, lower, upper);
        findInArray();
        locateMinMaxInArray();

        DataFileHandler.writeArrayToFile(valueList.toArray(new Double[0]), BasicDataOperations.SORTED_FILE_PREFIX + ".list.data");
    }

    void performArraySorting() {
        long timeStart = System.nanoTime();
        valueArray = Arrays.stream(valueArray)
                .sorted()
                .toArray(Double[]::new);
        arraySorted = true;
        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву Double[]");
    }

    void findInArray() {
        String operationName = "пошук елемента '" + valueToSearch + "' в масивi Double[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position;
        if (arraySorted) {
            position = Arrays.binarySearch(valueArray, valueToSearch);
        } else {
            position = IntStream.range(0, valueArray.length)
                    .filter(index -> valueArray[index].compareTo(valueToSearch) == 0)
                    .findFirst()
                    .orElse(-1);
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);
        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в масиві.");
        }
    }

    void locateMinMaxInArray() {
        if (valueArray == null || valueArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }
        String operationName = "визначення мiнiмального i максимального значення в масивi Double[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Double minValue;
        Double maxValue;
        if (arraySorted) {
            minValue = valueArray[0];
            maxValue = valueArray[valueArray.length - 1];
        } else {
            minValue = Arrays.stream(valueArray).min(Double::compareTo).orElseThrow();
            maxValue = Arrays.stream(valueArray).max(Double::compareTo).orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);
        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    void findInList() {
        String operationName = "пошук елемента '" + valueToSearch + "' в LinkedList<Double>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position;
        if (listSorted) {
            position = Collections.binarySearch(valueList, valueToSearch);
        } else {
            long beforeMatch = valueList.stream()
                    .takeWhile(value -> value.compareTo(valueToSearch) != 0)
                    .count();
            position = beforeMatch < valueList.size() ? (int) beforeMatch : -1;
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);
        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в LinkedList за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в LinkedList.");
        }
    }

    void locateMinMaxInList() {
        if (valueList == null || valueList.isEmpty()) {
            System.out.println("Колекція LinkedList є пустою або не ініціалізованою.");
            return;
        }
        String operationName = "визначення мiнiмального i максимального значення в LinkedList<Double>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Double minValue;
        Double maxValue;
        if (listSorted) {
            minValue = valueList.get(0);
            maxValue = valueList.get(valueList.size() - 1);
        } else {
            minValue = valueList.stream().min(Double::compareTo).orElseThrow();
            maxValue = valueList.stream().max(Double::compareTo).orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);
        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    void sortList() {
        long timeStart = System.nanoTime();
        valueList = valueList.stream()
                .sorted()
                .collect(Collectors.toCollection(LinkedList::new));
        listSorted = true;
        PerformanceTracker.displayOperationTime(timeStart, "сортування LinkedList<Double>");
    }

    public int analyzeCondition(Double[] values, boolean sorted, Double lower, Double upper) {
        if (!Double.isFinite(lower) || !Double.isFinite(upper) || lower > upper) {
            throw new IllegalArgumentException("Некоректні межі інтервалу");
        }
        String conditionDescription = "скінченні значення в інтервалі [" + lower + "; " + upper + "] включно";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("Масив: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: масив Double[], " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();

        Double[] matches;
        if (!sorted) {
            matches = Arrays.stream(values)
                    .filter(value -> Double.isFinite(value) && value >= lower && value <= upper)
                    .toArray(Double[]::new);
        } else {
            matches = Arrays.stream(values)
                    .dropWhile(value -> !Double.isNaN(value) && value < lower)
                    .takeWhile(value -> Double.isFinite(value) && value <= upper)
                    .toArray(Double[]::new);
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        Arrays.stream(matches).forEach(System.out::println);
        int count = matches.length;
        System.out.println("У масиві знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }

    public int analyzeCondition(List<Double> values, boolean sorted, Double lower, Double upper) {
        if (!Double.isFinite(lower) || !Double.isFinite(upper) || lower > upper) {
            throw new IllegalArgumentException("Некоректні межі інтервалу");
        }
        String conditionDescription = "скінченні значення в інтервалі [" + lower + "; " + upper + "] включно";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("List: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: LinkedList<Double>, " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();

        List<Double> matches;
        if (!sorted) {
            matches = values.stream()
                    .filter(value -> Double.isFinite(value) && value >= lower && value <= upper)
                    .toList();
        } else {
            matches = values.stream()
                    .dropWhile(value -> !Double.isNaN(value) && value < lower)
                    .takeWhile(value -> Double.isFinite(value) && value <= upper)
                    .toList();
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        matches.forEach(System.out::println);
        int count = matches.size();
        System.out.println("У List знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }
}
