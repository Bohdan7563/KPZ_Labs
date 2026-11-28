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

        OrderFormMediator mediator = new OrderFormMediator(); // Створюємо посередника

        // Створюємо колег (елементи форми) і передаємо їм посередника
        SessionSelect session = new SessionSelect(mediator); // Вибір сеансу
        SeatMap seats = new SeatMap(mediator); // Схема місць
        GlassesToggle glasses = new GlassesToggle(mediator); // Перемикач окулярів
        PayButton pay = new PayButton(mediator); // Кнопка оплати

        mediator.setComponents(seats, glasses, pay); // Реєструємо колег у посереднику

        System.out.println("[10:00:00] [Форма] Обрано 3D-сеанс..."); // Лог
        session.selectSession("3D"); // Колега повідомляє посередника

        System.out.println("\n[10:01:00] [Форма] Обрано 2 місця..."); // Лог
        seats.selectSeats(2); // Колега повідомляє посередника

        System.out.println("\n[10:02:00] [Форма] Зміна сеансу на 2D..."); // Лог
        session.selectSession("2D"); // Колега повідомляє посередника
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 2: OBSERVER
    // =========================================================================
    static void task2Observer() { // Метод 2-го завдання
        System.out.println("--- Завдання 2: Observer ---"); // Заголовок

        ShowSession showSession = new ShowSession("Аватар 2"); // Створюємо Subject (Видавця)

        // Створюємо Observer-ів (Спостерігачів)
        Observer site = new SiteObserver(); // Сайт
        Observer app = new AppObserver(); // Застосунок
        Observer user1 = new UserObserver("Іван"); // Глядач 1
        Observer user2 = new UserObserver("Петро"); // Глядач 2

        // Підписуємо їх на події
        showSession.attach(site); // Додаємо в список
        showSession.attach(app); // Додаємо в список
        showSession.attach(user1); // Додаємо в список
        showSession.attach(user2); // Додаємо в список

        System.out.println("\n[11:00:00] [Система] Перенесення сеансу..."); // Лог
        showSession.notifyObservers("Перенесено на 18:00"); // Розсилка всім

        System.out.println("\n[11:05:00] [Система] Глядач Петро відписується..."); // Лог
        showSession.detach(user2); // Видаляємо зі списку

        System.out.println("\n[11:10:00] [Система] Скасування сеансу..."); // Лог
        showSession.notifyObservers("Скасовано"); // Розсилка (Петро вже не отримає)
    } // Кінець методу
} // Кінець класу

// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 1 (Mediator)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
interface Mediator { // Інтерфейс посередника
    void notify(Component sender, String event); // Контракт для обробки подій
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
abstract class Component { // Абстрактний клас для всіх колег
    protected Mediator mediator; // Посилання на посередника (захищене)

    public Component(Mediator mediator) { // Конструктор
        this.mediator = mediator; // Зберігаємо посередника
    } // Кінець конструктора
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class SessionSelect extends Component { // Конкретний колега
    public SessionSelect(Mediator m) { super(m); } // Передаємо посередника в батьківський клас

    public void selectSession(String type) { // Дія колеги
        System.out.println("  [UI] Обрано сеанс: " + type); // Лог
        mediator.notify(this, "SESSION_CHANGED:" + type); // Повідомляємо посередника
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class SeatMap extends Component { // Конкретний колега
    public SeatMap(Mediator m) { super(m); } // Конструктор

    public void selectSeats(int count) { // Дія колеги
        System.out.println("  [UI] Обрано місць: " + count); // Лог
        mediator.notify(this, "SEATS_SELECTED:" + count); // Повідомляємо посередника
    } // Кінець методу

    public void reset() { // Специфічний метод (викликається посередником)
        System.out.println("  [UI] Схема місць скинута."); // Лог
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class GlassesToggle extends Component { // Конкретний колега
    public GlassesToggle(Mediator m) { super(m); } // Конструктор

    public void show() { System.out.println("  [UI] Перемикач окулярів ПОКАЗАНО."); } // Дія
    public void hide() { System.out.println("  [UI] Перемикач окулярів СХОВАНО."); } // Дія
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class PayButton extends Component { // Конкретний колега
    public PayButton(Mediator m) { super(m); } // Конструктор

    public void enable() { System.out.println("  [UI] Кнопка ОПЛАТИ активована."); } // Дія
    public void disable() { System.out.println("  [UI] Кнопка ОПЛАТИ деактивована."); } // Дія
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class OrderFormMediator implements Mediator { // Конкретний посередник
    private SeatMap seats; // Посилання на колегу
    private GlassesToggle glasses; // Посилання на колегу
    private PayButton payButton; // Посилання на колегу

    public void setComponents(SeatMap sm, GlassesToggle g, PayButton p) { // Реєстрація колег
        this.seats = sm; // Зберігаємо
        this.glasses = g; // Зберігаємо
        this.payButton = p; // Зберігаємо
    } // Кінець методу

    @Override // Перевизначення
    public void notify(Component sender, String event) { // Центральна логіка
        if (event.startsWith("SESSION_CHANGED")) { // Якщо змінився сеанс
            String type = event.split(":")[1]; // Витягуємо тип (3D/2D)
            seats.reset(); // Кажемо місцям скинутись
            payButton.disable(); // Кажемо кнопці вимкнутись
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
    void update(String event); // Контракт для реакції на подію
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
interface Subject { // Інтерфейс Видавця
    void attach(Observer o); // Додати спостерігача
    void detach(Observer o); // Видалити спостерігача
    void notifyObservers(String event); // Розіслати подію
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
class ShowSession implements Subject { // Конкретний Видавець
    private final String name; // Назва сеансу
    private final List<Observer> observers = new ArrayList<>(); // Колекція спостерігачів

    public ShowSession(String name) { this.name = name; } // Конструктор

    @Override public void attach(Observer o) { observers.add(o); } // Додавання в список
    @Override public void detach(Observer o) { observers.remove(o); } // Видалення зі списку

    @Override // Перевизначення
    public void notifyObservers(String event) { // Розсилка
        System.out.println("  [Сеанс '" + name + "'] Подія: " + event); // Лог
        for (Observer o : observers) { // Проходимось по всіх
            o.update(event); // Викликаємо update() у кожного
        } // Кінець циклу
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class SiteObserver implements Observer { // Конкретний спостерігач
    @Override public void update(String event) { // Реакція
        System.out.println("    -> [Сайт] Оновлено афішу: " + event); // Лог
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class AppObserver implements Observer { // Конкретний спостерігач
    @Override public void update(String event) { // Реакція
        System.out.println("    -> [Застосунок] Push: " + event); // Лог
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class UserObserver implements Observer { // Конкретний спостерігач
    private final String name; // Ім'я
    public UserObserver(String name) { this.name = name; } // Конструктор

    @Override public void update(String event) { // Реакція
        System.out.println("    -> [Глядач " + name + "] SMS: " + event); // Лог
    } // Кінець методу
} // Кінець класу
