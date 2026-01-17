package smartagriculture;
public abstract class crop{
    protected String cropName;
    protected String season;
    protected double landArea;
    
    public crop(String cropName, String season, double landArea){
        this.cropName=cropName;
        this.season=season;
        this.landArea=landArea;
    }
    
    public abstract double calculateYield();
    public abstract double calculateWaterRequirement();
    
    public void displayCropInfo(){
        System.out.println("Crop: "+cropName);
        System.out.println("Season: "+season);
        System.out.println("Land Area: "+landArea+ "hectares");
    }
}