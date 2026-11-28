
package akıllıevsistemleri;


public class SmartCamera extends Appliance implements Connectable{
    
    private boolean isRecording;
    
    public SmartCamera(String name, int powerRating){
        super(name, powerRating);
        this.isRecording = false;
    }
    
    @Override
    public void turnOn(){
        this.isRecording = true;
        System.out.println(getName() + " açıldı ve kayda bailadı!");
    }
    
    @Override
    public void connectToWifi(String networkName){
        System.out.println(getName() + " cihazı " + networkName + " ağına bağlandı!" );
    }
    public boolean isRecording(){
        return isRecording;
    }
    public void setRecording(boolean isRecording){
        this.isRecording = isRecording;
    }
}
