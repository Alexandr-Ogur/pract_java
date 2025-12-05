package lab2.Task4;
public class Circle {
    private double x;
    private double y;
    private double R;
    private double pi = 3.1415926535;

    public Circle(double x, double y, double R){
        this.x = x;
        this.y = y;
        this.R = R;
    }
    public double square(){
        return pi * R * R;
    }
    public double length(){
        return 2 * pi * R;
    }
    public void move(double x, double y){
        this.x += x;
        this.y += y;
    }
    public void changeXY(double x, double y){
        this.x = x;
        this.y = y;
    }
    public double getR(){
        return R;
    }
    public double getX(){
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean compareCircle(Circle circle2){
        if (R == circle2.getR()) {
            return true;
        }
        else{
            return false;
        }
    }
}
