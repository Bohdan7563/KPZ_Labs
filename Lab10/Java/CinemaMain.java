import java.util.ArrayList; // Підключаємо динамічний список для місць.
import java.util.List; // Підключаємо інтерфейс списку.

@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
public class CinemaMain { // Оголошуємо головний клас програми.
    public static void main(String[] args) { // Точка входу, з якої починається виконання.
        System.out.println("=== ЛАБОРАТОРНА РОБОТА №10 (Варіант 4: Кінотеатр) ===\n"); // Виводимо інформаційне повідомлення в консоль.
        task1Builder(); // Запускаємо демонстрацію Builder.
        System.out.println("\n--------------------------------------------------\n"); // Виводимо інформаційне повідомлення в консоль.
        task2FactoryMethod(); // Запускаємо демонстрацію Factory Method.
        System.out.println("\n--------------------------------------------------\n"); // Виводимо інформаційне повідомлення в консоль.
        task3AbstractFactory(); // Запускаємо демонстрацію Abstract Factory.
    } // Завершуємо поточний блок.

    // =========================================================================
    // ЗАВДАННЯ 1: BUILDER (Замовлення глядача)
    // =========================================================================
    static void task1Builder() { // Запускаємо демонстрацію патерна Builder.
        System.out.println("--- Завдання 1: Builder (Замовлення глядача) ---"); // Виводимо інформаційне повідомлення в консоль.

        // Демонстрація: спроба створити замовлення без місць (має викликати помилку)
        try { // Починаємо блок коду з можливим винятком.
            System.out.println("[10:00:00] [Каса] Спроба сформувати замовлення без місць..."); // Виводимо інформаційне повідомлення в консоль.
            new TicketOrder.TicketOrderBuilder("Аватар 2").build(); // Перевіряємо валідацію замовлення без місць.
        } catch (IllegalStateException e) { // Перехоплюємо виняток, щоб обробити помилку.
            System.out.println("[10:00:01] [Каса] Помилка: " + e.getMessage()); // Виводимо інформаційне повідомлення в консоль.
        } // Завершуємо поточний блок.

        // Демонстрація: повне замовлення з попкорном, напоями і промокодом
        System.out.println("\n[10:05:00] [Каса] Формування індивідуального замовлення..."); // Виводимо інформаційне повідомлення в консоль.
        TicketOrder customOrder = new TicketOrder.TicketOrderBuilder("Аватар 2 (3D)") // Створюємо будівельник для сеансу.
                .addSeat("12A").addSeat("12B") // Додаємо параметр замовлення через будівельник.
                .addPopcorn("Карамельний") // Додаємо параметр замовлення через будівельник.
                .addDrinks("2 Коли") // Додаємо параметр замовлення через будівельник.
                .addPromoCode("STUDENT10") // Додаємо параметр замовлення через будівельник.
                .build(); // Завершуємо побудову та отримуємо замовлення.
        System.out.println("[10:05:05] [Каса] Замовлення створено:\n" + customOrder); // Виводимо інформаційне повідомлення в консоль.

        // Демонстрація: типове замовлення через Director
        System.out.println("\n[10:10:00] [Каса] Формування типового замовлення 'Комбо на двох'..."); // Виводимо інформаційне повідомлення в консоль.
        OrderDirector director = new OrderDirector(); // Створюємо директора типових замовлень.
        TicketOrder comboOrder = director.buildComboForTwo(new TicketOrder.TicketOrderBuilder("Дюна 2")); // Отримуємо готове комбо для двох.
        System.out.println("[10:10:02] [Каса] Замовлення створено:\n" + comboOrder); // Виводимо інформаційне повідомлення в консоль.
    } // Завершуємо поточний блок.

    // =========================================================================
    // ЗАВДАННЯ 2: FACTORY METHOD (Квитки для різних каналів)
    // =========================================================================
    static void task2FactoryMethod() { // Запускаємо демонстрацію патерна Factory Method.
        System.out.println("--- Завдання 2: Factory Method (Квитки) ---"); // Виводимо інформаційне повідомлення в консоль.

        SalesProcess process = new SalesProcess(); // Створюємо обробник продажу квитків.

        System.out.println("[11:00:00] [Каса] Початок продажу квитка..."); // Виводимо інформаційне повідомлення в консоль.
        process.sellTicket(new BoxOfficeFactory(), "Місце 5A"); // Передаємо фабрику паперового квитка.

        System.out.println("\n[11:05:00] [Сайт] Початок продажу квитка..."); // Виводимо інформаційне повідомлення в консоль.
        process.sellTicket(new WebFactory(), "Місце 7C"); // Передаємо фабрику PDF-квитка.

        System.out.println("\n[11:10:00] [Застосунок] Початок продажу квитка..."); // Виводимо інформаційне повідомлення в консоль.
        process.sellTicket(new AppFactory(), "Місце 10F"); // Передаємо фабрику квитка застосунку.

        // Вимога: підключити термінал самообслуговування новими класами
        System.out.println("\n[11:15:00] [Термінал самообслуговування] Початок продажу квитка..."); // Виводимо інформаційне повідомлення в консоль.
        process.sellTicket(new KioskFactory(), "Місце 1A"); // Передаємо фабрику квитка термінала.
    } // Завершуємо поточний блок.

