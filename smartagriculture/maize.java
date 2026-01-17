package smartagriculture;
public class maize extends crop implements transportable{
    public maize(double landArea){
        super("Maize", "Spring/Summer", landArea);
    }
    
    @Override
    public double calculateYield(){
        return landArea * 2.5;
    }
    
    @Override
    public double calculateWaterRequirement(){
        return landArea * 3000;
    }
    
    @Override
    public double calculateTransportCost(){
        return landArea * 350;
    }
    
    @Override
    public String getTransportMethod(){
        return "Portor or small vehicle";
    }
}