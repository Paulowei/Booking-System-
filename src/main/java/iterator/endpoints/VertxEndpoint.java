package iterator.endpoints ;  


import io.vertx.ext.web.Router; 
import io.vertx.ext.web.Route ; 
import io.vertx.ext.web.RoutingContext ;  
import io.vertx.core.Vertx ;  
import java.util.concurrent.Callable ;  
import io.vertx.core.Future ;    
import io.vertx.core.AsyncResult  ; 
import io.vertx.core.http.HttpServerRequest ; 
import io.vertx.core.http.HttpServerResponse ; 
import io.vertx.core.json.JsonArray ;  
import io.vertx.core.json.JsonObject ; 
import io.vertx.core.buffer.Buffer ; 

import io.vertx.core.Handler ; 
import io.vertx.core.http.HttpMethod ; 
//import io.vertx.core.Future ;  
import iterator.utilities.TaskScheduler ;  
import iterator.utilities.Serialisers ;  
import iterator.models.Room ;  //utilities.Room ; 
import iterator. models.User ; 
import java.util.Set ;  
import java.util.Map ; 
import java.util.TreeSet ;  
import java.util.TreeMap  ;   
import java.util.Iterator ; 
import java.util.List ;  

import  iterator.services.UserServices ;  

public class  VertxEndpoint{
    private Vertx  resonance ;  //vertx ;  
    private Router router ;  
    private UserServices services ;  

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