    // =========================================================================
    // ЗАВДАННЯ 3: ABSTRACT FACTORY (Налаштування залу)
    // =========================================================================
    static void task3AbstractFactory() { // Запускаємо демонстрацію патерна Abstract Factory.
        System.out.println("--- Завдання 3: Abstract Factory (Налаштування залу) ---"); // Виводимо інформаційне повідомлення в консоль.

        System.out.println("[12:00:00] [Кіномеханік] Запуск сеансу 2D..."); // Виводимо інформаційне повідомлення в консоль.
        startSession(new Format2DFactory()); // Передаємо фабрику компонентів 2D-залу.

        System.out.println("\n[12:10:00] [Кіномеханік] Запуск сеансу 3D..."); // Виводимо інформаційне повідомлення в консоль.
        startSession(new Format3DFactory()); // Передаємо фабрику компонентів 3D-залу.

        System.out.println("\n[12:20:00] [Кіномеханік] Запуск сеансу Dolby Atmos..."); // Виводимо інформаційне повідомлення в консоль.
        startSession(new FormatDolbyFactory()); // Передаємо фабрику компонентів Dolby.

        // Вимога: додати формат IMAX без зміни коду запуску
        System.out.println("\n[12:30:00] [Кіномеханік] Запуск сеансу IMAX..."); // Виводимо інформаційне повідомлення в консоль.
        startSession(new FormatIMAXFactory()); // Передаємо фабрику компонентів IMAX.
    } // Завершуємо поточний блок.

    // Допоміжний метод (клієнтський код, який не знає конкретних класів)
    static void startSession(HallFormatFactory factory) { // Налаштовуємо сеанс через передану фабрику.
        FilmCopy film = factory.createFilm(); // Створюємо копію фільму для формату залу.
        ProjectorProfile projector = factory.createProjector(); // Створюємо сумісний профіль проектора.
        SoundProfile sound = factory.createSound(); // Створюємо сумісний звуковий профіль.

        film.play(); // Запускаємо відтворення копії фільму.
        projector.setup(); // Застосовуємо налаштування проектора.
        sound.configure(); // Застосовуємо налаштування звукової системи.
        System.out.println("  -> Сеанс успішно налаштовано та розпочато!"); // Виводимо інформаційне повідомлення в консоль.
    } // Завершуємо поточний блок.
} // Завершуємо поточний блок.

// ==========================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 1 (Builder)
// ==========================================
@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
class TicketOrder { // Створюємо конкретну реалізацію продукту або фабрики.
    private final String session; // Зберігаємо назву сеансу без можливості зміни.
    private final List<String> seats; // Зберігаємо список обраних місць.
    private final String popcorn; // Зберігаємо тип попкорну.
    private final String drinks; // Зберігаємо замовлені напої.
    private final String promoCode; // Зберігаємо промокод замовлення.

    private TicketOrder(TicketOrderBuilder builder) { // Створюємо замовлення з налаштувань будівельника.
        this.session = builder.session; // Копіюємо назву сеансу з будівельника.
        this.seats = builder.seats; // Копіюємо список місць із будівельника.
        this.popcorn = builder.popcorn; // Копіюємо вибір попкорну.
        this.drinks = builder.drinks; // Копіюємо вибір напоїв.
        this.promoCode = builder.promoCode; // Копіюємо промокод.
    } // Завершуємо поточний блок.

