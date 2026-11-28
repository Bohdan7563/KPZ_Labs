import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings("all") // Вимкнення попереджень
public class CinemaMain16 { // Головний клас

    public static void main(String[] args) { // Точка входу
        System.out.println("=== ЛАБОРАТОРНА РОБОТА №16 ===\n"); // Заголовок
        task1Iterator(); // Виклик 1-го завдання
        System.out.println("\n---\n"); // Розділювач
        task2Visitor(); // Виклик 2-го завдання
        System.out.println("\n---\n"); // Розділювач
        task3Memento(); // Виклик 3-го завдання
    } // Кінець main

    // =========================================================================
    // ЗАВДАННЯ 1: ITERATOR
    // =========================================================================
    static void task1Iterator() { // Метод 1-го завдання
        System.out.println("--- Завдання 1: Iterator ---"); // Заголовок

        // Створюємо колекцію (Aggregate)
        ScheduleCollection schedule = new ScheduleCollection(); // Розклад
        schedule.addSession(new IteratorSession("Дюна", "10:00", 50)); // Додаємо сеанс
        schedule.addSession(new IteratorSession("Аватар", "12:00", 0)); // Додаємо сеанс
        schedule.addSession(new IteratorSession("Дюна", "15:00", 120)); // Додаємо сеанс
        schedule.addSession(new IteratorSession("Оппенгеймер", "18:00", 30)); // Додаємо сеанс

        // 1. Хронологічний обхід
        System.out.println("\n[10:00:00] [Сайт] Хронологічний обхід:");
        SessionIterator chronoIt = schedule.createChronologicalIterator(); // Отримуємо ітератор
        while (chronoIt.hasNext()) { // Поки є елементи
            System.out.println("  -> " + chronoIt.next()); // Отримуємо наступний
        }

        // 2. Обхід за фільмом
        System.out.println("\n[10:01:00] [Застосунок] Обхід за фільмом 'Дюна':");
        SessionIterator movieIt = schedule.createMovieIterator("Дюна"); // Інший ітератор
        while (movieIt.hasNext()) { // Цикл
            System.out.println("  -> " + movieIt.next()); // Вивід
        }

        // 3. Одночасний обхід (незалежність)
        System.out.println("\n[10:02:00] [Каса + Сайт] Одночасний обхід:");
        SessionIterator seatsIt = schedule.createAvailableSeatsIterator(); // Третій ітератор
        SessionIterator chronoIt2 = schedule.createChronologicalIterator(); // Четвертий ітератор
        
        // Крокуємо по черзі
        System.out.println("  Каса (є місця): " + seatsIt.next()); // Перший крок
        System.out.println("  Сайт (хронологія): " + chronoIt2.next()); // Другий крок
        System.out.println("  Каса (є місця): " + seatsIt.next()); // Третій крок
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 2: VISITOR
    // =========================================================================
    static void task2Visitor() { // Метод 2-го завдання
        System.out.println("--- Завдання 2: Visitor ---"); // Заголовок

        // Створюємо елементи замовлення (Element)
        List<OrderItem> order = new ArrayList<>(); // Замовлення
        order.add(new TicketItem(150.0)); // Квиток
        order.add(new SnackItem(80.0, "Попкорн")); // Попкорн
        order.add(new TicketItem(200.0)); // Ще квиток
        order.add(new SnackItem(50.0, "Кола")); // Кола

        // 1. Операція: Розрахунок ПДВ (Visitor 1)
        System.out.println("\n[11:00:00] [Бухгалтерія] Розрахунок ПДВ:");
        OrderVisitor vatVisitor = new VatCalculatorVisitor(); // Створюємо відвідувача
        for (OrderItem item : order) { // Для кожного елемента
            item.accept(vatVisitor); // Викликаємо accept (подвійна диспетчеризація)
        }
        System.out.println("  -> Загальний ПДВ: " + ((VatCalculatorVisitor) vatVisitor).getTotalVat() + " грн");

        // 2. Операція: Нарахування бонусів (Visitor 2)
        System.out.println("\n[11:05:00] [Маркетинг] Нарахування бонусів:");
        OrderVisitor bonusVisitor = new BonusCalculatorVisitor(); // Інший відвідувач
        for (OrderItem item : order) { // Цикл
            item.accept(bonusVisitor); // Виклик accept
        }
        System.out.println("  -> Загальні бонуси: " + ((BonusCalculatorVisitor) bonusVisitor).getTotalBonus() + " балів");
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 3: MEMENTO
    // =========================================================================
    static void task3Memento() { // Метод 3-го завдання
        System.out.println("--- Завдання 3: Memento ---"); // Заголовок

        HallSettings settings = new HallSettings(); // Originator (Налаштування)
        SettingsHistory history = new SettingsHistory(); // Caretaker (Історія)

        // 1. Налаштування "Бойовик"
        settings.setVolume(80); // Змінюємо стан
        settings.setBrightness(50); // Змінюємо стан
        System.out.println("\n[12:00:00] [Інженер] Поточні налаштування: " + settings);
        history.save("Бойовик", settings.save()); // Зберігаємо знімок

        // 2. Налаштування "Мультфільм"
        settings.setVolume(60); // Змінюємо
        settings.setBrightness(90); // Змінюємо
        System.out.println("[12:05:00] [Інженер] Змінено на: " + settings);
        history.save("Мультфільм", settings.save()); // Зберігаємо знімок

        // 3. Невдалий експеримент
        settings.setVolume(100); // Змінюємо
        settings.setBrightness(10); // Змінюємо
        System.out.println("[12:10:00] [Інженер] Невдалий експеримент: " + settings);

        // 4. Відкат до "Мультфільм"
        System.out.println("\n[12:15:00] [Інженер] Відкат до 'Мультфільм'...");
        settings.restore(history.get("Мультфільм")); // Відновлюємо стан
        System.out.println("  -> Відновлено: " + settings);

        // 5. Відкат до "Бойовик"
        System.out.println("\n[12:20:00] [Інженер] Відкат до 'Бойовик'...");
        settings.restore(history.get("Бойовик")); // Відновлюємо стан
        System.out.println("  -> Відновлено: " + settings);
    } // Кінець методу
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 1 (Iterator)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
class IteratorSession { // Елемент колекції (Сеанс)
    private final String movie; // Назва фільму
    private final String time; // Час
    private final int availableSeats; // Вільні місця

    public IteratorSession(String movie, String time, int availableSeats) { // Конструктор
        this.movie = movie;
        this.time = time;
        this.availableSeats = availableSeats;
    } // Кінець конструктора

    public String getMovie() { return movie; } // Геттер
    public String getTime() { return time; } // Геттер
    public int getAvailableSeats() { return availableSeats; } // Геттер

    @Override public String toString() { // Для виводу
        return movie + " о " + time + " (Вільно: " + availableSeats + ")";
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
interface SessionIterator { // Інтерфейс Ітератора
    boolean hasNext(); // Чи є наступний?
    IteratorSession next(); // Отримати наступний
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
class ScheduleCollection { // Колекція (Aggregate)
    private final List<IteratorSession> sessions = new ArrayList<>(); // Внутрішній список

    public void addSession(IteratorSession session) { // Додати сеанс
        sessions.add(session); // Додаємо в список
    } // Кінець методу

    // Фабричні методи для створення різних ітераторів
    public SessionIterator createChronologicalIterator() { // Хронологічний
        return new ChronologicalIterator(sessions); // Повертаємо новий ітератор
    } // Кінець методу

    public SessionIterator createMovieIterator(String movieTitle) { // За фільмом
        return new MovieIterator(sessions, movieTitle); // Повертаємо новий ітератор
    } // Кінець методу

    public SessionIterator createAvailableSeatsIterator() { // З вільними місцями
        return new AvailableSeatsIterator(sessions); // Повертаємо новий ітератор
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class ChronologicalIterator implements SessionIterator { // Конкретний ітератор
    private final List<IteratorSession> sessions; // Список
    private int index = 0; // Поточна позиція

    public ChronologicalIterator(List<IteratorSession> sessions) { // Конструктор
        this.sessions = sessions; // Зберігаємо список
    } // Кінець конструктора

    @Override public boolean hasNext() { return index < sessions.size(); } // Чи є ще?
    @Override public IteratorSession next() { return sessions.get(index++); } // Беремо і збільшуємо індекс
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class MovieIterator implements SessionIterator { // Ітератор за фільмом
    private final List<IteratorSession> sessions; // Список
    private final String movieTitle; // Назва фільму
    private int index = 0; // Позиція

    public MovieIterator(List<IteratorSession> sessions, String movieTitle) { // Конструктор
        this.sessions = sessions; // Зберігаємо
        this.movieTitle = movieTitle; // Зберігаємо
    } // Кінець конструктора

    @Override
    public boolean hasNext() { // Перевірка
        while (index < sessions.size()) { // Поки є елементи
            if (sessions.get(index).getMovie().equals(movieTitle)) return true; // Знайшли
            index++; // Пропускаємо невідповідні
        } // Кінець циклу
        return false; // Не знайшли
    } // Кінець методу

    @Override
    public IteratorSession next() { // Отримати
        return sessions.get(index++); // Повертаємо і збільшуємо
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class AvailableSeatsIterator implements SessionIterator { // Ітератор з місцями
    private final List<IteratorSession> sessions; // Список
    private int index = 0; // Позиція

    public AvailableSeatsIterator(List<IteratorSession> sessions) { // Конструктор
        this.sessions = sessions; // Зберігаємо
    } // Кінець конструктора

    @Override
    public boolean hasNext() { // Перевірка
        while (index < sessions.size()) { // Поки є
            if (sessions.get(index).getAvailableSeats() > 0) return true; // Якщо є місця
            index++; // Пропускаємо
        } // Кінець
        return false;
    } // Кінець

    @Override
    public IteratorSession next() { return sessions.get(index++); } // Повертаємо
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 2 (Visitor)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
interface OrderItem { // Інтерфейс Елемента (Element)
    void accept(OrderVisitor visitor); // Прийняти відвідувача
    double getPrice(); // Отримати ціну
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
class TicketItem implements OrderItem { // Конкретний елемент: Квиток
    private final double price; // Ціна
    public TicketItem(double price) { this.price = price; } // Конструктор
    @Override public double getPrice() { return price; } // Геттер
    @Override public void accept(OrderVisitor visitor) { // Прийняти відвідувача
        visitor.visit(this); // Виклик конкретного методу відвідувача (Double Dispatch)
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class SnackItem implements OrderItem { // Конкретний елемент: Снек
    private final double price; // Ціна
    private final String name; // Назва
    public SnackItem(double price, String name) { this.price = price; this.name = name; } // Конструктор
    @Override public double getPrice() { return price; } // Геттер
    public String getName() { return name; } // Геттер
    @Override public void accept(OrderVisitor visitor) { // Прийняти
        visitor.visit(this); // Double Dispatch
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
interface OrderVisitor { // Інтерфейс Відвідувача (Visitor)
    void visit(TicketItem ticket); // Для квитка
    void visit(SnackItem snack); // Для снеку
} // Кінець інтерфейсу

@SuppressWarnings("all") // Вимкнення попереджень
class VatCalculatorVisitor implements OrderVisitor { // Конкретний відвідувач: ПДВ
    private double totalVat = 0.0; // Накопичення
    @Override public void visit(TicketItem ticket) { // Для квитка
        double vat = ticket.getPrice() * 0.20; // ПДВ 20%
        totalVat += vat; // Додаємо
        System.out.println("  [ПДВ] Квиток: " + ticket.getPrice() + " -> ПДВ: " + vat);
    } // Кінець методу
    @Override public void visit(SnackItem snack) { // Для снеку
        double vat = snack.getPrice() * 0.10; // ПДВ 10%
        totalVat += vat; // Додаємо
        System.out.println("  [ПДВ] " + snack.getName() + ": " + snack.getPrice() + " -> ПДВ: " + vat);
    } // Кінець методу
    public double getTotalVat() { return totalVat; } // Геттер
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class BonusCalculatorVisitor implements OrderVisitor { // Конкретний відвідувач: Бонуси
    private int totalBonus = 0; // Накопичення
    @Override public void visit(TicketItem ticket) { // Для квитка
        int bonus = (int) (ticket.getPrice() * 0.05); // 5% бонусів
        totalBonus += bonus; // Додаємо
        System.out.println("  [Бонуси] Квиток: +" + bonus + " балів");
    } // Кінець методу
    @Override public void visit(SnackItem snack) { // Для снеку
        int bonus = (int) (snack.getPrice() * 0.02); // 2% бонусів
        totalBonus += bonus; // Додаємо
        System.out.println("  [Бонуси] " + snack.getName() + ": +" + bonus + " балів");
    } // Кінець методу
    public int getTotalBonus() { return totalBonus; } // Геттер
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 3 (Memento)
// =========================================================================

@SuppressWarnings("all") // Вимкнення попереджень
class HallSettings { // Originator (Джерело)
    private int volume; // Гучність
    private int brightness; // Яскравість

    public void setVolume(int volume) { this.volume = volume; } // Сетер
    public void setBrightness(int brightness) { this.brightness = brightness; } // Сетер

    // Створення знімка (Memento)
    public ConfigMemento save() { // Зберегти
        return new ConfigMemento(volume, brightness); // Повертаємо новий знімок
    } // Кінець методу

    // Відновлення зі знімка
    public void restore(ConfigMemento memento) { // Відновити
        this.volume = memento.getVolume(); // Беремо зі знімка
        this.brightness = memento.getBrightness(); // Беремо зі знімка
    } // Кінець методу

    @Override public String toString() { // Для виводу
        return "Налаштування [Гучність=" + volume + ", Яскравість=" + brightness + "]";
    } // Кінець методу
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class ConfigMemento { // Memento (Знімок)
    private final int volume; // Незмінне поле
    private final int brightness; // Незмінне поле

    public ConfigMemento(int volume, int brightness) { // Конструктор
        this.volume = volume;
        this.brightness = brightness;
    } // Кінець конструктора

    public int getVolume() { return volume; } // Геттер
    public int getBrightness() { return brightness; } // Геттер
} // Кінець класу

@SuppressWarnings("all") // Вимкнення попереджень
class SettingsHistory { // Caretaker (Доглядач)
    private final Map<String, ConfigMemento> history = new HashMap<>(); // Історія знімків

    public void save(String name, ConfigMemento memento) { // Зберегти знімок
        history.put(name, memento); // Кладемо в мапу
    } // Кінець методу

    public ConfigMemento get(String name) { // Отримати знімок
        return history.get(name); // Беремо з мапи
    } // Кінець методу
} // Кінець класу
