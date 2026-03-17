public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Война и мир", 1869, "Лев Толстой", 1300);
        Book book2 = new Book("Мастер и Маргарита", 1967, "Михаил Булгаков", 480);
        Book book3 = new Book("Колобок", 1973, "Народ", 24);

        System.out.println("Книга 1: " + book1.title);
        System.out.println("Большая ли? " + book1.isBig());
        System.out.println("Содержит слово 'мир'? " + book1.matches("мир"));
        System.out.println("Оценочная цена: " + book1.estimatePrice() + " руб.");
        System.out.println();
        System.out.println("Книга 2: " + book2.title);
        System.out.println("Большая ли? " + book2.isBig());
        System.out.println("Содержит слово 'Михаил'? " + book2.matches("Михаил"));
        System.out.println("Оценочная цена: " + book2.estimatePrice() + " руб.");
        System.out.println();
        System.out.println("Книга 3: " + book3.title);
        System.out.println("Большая ли? " + book3.isBig());
        System.out.println("Содержит слово 'Народ'? " + book3.matches("Народ"));
        System.out.println("Оценочная цена: " + book3.estimatePrice() + " руб.");
    }
}
