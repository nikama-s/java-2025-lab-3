# Лабораторна робота №3 - Класи в Java

## Опис

Лабораторна робота з теми "Класи в мові програмування Java". Програма демонструє створення власних класів, роботу з масивами об'єктів, сортування за декількома критеріями та пошук ідентичних об'єктів.

## Варіант 3

### Розрахунок параметрів

C11 = N % 11 = 3

### Завдання

**Клас (C11 = 3)**: Морський човен (SeaBoat)

Визначити клас морський човен, який складається як мінімум з 5-и полів. Створити масив з об'єктів цього класу, відсортувати його за одним полем за зростанням, а за іншим — за спаданням. Знайти в масиві об'єкт, який ідентичний заданому.

## Функціонал програми

### Основні можливості

- Клас `SeaBoat` з 5 полями: name, length, crewCount, maxSpeed, type
- Створення масиву об'єктів класу SeaBoat
- Складне сортування за двома критеріями:
  - Первинне сортування: за довжиною (length) за зростанням
  - Вторинне сортування: за максимальною швидкістю (maxSpeed) за спаданням
- Пошук об'єкта, ідентичного заданому
- Виведення результатів на кожному етапі обробки

### Особливості реалізації

- Використання інкапсуляції (приватні поля, публічні геттери)
- Перевизначення методів `equals()`, `hashCode()` та `toString()`
- Використання стандартних засобів сортування Java (Arrays.sort)
- Застосування Comparator для складного сортування

## Структура класів

### Клас SeaBoat

**Поля:**

- `String name` - назва човна
- `double length` - довжина човна (в метрах)
- `int crewCount` - кількість екіпажу
- `int maxSpeed` - максимальна швидкість (у вузлах)
- `String type` - тип човна

**Методи:**

- `SeaBoat(String name, double length, int crewCount, int maxSpeed, String type)` - конструктор
- `getName()`, `getLength()`, `getCrewCount()`, `getMaxSpeed()`, `getType()` - геттери
- `toString()` - строкове представлення об'єкта
- `equals(Object o)` - порівняння об'єктів на ідентичність

### Клас Lab3

**Методи:**

- `main(String[] args)` - головний виконавчий метод

## Компіляція та запуск

### Компіляція

```bash
javac Lab3.java
```

### Запуск

```bash
java Lab3
```

## Приклад виводу

```
=== Original Array ===
SeaBoat{name='Poseidon', length=50.5, crewCount=20, maxSpeed=30, type='Research'}
SeaBoat{name='Titan', length=70.0, crewCount=50, maxSpeed=45, type='Cargo'}
SeaBoat{name='Aurora', length=70.0, crewCount=25, maxSpeed=40, type='Passenger'}
SeaBoat{name='Neptune', length=70.0, crewCount=35, maxSpeed=42, type='Military'}
SeaBoat{name='Dolphin', length=30.0, crewCount=10, maxSpeed=28, type='Fishing'}
SeaBoat{name='Mariner', length=30.0, crewCount=8, maxSpeed=35, type='Fishing'}

=== Sorted by length (ascending) and maxSpeed (descending) ===
SeaBoat{name='Mariner', length=30.0, crewCount=8, maxSpeed=35, type='Fishing'}
SeaBoat{name='Dolphin', length=30.0, crewCount=10, maxSpeed=28, type='Fishing'}
SeaBoat{name='Poseidon', length=50.5, crewCount=20, maxSpeed=30, type='Research'}
SeaBoat{name='Titan', length=70.0, crewCount=50, maxSpeed=45, type='Cargo'}
SeaBoat{name='Neptune', length=70.0, crewCount=35, maxSpeed=42, type='Military'}
SeaBoat{name='Aurora', length=70.0, crewCount=25, maxSpeed=40, type='Passenger'}

Searching for: SeaBoat{name='Aurora', length=70.0, crewCount=25, maxSpeed=40, type='Passenger'}
Object found: true
```

## Принцип складного сортування

Сортування відбувається за двома критеріями одночасно:

1. **Первинний критерій**: довжина човна (length) - за зростанням
2. **Вторинний критерій**: максимальна швидкість (maxSpeed) - за спаданням

Вторинний критерій застосовується тільки у випадку, коли значення первинного критерію однакові.

**Приклад:**

- Вхідні дані: `<length=30, speed=28>`, `<length=30, speed=35>`, `<length=50, speed=30>`
- Результат: `<length=30, speed=35>`, `<length=30, speed=28>`, `<length=50, speed=30>`

## Мета роботи

Ознайомлення з класами в мові програмування Java. Використання існуючих та створення власних класів. Здобуття навичок роботи з масивами об'єктів, сортуванням за декількома критеріями та пошуком об'єктів у масиві.