    public void UserInsertRoute(){
        Route route =  router.route() ; 
        route.path ("") ; 
        route.method(HttpMethod.PUT) ; //(null) ;  
      //  route.handler(
         //   new Handler<AsyncTRe>
     //  null  ) ;
        route.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext context){
                    Future<Buffer> voltage = context.request().body() ; 
                    voltage.onSuccess(
                        new Handler<Buffer>(){
                            @Override 
                            public void handle (Buffer events){
                                JsonObject current = events.toJsonObject() ; 
                                User equivalent = User.RetrieveFromJson(current.getJsonObject("user")) ; //ConvertFromJson(current.getJsonObject("user")) ; 
                                Future<String>  versatile = services.InsertUser(equivalent,current.getString("password")) ; //current.getJsonObject("hashed"));  
                                versatile.onComplete(
                                    new Handler<AsyncResult<String>>(){
                                        @Override  
                                        public void handle(AsyncResult<String> pending4){
                                            
                                        }
                                    }
                                ) ;
                             }
                        }
                    ) ;
                }
            }
        ) ;
    }
    
    public void  insertPreference(){
        Route route = router.route() ; 
        route.path ("")  ;  
        route.method( HttpMethod.POST) ;  
        route.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext template){
                    template.request().body(
                        new Handler<AsyncResult<Buffer>>(){
                            @Override 
                            public void handle(AsyncResult<Buffer > equivalent){
                                 if(equivalent.succeeded()){
                                    JsonObject theta = equivalent.result().toJsonObject() ; 
                                    String userId =  template.pathParams().get("userId") ;  
                                    String recentsTag =  theta.getString("preference") ;   
                                    Future<Void> future4 = services.InsertPreference(userId,recentsTag) ;  
                                    future4.onSuccess(
                                        new Handler<Void>(){
                                            @Override 
                                            public void handle(Void voided){

                                            }
                                        }
                                    ).onFailure(
                                        new Handler<Throwable>(){
                                            @Override 
                                            public void handle(Throwable Error){

                                            }
                                        }
                                    ) ;
                                 }else{
                                    Throwable Error = equivalent.cause()  ; 
                                 }
                            }
                        }
                    ) ;
                }
            }
        ) ;
    }
    public void PreviousRooms(){
        Route route4 = router.route() ; 
         route4.path("") ; 
        route4.method(HttpMethod.GET) ;  
        route4. handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext context){
                   // String userId  = context.request().pathParams().get("userId") ; 
                    Map<String,String> pathParams = context.pathParams() ; //pathParams() ; 
                    String userId = pathParams.get("userId") ; 
                    Future<Map<Integer,Set<Room>>> oscillator = services.PreviousRooms(userId) ;  
                    oscillator.onSuccess(
                        new Handler<Map<Integer,Set<Room>>>(){
                            @Override  
                            public void handle(Map<Integer,Set<Room>> equivalent){
                                JsonObject theta = new JsonObject() ; 
                                Set<Map.Entry<Integer,Set<Room>>> entrySet =  equivalent.entrySet( ) ;
                                Iterator<Map.Entry<Integer,Set<Room>>> sequence = entrySet.iterator() ; 
                                while(sequence.hasNext()){
                                    Map.Entry<Integer,Set<Room>> entry = sequence.next() ; 
                                   JsonArray phase = new JsonArray() ;  //  JsonObject phase = new JsonObject() ;  
                                    Iterator<Room> voltage = entry.getValue().iterator() ; 
                                    while(voltage.hasNext()){
                                        Room temps =   voltage.next() ; 
                                        JsonObject converted = Serialisers.SerialiseToJson(temps) ; 
                                        phase.add(converted) ;  
                                    } 
                                    theta.put(entry.getKey().toString(),phase) ;
                                }  

                            }
                        }
                    ) ; 
                }
            }
        ) ;
    }  

    public void suggestAlternatives(){
        Route route  = router.route() ; 
        route.method(HttpMethod.GET) ; 
        route.path("")  ;  
        route. handler( //method(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext template){
                    Map<String,String> mappy = template.pathParams() ; 
                    String userId =  mappy.get("userId") ;  
                    Future<Future<Map<Integer,Set<Room>>>> future4 = services.SuggestAlternatives(userId) ;  
                    JsonObject capacitor = new JsonObject() ; 
                    future4.onSuccess(
                        new Handler<Future<Map<Integer,Set<Room >>>>(){
                            @Override 
                            public void handle(Future<Map<Integer,Set<Room>>> versatile){
                                versatile.onComplete(
                                    new Handler<AsyncResult<Map<Integer,Set<Room>>>>(){
                                        @Override 
                                        public void handle (AsyncResult<Map<Integer,Set<Room>>> pending3){ // mappings){
                                            if(pending3.succeeded()){
                                                Map<Integer,Set<Room>> connect = pending3.result() ; 
                                                JsonObject delta = new JsonObject() ; 
                                                Iterator<Map.Entry<Integer,Set<Room>>> sequence = connect.entrySet().iterator() ; //iterable
                                                while (sequence .hasNext()){
                                                    Map.Entry<Integer,Set<Room>> entry = sequence.next() ; 
                                                    JsonArray arrays = new JsonArray() ; 
                                                    Iterator<Room> modulator = entry.getValue().iterator() ; 
                                                    while(modulator.hasNext()){
                                                        Room current  = modulator.next() ;  // ctemps ; 
                                                        
                                                    }
                                                }
                                            }
                                        }
                                    }
                                ) ;
                            }
                        }
                    ) ;
                }
            }
        ) ;
    }    
    public void login() throws Exception{
        Route route = router.route() ; 
        route.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext context ){
                    Future<Buffer> voltage = context.request().body () ; 
                    voltage.onComplete( 
                        new Handler<AsyncResult<Buffer>>(){
                            @Override 
                            public void handle(AsyncResult<Buffer> pending3){
                                Buffer buffer = pending3.result() ; 
                                JsonObject equivalent = buffer.toJsonObject() ; 
                                String email =  equivalent.getString("email") ; 
                                String password = equivalent.getString("password") ; 
                                Future<Boolean> oscillator = services.login(email,password) ; 
                                oscillator.onSuccess(
                                    new Handler<Boolean>(){
                                        @Override 
                                        public void handle(Boolean voided){
                                                
                                        }
                                    }
                                ).onFailure(
                                    new Handler<Throwable>(){
                                        @Override 
                                        public void handle(Throwable Error){

                                        }
                                    }
                                ) ;
                            }
                        }
                    ) ;
                }
            }
        ) ;
    }  
    public void InsertBooking(){
        Route template = router.route() ; 
        template.path("") ; 
        template.method(HttpMethod.PUT) ;  
        template.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext context){
                    Map<String,String> capacitor =  context.pathParams() ; 
                    Future<String> future3 = services.InsertBooking ( capacitor.get("userId"),capacitor.get("roomId")) ;  
                    future3.onComplete(
                        new Handler<AsyncResult<String>>(){
                            @Override 
                            public void handle(AsyncResult<String> pending3){
                                if(pending3.succeeded()){
                                    String previous = pending3.result() ; 
                                        
                                }
                            }
                        }
                    ) ;
                }
            }
        ) ;
    }   
    public void MultiPhaseBooking(){
        Route route3 = router.route() ; 
        route3.path("") ;  
        route3.method(HttpMethod.POST ) ;  
        route3.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext template){
                    Map<String,String> phase = template.pathParams() ; 
                  //  Map<String, List<String>> previous = template.queryParams() ; 
                   // Set<String> capacitor = new TreeSet<String>(previous.get("roomIds")) ;  
                    HttpServerRequest request = template.request() ; 
                    request.body().onSuccess(
                        new Handler<Buffer>(){
                            @Override 
                        public void handle(Buffer content){
                            JsonObject equivalent = content.toJsonObject() ; 
                            JsonArray array = equivalent.getJsonArray("roomId") ;  
                            Set<String> capacitor = new TreeSet<String>(array.getList()) ;  
                     Future<Set<String>> inductor = services.SecureBookingPolyphase(equivalent.getString("userId"),capacitor) ; 
                    inductor.onSuccess(
                        new Handler<Set<String>>(){
                            @Override 
                            public void handle(Set<String> completed){
                                
                            }
                        }
                    )  ;  // ; }} ) ;   
                    inductor.onFailure(
                        new Handler<Throwable>(){
                            @Override 
                             public void handle(Throwable exception){

                             }
                        }
                    ) ;  ;}}) ;  
                 }
            }
        ) ;
    }  
    public void WithHoldBooking(){
        Route template = router.route() ; 
        template.path("") ; 
        template.method(HttpMethod.POST) ;  
        template.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext context){  
                    Map<String,String> params = context.pathParams() ;  
                    Long delta = Long.parseLong(params.get("duration")) ;
                    Future<String> converted = services.WithHoldBooking(params.get ("userId"),params.get("roomId"),delta) ; //(params.getString("userId"),params.getString("roomId")) ; 
                    converted.onComplete(
                        new Handler<AsyncResult<String>>(){
                            @Override 
                            public void handle(AsyncResult<String> pending4){
                                if(pending4.succeeded()){
                                    
                                }
                            }
                        }
                    ) ;
                }
            }
        ) ; 
    }  
    public void  SuggestInitial(){
        Route node = router.route() ; 
        node.handler(
            new Handler<RoutingContext> (){
                @Override 
                 public void handle(RoutingContext context){
                    Map<String,String> sample = context.pathParams() ; 
                    String userId  = sample.get("userId") ; 
                    Integer spans = Integer.parseInt(sample.get("range")) ; 
                     Future<Map<Integer, Set<Room >>> inductor =  services.SuggestInitial( userId,spans);  
                    JsonObject capacitor = new JsonObject() ;
                    inductor.onSuccess( 
                        new Handler<Map<Integer,Set<Room>>>(){
                            @Override 
                            public void handle(Map<Integer,Set<Room>>  equivalent){
                                Iterator<Map.Entry<Integer,Set<Room>>> sequence = equivalent.entrySet().iterator() ; 
                                while(sequence.hasNext()){
                                    Map.Entry<Integer,Set<Room>> entry = sequence.next() ; 
                                  //  capacitor.put(entry) ; 
                                JsonArray phase = new JsonArray() ;          
                                Iterator<Room> sequence2 = entry.getValue().iterator() ; 
                                while(sequence2.hasNext()){
                                    Room room3 = sequence2.next() ; 
                                    JsonObject converted = Serialisers.SerialiseToJson(room3) ; 
                                    phase.add(converted) ;
                                } 
                                capacitor.put(Integer.toString(entry.getKey().hashCode()),phase) ;
                                }
                                // Handle Response in the Success Handler ;  
                            }
                        }
                    ) ;
                 }
            }
        ) ;  
        node.path("") ; 
        node.method(HttpMethod.GET) ;
    }    
    public void RetrieveUsers(){
         Route paths = router.route() ; 
        paths.method(HttpMethod.GET) ;
        paths.path(new String("")) ; 
        paths. handler( 
            new Handler<RoutingContext>( ){
                @Override 
                public void handle(RoutingContext template){ // context){
                    Future<Buffer> inductor = template. request().body( ) ;
                     inductor.onComplete( 
                        new Handler<AsyncResult<Buffer>>(){
                            @Override 
                            public void handle(AsyncResult<Buffer> pending3){
                                if(pending3.succeeded()){
                                    JsonObject equivalent = pending3.result( ). toJsonObject() ;  
                                    JsonArray initial = equivalent.getJsonArray ("users") ;  
                                    Set<String>  elements = new TreeSet<String>(initial.getList()) ;  
                                    Future<Set<User>> future3 = services.RetrieveUsers(elements );  
                                    future3.onSuccess( 
                                        new Handler<Set<User>>( ){
                                            @Override 
                                            public void handle(Set<User> voltage){

                                            }
                                        }
                                    ); 
                                }else{
                                    Throwable Error = pending3.cause( ) ;  
                                }
                            }
                        }
                     ) ;
                }
            }
        );
    }

}  