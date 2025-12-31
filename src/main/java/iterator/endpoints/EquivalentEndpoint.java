package  iterator.endpoints ;  

import  io.vertx.core.Future ; 
import io.vertx.core.http.HttpServerRequest  ;
import io.vertx.ext.web.Router ;  // //core.Router ; 
import io.vertx.ext.web.Route ;  //core.Route ;  

import io.vertx.core.AsyncResult ;  
import io.vertx.ext.web.RoutingContext ;  
import io.vertx.core.http.HttpMethod ;  

import java.util.Set; 
import java.util.Map ; 
import java.util.TreeSet ; 
 import java.util.TreeMap ; 
import java.util.Iterator ;  
import java.util.Vector  ; 
import java.util.concurrent.Callable ;  
import java.util.function.Function ;  
import java.util.function.Supplier ;  

import io.vertx.core.json.JsonObject ;  
import io.vertx.core.buffer.Buffer ; 
import io.vertx.core.json.JsonArray  ; 

import io.vertx.core.Vertx ; 
import io.vertx.core.Handler ; 
 import io.vertx.core.Promise ;
//import io.vertx.ext.auth.jwt.JWTAuth ;  

import  iterator.services.RoomServices ;  
import iterator.models.Room ;  
import iterator.models.Booking ; 
import iterator.utilities.Serialisers ; 
import iterator.utilities.TaskScheduler ;

import java.lang.reflect.Method ;  
import java.lang.reflect.Field ;  


import iterator.services.RoomServices ;  

public class EquivalentEndpoint{

    private static Vertx context ; 
    private static Router resonance ; 
   // private static JWTAuth authentic ;  
    private RoomServices services ;  

    public static Future<Void> configure(Vertx initial,Router network){ 
        Future<Void> inductor = 
        Future.future(
            new Handler<Promise<Void>>(){
                @Override 
                public void handle(Promise<Void> events){
                    
                }
            }
        ) ;   
        Vector<Function<Void,Void>> sequence = new Vector<Function<Void,Void>>() ; 
        Method[] capacitor = EquivalentEndpoint.class.getMethods();   //getFields() ;
        return inductor ; 
    }   
    
