@SuppressWarnings("all")
public class CinemaMain15 {
    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНА РОБОТА №15 ===\n");
        task1Strategy();
        System.out.println("\n---\n");
        task2State();
        System.out.println("\n---\n");
        task3TemplateMethod();
    }

    // =========================================================================
    // ЗАВДАННЯ 1: STRATEGY
    // =========================================================================
    static void task1Strategy() {
        System.out.println("--- Завдання 1: Strategy ---");
        
        TicketSession session = new TicketSession(); // Контекст
        double basePrice = 100.0; // Базова ціна

        // 1. Стандартна стратегія
        session.setStrategy(new StandardPricing()); // Встановлюємо стратегію
        System.out.println("Стандарт: " + session.getPrice(basePrice, 0) + " грн");

        // 2. Динамічна стратегія (зала заповнена на 80%)
        session.setStrategy(new DynamicPricing()); // Змінюємо стратегію
        System.out.println("Динамічна (80%): " + session.getPrice(basePrice, 80) + " грн");

        // 3. Корпоративна стратегія
        session.setStrategy(new CorporatePricing()); // Змінюємо стратегію
        System.out.println("Корпоративна: " + session.getPrice(basePrice, 0) + " грн");

        // 4. Прем'єра (нова стратегія)
        session.setStrategy(new PremierePricing()); // Змінюємо стратегію
        System.out.println("Прем'єра: " + session.getPrice(basePrice, 0) + " грн");
    }

    // =========================================================================
    // ЗАВДАННЯ 2: STATE
    // =========================================================================
    static void task2State() {
        System.out.println("--- Завдання 2: State ---");
        
        OrderContext order = new OrderContext(); // Створюємо замовлення (стан Кошик)
        
        System.out.println("\n[10:00:00] [Замовлення] Додаємо квитки в кошик...");
        order.next(); // Перехід до бронювання

        System.out.println("\n[10:01:00] [Замовлення] Спроба пройти в зал з неоплаченим...");
        order.enterHall(); // Відмова (стан Заброньовано)

        System.out.println("\n[10:02:00] [Замовлення] Оплата...");
        order.next(); // Перехід до Оплачено

        System.out.println("\n[10:03:00] [Замовлення] Прохід в зал...");
        order.enterHall(); // Успіх (стан Оплачено)
        
        order.next(); // Використано

        System.out.println("\n--- Сценарій скасування ---");
        OrderContext order2 = new OrderContext(); // Нове замовлення
        order2.next(); // Бронювання
        System.out.println("[10:10:00] [Замовлення] Скасування броні...");
        order2.cancel(); // Скасовано
        order2.next(); // Спроба відновити (помилка)
    }

    // =========================================================================
    // ЗАВДАННЯ 3: TEMPLATE METHOD
    // =========================================================================
    static void task3TemplateMethod() {
        System.out.println("--- Завдання 3: Template Method ---");
        
        System.out.println("\n[11:00:00] [Закриття 2D-сеансу]");
        SessionCloser closer2D = new Close2D(); // Створюємо закривач
        closer2D.closeSession(); // Виклик шаблонного методу

        System.out.println("\n[11:10:00] [Закриття 3D-сеансу]");
        SessionCloser closer3D = new Close3D();
        closer3D.closeSession();

        System.out.println("\n[11:20:00] [Закриття VIP-сеансу]");
        SessionCloser closerVip = new CloseVip();
        closerVip.closeSession();
    }
}

// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 1 (Strategy)
// =========================================================================

@SuppressWarnings("all")
interface PricingStrategy {
    double calculate(double basePrice, int occupancy); // Метод розрахунку
}

@SuppressWarnings("all")
class StandardPricing implements PricingStrategy {
    @Override public double calculate(double basePrice, int occupancy) {
        return basePrice; // Стандартна ціна
    }
}

@SuppressWarnings("all")
class DynamicPricing implements PricingStrategy {
    @Override public double calculate(double basePrice, int occupancy) {
        if (occupancy > 75) return basePrice * 1.5; // Якщо > 75% - дорожче
        if (occupancy < 30) return basePrice * 0.8; // Якщо < 30% - дешевше
        return basePrice;
    }
}

@SuppressWarnings("all")
class CorporatePricing implements PricingStrategy {
    @Override public double calculate(double basePrice, int occupancy) {
        return basePrice * 0.7; // Знижка 30%
    }
}

// Нова стратегія для прем'єри
@SuppressWarnings("all")
class PremierePricing implements PricingStrategy {
    @Override public double calculate(double basePrice, int occupancy) {
        return basePrice * 2.0; // Подвійна ціна
    }
}

@SuppressWarnings("all")
class TicketSession {
    private PricingStrategy strategy; // Поточна стратегія

    public void setStrategy(PricingStrategy strategy) {
        this.strategy = strategy; // Зміна стратегії
    }

