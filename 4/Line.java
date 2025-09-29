public class Line {
    private final Point p1;
    private final Point p2;

    public Line(Point p1, Point p2) {
        if (p1.getX() == p2.getX() && p1.getY() == p2.getY()) {
            throw new IllegalArgumentException("TOCHKI NE DOLZHNY SOVPADAT'");
        }
        this.p1 = p1;
        this.p2 = p2;
    }

    public Point getP1() { return p1; }
    public Point getP2() { return p2; }

    @Override
    public String toString() {
        return "Line[" + p1 + " - " + p2 + "]";
    }

    public boolean isCollinearLine(Point p) {
        if (p == null) return false;
        // (x2-x1)(y-y1) == (y2-y1)(x-x1)
        int dx1 = p2.getX() - p1.getX();
        int dy1 = p2.getY() - p1.getY();
        int dx2 = p.getX() - p1.getX();
        int dy2 = p.getY() - p1.getY();

        return dx1 * dy2 == dy1 * dx2;
    }
}