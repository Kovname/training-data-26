/** Координатор пошуку точного значення Double та скінченних значень у заданому інтервалі. */
public class BasicDataOperations {
    static final String PATH_TO_DATA_FILE = "list/double.data";
    static final String SORTED_FILE_PREFIX = "list/double.sorted";
    static final String SELECTION_FILE_PREFIX = "list/double.selection";

    public static void main(String[] args) {
        if (args.length != 3 && args.length != 4) {
            System.err.println("Використання: java BasicDataOperations <значення> <нижня-межа> <верхня-межа> [файл-даних]");
            System.err.println("Приклад: java BasicDataOperations \"-0.74\" \"-1.0\" \"1.0\"");
            System.exit(1);
            return;
        }
        Double searched;
        Double lower;
        Double upper;
        try {
            searched = Double.valueOf(args[0]);
            lower = Double.valueOf(args[1]);
            upper = Double.valueOf(args[2]);
            if (!Double.isFinite(lower) || !Double.isFinite(upper)) {
                throw new IllegalArgumentException("Межі інтервалу мають бути скінченними числами");
            }
            if (lower > upper) {
                throw new IllegalArgumentException("Нижня межа перевищує верхню");
            }
        } catch (RuntimeException exception) {
            System.err.println("Некоректні аргументи: " + exception.getMessage());
            System.exit(1);
            return;
        }

        String file = args.length == 4 ? args[3] : PATH_TO_DATA_FILE;
        try {
            Double[] values = DataFileHandler.loadArrayFromFile(file);
            System.out.println("Точне значення для пошуку: " + searched);
            System.out.println("Завантажено значень: " + values.length);
            System.out.println("LIST");
            new BasicDataOperationsUsingList(searched, values).executeDataOperations(lower, upper);
            System.out.println("SET");
            new BasicDataOperationsUsingSet(searched, values).executeDataAnalysis();
            System.out.println("QUEUE");
            new BasicDataOperationsUsingQueue(searched, values).runDataProcessing();
        } catch (Exception exception) {
            System.err.println("Помилка обробки даних: " + exception.getMessage());
            System.exit(1);
        }
    }
}
