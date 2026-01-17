package smartagriculture;
public class wheat extends crop implements transportable{
    public wheat(double landArea){
        super("Wheat", "Winter", landArea);
    }
    
    @Override
    public double calculateYield(){
        return landArea * 3.0;
    }
    
    @Override
    public double calculateWaterRequirement(){
        return landArea * 6000;
    }
    
    @Override
    public double calculateTransportCost(){
        return landArea * 400;
    }
    
    @Override
    public String getTransportMethod(){
        return "Jeep or Tractor";
    }
}