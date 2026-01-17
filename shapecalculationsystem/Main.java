package shapecalculationsystem;
public class Main{
    public static void main(String[]args){
        shape[] shapes=new shape[2];
        shapes[0]=new rectangle(5,3);
        shapes[1]=new circle(4);
        
        for(shape shape: shapes){
            shape.displayshapeinfo();
            System.out.println("Area: "+shape.calculatearea());
            System.out.println("Perimeter: "+shape.calculateperimeter());
            
            if (shape instanceof drawable){
                ((drawable) shape).draw();
            }
            System.out.println("-------------------");
        }
    }
}