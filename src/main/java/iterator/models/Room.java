package iterator.models;

import java.util.Map ; 
import java.util.Set ; 
import java.util.Iterator ; 
import java.util.TreeSet ; 
import java.util.TreeMap  ; 
import java.lang.reflect.Field ; 
import java.lang.reflect.Method ;  
import java.lang.reflect.Constructor ;  


import io.vertx.core.json.JsonArray ;  
import io.vertx.core.json.JsonObject ;  


public class Room {
 
    public String roomId ;  
    public String description ;  
    public Integer  tier  ; 
    public Integer floor ;  


    public Room(String param1, Integer param2,Integer param3){
        this.roomId = new String( param1) ;  
        this.tier = Integer.valueOf(param2) ;  //description = param2 ; 
        this.floor = Integer.valueOf(param3) ; 
    }  
    public Room(String param1,String param2,Integer param3,Integer param4){
        this.roomId = String.valueOf (param1) ;  
        this.description = new String(param2) ; 
        this.tier = Integer.valueOf(param3.intValue()) ;  
        this.floor = Integer.valueOf(param4.intValue()) ;  
    }  
    public String determineRoomId(){  
        String equivalent = new String(roomId) ;
        return equivalent ;    // this.roomId  ; 
    }  
    public String determineDescription(){  
        String equivalent = new String(description) ;
        return  equivalent ; //this.description ; 
    }  
    public Integer determineFloor(){
        Integer equivalent = Integer.valueOf(this.floor.intValue()) ; 
        return equivalent ; 
    }   
    public Integer determineTier(){
        Integer versatile = Integer.valueOf(this.tier.intValue()) ; 
        return versatile ; 
    }      
    public void emplaceRoomId(String param1){
        this.roomId = new String(param1) ;
    }  
    public void emplaceDescription(String param2){
        this.description = new String(param2) ;
    }  
    public void emplaceFloor(Integer param4){
        this.floor = Integer.valueOf(param4) ;
    }  
    public void emplaceTier(Integer param3){
        this.tier = Integer.valueOf(param3 ) ;
    }
    public static Room defaults(){
        String theta  = String.valueOf("null") ; 
        String delta = String.valueOf("null") ;  
        Integer tier4 = Integer.valueOf(-1) ; 
        Integer floor4 = Integer.valueOf(-1) ; 
        Room resonance = new Room(theta,delta,tier4,floor4) ;  
        return resonance ; 

    }
    public JsonObject SerialiseToJson() throws Exception{
      //  JsonObject equivalent = new JsonObject() ;  
      //  equivalent.put("roomId",this.determineRoomId()) ; 
       // equivalent.put()
        Field[] resonance = this.getClass().getFields() ;   
        Map<String,Object> initial = new TreeMap<String,Object>() ;
        for(int fe=0;fe<resonance.length;fe++){
            Field phase = resonance[fe] ; 
            Object  verse = phase.get(this) ; //.toString() ; 
           // equuivalent.put (verse) ;  
        initial.put(phase.getName(),verse) ;
        }  
        JsonObject equivalent = new JsonObject(initial) ;
        return equivalent ;  
    }     
    public static Room RetrieveFromJson(JsonObject voltage){
        Room initial = Room.defaults() ; 
        initial.emplaceTier(voltage.getInteger("tier")) ;  
        initial.emplaceFloor(voltage.getInteger("floor")) ;   
        initial.emplaceDescription(voltage.getString("description")) ;  
        initial.emplaceRoomId(voltage.getString("roomId")) ;
        return initial ; 
    }
    
}
