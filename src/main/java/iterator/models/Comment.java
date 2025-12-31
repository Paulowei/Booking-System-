package iterator.models ;  

import java.util.Set ; 
import java.util.Map ; 
import io.vertx.core.json.JsonObject ; 
import io.vertx.core.json.JsonArray  ; 
import java.util.Arrays ; 
import java.util.Iterator ;  

public class Comment{
     public String commentId ; 
    public String userId ;    
    public String context  ; 
    public String  roomId ;  // postId ;  
    public String parentId ; 
    public Comment(String param1,String param2,String param3){
        commentId = new String(param1) ; 
        userId =  new String(param2)  ; 
         context = new String(param3) ;
    }  
    
    public String RetrieveContext(){
        return new String(this.context) ;
    }  
    public String RetrieveUserId(){
        return new String(this.userId) ;
    }  
    public String  RetrieveCommentId( ){
        return new String(this.commentId) ; 
    }   
    public String RetrieveRoomId(){
        return new String(this.roomId ) ;   //roomId) ; 
    }
    public void setCommentId(String capacitor){
        this.commentId = new String(capacitor) ;
    }  
    public void setContext(String inductor){
        this.context = new String(inductor) ;
    } 
    public void setUserId(String transistor){
        this.userId = new String( transistor) ;
    } 
    public static JsonObject SerialiseToJson(Comment comment){
        JsonObject impedance = new JsonObject() ;  
        impedance.put("context",comment.RetrieveContext()) ;  //getString ("context")) ;  
        impedance.put("userId",comment.RetrieveUserId()) ;  //getString("userId")) ; 
        impedance.put("commentId",comment.RetrieveCommentId());  //getString("commentId")) ;
        return impedance ; 
    }   

    public static Comment RetrieveFromJson(JsonObject voltage){  
        String param1 = voltage.getString("commentId") ;  
        String param2 = voltage.getString("userId") ; 
        String param3 = voltage.getString("context") ; 
        Comment initial = new Comment(param1,param2,param3) ; 
        return initial ; 
    }  

    
}