import java.util.Scanner; // Імпортуємо Scanner для зчитування даних, які користувач вводить із клавіатури.

@SuppressWarnings("all") // Вимикаємо попередження компілятора для цього класу.
public class LibrarySystem { // Головний клас програми бібліотечної системи.

    @SuppressWarnings("all") // Вимикаємо попередження всередині методу main.
    public static void main(String[] args) { // Точка входу в програму — виконання починається звідси.

        // Pure Fabrication: Створюємо інфраструктурні класи
        LoanRepository repository = new FileLoanRepository(); // Створюємо об'єкт для збереження інформації про видачу книг.
        NotificationService notifier = new EmailNotificationService(); // Створюємо об'єкт для надсилання повідомлень електронною поштою.

        // Controller: передаємо йому залежності
        LibraryController controller = new LibraryController(repository, notifier); // Створюємо контролер і передаємо йому репозиторій та сервіс сповіщень.

        // Thin Console UI: відповідає лише за ввід/вивід
        ConsoleUI ui = new ConsoleUI(controller); // Створюємо консольний інтерфейс і передаємо йому контролер.
        ui.start(); // Запускаємо інтерфейс, щоб користувач міг вводити дані.
    }
}

// ==========================================
// 1. DOMAIN (Rich Domain Model + Polymorphism)
// ==========================================

// Polymorphism + Protected Variations: Інтерфейс для категорій книг
@SuppressWarnings("all") // Вимикаємо попередження для інтерфейсу.
interface BookCategory { // Інтерфейс, який визначає спільну поведінку всіх категорій книг.

    double calculateDeposit(double bookValue); // Метод розрахунку застави залежно від вартості книги.
    double calculateServiceFee(); // Метод отримання вартості обслуговування книги.
}

class StandardCategory implements BookCategory { // Клас стандартної категорії книги.
    @Override // Вказуємо, що реалізуємо метод інтерфейсу.
    public double calculateDeposit(double bookValue) { return 0.0; } // Для стандартної книги застава дорівнює нулю.

    @Override // Перевизначаємо метод розрахунку комісії.
    public double calculateServiceFee() { return 50.0; } // Комісія за стандартну книгу становить 50.
}

class AcademicCategory implements BookCategory { // Клас академічної категорії книги.
    @Override // Реалізуємо метод розрахунку застави.
    public double calculateDeposit(double bookValue) { return bookValue * 0.2; } // Застава становить 20% від вартості книги.

    @Override // Реалізуємо метод розрахунку комісії.
    public double calculateServiceFee() { return 100.0; } // Комісія за академічну книгу становить 100.
}

class RareCategory implements BookCategory { // Клас рідкісної категорії книги.
    @Override // Реалізуємо метод розрахунку застави.
    public double calculateDeposit(double bookValue) { return bookValue * 0.5; } // Застава становить 50% від вартості книги.

    @Override // Реалізуємо метод розрахунку комісії.
    public double calculateServiceFee() { return 250.0; } // Комісія за рідкісну книгу становить 250.
}

@SuppressWarnings("all") // Вимикаємо попередження для класу Book.
class Book { // Клас, який описує книгу в бібліотеці.

    private final int id; // Унікальний ідентифікатор книги, який не можна змінити після створення.
    private final String title; // Назва книги, яка не змінюється після створення.
    private final BookCategory category; // Категорія книги зберігається як об'єкт, а не текст.
    private final double valueAmount; // Грошова вартість книги.

    public Book(int id, String title, BookCategory category, double valueAmount) { // Конструктор для створення книги з усіма необхідними даними.
        this.id = id; // Записуємо переданий ідентифікатор у поле об'єкта.
        this.title = title; // Записуємо назву книги.
        this.category = category; // Прив'язуємо до книги її категорію.
        this.valueAmount = valueAmount; // Записуємо вартість книги.
    }

    public BookCategory getCategory() { return category; } // Повертаємо категорію книги для використання в інших класах.
    public double getValueAmount() { return valueAmount; } // Повертаємо грошову вартість книги.
    public String getTitle() { return title; } // Повертаємо назву книги.
}

@SuppressWarnings("all") // Вимикаємо попередження для класу Reader.
class Reader { // Клас, який описує читача бібліотеки.

