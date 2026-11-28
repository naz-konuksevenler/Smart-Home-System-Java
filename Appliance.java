
package akıllıevsistemleri;


public abstract class Appliance {
    
    private String name; 
    private int powerRating;
    
    public Appliance(String name, int powerRating){
        this.name = name;
        this.powerRating = powerRating;
    }
    
    public void showEnergyInfo(){
        System.out.println(name+ " tüketimi: " + powerRating);
    }
    
    public abstract void turnOn();
    
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getPowerRating(){
        return powerRating;
    }
    public void setPowerRating(int powerRating){
        this.powerRating = powerRating;
    }
}
