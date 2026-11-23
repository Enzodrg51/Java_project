package Academic;

public enum Grade {

    A1(4.00, true),
    A2(3.60, true),
    B1(3.20, true),
    B2(3.00, true),
    B3(2.80, true),
    C1(2.60, true),
    C2(2.40, true),
    C3(2.00, true),
    D1(1.60, true),
    F(0.00, false),
    NG(0.00, false);

    private final double points;
    private final boolean pass;

    Grade(double points, boolean pass) {
        this.points = points;
        this.pass = pass;
    }

    public double getPoints(){     
        return points;
    }

    public boolean isPass(){
        return pass;
    }

    public static Grade fromString(String text){
        if (text == null){
            throw new IllegalArgumentException("Grade is null !");
            }
        try {
            return Grade.valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Unknow grade :" + text);

        }
    }
}
