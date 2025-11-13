package game;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private List<Character> members = new ArrayList<>();

    public void addCharacter(Character c) {
        members.add(c);
    }

    public List<Character> getMembers() {
        return members;
    }

    public boolean moveTo(int x, int y, Board board) {
        int totalWidth = 0;
        int maxLength = 0;
        for (Character c : members) {
            totalWidth += c.getWidth();
            maxLength = Math.max(maxLength, c.getLength());
        }

        if (board.isPositionFree(x, y, totalWidth, maxLength)) {
            int currentX = x;
            for (Character c : members) {
                c.moveTo(currentX, y, board);
                currentX += c.getWidth();
            }
            return true;
        }
        return false;
    }

    public String describe() {
        StringBuilder sb = new StringBuilder("Group with " + members.size() + " members:\n");
        for (Character c : members) {
            sb.append("  - ").append(c.describe()).append("\n");
        }
        return sb.toString();
    }
}