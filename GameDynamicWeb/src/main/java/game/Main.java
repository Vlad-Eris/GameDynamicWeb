package game;

public class Main {
    public static void main(String[] args) {
        Board board = new Board(100, 100);

        board.addHouse(new House(10, 10, 10, 10, "Concrete", "Simple"));
        board.addHouse(new House(30, 30, 15, 15, "Bamboo", "Sloped"));

        Human human1 = new Human(25, 2, 2, "Strength");
        Human human2 = new Human(30, 2, 2, "Speed");
        board.addCharacter(human1);
        board.addCharacter(human2);

        Group group = new Group();
        group.addCharacter(human1);
        group.addCharacter(human2);
        board.addGroup(group);

        System.out.println("Moving human1 to (5,5): " + board.moveCharacter(human1, 5, 5));
        System.out.println("Moving human2 to (10, 10): " + board.moveCharacter(human2, 10, 10)); // Invalid, house there

        System.out.println("Moving group to (20,20): " + board.moveGroup(group, 20, 20));

        board.render();
    }
}