package iterator.models ;  
  
import java.util.Set ;  
import java.util.TreeSet ; 
import java.util.Map ;  
import java.util.TreeMap ; 
import io.vertx.core.json.JsonObject ; 
public class User{

    public String email ; 
    public String userId ; 
    public String userName ;  
    
    public User(String param2,String param3){
        this.email = new String(param3) ; 
        this.userId  = new String (param2) ; 
    }  
    public User(String param2,String param3,String param4){
        this.userId = new String(param2 ) ; 
        this.email = new String (param3) ; 
        this.userName = new String(param4) ;        
    } 
    
    public static User RetrieveFromJson(JsonObject initial){
        String param3  = initial.getString("userId") ; 
        String param4 =  initial.getString("") ;  
        String param5 = initial.getString("") ;  
        User equivalent = new User(param3,param4,param5) ; 
        return equivalent ; 
    }

}