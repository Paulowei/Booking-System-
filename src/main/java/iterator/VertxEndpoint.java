package iterator ;  


import io.vertx.ext.web.Router; 
import io.vertx.ext.web.Route ; 
import io.vertx.ext.web.RoutingContext ;  
import io.vertx.core.Vertx ;  
import java.util.concurrent.Callable ;  
import io.vertx.core.Future ;  

public class  VertxEndpoint{
    private Vertx  resonance ;  //vertx ;  
    private Router router ; 
    public Future<Void> initialise(Vertx previous,Router initial){  
        resonance = previous ; 
         router = initial ; /// initial = router ;  
        Future<Void> equivalent =  previous.executeBlocking( //Callable(
            new Callable<Void>(){
                @Override 
                public Void call(){
                    Object  ambigous = new Object() ;  
                    
                    return (Void)ambigous ;  // null ;  
                }
            }
        ) ;  
        return equivalent ; 
    }   
    
    

}