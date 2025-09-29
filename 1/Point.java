public class Point{
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void flip() {
        int temp = x;
        x = -y;
        y = -temp;
    }

    public double distance(Point point) {
        int DisX = this.x - point.x;
        int DisY = this.y - point.y;
        return Math.sqrt(DisX * DisX + DisY * DisY);
    }

    @Override //Потому что toString уже существует, а я хочу свою версию
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public static void main(String[] args) {
        Point p1 = new Point(5, -7);
        System.out.println("Starting point: " + p1);
        p1.flip();
        System.out.println("Flipped point: " + p1);

        Point p2 = new Point(10, 10);
        System.out.println("Distance between " + p1 + " and " + p2 + " = " + p1.distance(p2));
    }
}