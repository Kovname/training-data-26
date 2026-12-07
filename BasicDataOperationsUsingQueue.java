import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/** Клас BasicDataOperationsUsingQueue (Stream API) для ArrayDeque<Double>. */
public class BasicDataOperationsUsingQueue {
    private Double valueToSearch;
    private Queue<Double> valueQueue;

    BasicDataOperationsUsingQueue(Double valueToSearch, Double[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueQueue = new ArrayDeque<>(Arrays.asList(valueArray));
    }

    public void runDataProcessing() {
        findInQueue();
        locateMinMaxInQueue();

        Double[] sortedQueueValues = valueQueue.stream()
                .sorted()
                .toArray(Double[]::new);
        DataFileHandler.writeArrayToFile(sortedQueueValues, BasicDataOperations.SORTED_FILE_PREFIX + ".queue.data");

        performQueueOperations();
    }

    private void findInQueue() {
        String operationName = "пошук елемента '" + valueToSearch + "' в ArrayDeque<Double>";
        long timeStart = System.nanoTime();
        boolean elementExists = valueQueue.stream()
                .anyMatch(value -> value.equals(valueToSearch));
        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в Queue.");
        }
    }

    private void locateMinMaxInQueue() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }
        long timeStart = System.nanoTime();
        Double minValue = valueQueue.stream().min(Double::compareTo).orElseThrow();
        Double maxValue = valueQueue.stream().max(Double::compareTo).orElseThrow();
        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в ArrayDeque<Double>");
        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    private void performQueueOperations() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }
        Double headElement = valueQueue.peek();
        System.out.println("Головний елемент черги (peek): " + headElement);
        headElement = valueQueue.poll();
        System.out.println("Видалений елемент черги (poll): " + headElement);
        headElement = valueQueue.peek();
        System.out.println("Новий головний елемент черги: " + headElement);
    }
}
