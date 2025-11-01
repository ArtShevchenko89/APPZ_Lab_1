# Simulation of Bacteria Colony

## Логіка роботи

Програма моделює розвиток колонії бактерій.  
Використано два шаблони проєктування:

- **Composite** — дозволяє створювати ієрархію бактерій і підколоній.  
  Кожна бактерія або колонія реалізує спільний інтерфейс `BacteriaComponent`.
- **Facade** — клас `ColonyFacade` надає простий інтерфейс для керування всією колонією.

Основні принципи роботи:
1. Користувач створює окремі бактерії з іменем і коефіцієнтом розмноження (`reproductionRate`).
2. Бактерії можна об’єднувати в підколонії або в основну колонію.
3. Під час кожного циклу розмноження кількість бактерій зростає відповідно до їхнього коефіцієнта.
4. Система веде журнал змін (історію кількості бактерій).
5. Через консоль можна додавати, об’єднувати, розмножувати та переглядати поточний стан колонії.

---

## Приклад роботи в консолі

```text
Enter command: 1
Enter bacterium name: A
Enter reproduction rate (e.g. 0.5): 0.5

Enter command: 1
Enter bacterium name: B
Enter reproduction rate (e.g. 0.3): 0.3

Enter command: 2
Enter subcolony name: Sub1

Enter command: 3
Enter subcolony name: Sub1
Enter member name to add: A

Enter command: 4
Reproduction cycle complete.

Enter command: 5
Colony "Main Colony" has 3 bacteria.

Enter command: 6
Step 1: 0 bacteria
Step 2: 3 bacteria

Enter command: 0
Exiting...
