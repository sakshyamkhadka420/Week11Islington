package shapecalculationsystem;
public abstract class shape
{
    public abstract double calculatearea();
    public abstract double calculateperimeter();
    
    public void displayshapeinfo(){
        System.out.println("This is a shape object.");
    }
}