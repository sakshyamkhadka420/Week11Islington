package smartagriculture;
public class rice extends crop implements transportable{
    public rice(double landArea){
        super("Rice", "Monsoon", landArea);
    }
    
    @Override
    public double calculateYield(){
        return landArea * 4.5;
    }
    
    @Override
    public double calculateWaterRequirement(){
        return landArea * 12000;
    }
    
    @Override
    public double calculateTransportCost(){
        return landArea * 500;
    }
    
    @Override
    public String getTransportMethod(){
        return "Tractor or Ox-cart";
    }
}