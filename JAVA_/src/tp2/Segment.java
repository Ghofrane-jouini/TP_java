class Point {
    private int abs;
    private int ord;
    private String nom;

    public Point() {
        this.abs = 0;
        this.ord = 0;
        this.nom = "O";
    }

    public Point(String nom, int abs, int ord) {
        this.nom = nom;
        this.abs = abs;
        this.ord = ord;
    }

    public void affiche() {
        System.out.println(nom + " (" + abs + ", " + ord + ")");
    }

    public double distance(Point p) {
        return Math.sqrt(Math.pow(this.abs - p.abs, 2) + Math.pow(this.ord - p.ord, 2));
    }

    public int getAbs() {
        return abs;
    }

    public int getOrd() {
        return ord;
    }

    public String getNom() {
        return nom;
    }

    public void setAbs(int abs) {
        this.abs = abs;
    }

    public void setOrd(int ord) {
        this.ord = ord;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}

public class Segment {
    private Point extr1;
    private Point extr2;

    public Segment() {
        this.extr1 = new Point("A", 0, 0);
        this.extr2 = new Point("B", 1, 0);
    }

    public Segment(Point p1, Point p2) {
        this.extr1 = p1;
        this.extr2 = p2;
    }

    public String toString() {
        return "[" + extr1.getNom() + " (" + extr1.getAbs() + "," + extr1.getOrd() + ") "
                   + extr2.getNom() + " (" + extr2.getAbs() + "," + extr2.getOrd() + ")]";
    }

    public double longueur() {
        return extr1.distance(extr2);
    }

    public boolean appartient(Point p) {
        double d1 = p.distance(extr1);
        double d2 = p.distance(extr2);
        double d = extr1.distance(extr2);
        return Math.abs((d1 + d2) - d) < 1e-6;
    }

    public void translaterSeg(int a, int b) {
        extr1.setAbs(extr1.getAbs() + a);
        extr1.setOrd(extr1.getOrd() + b);
        extr2.setAbs(extr2.getAbs() + a);
        extr2.setOrd(extr2.getOrd() + b);
    }
}

class TestSegment {
    public static void main(String[] args) {
        Point p1 = new Point("A", 0, 0);
        Point p2 = new Point("B", 3, 4);

        p1.affiche();
        p2.affiche();

        System.out.println("Distance entre A et B = " + p1.distance(p2));

        Segment s1 = new Segment(p1, p2);
        System.out.println("Segment : " + s1);
        System.out.println("Longueur du segment = " + s1.longueur());

        Point p3 = new Point("C", 1, 1);
        System.out.println("C appartient au segment ? " + s1.appartient(p3));

        Point p4 = new Point("D", 1, 2);
        System.out.println("D appartient au segment ? " + s1.appartient(p4));

        System.out.println("Segment avant translation : " + s1);
        s1.translaterSeg(2, 2);
        System.out.println("Segment après translation : " + s1);
    }
}
