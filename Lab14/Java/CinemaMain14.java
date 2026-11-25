import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("all") // Вимкнення попереджень
public class CinemaMain14 { // Головний клас

    public static void main(String[] args) { // Точка входу
        System.out.println("=== ЛАБОРАТОРНА РОБОТА №14 ===\n"); // Заголовок
        task1Mediator(); // Виклик 1-го завдання
        System.out.println("\n--------------------------------------------------\n"); // Розділювач
        task2Observer(); // Виклик 2-го завдання
    } // Кінець main

    // =========================================================================
    // ЗАВДАННЯ 1: MEDIATOR
    // =========================================================================
    static void task1Mediator() { // Метод 1-го завдання
        System.out.println("--- Завдання 1: Mediator ---"); // Заголовок

        OrderFormMediator mediator = new OrderFormMediator(); // Посередник

        // Створюємо елементи і передаємо їм посередника
        SessionSelect session = new SessionSelect(mediator); // Елемент вибору сеансу
        SeatMap seats = new SeatMap(mediator); // Елемент схеми місць
        GlassesToggle glasses = new GlassesToggle(mediator); // Елемент окулярів
        PayButton pay = new PayButton(mediator); // Кнопка оплати

        mediator.setComponents(seats, glasses, pay); // Ініціалізація посередника

        System.out.println("[10:00:00] [Форма] Обрано 3D-сеанс..."); // Лог
        session.selectSession("3D"); // Обираємо 3D

        System.out.println("\n[10:01:00] [Форма] Обрано 2 місця..."); // Лог
        seats.selectSeats(2); // Обираємо 2 місця

        System.out.println("\n[10:02:00] [Форма] Зміна сеансу на 2D..."); // Лог
        session.selectSession("2D"); // Змінюємо на 2D
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 2: OBSERVER
    // =========================================================================
    static void task2Observer() { // Метод 2-го завдання
        System.out.println("--- Завдання 2: Observer ---"); // Заголовок

        ShowSession showSession = new ShowSession("Аватар 2"); // Створюємо сеанс (Subject)

        // Створюємо спостерігачів (Observer)
        Observer site = new SiteObserver(); // Сайт
        Observer app = new AppObserver(); // Застосунок
        Observer user1 = new UserObserver("Іван"); // Глядач 1
        Observer user2 = new UserObserver("Петро"); // Глядач 2

        // Підписуємо їх
        showSession.attach(site); // Підписка сайту
        showSession.attach(app); // Підписка застосунку
        showSession.attach(user1); // Підписка глядача 1
        showSession.attach(user2); // Підписка глядача 2

        System.out.println("\n[11:00:00] [Система] Перенесення сеансу..."); // Лог
        showSession.notifyObservers("Перенесено на 18:00"); // Розсилка

        System.out.println("\n[11:05:00] [Система] Глядач Петро відписується..."); // Лог
        showSession.detach(user2); // Відписка Петра

        System.out.println("\n[11:10:00] [Система] Скасування сеансу..."); // Лог
        showSession.notifyObservers("Скасовано"); // Розсилка
    } // Кінець методу
} // Кінець класу

// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 1 (Mediator)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
interface Mediator { // Інтерфейс посередника
    void notify(Component sender, String event); // Метод для прийому подій
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
abstract class Component { // Базовий клас для елементів
    protected Mediator mediator; // Посилання на посередника

