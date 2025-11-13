package game;

public abstract class Character {
    protected int x, y;
    protected int age;
    protected int width, length;
    protected String abilities;

    public Character(int age, int width, int length, String abilities) {
        this.x = 0;
        this.y = 0;
        this.age = age;
        this.width = width;
        this.length = length;
        this.abilities = abilities;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getLength() { return length; }
    
    public boolean moveTo(int x, int y, Board board) {
        if (board.isPositionFree(x, y, width, length)) {
            this.x = x;
            this.y = y;
            return true;
        }
        return false;
    }

    public String describe() {
        return this.getClass().getSimpleName() + " at (" + x + "," + y + "), size: " + width + "x" + length + ", age: " + age;
    }
}
