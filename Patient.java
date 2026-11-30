import java.util.ArrayList;
/**
 * Write a description of class Patient here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Patient
{
    private String name;
    private String doctorName;
    private ArrayList<Double> temperatures;
    public Patient()
    {
        name = "Raf";
        doctorName = "Joe";
        temperatures = new ArrayList<>();
    }
    public boolean hasDoctor(){
        if (name == this.name){
          return true;  
        }else{
            return false;
        }
    }
    public void addTemperature(double t){
        if (t>=45 || t<=25){
            System.out.println("Invalid temperature");
        }else{
            temperatures.add(t);
        }
    }
    public void printFeverAlert(){
        for(Double t : temperatures){
            if(t>37.5){
                System.out.println("Fever alert:" + t);
            }
        }
    }
}