    @Override // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    public String toString() { // Формуємо текстове представлення замовлення.
        return "  Сеанс: " + session + "\n" + // Додаємо назву сеансу до тексту замовлення.
                "  Місця: " + seats + "\n" + // Додаємо перелік місць.
                "  Попкорн: " + (popcorn != null ? popcorn : "ні") + "\n" + // Виводимо попкорн або значення «ні».
                "  Напої: " + (drinks != null ? drinks : "ні") + "\n" + // Виводимо напої або значення «ні».
                "  Промокод: " + (promoCode != null ? promoCode : "ні"); // Виводимо промокод або значення «ні».
    } // Завершуємо поточний блок.

    public static class TicketOrderBuilder { // Оголошуємо вкладений клас для поетапної побудови замовлення.
        private final String session; // Зберігаємо назву сеансу без можливості зміни.
        private final List<String> seats = new ArrayList<>(); // Створюємо список місць для поточного замовлення.
        private String popcorn; // Зберігаємо необов'язковий параметр замовлення.
        private String drinks; // Зберігаємо необов'язковий параметр замовлення.
        private String promoCode; // Зберігаємо необов'язковий параметр замовлення.

        public TicketOrderBuilder(String session) { // Передаємо назву сеансу в будівельник.
            this.session = session; // Зберігаємо назву сеансу.
        } // Завершуємо поточний блок.

        public TicketOrderBuilder addSeat(String seat) { seats.add(seat); return this; } // Налаштовуємо параметр і повертаємо поточний будівельник.
        public TicketOrderBuilder addPopcorn(String type) { this.popcorn = type; return this; } // Налаштовуємо параметр і повертаємо поточний будівельник.
        public TicketOrderBuilder addDrinks(String type) { this.drinks = type; return this; } // Налаштовуємо параметр і повертаємо поточний будівельник.
        public TicketOrderBuilder addPromoCode(String code) { this.promoCode = code; return this; } // Налаштовуємо параметр і повертаємо поточний будівельник.

        public TicketOrder build() { // Перевіряємо дані та створюємо готове замовлення.
            // Перевірка на завершальному кроці
            if (session == null || session.isBlank()) { // Перевіряємо умову перед виконанням наступного блоку.
                throw new IllegalStateException("Неможливо сформувати замовлення: не вказано сеанс."); // Генеруємо виняток із поясненням помилки.
            } // Завершуємо поточний блок.
            if (seats.isEmpty()) { // Перевіряємо умову перед виконанням наступного блоку.
                throw new IllegalStateException("Неможливо сформувати замовлення: не обрано жодного місця."); // Генеруємо виняток із поясненням помилки.
            } // Завершуємо поточний блок.
            return new TicketOrder(this); // Створюємо замовлення з усіх зібраних параметрів.
        } // Завершуємо поточний блок.
    } // Завершуємо поточний блок.
} // Завершуємо поточний блок.

@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
class OrderDirector { // Створюємо конкретну реалізацію продукту або фабрики.
    public TicketOrder buildComboForTwo(TicketOrder.TicketOrderBuilder builder) { // Збираємо стандартне комбо для двох глядачів.
        return builder // Повертаємо сформований результат.
                .addSeat("Ряд 5, Місце 1") // Додаємо параметр замовлення через будівельник.
                .addSeat("Ряд 5, Місце 2") // Додаємо параметр замовлення через будівельник.
                .addPopcorn("Великий") // Додаємо параметр замовлення через будівельник.
                .addDrinks("2 Коли") // Додаємо параметр замовлення через будівельник.
                .build(); // Завершуємо побудову та отримуємо замовлення.
    } // Завершуємо поточний блок.
} // Завершуємо поточний блок.

// ==========================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 2 (Factory Method)
// ==========================================
@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
interface Ticket { void printView(); } // Описуємо спільну операцію відображення квитка.

