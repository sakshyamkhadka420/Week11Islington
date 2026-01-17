package shapecalculationsystem;

public class circle extends shape implements drawable{
    private double radius;
    
    public circle(double radius){
        this.radius=radius;
    }
    
    @Override
    public double calculatearea(){
        return Math.PI * radius * radius;
    }
    
    @Override
    public double calculateperimeter(){
        return 2 * Math.PI*radius;
    }
    
    @Override
    public void draw(){
        System.out.println("Drawing a circle... ");
    }
}