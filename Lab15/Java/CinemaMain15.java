@SuppressWarnings("all") // Вимкнення попереджень
public class CinemaMain15 { // Головний клас

    public static void main(String[] args) { // Точка входу
        System.out.println("=== ЛАБОРАТОРНА РОБОТА №15 ===\n"); // Заголовок
        task1Strategy(); // Виклик 1-го завдання
        System.out.println("\n---\n"); // Розділювач
        task2State(); // Виклик 2-го завдання
        System.out.println("\n---\n"); // Розділювач
        task3TemplateMethod(); // Виклик 3-го завдання
    } // Кінець main

    // =========================================================================
    // ЗАВДАННЯ 1: STRATEGY (Стратегія)
    // =========================================================================
    static void task1Strategy() { // Метод 1-го завдання
        System.out.println("--- Завдання 1: Strategy ---"); // Заголовок
        
        TicketSession session = new TicketSession(); // Створюємо Контекст (клієнта)
        double basePrice = 100.0; // Базова ціна квитка

        // 1. Стандартна стратегія
        session.setStrategy(new StandardPricing()); // Передаємо об'єкт стратегії в контекст
        System.out.println("Стандарт: " + session.getPrice(basePrice, 0) + " грн"); // Контекст делегує розрахунок стратегії

        // 2. Динамічна стратегія (зала заповнена на 80%)
        session.setStrategy(new DynamicPricing()); // Змінюємо стратегію на льоту
        System.out.println("Динамічна (80%): " + session.getPrice(basePrice, 80) + " грн"); // Отримуємо нову ціну

        // 3. Корпоративна стратегія
        session.setStrategy(new CorporatePricing()); // Знову змінюємо стратегію
        System.out.println("Корпоративна: " + session.getPrice(basePrice, 0) + " грн"); // Розрахунок

        // 4. Прем'єра (нова стратегія)
        session.setStrategy(new PremierePricing()); // Додана нова стратегія
        System.out.println("Прем'єра: " + session.getPrice(basePrice, 0) + " грн"); // Розрахунок
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 2: STATE (Стан)
    // =========================================================================
    static void task2State() { // Метод 2-го завдання
        System.out.println("--- Завдання 2: State ---"); // Заголовок
        
        OrderContext order = new OrderContext(); // Створюємо Контекст (замовлення). Початковий стан - Кошик
        
        System.out.println("\n[10:00:00] [Замовлення] Додаємо квитки в кошик..."); // Лог
        order.next(); // Делегуємо дію поточному стану (CartState). Він переведе в BookedState

        System.out.println("\n[10:01:00] [Замовлення] Спроба пройти в зал з неоплаченим..."); // Лог
        order.enterHall(); // Делегуємо дію стану BookedState. Він видасть відмову

        System.out.println("\n[10:02:00] [Замовлення] Оплата..."); // Лог
        order.next(); // Перехід з BookedState в PaidState

        System.out.println("\n[10:03:00] [Замовлення] Прохід в зал..."); // Лог
        order.enterHall(); // PaidState дозволяє прохід
        
        order.next(); // Перехід в UsedState (Використано)

        System.out.println("\n--- Сценарій скасування ---"); // Лог
        OrderContext order2 = new OrderContext(); // Нове замовлення (Кошик)
        order2.next(); // Перехід в BookedState
        System.out.println("[10:10:00] [Замовлення] Скасування броні..."); // Лог
        order2.cancel(); // BookedState скасовує замовлення (CancelledState)
        order2.next(); // CancelledState блокує подальші дії
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 3: TEMPLATE METHOD (Шаблонний метод)
    // =========================================================================
    static void task3TemplateMethod() { // Метод 3-го завдання
        System.out.println("--- Завдання 3: Template Method ---"); // Заголовок
        
        System.out.println("\n[11:00:00] [Закриття 2D-сеансу]"); // Лог
        SessionCloser closer2D = new Close2D(); // Створюємо конкретну реалізацію
        closer2D.closeSession(); // Викликаємо шаблонний метод з базового класу

        System.out.println("\n[11:10:00] [Закриття 3D-сеансу]"); // Лог
        SessionCloser closer3D = new Close3D(); // Створюємо 3D-закривач
        closer3D.closeSession(); // Виклик того самого шаблонного методу

        System.out.println("\n[11:20:00] [Закриття VIP-сеансу]"); // Лог
        SessionCloser closerVip = new CloseVip(); // Створюємо VIP-закривач
        closerVip.closeSession(); // Виклик шаблонного методу
    } // Кінець методу
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 1 (Strategy)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
interface PricingStrategy { // Інтерфейс стратегії (контракт)
    double calculate(double basePrice, int occupancy); // Метод розрахунку ціни
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
class StandardPricing implements PricingStrategy { // Конкретна стратегія: Стандарт
    @Override public double calculate(double basePrice, int occupancy) { // Реалізація
        return basePrice; // Повертає базову ціну
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class DynamicPricing implements PricingStrategy { // Конкретна стратегія: Динамічна
    @Override public double calculate(double basePrice, int occupancy) { // Реалізація
        if (occupancy > 75) return basePrice * 1.5; // Якщо заповнено > 75%, ціна +50%
        if (occupancy < 30) return basePrice * 0.8; // Якщо заповнено < 30%, ціна -20%
        return basePrice; // Інакше базова ціна
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class CorporatePricing implements PricingStrategy { // Конкретна стратегія: Корпоративна
    @Override public double calculate(double basePrice, int occupancy) { // Реалізація
        return basePrice * 0.7; // Фіксована знижка 30%
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class PremierePricing implements PricingStrategy { // Нова стратегія: Прем'єра
    @Override public double calculate(double basePrice, int occupancy) { // Реалізація
        return basePrice * 2.0; // Подвійна ціна
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class TicketSession { // Контекст (клієнт, який використовує стратегію)
    private PricingStrategy strategy; // Поле для зберігання поточної стратегії

    public void setStrategy(PricingStrategy strategy) { // Метод для зміни стратегії
        this.strategy = strategy; // Зберігаємо нову стратегію
    } // Кінець методу

    public double getPrice(double basePrice, int occupancy) { // Метод для отримання ціни
        return strategy.calculate(basePrice, occupancy); // ДЕЛЕГУВАННЯ: передаємо розрахунок стратегії
    } // Кінець методу
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 2 (State)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
interface OrderState { // Інтерфейс стану (контракт)
    void next(OrderContext ctx); // Дія: наступний крок
    void cancel(OrderContext ctx); // Дія: скасувати
    void enterHall(OrderContext ctx); // Дія: пройти в зал
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
class OrderContext { // Контекст (об'єкт, стан якого змінюється)
    private OrderState state; // Поточний стан

    public OrderContext() { // Конструктор
        this.state = new CartState(); // Початковий стан - Кошик
        System.out.println("  [Стан] Створено Кошик"); // Лог
    } // Кінець конструктора

    public void setState(OrderState state) { // Метод для зміни стану
        this.state = state; // Зберігаємо новий стан
    } // Кінець методу

    public void next() { state.next(this); } // Делегування дії поточному стану
    public void cancel() { state.cancel(this); } // Делегування
    public void enterHall() { state.enterHall(this); } // Делегування
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class CartState implements OrderState { // Стан: Кошик
    @Override public void next(OrderContext ctx) { // Дія next
        System.out.println("  [Стан] Кошик -> Заброньовано (15 хв)"); // Лог
        ctx.setState(new BookedState()); // Змінюємо стан контексту на Заброньовано
    } // Кінець методу
    @Override public void cancel(OrderContext ctx) { // Дія cancel
        System.out.println("  [Стан] Кошик скасовано"); // Лог
        ctx.setState(new CancelledState()); // Змінюємо стан на Скасовано
    } // Кінець методу
    @Override public void enterHall(OrderContext ctx) { // Дія enterHall
        System.out.println("  [Відмова] Спочатку оплатіть!"); // Відмова
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class BookedState implements OrderState { // Стан: Заброньовано
    @Override public void next(OrderContext ctx) { // Дія next
        System.out.println("  [Стан] Заброньовано -> Оплачено"); // Лог
        ctx.setState(new PaidState()); // Перехід до Оплачено
    } // Кінець методу
    @Override public void cancel(OrderContext ctx) { // Дія cancel
        System.out.println("  [Стан] Бронювання скасовано (таймаут)"); // Лог
        ctx.setState(new CancelledState()); // Перехід до Скасовано
    } // Кінець методу
    @Override public void enterHall(OrderContext ctx) { // Дія enterHall
        System.out.println("  [Відмова] Замовлення не оплачене!"); // Відмова
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class PaidState implements OrderState { // Стан: Оплачено
    @Override public void next(OrderContext ctx) { // Дія next
        System.out.println("  [Стан] Оплачено -> Використано"); // Лог
        ctx.setState(new UsedState()); // Перехід до Використано
    } // Кінець методу
    @Override public void cancel(OrderContext ctx) { // Дія cancel
        System.out.println("  [Стан] Повернення коштів"); // Лог
        ctx.setState(new CancelledState()); // Перехід до Скасовано
    } // Кінець методу
    @Override public void enterHall(OrderContext ctx) { // Дія enterHall
        System.out.println("  [Успіх] Прохід в зал дозволено!"); // Успіх
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class UsedState implements OrderState { // Стан: Використано
    @Override public void next(OrderContext ctx) { System.out.println("  [Стан] Квиток вже використано"); } // Блокування
    @Override public void cancel(OrderContext ctx) { System.out.println("  [Відмова] Не можна скасувати використане"); } // Блокування
    @Override public void enterHall(OrderContext ctx) { System.out.println("  [Успіх] Повторний прохід"); } // Дозвіл
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class CancelledState implements OrderState { // Стан: Скасовано
    @Override public void next(OrderContext ctx) { System.out.println("  [Відмова] Замовлення скасовано"); } // Блокування
    @Override public void cancel(OrderContext ctx) { System.out.println("  [Стан] Вже скасовано"); } // Блокування
    @Override public void enterHall(OrderContext ctx) { System.out.println("  [Відмова] Замовлення скасовано"); } // Блокування
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 3 (Template Method)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
abstract class SessionCloser { // Абстрактний клас (Шаблон)
    
    // Шаблонний метод. final означає, що нащадки не можуть змінити порядок кроків
    public final void closeSession() { 
        turnOnLights(); // Крок 1: Увімкнути світло
        releaseViewers(); // Крок 2: Випустити глядачів
        checkHall(); // Крок 3: Перевірити зал
        clean(); // Крок 4: Прибрати
        specificCleanup(); // Крок 5: Гачок (Hook) - специфічна дія
        prepareNext(); // Крок 6: Підготувати до наступного
        generateReport(); // Крок 7: Звіт
    } // Кінець шаблонного методу

    private void turnOnLights() { System.out.println("  [Крок] Увімкнути світло"); } // Приватний крок
    private void releaseViewers() { System.out.println("  [Крок] Випустити глядачів"); } // Приватний крок
    private void checkHall() { System.out.println("  [Крок] Перевірити зал"); } // Приватний крок
    private void clean() { System.out.println("  [Крок] Прибрати зал"); } // Приватний крок
    private void prepareNext() { System.out.println("  [Крок] Підготувати до наступного сеансу"); } // Приватний крок
    private void generateReport() { System.out.println("  [Крок] Сформувати звіт"); } // Приватний крок

    protected abstract void specificCleanup(); // Абстрактний метод (обов'язковий для нащадків)
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class Close2D extends SessionCloser { // Конкретна реалізація для 2D
    @Override protected void specificCleanup() { // Реалізація гачка
        System.out.println("  [Специфічно] Нічого додатково (2D)"); // Лог
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class Close3D extends SessionCloser { // Конкретна реалізація для 3D
    @Override protected void specificCleanup() { // Реалізація гачка
        System.out.println("  [Специфічно] Зібрати 3D-окуляри"); // Лог
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class CloseVip extends SessionCloser { // Конкретна реалізація для VIP
    @Override protected void specificCleanup() { // Реалізація гачка
        System.out.println("  [Специфічно] Замінити пледи та зібрати посуд"); // Лог
    } // Кінець методу
} // Кінець класу
