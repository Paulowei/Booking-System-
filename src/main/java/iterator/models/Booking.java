package iterator.models;

import java.lang. reflect.Field ; 
import java.util.Map ; 
import java.util.Set ; 
import java.util.Iterator ; 
import java.util.TreeMap ;  
import io.vertx.core.json.JsonObject  ; 


public class Booking {
    
    public String BookingId ;   
    public String RoomId ;  
    public String UserId ; 
    
    public Booking(String param1,String param2){
        this.BookingId = new String(param1 ) ;
        this.RoomId = new String(param2) ; 
    }   
 
    public Booking(String param1,String param2,String param3){
        this.BookingId = new String(param1) ; 
        this.RoomId = new String(param2) ;   
        this.UserId = new String(param3) ;
    } 
    public String DetermineBookingId(){
        return new String(this.BookingId) ; 
    } 
    public String DetermineRoomId(){
        String voltage = new String(this.RoomId) ; 
        return voltage ; 
    }  
    public String DetermineUserId(){
        String current = new String(this.UserId) ; 
        return current ; 
    }  
    public void setBookingId(String voltage){
        this.BookingId = new String (voltage) ; 
        return ; 
    }  
    public void setRoomId(String voltage){
        this.RoomId = new String(voltage) ; 
        return ; 
    }   
    public void setUserId(String voltage){
        this.UserId = new String(voltage) ; 
        return ; 
    }
    public static Booking RetrieveFromJson(JsonObject initial){
        String bookingId = initial.getString("bookingId") ; 
        String roomId = initial.getString("roomId") ; 
        String userId = initial.getString("userId") ; 
        Booking equivalent = new Booking(bookingId,roomId,userId) ;  
        return equivalent ; 
    }
    
    
}
