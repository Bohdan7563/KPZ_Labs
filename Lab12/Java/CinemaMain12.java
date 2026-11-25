import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CinemaMain12 { // Головний клас

    public static void main(String[] args) { // Точка входу
        System.out.println("=== ЛАБОРАТОРНА РОБОТА №12 (Structural Patterns) ===\n"); // Заголовок
        task1Composite(); // Виклик 1-го завдання
        System.out.println("\n--------------------------------------------------\n"); // Розділювач
        task2Flyweight(); // Виклик 2-го завдання
        System.out.println("\n--------------------------------------------------\n"); // Розділювач
        task3Bridge(); // Виклик 3-го завдання
    } // Кінець main

    // =========================================================================
    // ЗАВДАННЯ 1: COMPOSITE
    // =========================================================================
    static void task1Composite() { // Метод 1-го завдання
        System.out.println("--- Завдання 1: Composite ---"); // Заголовок

        // Створюємо "Листя" (кінцеві об'єкти)
        Film film1 = new Film("Дюна", 150); // Фільм 1
        Film short1 = new Film("Короткометражка 1", 15); // Фільм 2
        Film short2 = new Film("Короткометражка 2", 20); // Фільм 3

        // Створюємо "Гілку" (контейнер)
        ProgramGroup shortCollection = new ProgramGroup("Збірка"); // Група
        shortCollection.add(short1); // Додаємо фільм
        shortCollection.add(short2); // Додаємо фільм

        // Створюємо корінь дерева
        ProgramGroup festival = new ProgramGroup("Фестиваль"); // Корінь
        festival.add(film1); // Додаємо листя
        festival.add(shortCollection); // Додаємо гілку (вкладеність)

        // Виклик рекурсії (автоматично сумує все)
        System.out.println("[10:01:00] [Розклад] Фільм: " + film1.getTitle()); // Вивід назви
        System.out.println("[10:01:00] [Розклад] Група: " + shortCollection.getName()); // Вивід назви групи
        System.out.println("[10:01:00] [Розклад] Кількість фільмів: " + festival.getFilmCount()); // Вивід кількості
        System.out.println("[10:01:00] [Розклад] Загальна тривалість: " + festival.getDuration() + " хв."); // Вивід
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 2: FLYWEIGHT
    // =========================================================================
    static void task2Flyweight() { // Метод 2-го завдання
        System.out.println("--- Завдання 2: Flyweight ---"); // Заголовок

        SeatCategoryFactory factory = new SeatCategoryFactory(); // Фабрика
        List<Seat> allSeats = new ArrayList<>(); // Список місць

        for (int i = 0; i < 150; i++) { // Цикл створення
            String categoryName = (i < 130) ? "Standard" : "VIP"; // Вибір категорії

            // Беремо з кешу (не створюємо new!)
            SeatCategory sharedCategory = factory.getCategory(categoryName); // Отримання легковаговика

            // Створюємо контекст (місце)
            allSeats.add(new Seat(1, i + 1, false, sharedCategory)); // Додаємо в список
        } // Кінець циклу

        System.out.println("[11:00:06] [Система] Створено місць: " + allSeats.size()); // Вивід місць
        System.out.println("[11:00:06] [Система] Створено категорій: " + factory.getCategoryCount()); // Вивід категорій

        // Беремо два перші VIP-місця
        Seat vip1 = allSeats.stream()
                .filter(s -> s.getCategory().getName().equals("VIP"))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("VIP-місця не знайдено")); // Місце 1

        Seat vip2 = allSeats.stream()
                .filter(s -> s.getCategory().getName().equals("VIP"))
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Друге VIP-місце не знайдено")); // Місце 2

        // Перевірка посилань (==)
        System.out.println("Чи один це об'єкт в пам'яті? " + (vip1.getCategory() == vip2.getCategory())); // Вивід
        System.out.println("Перше VIP-місце: ряд " + vip1.getRow() + ", місце " + vip1.getNumber()); // Дані місця
        System.out.println("Ціна VIP-категорії: " + vip1.getCategory().getPrice()); // Ціна категорії
        System.out.println("Чи продане перше VIP-місце? " + vip1.isSold()); // Статус продажу
    } // Кінець методу

    // =========================================================================
    // ЗАВДАННЯ 3: BRIDGE
    // =========================================================================
    static void task3Bridge() { // Метод 3-го завдання
        System.out.println("--- Завдання 3: Bridge ---"); // Заголовок

        // Технічна частина (де показуємо)
        AdMedium hallScreen = new HallScreen(); // Екран
        AdMedium mobileApp = new MobileApp();   // Додаток

        // Бізнес-частина (що показуємо)
        Ad trailer = new TrailerAd("Трейлер Дюни", hallScreen); // Трейлер
        Ad social = new SocialAd("Соціальна реклама", mobileApp); // Соц. реклама

        System.out.println("[12:00:00] [Реклама] Показ трейлера:"); // Лог
        trailer.play(); // Делегування

        System.out.println("\n[12:02:00] [Реклама] Показ соц. реклами:"); // Лог
        social.play(); // Делегування
    } // Кінець методу
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 1 (Composite)
// =========================================================================

interface FestivalComponent { // Інтерфейс (Component)
    int getDuration(); // Отримати тривалість
    int getFilmCount(); // Отримати кількість фільмів
}

record Film(String title, int duration) implements FestivalComponent { // Клас-лист (Leaf)

    public String getTitle() { return title; } // Повертає назву фільму

    @Override // Перевизначення
    public int getDuration() { return duration; } // Повертає тривалість

    @Override // Перевизначення
    public int getFilmCount() { return 1; } // Кількість = 1
} // Кінець класу

class ProgramGroup implements FestivalComponent { // Клас-контейнер (Composite)
    private final String name; // Назва
    private final List<FestivalComponent> children = new ArrayList<>(); // Список дітей

    public ProgramGroup(String name) { // Конструктор
        this.name = name; // Ініціалізація
    } // Кінець конструктора

    public String getName() { return name; } // Повертає назву групи

    public void add(FestivalComponent component) { // Додати дитину
        children.add(component); // Додавання в список
    } // Кінець методу

    @Override // Перевизначення
    public int getDuration() { // Тривалість групи
        int total = 0; // Сума
        for (FestivalComponent child : children) { // Цикл по дітях
            total += child.getDuration(); // Рекурсія
        } // Кінець циклу
        return total; // Повертає суму
    } // Кінець методу

    @Override // Перевизначення
    public int getFilmCount() { // Кількість фільмів
        int total = 0; // Сума
        for (FestivalComponent child : children) { // Цикл
            total += child.getFilmCount(); // Рекурсія
        } // Кінець циклу
        return total; // Повертає суму
    } // Кінець методу
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 2 (Flyweight)
// =========================================================================

record SeatCategory(String name, double price) { // Легковаговик (спільний стан)

    public SeatCategory { // Конструктор запису
        System.out.println("  [Factory] Створено: " + name); // Лог створення
    } // Кінець конструктора

    public String getName() { return name; } // Геттер
    public double getPrice() { return price; } // Повертає ціну категорії
} // Кінець класу

class SeatCategoryFactory { // Фабрика з кешем
    private final Map<String, SeatCategory> cache = new HashMap<>(); // Кеш

    public SeatCategory getCategory(String name) { // Отримати категорію
        if (!cache.containsKey(name)) { // Якщо немає в кеші
            cache.put(name, new SeatCategory(name, 100.0)); // Створити і зберегти
        } // Кінець if
        return cache.get(name); // Повернути з кешу
    } // Кінець методу

    public int getCategoryCount() { return cache.size(); } // Кількість у кеші
} // Кінець класу

record Seat(int row, int number, boolean sold, SeatCategory category) { // Контекст (унікальні дані)

    public int getRow() { return row; } // Повертає ряд
    public int getNumber() { return number; } // Повертає номер місця
    public boolean isSold() { return sold; } // Повертає статус продажу
    public SeatCategory getCategory() { return category; } // Геттер
} // Кінець класу


// =========================================================================
// КЛАСИ ДЛЯ ЗАВДАННЯ 3 (Bridge)
// =========================================================================

interface AdMedium { // Інтерфейс пристрою (Implementor)
    void showAd(String adContent); // Показати рекламу
} // Кінець інтерфейсу

class HallScreen implements AdMedium { // Екран у залі
    @Override // Перевизначення
    public void showAd(String content) { // Реалізація
        System.out.println("  [Екран зали] Відтворення: " + content); // Лог
    } // Кінець методу
} // Кінець класу

class MobileApp implements AdMedium { // Мобільний додаток
    @Override // Перевизначення
    public void showAd(String content) { // Реалізація
        System.out.println("  [Застосунок] Банер: " + content); // Лог
    } // Кінець методу
} // Кінець класу

abstract class Ad { // Абстракція (Abstraction)
    protected final AdMedium medium; // Міст до пристрою
    protected final String content; // Текст реклами

    public Ad(String content, AdMedium medium) { // Конструктор
        this.content = content; // Ініціалізація
        this.medium = medium; // Ініціалізація
    } // Кінець конструктора

    public abstract void play(); // Абстрактний метод
} // Кінець класу

class TrailerAd extends Ad { // Трейлер (Refined Abstraction)
    public TrailerAd(String content, AdMedium medium) { // Конструктор
        super(content, medium); // Виклик батьківського
    } // Кінець конструктора

    @Override // Перевизначення
    public void play() { // Реалізація
        medium.showAd("[Трейлер] " + content); // Делегування
    } // Кінець методу
} // Кінець класу

class SocialAd extends Ad { // Соціальна реклама
    public SocialAd(String content, AdMedium medium) { // Конструктор
        super(content, medium); // Виклик батьківського
    } // Кінець конструктора

    @Override // Перевизначення
    public void play() { // Реалізація
        medium.showAd("[Соц. реклама] " + content); // Делегування
    } // Кінець методу
} // Кінець класу