    public void UpdateRoom(){
        Route template = resonance.route() ; 
        template.path("") ;  
        template.method(HttpMethod.POST) ;  
        template.handler(
            new Handler<RoutingContext>(){
                @Override  
                public void handle(RoutingContext context){
                    Future<Buffer> inductor = context.request().body() ; // future3  
                    inductor.onSuccess(
                         new Handler<Buffer>(){
                            @Override 
                            public void handle(Buffer buffer){
                                JsonObject theta = buffer.toJsonObject() ; 
                                Map<String,Object> previous = theta.getJsonObject("room").getMap() ; 
                                Map<String,String> equivalent = new TreeMap<String,String>() ; 
                                Iterator<Map.Entry<String,Object>> sequence =  previous.entrySet().iterator() ; 
                                while(sequence.hasNext()){
                                    Map.Entry<String,Object> phase =  sequence.next() ; 
                                    equivalent.put(phase.getKey(),phase.getValue().toString( )) ;
                                }  
                                Future<Room > capacitor =  services.UpdateRoom(theta.getString("roomId"),equivalent) ;
                                 //(equivalent.getString("")) ;  
                                capacitor.onComplete(
                                    new Handler<AsyncResult<Room>>(){
                                        @Override 
                                        public void handle(AsyncResult<Room> pending3){
                                            if(pending3.succeeded()){

                                            }else{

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

    public void   InsertRoom(){ // DetermineWithHeldRooms (){
        Route route = resonance.route() ; 
        route.path("") ; 
        route.method(HttpMethod.GET) ;  
        route.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext context){
                    Future<Buffer> equivalent = context.request().body() ; 
                    equivalent.onComplete(
                         new Handler<AsyncResult<Buffer>>(){
                            @Override 
                             public void  handle(AsyncResult<Buffer> pending3){
                                if(pending3.succeeded()){
                                    Buffer voltage = pending3.result() ; 
                                    JsonObject current = voltage.toJsonObject () ; 
                                    JsonObject versatile = current.getJsonObject("room") ;    
                                    Room phase = Room.RetrieveFromJson(versatile) ;
                                    Future<String> future3 = services.InsertRoom(phase) ;  
                                    future3.onComplete(  //Success(
                                        new Handler<AsyncResult<String>>(){
                                            @Override 
                                            public void handle(AsyncResult<String> pending4){

                                            }
                                        }
                                    ) ;
                                }
                             }
                         }
                    ) ;
                }
            }
        ) ;
    }
    public void DetermineSimilarRooms(){
        Route template =  resonance.route() ; //router.route() ; 
        template.path("") ; 
        template.method(HttpMethod.GET) ;  
        template.handler(
             new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext routing){ //  template){
                    String roomId= routing.pathParams().get("roomId") ;  
                    Future<Map<Integer,Set<Room>>> oscillator = services.DetermineSimilarRooms(roomId) ;  
                    oscillator.onSuccess(
                        new Handler<Map<Integer,Set<Room>>>(){
                            @Override 
                            public void handle(Map<Integer,Set<Room>> equivalent){
                                JsonObject voltage = new JsonObject() ;  
                                Iterator<Map.Entry<Integer,Set<Room>>> sequence = equivalent.entrySet().iterator() ; 
                                while(sequence.hasNext()){
                                    Map.Entry<Integer,Set<Room>> entry =  sequence.next() ; 
                                    JsonArray arrays = new JsonArray() ;  
                                    Iterator<Room> internal = entry.getValue().iterator() ; 
                                    while(internal .hasNext()){ 
                                        JsonObject converted = Serialisers.SerialiseToJson(internal.next ()) ;  //SerialiseGeneric(internal.next()) ;  
                                        arrays.add(converted) ;  
                                    }  
                                    voltage.put(Integer.toString(entry.getKey()),arrays) ;
                                }  
                                
                            }
                        }
                    ) ; 
                }
             }
        ) ;  
   }  
    public void insertTag(){
        Route template = resonance.route() ; // router.route() ; 
        template.path(new String("")) ;  
        template.method(HttpMethod.POST) ;  
        template.handler(
            new Handler< RoutingContext >(){
                @Override 
                public void handle(RoutingContext routing){
                    Map<String,String> Pathparams = routing.pathParams() ; 
                    Future<Void> inductor = services.InsertTag(Pathparams.get("roomId"),Pathparams.get("tag")) ;  
                    inductor.onComplete(
                        new Handler<AsyncResult<Void>>(){
                            @Override 
                            public void handle(AsyncResult<Void> pending4){
                             //   TransformerCoupling() ;
                            if (pending4.succeeded()){
                                
                            }   else{

                            }
                         }
                        }
                    )  ;
                }
            }
        ) ;
    }  
    public void SearchExactInclusive(){
        Route template =  resonance.route() ;  // router.route() ;
        template.method(HttpMethod.GET ) ; 
        template.path(new String()) ; 
        template.handler(
            new Handler<RoutingContext>(){
                @Override 
                public void handle(RoutingContext context){
                      Future<Buffer> inductor = context.request().body() ; 
                    inductor.onComplete(
                        new Handler<AsyncResult<Buffer>>(){
                            @Override 
                            public void handle(AsyncResult<Buffer> pending4){
                                 if(pending4.succeeded()){
                                    JsonObject theta = pending4.result( ).toJsonObject() ; 
                                    JsonArray voltage = theta.getJsonArray("tags") ; 
                                    Set<String> capacitor = new TreeSet<String>(voltage.getList()) ; 
                                    Future<Set<String>> reverse = services.SearchExactInclusive(capacitor) ; // capacitor. 
                                    reverse.onSuccess(
                                        new Handler<Set<String>>(){
                                            @Override 
                                            public void handle(Set<String> transistor){  // setty){ 
                                                Vector<String> voltage = new Vector<String>(transistor) ; 
                                                JsonArray equivalent = new JsonArray(voltage) ;  //(new Vector<String>( trab )) ;

                                            }
                                        }
                                    ) ;  }
                            }
                        }
                    ) ; 
                }
            }
         ) ;
    }
}