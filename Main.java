import java.util.*;
import club.model.*;
class Main{
    int id;
    String name;
    String subscription_type;
    int fees;
    void getcreated(){

        id="FC001";
        name="asha";
        months=24;

        if(membership="basic"){
            return 1000;
        } 
        else{
            return 2500;
        }
        void froozendays(){
            if(days<30){
                System.out.println("limit exceed:only 10 days is left");
            }
            else{
                System.out.println(days);
            }
        }
        void subscription(){
            System.out.println(type);
        } 
        void days(){
            System.out.println(days);
        }
    }
    public static void main(String[] args) {
        System.out.println("created"+id+name+months,fees);
        System.out.println("created",id,name,months,fees);
        System.out.println("created",id,name,months,fees);
        System.out.println("created",id,name,months,fees);
    }
}