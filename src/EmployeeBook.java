public class EmployeeBook {
    private final Employee[] employees;
    private int size;

    public EmployeeBook(int capacity) {
        this.employees = new Employee[capacity];
        this.size = 0;
    }

    public EmployeeBook() {
        this(10);
    }

    // 1- Получить список всех сотрудников
    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    // 2- Подсчитать среднее значение зарплат
    public double calculateAverageSalary() {
        if (size == 0) return 0;
        int sum = 0;
        int count = 0;
        for (int i = 0; i < employees.length && employees[i] != null; i++) {
            sum += employees[i].getSalary();
            count++;
        }
        return (double) sum / count;
    }

    // 3- Вывести значения налогов
    public void calculateTaxes(String taxType) {
        System.out.println("Расчет налогов (" + taxType + "):");
        for (Employee employee : employees) {
            if (employee != null) {
                double tax = calculateTaxForEmployee(employee, taxType);
                System.out.println(employee.getFullName() + ": зарплата " +
                        employee.getSalary() + ", налог " + tax);
            }
        }
    }

    private double calculateTaxForEmployee(Employee employee, String taxType) {
        int salary = employee.getSalary();

        switch (taxType.toUpperCase()) {
            case "PROPORTIONAL":
                return salary * 0.13;

            case "PROGRESSIVE":
                if (salary <= 150) {
                    return salary * 0.13;
                } else if (salary <= 350) {
                    return salary * 0.17;
                } else {
                    return salary * 0.21;
                }

            default:
                return salary * 0.13;
        }
    }

    // 4- Проиндексировать зарплату отдела
    public void indexDepartmentSalary(int department, double percentage) {
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                int currentSalary = employee.getSalary();
                int newSalary = (int) (currentSalary * (1 + percentage / 100));
                employee.setSalary(newSalary);
            } else {
                continue; // пропускаем сотрудников, зарплата которых не меняется
            }
        }
    }

    // 5- Найти первого сотрудника отдела с зарплатой больше указанной
    public void findFirstEmployeeInDepartmentWithSalary(int department, int minSalary) {
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee != null &&
                    employee.getDepartment() == department &&
                    employee.getSalary() > minSalary) {
                System.out.print("Порядковый номер: " + i + ", ");
                employee.printShortInfo();
                break;
            }
        }
    }

    // 6- Найти первых N сотрудников с зарплатой меньше указанной
    public void findEmployeesWithSalaryLessThan(int wage, int employeeNumber) {
        int count = 0;
        int index = 0;

        while (index < employees.length && count < employeeNumber) {
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                count++;
            }
            index++;

            if (count >= employeeNumber) {
                break;
            }
        }
    }

    // 7- Проверить наличие сотрудника по зарплате
    public boolean containsEmployee(Employee targetEmployee) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(targetEmployee)) {
                return true;
            }
        }
        return false;
    }

    // 8- Добавить сотрудника
    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                size++;
                return true;
            }
        }
        return false;
    }

    // 9- Получить сотрудника по ID
    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public int getSize() {
        return size;
    }
}

