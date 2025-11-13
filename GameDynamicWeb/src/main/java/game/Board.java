package game;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int width, length;
    private List<House> houses = new ArrayList<>();
    private List<Character> characters = new ArrayList<>();
    private List<Group> groups = new ArrayList<>();

    public Board(int width, int length) {
        this.width = width;
        this.length = length;
    }

    public void addHouse(House house) {
        houses.add(house);
    }

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public void addGroup(Group group) {
        groups.add(group);
    }

    public boolean isPositionFree(int x, int y, int width, int length) {
        if (x < 0 || y < 0 || x + width > this.width || y + length > this.length) {
            return false;
        }

        for (House house : houses) {
            if (house.occupies(x, y, width, length)) {
                return false;
            }
        }

        for (Character c : characters) {
            if (!(c.getX() == x && c.getY() == y) && boxesOverlap(x, y, width, length, c.getX(), c.getY(), c.getWidth(), c.getLength())) {
                return false;
            }
        }

        for (Group g : groups) {
            for (Character member : g.getMembers()) {
                if (boxesOverlap(x, y, width, length, member.getX(), member.getY(), member.getWidth(), member.getLength())) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean boxesOverlap(int x1, int y1, int w1, int l1, int x2, int y2, int w2, int l2) {
        return !(x1 + w1 <= x2 || x2 + w2 <= x1 || y1 + l1 <= y2 || y2 + l2 <= y1);
    }

    public boolean moveCharacter(Character c, int x, int y) {
        if (c.moveTo(x, y, this)) {
            return true;
        } else {
            System.out.println("Move invalid: zone occupied or out of bounds.");
            return false;
        }
    }

    public boolean moveGroup(Group g, int x, int y) {
        if (g.moveTo(x, y, this)) {
            return true;
        } else {
            System.out.println("Move invalid: zone occupied or out of bounds.");
            return false;
        }
    }

    public void render() {
        System.out.println("Board status:");
        for (House h : houses) {
            System.out.println(h.describe());
        }
        for (Character c : characters) {
            System.out.println(c.describe());
        }
        for (Group g : groups) {
            System.out.println(g.describe());
        }
    }
}