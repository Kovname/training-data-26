# Практична робота №2: Робота з файлами, масивами і колекціями в Java

- **Студент:** Куций Владислав Володимирович, група КІ-26 (**Варіант №10**)
- **GitHub:** `https://github.com/Kovname/training-data-26/tree/lesson-2`
- **Тип даних:** `Double` (`list/double.data`, 200 значень)
- **Реалізації колекцій:** `LinkedList<Double>`, `HashSet<Double>`, `ArrayDeque<Double>`
- **Точне значення для пошуку:** `-0.74`
- **Умова вибірки:** скінченні значення в інтервалі `[-1.0; 1.0]` включно

## Команди компіляції та запуску (PowerShell)

```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
javac -encoding UTF-8 *.java
java BasicDataOperations "-0.74" "-1.0" "1.0"
```

## Збережені відсортовані файли
- `list/double.sorted.list.data`
- `list/double.sorted.set.data`
- `list/double.sorted.queue.data`
