public class TimeSpan{
    private int hours, minutes, seconds;

    public TimeSpan(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
        normalize();
    }

    //геттеры
    public int getHours() {return hours;}
    public int getMinutes() {return minutes;}
    public int getSeconds() {return seconds;}

    //сеттеры
    public void setHours(int hours) {this.hours = hours; normalize();}
    public void setMinutes(int minutes) {this.minutes = minutes; normalize();}
    public void setSeconds(int seconds) {this.seconds = seconds; normalize();}

    //нормализация, т.е. перевод в секунды и обратно
    private void normalize() {
        int total = hours * 3600 + minutes * 60 + seconds;
        hours = total / 3600;
        minutes = (total % 3600) / 60;
        seconds = total % 60;
    }

    public void add(TimeSpan t) {
        hours += t.hours;
        minutes += t.minutes;
        seconds += t.seconds;
        normalize();
    }

    public void subtract(TimeSpan t) {
        hours -= t.hours;
        minutes -= t.minutes;
        seconds -= t.seconds;
        normalize();
    }

    @Override //мне снова лень каждый раз делать кастомные toString
    public String toString() {
        return String.format("%d:%02d:%02d", hours, minutes, seconds);

        // напоминалка! %d - сюда вставляется число, %02d - тоже число, но гарантированно двухзначное, даже если оно меньше 10 (а-ля 09)
    }

    public static void main(String[] args) {
        TimeSpan t1 = new TimeSpan(2, 200, 200);
        System.out.println("t1 = " + t1);

        TimeSpan t2 = new TimeSpan(0, 45, 45);
        System.out.println("t2 = " + t2);

        t1.add(t2);
        System.out.println("t1 + t2 = " + t1);

        t1.subtract(t2);
        t1.subtract(t2);
        System.out.println("t1 - t2 = " + t1);
    }
}