    public double getPrice(double basePrice, int occupancy) {
        return strategy.calculate(basePrice, occupancy); // Делегування
    }
}

// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 2 (State)
// =========================================================================

@SuppressWarnings("all")
interface OrderState {
    void next(OrderContext ctx); // Наступний крок
    void cancel(OrderContext ctx); // Скасування
    void enterHall(OrderContext ctx); // Прохід в зал
}

@SuppressWarnings("all")
class OrderContext {
    private OrderState state; // Поточний стан

    public OrderContext() {
        this.state = new CartState(); // Початковий стан
        System.out.println("  [Стан] Створено Кошик");
    }

    public void setState(OrderState state) {
        this.state = state; // Зміна стану
    }

    public void next() { state.next(this); } // Делегування
    public void cancel() { state.cancel(this); } // Делегування
    public void enterHall() { state.enterHall(this); } // Делегування
}

@SuppressWarnings("all")
class CartState implements OrderState {
    @Override public void next(OrderContext ctx) {
        System.out.println("  [Стан] Кошик -> Заброньовано (15 хв)");
        ctx.setState(new BookedState()); // Перехід
    }
    @Override public void cancel(OrderContext ctx) {
        System.out.println("  [Стан] Кошик скасовано");
        ctx.setState(new CancelledState());
    }
    @Override public void enterHall(OrderContext ctx) {
        System.out.println("  [Відмова] Спочатку оплатіть!");
    }
}

@SuppressWarnings("all")
class BookedState implements OrderState {
    @Override public void next(OrderContext ctx) {
        System.out.println("  [Стан] Заброньовано -> Оплачено");
        ctx.setState(new PaidState());
    }
    @Override public void cancel(OrderContext ctx) {
        System.out.println("  [Стан] Бронювання скасовано (таймаут)");
        ctx.setState(new CancelledState());
    }
    @Override public void enterHall(OrderContext ctx) {
        System.out.println("  [Відмова] Замовлення не оплачене!");
    }
}

@SuppressWarnings("all")
class PaidState implements OrderState {
    @Override public void next(OrderContext ctx) {
        System.out.println("  [Стан] Оплачено -> Використано");
        ctx.setState(new UsedState());
    }
    @Override public void cancel(OrderContext ctx) {
        System.out.println("  [Стан] Повернення коштів");
        ctx.setState(new CancelledState());
    }
    @Override public void enterHall(OrderContext ctx) {
        System.out.println("  [Успіх] Прохід в зал дозволено!");
    }
}

@SuppressWarnings("all")
class UsedState implements OrderState {
    @Override public void next(OrderContext ctx) { System.out.println("  [Стан] Квиток вже використано"); }
    @Override public void cancel(OrderContext ctx) { System.out.println("  [Відмова] Не можна скасувати використане"); }
    @Override public void enterHall(OrderContext ctx) { System.out.println("  [Успіх] Повторний прохід"); }
}

@SuppressWarnings("all")
class CancelledState implements OrderState {
    @Override public void next(OrderContext ctx) { System.out.println("  [Відмова] Замовлення скасовано"); }
    @Override public void cancel(OrderContext ctx) { System.out.println("  [Стан] Вже скасовано"); }
    @Override public void enterHall(OrderContext ctx) { System.out.println("  [Відмова] Замовлення скасовано"); }
}

// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 3 (Template Method)
// =========================================================================

@SuppressWarnings("all")
abstract class SessionCloser {
    // Шаблонний метод (final, щоб не можна було змінити порядок)
    public final void closeSession() {
        turnOnLights();
        releaseViewers();
        checkHall();
        clean();
        specificCleanup(); // Гачок (Hook) для специфічних дій
        prepareNext();
        generateReport();
    }

    private void turnOnLights() { System.out.println("  [Крок] Увімкнути світло"); }
    private void releaseViewers() { System.out.println("  [Крок] Випустити глядачів"); }
    private void checkHall() { System.out.println("  [Крок] Перевірити зал"); }
    private void clean() { System.out.println("  [Крок] Прибрати зал"); }
    private void prepareNext() { System.out.println("  [Крок] Підготувати до наступного сеансу"); }
    private void generateReport() { System.out.println("  [Крок] Сформувати звіт"); }

    // Абстрактний метод (обов'язковий для нащадків)
    protected abstract void specificCleanup();
}

@SuppressWarnings("all")
class Close2D extends SessionCloser {
    @Override protected void specificCleanup() {
        System.out.println("  [Специфічно] Нічого додатково (2D)");
    }
}

@SuppressWarnings("all")
class Close3D extends SessionCloser {
    @Override protected void specificCleanup() {
        System.out.println("  [Специфічно] Зібрати 3D-окуляри");
    }
}

@SuppressWarnings("all")
class CloseVip extends SessionCloser {
    @Override protected void specificCleanup() {
        System.out.println("  [Специфічно] Замінити пледи та зібрати посуд");
    }
}
