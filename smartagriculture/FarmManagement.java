package smartagriculture;
public class FarmManagement{
    public static void main(String[]args){
        crop[] crops={
            new rice(1.0),
            new wheat(1.0),
            new maize(1.0)
        };
        
        for(crop crop: crops){
            crop.displayCropInfo();
            System.out.println("Estimated Yield: "+crop.calculateYield()+"tons");
            System.out.println("Water Requirement: "+crop.calculateWaterRequirement()+"Liters");
            
            if(crop instanceof transportable){
                transportable transport=(transportable) crop;
                System.out.println("Transport Method: "+transport.getTransportMethod());
                System.out.println("Transport Cost: Rs: "+transport.calculateTransportCost());
            }
            System.out.println("-------------------------");
        }
    }
}