class PaperTicket implements Ticket { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public void printView() { System.out.println("  [Друк] Паперовий квиток з QR-кодом."); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.
class PdfTicket implements Ticket { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public void printView() { System.out.println("  [PDF] Електронний квиток надіслано на email."); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.
class AppTicket implements Ticket { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public void printView() { System.out.println("  [App] Квиток з QR-кодом додано в гаманець."); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.
class KioskTicket implements Ticket { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public void printView() { System.out.println("  [Кіоск] Термінал надрукував чек з QR-кодом."); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.

@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
interface TicketFactory { Ticket createTicket(); } // Оголошуємо фабричний метод створення квитка.

class BoxOfficeFactory implements TicketFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public Ticket createTicket() { return new PaperTicket(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.
class WebFactory implements TicketFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public Ticket createTicket() { return new PdfTicket(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.
class AppFactory implements TicketFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public Ticket createTicket() { return new AppTicket(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.
class KioskFactory implements TicketFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public Ticket createTicket() { return new KioskTicket(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.

@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
class SalesProcess { // Оголошуємо процес продажу квитків.
    public void sellTicket(TicketFactory factory, String seat) { // Продаємо квиток через передану фабрику.
        System.out.println("  [Система] Резервування місця " + seat + "..."); // Виводимо інформаційне повідомлення в консоль.
        System.out.println("  [Система] Прийом оплати..."); // Виводимо інформаційне повідомлення в консоль.
        Ticket ticket = factory.createTicket(); // Делегуємо створення квитка конкретній фабриці.
        ticket.printView(); // Виводимо або надсилаємо створений квиток.
        System.out.println("  [Система] Запис продажу в базу."); // Виводимо інформаційне повідомлення в консоль.
    } // Завершуємо поточний блок.
} // Завершуємо поточний блок.

// ==========================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 3 (Abstract Factory)
// ==========================================
@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
interface FilmCopy { void play(); } // Описуємо операцію запуску копії фільму.
interface ProjectorProfile { void setup(); } // Описуємо операцію налаштування проектора.
interface SoundProfile { void configure(); } // Описуємо операцію налаштування звуку.

// 2D
class Film2D implements FilmCopy { @Override public void play() { System.out.println("  [Фільм] Завантажено 2D-копію фільму."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class Projector2D implements ProjectorProfile { @Override public void setup() { System.out.println("  [Проектор] Налаштовано 2D-профіль (24 fps)."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class SoundStereo implements SoundProfile { @Override public void configure() { System.out.println("  [Звук] Увімкнено стерео 5.1."); } } // Створюємо конкретну реалізацію продукту або фабрики.

// 3D
class Film3D implements FilmCopy { @Override public void play() { System.out.println("  [Фільм] Завантажено 3D-копію фільму (SBS)."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class Projector3D implements ProjectorProfile { @Override public void setup() { System.out.println("  [Проектор] Налаштовано 3D-профіль (48 fps, поляризація)."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class SoundSurround implements SoundProfile { @Override public void configure() { System.out.println("  [Звук] Увімкнено 7.1 Surround."); } } // Створюємо конкретну реалізацію продукту або фабрики.

// Dolby Atmos
class FilmDolby implements FilmCopy { @Override public void play() { System.out.println("  [Фільм] Завантажено Dolby Vision копію."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class ProjectorDolby implements ProjectorProfile { @Override public void setup() { System.out.println("  [Проектор] Налаштовано Dolby Cinema профіль (HDR)."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class SoundDolby implements SoundProfile { @Override public void configure() { System.out.println("  [Звук] Увімкнено Dolby Atmos (64 канали)."); } } // Створюємо конкретну реалізацію продукту або фабрики.

// IMAX (Додано для вимоги)
class FilmIMAX implements FilmCopy { @Override public void play() { System.out.println("  [Фільм] Завантажено IMAX-копію фільму."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class ProjectorIMAX implements ProjectorProfile { @Override public void setup() { System.out.println("  [Проектор] Налаштовано IMAX Laser профіль."); } } // Створюємо конкретну реалізацію продукту або фабрики.
class SoundIMAX implements SoundProfile { @Override public void configure() { System.out.println("  [Звук] Увімкнено IMAX 12-канальний звук."); } } // Створюємо конкретну реалізацію продукту або фабрики.

// Абстрактна фабрика
@SuppressWarnings("all") // Вимикаємо попередження IDE для цього елемента.
interface HallFormatFactory { // Оголошуємо фабрику сімейства компонентів кінозалу.
    FilmCopy createFilm(); // Оголошуємо метод створення копії фільму.
    ProjectorProfile createProjector(); // Оголошуємо метод створення профілю проектора.
    SoundProfile createSound(); // Оголошуємо метод створення звукового профілю.
} // Завершуємо поточний блок.

class Format2DFactory implements HallFormatFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public FilmCopy createFilm() { return new Film2D(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public ProjectorProfile createProjector() { return new Projector2D(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public SoundProfile createSound() { return new SoundStereo(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.

class Format3DFactory implements HallFormatFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public FilmCopy createFilm() { return new Film3D(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public ProjectorProfile createProjector() { return new Projector3D(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public SoundProfile createSound() { return new SoundSurround(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.

class FormatDolbyFactory implements HallFormatFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public FilmCopy createFilm() { return new FilmDolby(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public ProjectorProfile createProjector() { return new ProjectorDolby(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public SoundProfile createSound() { return new SoundDolby(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.

class FormatIMAXFactory implements HallFormatFactory { // Створюємо конкретну реалізацію продукту або фабрики.
    @Override public FilmCopy createFilm() { return new FilmIMAX(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public ProjectorProfile createProjector() { return new ProjectorIMAX(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
    @Override public SoundProfile createSound() { return new SoundIMAX(); } // Реалізуємо метод, оголошений у відповідному інтерфейсі.
} // Завершуємо поточний блок.
