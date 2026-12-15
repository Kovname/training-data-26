# Практична робота №4: Функціональне програмування в Java (Stream API)

- **Студент:** Куций Владислав Володимирович, група КІ-26 (**Варіант №10**)
- **GitHub:** `https://github.com/Kovname/training-data-26/tree/lesson-4`
- **Програма 1 (`BasicDataOperations`):** `Double`, `list/double.data`, `LinkedList`, `HashSet`, `ArrayDeque`, Stream API (`filter`, `dropWhile`/`takeWhile`, `IntStream.range`, `anyMatch`, `Collectors.toCollection(LinkedList::new)`)
- **Програма 2 (`BasicDataOperationsUsingMap`):** `record Potato(String variety, Integer ripeningDays)`, `LinkedHashMap` та `TreeMap`, Stream API (`entrySet().stream()`, `Collectors.toMap(..., LinkedHashMap::new)`, `Optional.ifPresentOrElse`)

## Команди компіляції та запуску (PowerShell)

```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
javac -encoding UTF-8 *.java
java BasicDataOperations "-0.74" "-1.0" "1.0"
java BasicDataOperationsUsingMap
```
