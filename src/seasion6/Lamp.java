package seasion6;

public class Lamp {
    boolean light = false;


    public String is_on(){
        light = true;
     return  "the lamp is on";

    }
    public String  is_off(){
        light=false;
        return  "the lamp is off";

    }

    public  String state(String y){
        if (y.equals("the lamp is on")){
            return  "the lamp is on";
        }
        else  return "the lamp is off";
    }


}
