# Індивідуальне завдання: Дослідження продуктивності на 100 000 значень `Double`

- **Студент:** Куций Владислав Володимирович, група КІ-26 (**Варіант №10**)
- **GitHub:** `https://github.com/Kovname/training-data-26/tree/individual`
- **Файл даних:** `list/double.data` (100 000 значень з гілки `individual_example`)
- **Структури:** `Double[]`, `LinkedList<Double>`, `HashSet<Double>`, `ArrayDeque<Double>`
- **Точне значення:** `-0.74`, **Умова вибірки:** скінченні значення в `[-1.0; 1.0]`
- **Оптимізації:** `temporaryArray` розширено до 100 000; результати вибірки записуються у `list/double.selection.*.data`; після сортування межі інтервалу визначаються через `Arrays.binarySearch()` + `Arrays.copyOfRange()` (для `LinkedList` — `Collections.binarySearch()` + `subList()`).

## Команди компіляції та запуску (PowerShell)

```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
javac -encoding UTF-8 *.java
java BasicDataOperations "-0.74" "-1.0" "1.0"
```