    private final int id; // Унікальний ідентифікатор читача.
    private final String name; // Ім'я читача.
    private final String email; // Електронна адреса читача.

    public Reader(int id, String name, String email) { // Конструктор для створення читача.
        this.id = id; this.name = name; this.email = email; // Записуємо передані значення в поля об'єкта.
    }

    public String getName() { return name; } // Повертаємо ім'я читача.
    public String getEmail() { return email; } // Повертаємо електронну адресу читача.
}

// Information Expert: Цей клас сам знає, як рахувати свою заставу та комісію
@SuppressWarnings("all") // Вимикаємо попередження для класу LoanRecord.
class LoanRecord { // Клас, який зберігає інформацію про видачу книги читачеві.

    private final Reader reader; // Читач, якому видається книга.
    private final Book book; // Книга, яку видають читачеві.
    private double depositFee; // Розмір застави за книгу.
    private double serviceFee; // Вартість обслуговування книги.
    private double totalPayable; // Загальна сума, яку потрібно сплатити.
    private String status; // Поточний статус видачі книги.

    private LoanRecord(Reader reader, Book book) { // Приватний конструктор: створювати LoanRecord напряму ззовні не можна.
        this.reader = reader; // Зберігаємо інформацію про читача.
        this.book = book; // Зберігаємо інформацію про книгу.
        this.status = "Draft"; // Початковий статус запису — чернетка.
    }

    // Creator: Статична фабрика гарантує, що об'єкт створиться у валідному стані
    public static LoanRecord createLoan(Reader reader, Book book) { // Фабричний метод для створення запису про видачу книги.

        if (reader == null || book == null) throw new IllegalArgumentException("Дані некоректні"); // Перевіряємо, чи передані об'єкти існують; якщо ні — генеруємо помилку.

        LoanRecord loan = new LoanRecord(reader, book); // Створюємо новий запис про видачу книги.
        loan.processIssuance(); // Виконуємо розрахунки та змінюємо статус на видану книгу.
        return loan; // Повертаємо повністю створений і підготовлений об'єкт.
    }

    private void processIssuance() { // Приватний метод, який виконує логіку оформлення видачі книги.

        // Делегуємо розрахунок поліморфному об'єкту category
        this.depositFee = book.getCategory().calculateDeposit(book.getValueAmount()); // Отримуємо категорію книги та розраховуємо заставу відповідно до її типу.
        this.serviceFee = book.getCategory().calculateServiceFee(); // Розраховуємо комісію відповідно до категорії книги.
        this.totalPayable = this.depositFee + this.serviceFee; // Додаємо заставу та комісію й отримуємо загальну суму.
        this.status = "Issued"; // Після оформлення змінюємо статус на «видано».
    }

    public Reader getReader() { return reader; } // Повертаємо читача, пов'язаного з видачею.
    public Book getBook() { return book; } // Повертаємо книгу, пов'язану з видачею.
    public double getTotalPayable() { return totalPayable; } // Повертаємо загальну суму до сплати.
    public String getStatus() { return status; } // Повертаємо поточний статус видачі.
}

// ==========================================
// 2. PURE FABRICATION & INDIRECTION (Infrastructure)
// ==========================================

// Indirection: Абстракція для збереження
@SuppressWarnings("all") // Вимикаємо попередження для інтерфейсу.
interface LoanRepository { // Інтерфейс, який визначає спосіб збереження записів про видачу книг.
    void save(LoanRecord loan); // Метод, який приймає запис про видачу для збереження.
}

@SuppressWarnings("all") // Вимикаємо попередження для класу.
class FileLoanRepository implements LoanRepository { // Реалізація репозиторію, яка імітує збереження у файл.

    @Override // Перевизначаємо метод інтерфейсу LoanRepository.
    public void save(LoanRecord loan) { // Метод збереження конкретного запису про видачу.
        System.out.println("[FILE DB] Loan for " + loan.getBook().getTitle() + " saved to library_audit.log"); // Виводимо повідомлення про збереження назви книги у файл журналу.
    }
}

// Indirection: Абстракція для сповіщень
@SuppressWarnings("all") // Вимикаємо попередження для інтерфейсу.
interface NotificationService { // Інтерфейс, який визначає загальний механізм надсилання повідомлень.
    void sendNotification(Reader reader, String message); // Метод надсилання повідомлення конкретному читачеві.
}

