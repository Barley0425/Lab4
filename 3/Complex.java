public class Complex {
    private int real; // типа действительная часть
    private int imag; // а это мнимая

    public Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    // (a + bi) + (c + di) = (a + c) + (b + d)i
    public Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imag + other.imag);
    }

    // (a + bi) * (c + di) = (ac - bd) + (ad + bc)i
    public Complex mult(Complex other) {
        int re = this.real * other.real - this.imag * other.imag;
        int im = this.real * other.imag + this.imag * other.real;
        return new Complex(re, im);
    }

    @Override //toString уже есть, а я поверх него затюнингованную версию налепил
    public String toString() {
        if (imag >= 0) {
            return real + " + " + imag + "i";
        } else {
            return real + " - " + (-imag) + "i";
        }
    }


    public static void main(String[] args) {
        Complex x = new Complex(4, 5);
        Complex y = new Complex(9, 6);

        Complex sum = x.add(y);
        Complex mul = x.mult(y);

        System.out.println("PERVOE : " + x);
        System.out.println("VTOROE : " + y);
        System.out.println("SUMMA : " + sum);
        System.out.println("PROIZVEDEINE : " + mul);
    }
}