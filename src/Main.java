// Main.java
public class Main {

    // Массив для хранения сотрудников (максимум 10)
    private static Employee[] employees = new Employee[10];

    public static void main(String[] args) {
        // Заполним массив тестовыми данными
        employees[0] = new Employee("Иван Иванов", 1, 70_000);
        employees[1] = new Employee("Петр Петров", 2, 80_000);
        employees[2] = new Employee("Сидор Сидоров", 3, 65_000);
        employees[3] = new Employee("Мария Смирнова", 1, 90_000);
        employees[4] = new Employee("Анна Попова", 4, 75_000);
        employees[5] = new Employee("Дмитрий Козлов", 5, 100_000);
        employees[6] = new Employee("Елена Васильева", 2, 82_000);
        employees[7] = new Employee("Алексей Морозов", 3, 60_000);
        // Остальные — null

        // Вызов всех методов
        printAllEmployees();
        System.out.println("Сумма затрат на ЗП: " + getTotalSalary());
        System.out.println("Сотрудник с минимальной ЗП: " + findEmployeeWithMinSalary());
        System.out.println("Сотрудник с максимальной ЗП: " + findEmployeeWithMaxSalary());
        System.out.println("Средняя ЗП: " + getAverageSalary());
        printAllFullNames();
    }

    // a) Вывести всех сотрудников
    public static void printAllEmployees() {
        System.out.println("\n--- Список всех сотрудников ---");
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    // b) Сумма затрат на ЗП
    public static int getTotalSalary() {
        int total = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                total += emp.getSalary();
            }
        }
        return total;
    }

    // c) Сотрудник с минимальной ЗП
    public static Employee findEmployeeWithMinSalary() {
        Employee result = null;
        for (Employee emp : employees) {
            if (emp != null && (result == null || emp.getSalary() < result.getSalary())) {
                result = emp;
            }
        }
        return result;
    }

    // d) Сотрудник с максимальной ЗП
    public static Employee findEmployeeWithMaxSalary() {
        Employee result = null;
        for (Employee emp : employees) {
            if (emp != null && (result == null || emp.getSalary() > result.getSalary())) {
                result = emp;
            }
        }
        return result;
    }

    // e) Средняя ЗП
    public static double getAverageSalary() {
        int count = 0;
        int total = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                total += emp.getSalary();
                count++;
            }
        }
        return count == 0 ? 0 : (double) total / count;
    }

    // f) Вывести ФИО всех сотрудников
    public static void printAllFullNames() {
        System.out.println("\n--- ФИО всех сотрудников ---");
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp.getFullName());
            }
        }
    }
}