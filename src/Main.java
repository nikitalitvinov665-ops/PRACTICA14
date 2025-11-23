import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. СОЗДАНИЕ LINKEDLIST ===");
        LinkedList<String> countries = new LinkedList<>();
        System.out.println("Создан пустой LinkedList: " + countries);
        System.out.println("Размер: " + countries.size());
        System.out.println();


        System.out.println("=== 2. ДОБАВЛЕНИЕ ЭЛЕМЕНТОВ ===");


        countries.add("Россия");
        countries.add("Германия");
        countries.add("Франция");
        System.out.println("После добавления в конец: " + countries);


        countries.addFirst("Испания");
        System.out.println("После addFirst('Испания'): " + countries);


        countries.addLast("Италия");
        System.out.println("После addLast('Италия'): " + countries);


        countries.add(2, "Великобритания");
        System.out.println("После add(2, 'Великобритания'): " + countries);


        countries.offerFirst("Португалия");
        countries.offerLast("Греция");
        System.out.println("После offerFirst/offerLast: " + countries);
        System.out.println("Текущий размер: " + countries.size());
        System.out.println();


        System.out.println("=== 3. ПОЛУЧЕНИЕ ЭЛЕМЕНТОВ ===");
        System.out.println("Первый элемент (getFirst): " + countries.getFirst());
        System.out.println("Первый элемент (peekFirst): " + countries.peekFirst());
        System.out.println("Последний элемент (getLast): " + countries.getLast());
        System.out.println("Последний элемент (peekLast): " + countries.peekLast());
        System.out.println("Элемент по индексу 3: " + countries.get(3));
        System.out.println();


        System.out.println("=== 4. ПОИСК ЭЛЕМЕНТОВ ===");
        System.out.println("Содержит 'Россия': " + countries.contains("Россия"));
        System.out.println("Содержит 'США': " + countries.contains("США"));
        System.out.println("Индекс 'Франция': " + countries.indexOf("Франция"));
        System.out.println("Последний индекс 'Италия': " + countries.lastIndexOf("Италия"));
        System.out.println();


        System.out.println("=== 5. УДАЛЕНИЕ ЭЛЕМЕНТОВ ===");
        System.out.println("До удалений: " + countries);


        String removedFirst = countries.removeFirst();
        System.out.println("Удален первый элемент: " + removedFirst);
        System.out.println("После removeFirst: " + countries);


        String removedLast = countries.removeLast();
        System.out.println("Удален последний элемент: " + removedLast);
        System.out.println("После removeLast: " + countries);


        String removedByIndex = countries.remove(1);
        System.out.println("Удален элемент с индексом 1: " + removedByIndex);
        System.out.println("После remove(1): " + countries);


        boolean removedGermany = countries.remove("Германия");
        System.out.println("Удален 'Германия': " + removedGermany);
        System.out.println("После remove('Германия'): " + countries);


        String polledFirst = countries.pollFirst();
        System.out.println("PollFirst: " + polledFirst);
        String polledLast = countries.pollLast();
        System.out.println("PollLast: " + polledLast);
        System.out.println("После pollFirst/pollLast: " + countries);
        System.out.println();


        System.out.println("=== 6. ОБНОВЛЕНИЕ ЭЛЕМЕНТОВ ===");
        countries.clear();
        countries.add("Россия");
        countries.add("Германия");
        countries.add("Франция");
        countries.add("Италия");
        System.out.println("Восстановленный список: " + countries);

        countries.set(1, "Испания");
        System.out.println("После set(1, 'Испания'): " + countries);
        System.out.println();


        System.out.println("=== 7. ИТЕРАЦИЯ ПО СПИСКУ ===");


        System.out.println("Обычный for-loop:");
        for (int i = 0; i < countries.size(); i++) {
            System.out.println("Индекс " + i + ": " + countries.get(i));
        }


        System.out.println("\nFor-each loop:");
        for (String country : countries) {
            System.out.println(country);
        }


        System.out.println("\nС помощью Iterator:");
        Iterator<String> iterator = countries.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }


        System.out.println("\nС помощью ListIterator (в обратном порядке):");
        ListIterator<String> listIterator = countries.listIterator(countries.size());
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }
        System.out.println();


        System.out.println("=== 8. ПРЕОБРАЗОВАНИЕ В МАССИВ ===");
        Object[] countriesArray = countries.toArray();
        System.out.println("Массив объектов:");
        for (Object country : countriesArray) {
            System.out.println(country);
        }

        String[] countriesStringArray = countries.toArray(new String[0]);
        System.out.println("Массив строк:");
        for (String country : countriesStringArray) {
            System.out.println(country);
        }
        System.out.println();


        System.out.println("=== 9. РАБОТА С ПУСТОЙ КОЛЛЕКЦИЕЙ ===");
        LinkedList<String> emptyList = new LinkedList<>();
        System.out.println("Пустой список: " + emptyList);
        System.out.println("PeekFirst на пустом списке: " + emptyList.peekFirst());
        System.out.println("PeekLast на пустом списке: " + emptyList.peekLast());
        System.out.println("PollFirst на пустом списке: " + emptyList.pollFirst());
        System.out.println("PollLast на пустом списке: " + emptyList.pollLast());
        System.out.println();


        System.out.println("=== 10. ДЕМОНСТРАЦИЯ ПРОИЗВОДИТЕЛЬНОСТИ ===");
        LinkedList<Integer> numbers = new LinkedList<>();


        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            numbers.addFirst(i); // Быстро для LinkedList
        }
        long endTime = System.nanoTime();
        System.out.println("Время добавления 1000 элементов в начало: " + (endTime - startTime) + " наносекунд");

        numbers.clear();

        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            numbers.add(i); // Добавление в конец тоже быстро
        }
        endTime = System.nanoTime();
        System.out.println("Время добавления 1000 элементов в конец: " + (endTime - startTime) + " наносекунд");


        startTime = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            numbers.get(i);
        }
        endTime = System.nanoTime();
        System.out.println("Время доступа к 100 элементам по индексу: " + (endTime - startTime) + " наносекунд");


        startTime = System.nanoTime();
        for (int num : numbers) {

        }
        endTime = System.nanoTime();
        System.out.println("Время итерации по 1000 элементам: " + (endTime - startTime) + " наносекунд");
    }
}