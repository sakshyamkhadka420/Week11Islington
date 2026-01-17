package shapecalculationsystem;
public class rectangle extends shape implements drawable{
    private double length;
    private double width;
    
    public rectangle(double length, double width){
        this.length=length;
        this.width=width;
    }
    
    @Override
    public double calculatearea(){
        return length*width;
    }
    
    @Override
    public double calculateperimeter(){
        return 2*(length+width);
    }
    
    @Override
    public void draw(){
        System.out.println("Drawing a rectangle.. ");
    }
}
