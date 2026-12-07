import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/** ІДЗ (100 000 значень Double): LinkedList<Double> та Double[] з бінарним пошуком меж і записом вибірки у файл. */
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
        Arrays.sort(valueArray);
        arraySorted = true;
        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву Double[]");
    }

    void findInArray() {
        String operationName = "пошук елемента '" + valueToSearch + "' в масивi Double[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();
        int position = -1;
        if (arraySorted) {
            position = Arrays.binarySearch(valueArray, valueToSearch);
        } else {
            for (int i = 0; i < valueArray.length; i++) {
                if (valueArray[i].compareTo(valueToSearch) == 0) { position = i; break; }
            }
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        if (position >= 0) System.out.println("Елемент '" + valueToSearch + "' знайдено в масивi за позицією: " + position);
        else System.out.println("Елемент '" + valueToSearch + "' відсутній в масиві.");
    }

    void locateMinMaxInArray() {
        if (valueArray == null || valueArray.length == 0) return;
        String operationName = "визначення мiнiмального i максимального значення в масивi Double[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();
        Double minValue = valueArray[0];
        Double maxValue = valueArray[0];
        if (arraySorted) {
            maxValue = valueArray[valueArray.length - 1];
        } else {
            for (Double currentValue : valueArray) {
                if (currentValue.compareTo(minValue) < 0) minValue = currentValue;
                if (currentValue.compareTo(maxValue) > 0) maxValue = currentValue;
            }
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    void findInList() {
        String operationName = "пошук елемента '" + valueToSearch + "' в LinkedList<Double>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();
        int position = -1;
        if (listSorted) {
            position = Collections.binarySearch(valueList, valueToSearch);
        } else {
            int index = 0;
            for (Double value : valueList) {
                if (value.compareTo(valueToSearch) == 0) { position = index; break; }
                index++;
            }
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        if (position >= 0) System.out.println("Елемент '" + valueToSearch + "' знайдено в LinkedList за позицією: " + position);
        else System.out.println("Елемент '" + valueToSearch + "' відсутній в LinkedList.");
    }

    void locateMinMaxInList() {
        if (valueList == null || valueList.isEmpty()) return;
        String operationName = "визначення мiнiмального i максимального значення в LinkedList<Double>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();
        Double minValue;
        Double maxValue;
        if (listSorted) {
            minValue = valueList.get(0);
            maxValue = valueList.get(valueList.size() - 1);
        } else {
            minValue = Collections.min(valueList);
            maxValue = Collections.max(valueList);
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    void sortList() {
        long timeStart = System.nanoTime();
        Collections.sort(valueList);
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
        Double[] matches = new Double[values.length];
        int count = 0;
        int inspected = 0;
        boolean boundsFound = false;
        if (!sorted) {
            for (Double value : values) {
                inspected++;
                if (Double.isFinite(value) && value >= lower && value <= upper) matches[count++] = value;
            }
        } else {
            int lowerIndex = Arrays.binarySearch(values, lower);
            int upperIndex = Arrays.binarySearch(values, upper);
            if (lowerIndex >= 0 && upperIndex >= 0) {
                int from = lowerIndex;
                while (from > 0 && values[from - 1].compareTo(lower) == 0) from--;
                int to = upperIndex + 1;
                while (to < values.length && values[to].compareTo(upper) == 0) to++;
                matches = Arrays.copyOfRange(values, from, to);
                count = matches.length;
                boundsFound = true;
            } else {
                for (Double value : values) {
                    inspected++;
                    if (Double.isNaN(value) || value > upper) break;
                    if (Double.isFinite(value) && value >= lower) matches[count++] = value;
                }
            }
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        if (boundsFound) System.out.println("Межі вибірки знайдено методом Arrays.binarySearch()");
        else System.out.println("Переглянуто елементів: " + inspected);
        DataFileHandler.writeArrayToFile(Arrays.copyOf(matches, count),
                BasicDataOperations.SELECTION_FILE_PREFIX + ".array." + (sorted ? "after" : "before") + ".data");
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
        Double[] matches = new Double[values.size()];
        List<Double> range = null;
        int count = 0;
        int inspected = 0;
        boolean boundsFound = false;
        if (!sorted) {
            for (Double value : values) {
                inspected++;
                if (Double.isFinite(value) && value >= lower && value <= upper) matches[count++] = value;
            }
        } else {
            int lowerIndex = Collections.binarySearch(values, lower);
            int upperIndex = Collections.binarySearch(values, upper);
            if (lowerIndex >= 0 && upperIndex >= 0) {
                int from = lowerIndex;
                ListIterator<Double> back = values.listIterator(from);
                while (back.hasPrevious() && back.previous().compareTo(lower) == 0) from--;
                int to = upperIndex + 1;
                ListIterator<Double> fwd = values.listIterator(to);
                while (fwd.hasNext() && fwd.next().compareTo(upper) == 0) to++;
                range = new ArrayList<>(values.subList(from, to));
                count = range.size();
                boundsFound = true;
            } else {
                ListIterator<Double> it = values.listIterator();
                while (it.hasNext()) {
                    Double value = it.next();
                    inspected++;
                    if (Double.isNaN(value) || value > upper) break;
                    if (Double.isFinite(value) && value >= lower) matches[count++] = value;
                }
            }
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        Double[] selection;
        if (boundsFound) {
            System.out.println("Межі вибірки знайдено методом Collections.binarySearch()");
            selection = range.toArray(new Double[0]);
        } else {
            System.out.println("Переглянуто елементів: " + inspected);
            selection = Arrays.copyOf(matches, count);
        }
        DataFileHandler.writeArrayToFile(selection,
                BasicDataOperations.SELECTION_FILE_PREFIX + ".list." + (sorted ? "after" : "before") + ".data");
        System.out.println("У List знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }
}