    public Component(Mediator mediator) { // Конструктор
        this.mediator = mediator; // Зберігаємо посередника
    } // Кінець конструктора
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class SessionSelect extends Component { // Елемент вибору сеансу
    public SessionSelect(Mediator m) { super(m); } // Конструктор

    public void selectSession(String type) { // Метод вибору
        System.out.println("  [UI] Обрано сеанс: " + type); // Лог
        mediator.notify(this, "SESSION_CHANGED:" + type); // Повідомляємо посередника
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class SeatMap extends Component { // Елемент схеми місць
    public SeatMap(Mediator m) { super(m); } // Конструктор

    public void selectSeats(int count) { // Метод вибору місць
        System.out.println("  [UI] Обрано місць: " + count); // Лог
        mediator.notify(this, "SEATS_SELECTED:" + count); // Повідомляємо посередника
    } // Кінець методу

    public void reset() { // Метод скидання
        System.out.println("  [UI] Схема місць скинута."); // Лог
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class GlassesToggle extends Component { // Елемент 3D-окулярів
    public GlassesToggle(Mediator m) { super(m); } // Конструктор

    public void show() { System.out.println("  [UI] Перемикач окулярів ПОКАЗАНО."); } // Показати
    public void hide() { System.out.println("  [UI] Перемикач окулярів СХОВАНО."); } // Сховати
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class PayButton extends Component { // Елемент кнопки оплати
    public PayButton(Mediator m) { super(m); } // Конструктор

    public void enable() { System.out.println("  [UI] Кнопка ОПЛАТИ активована."); } // Активувати
    public void disable() { System.out.println("  [UI] Кнопка ОПЛАТИ деактивована."); } // Деактивувати
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class OrderFormMediator implements Mediator { // Конкретний посередник
    private SeatMap seats; // Посилання на місця
    private GlassesToggle glasses; // Посилання на окуляри
    private PayButton payButton; // Посилання на кнопку

    public void setComponents(SeatMap sm, GlassesToggle g, PayButton p) { // Ініціалізація
        this.seats = sm; // Зберігаємо
        this.glasses = g; // Зберігаємо
        this.payButton = p; // Зберігаємо
    } // Кінець методу

    @Override // Перевизначення
    public void notify(Component sender, String event) { // Обробка подій
        if (event.startsWith("SESSION_CHANGED")) { // Якщо змінився сеанс
            String type = event.split(":")[1]; // Витягуємо тип
            seats.reset(); // Скидаємо місця
            payButton.disable(); // Вимикаємо кнопку
            if (type.equals("3D")) { glasses.show(); } // Показуємо окуляри
            else { glasses.hide(); } // Ховаємо окуляри
        } 
        else if (event.startsWith("SEATS_SELECTED")) { // Якщо обрано місця
            int count = Integer.parseInt(event.split(":")[1]); // Кількість
            if (count > 0) { payButton.enable(); } // Активуємо кнопку
        } // Кінець if
    } // Кінець методу
} // Кінець класу

// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 2 (Observer)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
interface Observer { // Інтерфейс Спостерігача
    void update(String event); // Метод реакції
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
interface Subject { // Інтерфейс Видавця
    void attach(Observer o); // Підписати
    void detach(Observer o); // Відписати
    void notifyObservers(String event); // Розіслати
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
class ShowSession implements Subject { // Конкретний Видавець
    private final String name; // Назва
    private final List<Observer> observers = new ArrayList<>(); // Список спостерігачів

    public ShowSession(String name) { this.name = name; } // Конструктор

    @Override public void attach(Observer o) { observers.add(o); } // Додати
    @Override public void detach(Observer o) { observers.remove(o); } // Видалити

    @Override // Перевизначення
    public void notifyObservers(String event) { // Розсилка
        System.out.println("  [Сеанс '" + name + "'] Подія: " + event); // Лог
        for (Observer o : observers) { // Цикл по спостерігачах
            o.update(event); // Викликаємо update
        } // Кінець циклу
    } // Кінець методу
} // Кінець класу

// Перейменовано з Website на SiteObserver
@SuppressWarnings("all") // Вимкнення попереджень
class SiteObserver implements Observer { // Спостерігач: Сайт
    @Override public void update(String event) { // Реакція
        System.out.println("    -> [Сайт] Оновлено афішу: " + event); // Лог
    } // Кінець методу
} // Кінець класу

// Перейменовано з MobileApp на AppObserver
@SuppressWarnings("all") // Вимкнення попереджень
class AppObserver implements Observer { // Спостерігач: Застосунок
    @Override public void update(String event) { // Реакція
        System.out.println("    -> [Застосунок] Push: " + event); // Лог
    } // Кінець методу
} // Кінець класу

// Перейменовано з CinemaViewer на UserObserver
@SuppressWarnings("all") // Вимкнення попереджень
class UserObserver implements Observer { // Спостерігач: Глядач
    private final String name; // Ім'я
    public UserObserver(String name) { this.name = name; } // Конструктор

    @Override public void update(String event) { // Реакція
        System.out.println("    -> [Глядач " + name + "] SMS: " + event); // Лог
    } // Кінець методу
} // Кінець класу
