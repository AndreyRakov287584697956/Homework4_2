import java.util.ArrayList;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

class PurchaseListClass{
    ArrayList<String> purchaseList = new ArrayList<>();

    public void add(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Что хотите добавить? ");
        purchaseList.add(scanner.nextLine());
        System.out.println("Элемент добавлен!");
    }
    public void add(String product){
        purchaseList.add(product);
        System.out.println("Элемент добавлен!");
    }
    public void delete(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Под каким названием вы хотите удалить элемент? ");
        purchaseList.remove(scanner.nextLine());
        System.out.println("Элемент удалён!");
    }
    public void delete(String product){
        purchaseList.remove(product);
        System.out.println("Элемент удалён!");
    }
    public void search(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Что хотите найти?" );
        String inputResult = scanner.nextLine();
        boolean exists = purchaseList.contains(inputResult);
        int index = purchaseList.indexOf(inputResult);
        if (exists){
            System.out.printf("Найден продукт '%s', его индекс - %d", inputResult, index);
            System.out.println();
        }
        else{
            System.out.printf("Продукт '%s' не найден!", inputResult);
        }
    }
    public void search(String product){
        boolean exists = purchaseList.contains(product);
        int index = purchaseList.indexOf(product);
        if (exists){
            System.out.printf("Найден продукт '%s', его индекс - %d", product, index);
            System.out.println();
        }
        else{
            System.out.printf("Продукт '%s' не найден!", product);
        }
    }
    public void printAllElements(){
        System.out.println("Список покупок: ");
        System.out.println(purchaseList);
    }
}
class TaskListClass{
    Map<String, Integer> taskList = new HashMap<>();

    public void add() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Какую задачу добавить? ");
        String taskInput = scanner.nextLine();
        System.out.println("С каким приоритетом? ");
        int priorityInput = scanner.nextInt();
        taskList.put(taskInput, priorityInput);
        System.out.println("Задача добавлена!");
    }

    public void add(String task, int priority) {
        taskList.put(task, priority);
        System.out.println("Задача добавлена!");
    }

    public void delete() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Под каким названием вы хотите удалить задачу? ");
        taskList.remove(scanner.nextLine());
    }

    public void delete(String task) {
        taskList.remove(task);
        System.out.println("Задача удалена!");
    }

    public Map<String, Integer> sort() {
        Map<String, Integer> sortedMap = taskList.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        taskList.clear();
        taskList.putAll(sortedMap);
        return taskList;
    }
}
class Class1{
    public List<Integer> sortList(List<Integer> a){
        List<Integer> noDuplicateList = a
        .stream().distinct().collect(Collectors.toList());
        Collections.sort(noDuplicateList);
        return noDuplicateList;
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        PurchaseListClass purchaseListClass = new PurchaseListClass();
        purchaseListClass.add("Кофе");
        purchaseListClass.add("Молоко");
        purchaseListClass.add("Чай");
        purchaseListClass.add("Яйца");
        purchaseListClass.add("Сок");
        purchaseListClass.add();
        purchaseListClass.delete("Кофе");
        purchaseListClass.delete("Чай");
        purchaseListClass.delete();
        purchaseListClass.printAllElements();
        purchaseListClass.search("Яйца");
        purchaseListClass.search();

        System.out.println();
        System.out.println("Задание 2");
        TaskListClass taskListClass = new TaskListClass();
        taskListClass.add("Убраться в комнате", 1);
        taskListClass.add("Убраться в зале", 2);
        taskListClass.add("Сделать уроки", 3);
        taskListClass.add();
        System.out.println("Список задач: ");
        System.out.println(taskListClass.taskList);
        taskListClass.delete("Убраться в зале");
        taskListClass.delete();
        System.out.println("Список задач после удаления: ");
        System.out.println(taskListClass.taskList);
        taskListClass.sort();
        System.out.println("Список задач после сортировки: ");
        System.out.println(taskListClass.taskList);

        System.out.println();
        System.out.println("Задание 3");
        Class1 class1 = new Class1();
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(6);
        list.add(90);
        list.add(6);
        list.add(7);
        list.add(7);
        list.add(8);
        list.add(510);
        list.add(110);
        System.out.println("Отсортированный список: ");
        System.out.println(class1.sortList(list));
    }
}