public class Main {
    public static void main(String[] args) {
        Point a = new Point(0, 0);
        Point b = new Point(2, 2);
        Line line = new Line(a, b);
        
        System.out.println(line);

        Point c = new Point(3, 3);
        Point d = new Point(1, 2);

        System.out.println("NA PRYAMOY LEE TOCHKA " + c + "? - " + line.isCollinearLine(c));
        System.out.println("NA PRYAMOY LEE TOCHKA " + d + "? - " + line.isCollinearLine(d));
    }
}