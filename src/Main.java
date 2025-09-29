import java.util.Random;

public class Main {
    private final static Random RANDOM = new Random();
    private final static String[] NAMES = {"Иван", "Пётр", "Андрей", "Михаил", "Павел", "Олег"};
    private final static String[] SURNAMES = {"Иванов", "Пётров", "Андреев", "Михайлов", "Павлов", "Олегов"};
    private final static String[] PATRONYMIC_NAMES = {"Иванович", "Пётрович", "Андреевич", "Михайлович", "Павлович", "Олегович"};

    public static void main(String[] args) {
        EmployeeBook employeeBook = new EmployeeBook();

        System.out.println(" Добавление сотрудников");
        for (int i = 0; i < 11; i++) {
            String fullName = SURNAMES[RANDOM.nextInt(SURNAMES.length)] + " " +
                    NAMES[RANDOM.nextInt(NAMES.length)] + " " +
                    PATRONYMIC_NAMES[RANDOM.nextInt(PATRONYMIC_NAMES.length)];
            Employee employee = new Employee(fullName,
                    RANDOM.nextInt(1, 6),
                    RANDOM.nextInt(50, 451));

            boolean added = employeeBook.addEmployee(employee);
            System.out.println("Сотрудник " + fullName + " добавлен: " + added);
        }

        System.out.println("\nВсе сотрудники");
        employeeBook.printAllEmployees();

        System.out.println("\nСредняя зарплата");
        System.out.println("Средняя ЗП: " + employeeBook.calculateAverageSalary());

        System.out.println("\nНалоги PROPORTIONAL");
        employeeBook.calculateTaxes("PROPORTIONAL");

        System.out.println("\nНалоги PROGRESSIVE");
        employeeBook.calculateTaxes("PROGRESSIVE");

        System.out.println("\nИндексация зарплат отдела 2 на 10%");
        employeeBook.indexDepartmentSalary(2, 10);

        System.out.println("\nПоиск сотрудника в отделе 3 с ЗП > 200");
        employeeBook.findFirstEmployeeInDepartmentWithSalary(3, 200);

        System.out.println("\nПервые 3 сотрудника с ЗП < 300");
        employeeBook.findEmployeesWithSalaryLessThan(300, 3);

        System.out.println("\nПроверка наличия сотрудника");
        Employee testEmployee = new Employee("Тестовый Сотрудник", 1, 250);
        System.out.println("Сотрудник с зарплатой 250 существует: " +
                employeeBook.containsEmployee(testEmployee));

        System.out.println("\nПоиск сотрудника по ID");
        Employee foundEmployee = employeeBook.getEmployeeById(5);
        if (foundEmployee != null) {
            System.out.println("Найден сотрудник: " + foundEmployee);
        } else {
            System.out.println("Сотрудник не найден");
        }
    }
}