@SuppressWarnings("all") // Вимикаємо попередження для класу.
class EmailNotificationService implements NotificationService { // Реалізація сервісу сповіщень через електронну пошту.

    @Override // Перевизначаємо метод інтерфейсу NotificationService.
    public void sendNotification(Reader reader, String message) { // Метод надсилання повідомлення читачеві.
        System.out.println("[EMAIL] Sent to " + reader.getEmail() + ": " + message); // Імітуємо відправлення листа, виводячи адресу та текст повідомлення.
    }
}

// ==========================================
// 3. CONTROLLER (Application Service)
// ==========================================

@SuppressWarnings("all") // Вимикаємо попередження для класу контролера.
class LibraryController { // Контролер, який координує роботу доменної моделі та інфраструктури.

    private final LoanRepository repository; // Посилання на об'єкт, відповідальний за збереження записів.
    private final NotificationService notifier; // Посилання на об'єкт, відповідальний за сповіщення.

    public LibraryController(LoanRepository repository, NotificationService notifier) { // Конструктор отримує необхідні залежності ззовні.
        this.repository = repository; // Зберігаємо переданий репозиторій.
        this.notifier = notifier; // Зберігаємо переданий сервіс сповіщень.
    }

    // Контролер приймає дані, створює доменний об'єкт і зберігає його
    public void issueBook(String readerName, String bookTitle, String categoryType) { // Метод оформлення видачі книги, який отримує ім'я, назву та категорію.

        Reader reader = new Reader(1, readerName, "reader@univ.edu"); // Створюємо читача з переданим ім'ям та заданою електронною адресою.

        // Тут можна було б використати Factory для категорій, але для простоти робимо switch
        BookCategory category = switch (categoryType.toLowerCase()) { // Перетворюємо введену категорію на нижній регістр і вибираємо відповідний клас.
            case "rare" -> new RareCategory(); // Якщо введено rare — створюємо категорію рідкісної книги.
            case "academic" -> new AcademicCategory(); // Якщо введено academic — створюємо академічну категорію.
            default -> new StandardCategory(); // Для будь-якого іншого значення створюємо стандартну категорію.
        };

        Book book = new Book(104, bookTitle, category, 1500.0); // Створюємо книгу з ідентифікатором 104, введеною назвою, категорією та вартістю 1500.

        // Делегуємо створення LoanRecord фабриці
        LoanRecord loan = LoanRecord.createLoan(reader, book); // Викликаємо фабричний метод, який перевіряє дані та створює запис про видачу.

        // Зберігаємо через репозиторій
        repository.save(loan); // Передаємо сформований запис репозиторію для збереження.

        // Відправляємо сповіщення
        notifier.sendNotification(reader, "Book issued. Total payable: " + loan.getTotalPayable()); // Надсилаємо читачеві повідомлення із загальною сумою до сплати.
    }
}

// ==========================================
// 4. THIN UI (Console)
// ==========================================
@SuppressWarnings("all") // Вимикаємо попередження для класу консольного інтерфейсу.
class ConsoleUI { // Клас, який відповідає за взаємодію з користувачем через консоль.

    private final LibraryController controller; // Зберігаємо контролер, якому передаватимемо введені дані.
    private final Scanner scanner = new Scanner(System.in); // Створюємо Scanner для зчитування введення з клавіатури.

    public ConsoleUI(LibraryController controller) { // Конструктор отримує контролер під час створення інтерфейсу.
        this.controller = controller; // Записуємо переданий контролер у поле класу.
    }

    public void start() { // Метод запуску взаємодії з користувачем.

        System.out.println("=== Library System ==="); // Виводимо заголовок програми.
        System.out.print("Enter reader name: "); // Просимо користувача ввести ім'я читача.
        String name = scanner.nextLine(); // Зчитуємо введене ім'я.

        System.out.print("Enter book title: "); // Просимо користувача ввести назву книги.
        String title = scanner.nextLine(); // Зчитуємо назву книги.

        System.out.print("Enter category (Standard/Rare/Academic): "); // Просимо ввести категорію книги.
        String category = scanner.nextLine(); // Зчитуємо введену категорію.

        // UI викликає контролер і передає йому дані
        controller.issueBook(name, title, category); // Передаємо всі введені дані контролеру для оформлення видачі книги.
    }
}