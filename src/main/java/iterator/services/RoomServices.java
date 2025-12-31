package iterator.services;

import io.vertx.core.Future ; 
import io.vertx.core.Handler ;  
import io.vertx.core.AsyncResult ;  

import io.vertx.core.Promise ;   
import io.vertx.core.Vertx ; 
import io.vertx.ext.mongo.MongoClient ;   
import java.util.List  ; 

import io.vertx.core.json.JsonObject ;  
import io.vertx.ext.mongo.MongoClientUpdateResult ;  
import io.vertx.ext.mongo.MongoClientDeleteResult ; 

import io.vertx.core.json.JsonArray ;  

import java.util.TreeMap  ; 
import java.util.TreeSet ;  
import java.util.PriorityQueue ;  
import java.util.Set ;   
import java.util.HashSet ;  
import java.util.HashMap ; 

import java.util.Map ; 
import java.util.Iterator ;  
import java.util.function.Function ;  
import java.util.Vector ;  
import java.util.Queue ;
import java.util.LinkedList ; 

import iterator.models.Booking ;  
import iterator.models.Room ;  
import java.time.Duration ;  

import  java.util.concurrent.Callable ; 


import iterator.utilities.TaskScheduler ;  
import iterator.utilities.Serialisers ; 
import iterator.models.Comment ; 
import iterator.models.CommentSession  ;
import iterator.models.NaryTree ; 
import iterator.models.NaryTree.NaryTreeNode ; 

/**
 *  Pending Oscillatory Tasks  :
 *     Define The Polymorphic Function  
 *  SetInternal(Comment,Map<Comment,Vector<Comment>>) 
 *   within the  CommentSession Class   ;  
 *  
 */
public class RoomServices {
 

    private MongoClient client ; 
    private Vertx Resonance ;   
    private UserServices services ;  

    static{

    }    
    
    public RoomServices(Vertx initial){
        Resonance = initial ;  
    }    
    public Future<Boolean> ResolveRoom(String roomId){
        Promise<Boolean> promise4 = Promise.promise() ; 
        JsonObject query3 = new JsonObject().put("roomId",roomId) ; 
        Future<JsonObject> future3 = client.findOne("Bookings",query3,query3) ;  
        future3.onComplete(
            new Handler<AsyncResult<JsonObject>>(){
                @Override 
                public void handle(AsyncResult<JsonObject> pending3){
                    if(pending3.succeeded()){
                        Integer theta = pending3.result().getInteger("voltage") ;  
                        if(theta.equals(Integer.valueOf(5))){
                            promise4.complete(Boolean.valueOf( true)) ;
                        }else{
                            promise4.fail (new Throwable("")) ; //(Boolean.valueOf(false)) ;
                        }
                    }else{
                        promise4.fail(new Throwable("")) ; 
                    }
                }
            }
        ) ;  
        return  promise4.future( ) ;
    }    
    public Future<Void> EliminateRoom(String roomId){
        Promise<Void> promise3 = Promise.promise() ; 
        Future<Boolean> predicate = ResolveRoom(roomId);  
        predicate.onComplete( //Success(
            new Handler<AsyncResult<Boolean>>(){
                @Override 
                public void handle(AsyncResult<Boolean>  predicate3){
                   if(predicate.equals(Boolean.valueOf(true))){
                    JsonObject query = new JsonObject().put("roomId",roomId) ;    
                    JsonObject delta = new JsonObject().put("voltage",0) ;  
                    client.updateCollection("",query,delta,
                    new Handler<AsyncResult<MongoClientUpdateResult>>(){
                        @Override 
                        public void handle(AsyncResult<MongoClientUpdateResult> pending4){
                            if(pending4.succeeded()){
                                promise3.complete((Void)null) ;  
                                client.removeDocument("",query, //delete("",query, 
                                new Handler<AsyncResult<MongoClientDeleteResult>>(){
                                    @Override 
                                    public void handle(AsyncResult<MongoClientDeleteResult> pending5){
                                        
                                    }
                                }) ;  
                            }
                        }
                    }) ;
                   }else{
                    promise3.fail(new Throwable("")) ;
                   }
                }
            }
        ) ;   
        return promise3.future() ; 
    } 
    public Future<Void> ReintroduceRoom(String roomId,int voltage){
        Promise<Void> promise4 = Promise.promise() ; 
        Future<Boolean> predicate = ResolveRoom(roomId) ; 
        predicate.onComplete(new Handler<AsyncResult<Boolean>>(){
            @Override 
            public void handle(AsyncResult<Boolean> pending){
                JsonObject query = new JsonObject().put("roomId",roomId) ; 
                JsonObject theta = new JsonObject().put("voltage",voltage) ;  //"5") ;  
             Future<MongoClientUpdateResult> future4 = client.updateCollection(
                "",query,theta  ) ;  
            future4.onSuccess(
                new Handler<MongoClientUpdateResult>(){
                    @Override 
                    public void handle(MongoClientUpdateResult result4){
                        promise4.complete ((Void)null) ;
                    }
                }
            ); 
            }
        }) ;   
        return promise4.future() ; 
    }
    public Future<String> InsertMirrorId(String collection,
    JsonObject query,String param3,String identity){
        Promise<String> promise4 = Promise.promise() ;    
        //JsonObject query =  new JsonObject().put("_id",identity) ; 
        JsonObject theta = new JsonObject().put(param3,identity) ;
        Future<MongoClientUpdateResult> future4 =  client.updateCollection(collection,query,theta) ; 
        future4.onSuccess(
            new Handler<MongoClientUpdateResult>(){
                @Override 
                public void handle(MongoClientUpdateResult update3){
                    promise4.complete(update3.toString()) ; 
                }
            }
        ) ;
        return promise4.future() ; 
    }    
    public Future<Boolean> DetermineExists(String roomId){
        JsonObject theta = new JsonObject().put("roomId",roomId) ; 
        Future<JsonObject> inductor = client.findOne("rooms",theta, new JsonObject()) ; 
        Future<Boolean> capacitor =  
        Future.future(
            new Handler<Promise<Boolean>>(){
                @Override 
                public void handle(Promise<Boolean> promise4){
                     inductor.onComplete(
                        new Handler<AsyncResult<JsonObject>>(){ //<Boolean>> (){
                            @Override 
                            public void handle(AsyncResult<JsonObject> pending3){
                              /*   if(pending3.succeeded ()){
                                    
                                }else{
                                    promise4.fail(pending3) ;
                                }  */  
                                Function<JsonObject,Boolean>  delta = new Function<JsonObject,Boolean> (){
                                    @Override 
                                    public Boolean apply( JsonObject param1){
                                        if(param1.equals (null)==true){
                                            return Boolean.valueOf(false) ; 
                                        }else{
                                            return Boolean.valueOf(true) ; 
                                        }
                                    } 
                                } ;   
                                TaskScheduler.TransformerCoupling(  pending3,promise4,delta ) ; 

                            }
                        }
                     ) ;
                }
            }
        ) ;
        return capacitor  ; 
    }
    public Future<String> SecureBooking(String userId, String roomId){
        Future<Boolean> initial = ResolveRoom(roomId) ;  // DetermineRoom(roomId) ; 
         // services.ValidateUser(userId,roomId) ; 
        initial.onComplete(
            new Handler<AsyncResult<Boolean>>(){
                @Override 
                public void handle(AsyncResult<Boolean> pending4){
                    if(pending4.succeeded()){
                        if(pending4.result().equals(Boolean.valueOf(true))){
                            Future<Boolean> equivalent = services.ValidateUser(userId) ; 
                            equivalent.onSuccess(
                                new Handler<Boolean>(){
                                    @Override  
                                    public void handle(Boolean predicate3){
                                        if(predicate3.equals(Boolean.valueOf(true))){
                                            JsonObject theta = new JsonObject().put("roomId",roomId) ; 
                                           theta.put("userId",userId) ; 
                                            client.insert("",theta,
                                            new Handler<AsyncResult<String>>(){
                                                @Override 
                                                public void handle(AsyncResult<String> pending3){

                                                }
                                            }) ;
                                        }           
                                    }
                                }
                            ) ;
                        }
                    }
                }
            }
        ) ;  
        return null  ; 
    }  
    public Future<String> InsertBooking(String  userId,String roomId){
        Promise<String> promise4 = Promise.promise() ; 
      //  Future<Boolean> instance = services.ValidateUser(userId) ;   
      //  instance.onComplete(
           // new Handler<AsyncResult<Boolean>>(){
           //     @Override 
          //      public void handle( AsyncResult<Boolean> pending4){ 
                    JsonObject phase3 =  new JsonObject().put("user","userId") ;  
                    phase3.put("roomId",roomId ) ; 
                //     Future<MongoClientUpdateResult> future3 =  null ;   
                    Future<Boolean> oscillator = ResolveRoom(roomId) ;  // DetermineRoom(roomId) ; 
                    oscillator.onSuccess(new Handler<Boolean>(){ 
                        @Override 
                        public void handle(Boolean predicate){ 
                            if(predicate.equals(Boolean.valueOf(true))){
                    Future<String> resonance4 =  client.insert("bookings",phase3) ;  
                        resonance4.onComplete ( //Success(
                            new Handler<AsyncResult<String>>(){
                                @Override 
                                public void handle(AsyncResult<String> pending5){ 
                                    InsertMirrorId("",new JsonObject().put("_id"
                                    ,pending5.result()),"identity",pending5.result())
                                    .onSuccess(
                                        new Handler<String>(){
                                   @Override 
                                public void handle(String initial){  
                                    Future<Void> voltage = EliminateRoom(roomId) ; 
                                    voltage.onComplete( 
                                        new Handler<AsyncResult<Void>>(){
                                            @Override 
                                            public void handle(AsyncResult<Void> pending2){   
                                                if (pending2.succeeded()){  
                                    Future<Void> eventual = EventualListener(userId,roomId,pending5.result(),100l) ;  
                                    // Future<String> eventual ;  
                                    eventual.onSuccess(
                                        new Handler<Void>(){ // Handler<String>(){
                                            @Override 
                                            public void  handle(Void element){ //(String element){
                                        promise4.complete(pending5.result()) ;    
                                 } })  ;
                                                }else{ 
                                                    promise4.fail(pending2.cause()) ; 
                                                } 
                                }}) ;
                                    }
                                }) ; 
                         } }) ; 
                            } }}
                        ) ;
                  //      }
                 //   }) ;   
                return promise4.future() ; 
        //    } ) ; 
        // return promise4.future() ; // null ;  
    }      
    public Future<String> EliminateBooking(String BookingId){
        Future<String> resonance = Resonance.executeBlocking(
            new Callable<String>(){
                @Override 
                public String call(){ // Boolean call(){  
                    JsonObject theta = new JsonObject().put("bookingId",BookingId) ;    
                    Promise<String> promise4 = Promise.promise() ;
                    client.findOne("bookings",theta,theta,
                    new Handler<AsyncResult<JsonObject>>(){
                        @Override 
                        public void handle(AsyncResult<JsonObject> equivalent){ 
                            if(equivalent.succeeded()){  
                                JsonObject resource = equivalent.result() ; 
                            client.insert("previous",resource).onSuccess(  //equivalent).onSuccess(
                                 new Handler<String>(){
                                @Override 
                                public void handle(String template){
                                 //   client.   
                                 Future<MongoClientDeleteResult> inductor = 
                                client.removeDocument("bookings",resource) ;  
                                inductor.onSuccess(    
                                    new Handler<MongoClientDeleteResult>(){
                                        @Override   
                                        public void handle(MongoClientDeleteResult previous){
                                          //  resonance.complete(BookingId) ;   
                                    ReintroduceRoom(resource.getString("roomId"),5).onSuccess(
                                        new Handler<Void>(){
                                            @Override 
                                            public void handle(Void pending2){
                                        promise4.complete(template) ;  //(null) ;  
                                        }}) ;
                                        }
                                    }
                                ) ;
                                }
                            }) ;
                        }
                  }  }) ;   
                  return  Future.await(promise4.future()) ; //.await() ; // "" ; 
                }
            }
        ) ;  
        return resonance ; 
    }
    public Future<Room> DetermineRoom(String roomId){  
        JsonObject voltage = new JsonObject().put("roomId",roomId) ;  
        Future<JsonObject> equivalent = client.findOne("rooms",voltage,voltage) ;  
        Function<AsyncResult<JsonObject>,Future<Room>> oscillator = 
        new Function<AsyncResult<JsonObject>,Future<Room>> (){
        @Override 
        public  Future<Room>  apply(AsyncResult<JsonObject> current){
            return null ; 
        }
        } ;  
        Future<Room> future3 =   equivalent.transform(oscillator) ;
        return future3 ;  // null ;
    }   
    public Future<Booking> DetermineBooking(String bookingId){  
        JsonObject voltage =  new JsonObject().put ("",bookingId) ;  
        Future<JsonObject> inductor = client.findOne("",voltage,voltage) ;  
        Function<AsyncResult< JsonObject>,Future<Booking>> capacitor =  null  ;   
        Function<JsonObject,Future<Booking>> inductorL2 = null  ;
        Future<Booking> mutual =  inductor.compose(inductorL2) ;//(capacitor ) ;  // transform(capacitor) ; //resolve(capacitor) ;
        return  mutual ; // null ; 
    }  
    public Future<Set<Room>> RetrieveRooms(Set<String> roomIds){
        Function<JsonObject,Room> mapper = Room::RetrieveFromJson ;  
        Future< Set<Room> > oscillator = Serialisers.GenericRetrieval("rooms","roomId",roomIds,mapper ,client) ; 
        return oscillator ; 
 
       // return null ; 
    }   
    public Future<Set<Booking>> RetrieveBookings(Set<String> bookingIds){
        Function<JsonObject,Booking> converter =  
        new Function <JsonObject,Booking>(){
            @Override 
            public Booking apply(JsonObject theta){
                Booking reference =  Booking.RetrieveFromJson(theta) ;    
                return reference ; 
            }
        } ;      
        Future<Set<Booking>> inductor 
        = Future.future( 
             new Handler<Promise<Set<Booking>>>(){
                @Override 
                public void handle(Promise<Set<Booking>> resolved){
                    Future<Set<Booking>> capacitor = Serialisers.GenericRetrieval("bookings","bookingId",bookingIds,converter,client) ; 
                     //within  
                    capacitor.onComplete(
                        new Handler< AsyncResult<Set<Booking>>>( ){
                            @Override 
                            public void handle(AsyncResult< Set<Booking>> elements){  
                                if(elements.succeeded()==false ){
                                resolved.fail(elements.cause( )) ; 
                                }else{
                                    resolved.complete(elements.result()) ;
                                }
                            }
                        }
                     ) ;

                }
             }
        ) ;
        return inductor ; //  null ;  
    }
    public Future<Map<Integer,Map<Integer,Set<String>>>> DetermineBookings(String userId){
        Promise<Map<Integer,Map<Integer,Set<String>>>> promise4 = Promise.promise() ;  
        Map<Integer,Map<Integer,Set<String>>> equivalent = new TreeMap<Integer,Map<Integer,Set<String>>>() ; 
        JsonObject theta = new JsonObject().put("userid",userId) ; 
        Future<JsonObject> future4 = client.findOne("",theta,theta) ;    
        int[] buffer = new int[]{0,0} ; 
        future4.onComplete(
            new Handler<AsyncResult<JsonObject>>(){
                @Override 
                public void handle(AsyncResult<JsonObject> pending){
                    if(pending.succeeded()){
                        JsonObject resolved = pending.result( ) ; 
                        Iterator<Map.Entry<String,Object>> oscillator = resolved.iterator() ;  
                       // Integer roomclass = Integer.parseInt(resolved.getKey()) ; 
                        while(oscillator.hasNext()){
                            Map.Entry<String,Object> versatile = oscillator.next() ; 
                            JsonArray serial =  (JsonArray)resolved.getJsonArray(versatile.getKey()) ; 
                            Iterator<Object> within = serial.iterator() ; 
                            int index = 0 ;   
                            Integer roomclass = Integer.parseInt(versatile.getKey()) ; 
                            while(within.hasNext()){
                                String temps =(String)serial.getString(index) ; 
                                if(!equivalent.containsKey(roomclass)){
                                    equivalent.put(roomclass,new TreeMap<Integer,Set<String>>())  ;   
                                }  
                            Map<Integer,Set<String>> internal = equivalent.get(roomclass) ; 
                            Future<Integer> future5 =  null ;   // DetermineRoom(roomid) ;  
                            future5.onComplete(
                                new Handler<AsyncResult<Integer>>(){
                                    @Override 
                                    public void handle(AsyncResult<Integer> pending3){
                                        if(pending3.succeeded()){
                                            Integer previous = pending3.result() ; 
                                            if(!internal.containsKey(previous)){
                                                internal.put(previous,new TreeSet<String>()) ; 
                                            } 
                                            Set<String> prior = internal.get(previous) ;
                                            prior.add(temps) ;  
                                            buffer[1]++ ; 
                                            if(buffer[1]==resolved.getInteger("")){
                                                promise4.complete(equivalent) ; 
                                            }
                                        }
                                    }
                                }
                            ) ; 
                            }
                        }
                    }
                }
            }
        ) ;
        return promise4.future() ;  // null ;  
    }    
    public Future<Set<String>> SecureBookingPolyphase(String userId,Set<String> polymorph){
        Map<Integer,Future<Boolean>>  equivalent = new TreeMap<Integer,Future<Boolean>>();  // new Vector<Future<Boolean>>() ; 
        Iterator<String> sequence = polymorph.iterator() ; 
        int index = 0 ;   
        Map<Integer,String> converse = new TreeMap<Integer,String>() ;   
        Promise<Set<String>> promise3 = Promise.promise () ; 
        while(sequence.hasNext()){
            String phase = sequence.next() ; 
            Future<Boolean>  future4 = ResolveRoom(phase) ;  
           // vected.addElement(equivalent) ; 
            equivalent.put(Integer.valueOf(index),future4) ;  
            converse.put(Integer.valueOf(index),phase) ;  
            index++ ; 
        } 
        Future<Map<Integer,Boolean>> inverse = TaskScheduler.MergeUnordered(equivalent) ;  
        inverse.onSuccess(
            new Handler<Map<Integer,Boolean>> (){
                @Override 
                public void handle(Map<Integer,Boolean> versatile){
                    Future<Boolean> future3 = services.ValidateUser(userId) ; 
                    future3.onComplete( 
                        new Handler<AsyncResult<Boolean>>(){
                            @Override 
                            public void handle(AsyncResult<Boolean> pending5){
                    Set<String> voltage = new TreeSet<String>() ; 
                    Iterator<Map.Entry<Integer,Boolean>>  impedance =  versatile.entrySet().iterator() ;   
                    Map<Integer,Future<String>> modulation = new TreeMap<Integer,Future<String>>() ;  
                    Integer delta = Integer.valueOf(0) ; 
                    while(impedance.hasNext()){
                        Map.Entry<Integer,Boolean> entry = impedance.next() ;  
        //Integer delta = Integer.valueOf(0) ;
                        if(entry.getValue().equals(Boolean.valueOf(true))){
                            String verse = converse.get(entry.getKey()) ; 
                         //   voltage.add (verse) ;  
                            Future<String> withinL = InsertBooking(userId,verse);   
                        modulation.put(delta++,withinL) ; 
                        }    
                    }     
                    Future<Map<Integer,String>> future4 = TaskScheduler.MergeUnordered(modulation) ;  
                    future4.onComplete(
                        new Handler<AsyncResult<Map<Integer,String>>>(){
                            @Override 
                            public void handle(AsyncResult<Map<Integer,String>> pending6){
                                if(pending6.succeeded()){
                                    Map<Integer,String> versatile = pending6.result() ; 
                                    Iterator<Map.Entry<Integer,String>> amplitude = versatile.entrySet().iterator() ; 
                                    while(amplitude.hasNext()){
                                        Map.Entry<Integer,String>  temps3 = amplitude.next() ; 
                                         voltage.add(temps3.getValue()) ;
                                     }
                                promise3.complete(voltage) ; 
                                }
                            }
                        }
                    ) ; 
                  //  promise3.complete(voltage ) ; 
                }  }) ; 
             }
      }  ) ;   
        return promise3.future()  ; 
    }   
    public Future<String> InsertRoom(Room room) { // throws Exception{
        JsonObject equivalent = Serialisers.SerialiseToJson(room) ;  
        Future<String> future3 = Resonance.executeBlocking(
            new Callable<String>(){
                @Override 
                public String call(){
                   Future<String> inductor = client.insert("rooms",equivalent) ;  
                    inductor.onSuccess(
                        new Handler<String>(){
                            @Override 
                            public void handle(String phase){
                                JsonObject delta = new JsonObject().put("$set",new JsonObject().put("roomId",phase)) ;
                                JsonObject search = new JsonObject().put("_id",phase);   
                                Future<MongoClientUpdateResult> capacitor = client.updateCollection("rooms",search,delta) ; //capacitor) ;
                                capacitor.onSuccess(
                                    new Handler<MongoClientUpdateResult>(){
                                        @Override 
                                        public void handle(MongoClientUpdateResult updates){

                                        }
                                    }
                                ).onFailure(
                                 new Handler<Throwable>(){
                                    @Override 
                                    public void handle(Throwable Error){

                                    }
                                 }   
                                 ); 
                            }
                        }
                    ) ;
                    return Future.await(inductor) ; 
                }
            }
        ) ;  
        return future3 ; 
    } 
    public Future<String>  WithdrawBooking (String bookingId){ //(String userId,String roomId){  
        JsonObject theta = new JsonObject().put("bookingId",bookingId) ;  
        Promise<String> oscillator = Promise.promise() ;  
        Future<JsonObject> initial = client.findOne("bookings",theta,theta) ; 
        initial.onSuccess(
            new Handler<JsonObject> (){
                @Override 
                public void handle(JsonObject voltage)  {
        Future<Boolean>  admittance = ResolveRoom(voltage.getString(" roomId")) ;   
        Future<Boolean> userAuth =  services.ValidateUser(voltage.getString("userId")) ;  
        Future<Boolean>[] futureArray =  new Future[]{admittance,userAuth} ;  
       // Boolean[] predicateArray = new Boolean[]{Boolean.valueOf(true),Boolean.valueOf(true)} ;  
        Vector<Boolean>  predicateArray = new Vector<Boolean>() ; 
        predicateArray.add(Boolean.valueOf(true)) ; 
        predicateArray.add (Boolean.valueOf(true)) ;  
        //admittance.onComplete() ;  
        Set<Integer> notified = new TreeSet<Integer>() ; 
        Future<Void> versatile =  TaskScheduler.DetermineOscillation( futureArray,predicateArray,notified ) ;  
        versatile.onComplete(
            new Handler<AsyncResult<Void>>(){ //<AsyncResult<Boolean>>(){
                @Override 
                public void handle(AsyncResult<Void> pending3){ //<Boolean> pending3 ){  //<?> pending3) //<Void> pending3){
                    if(pending3.succeeded()){
                        oscillator.complete(bookingId) ;
                    }
                }
            }
        ) ;
      //  return null  ; 
        }  } )  ;
    
    return oscillator.future() ;  // null  ;
 }  
  public Future<Void> EventualListener(String userId,String roomId,
  String BookingId, long duration  ){
        Future<Void> inductor =  Resonance.executeBlocking(
            new Callable<Void>(){
                @Override 
                public  Void call(){
                    Resonance.setTimer(duration,
                    new Handler<Long>(){
                        @Override 
                        public void handle(Long theta){
                            Future<String> resistor = EliminateBooking(BookingId) ; 
                            resistor.onComplete(
                                new Handler<AsyncResult<String>>(){
                                    @Override 
                                    public void handle(AsyncResult<String> pending4){
                                        if(pending4.succeeded()==false){

                                        }   else{
                                            
                                        } 
                                    }
                                }
                            ) ;
                        }
                    })   ; 
                    return (Void)(null) ; //BookingId ; 
                }
            }
        ) ;  
        return inductor ; 
     }
   /*  public Future<Map<Integer,Map<Integer,Set<Room>>>> DetermineRooms(){
        Promise<Map<Integer,Map<Integer,Set<Room>>>> promise3 = Promise.promise() ; 
        Map<Integer,Map<Integer,Set<Room>>> mappy = new TreeMap<Integer,Map<Integer,Set<String>>>() ; 
        Future<List<JsonObject>> future3 = client.findAll("vacant_rooms") ; 
        future3.onSuccess(
            new Handler<List<JsonObject>>(){
                @Override 
                 public void handle (List<JsonObject> serial){
                    Set<JsonObject> setValue = new TreeSet<JsonObject>(serial) ;  
                    Iterator<JsonObject> iterands = setValue.iterator() ; 
                    while(iterands.hasNext()){
                        JsonObject temps = iterands.next() ; 
                        Future<Room> consequence = DetermineRoom(temps.getString("")) ;  
                        consequence.onComplete(new Handler<AsyncResult<Room>>(){
                            @Override 
                            public void handle(AsyncResult<Room> asyncs){
                                Room temps = asyncs.result() ; 
                            if(!mappy.contansKey(room.resolveClass())){
                                temps.put(room.resolveClass(),new TreeMap<Integer,Set<String>>()) ;
                            } 
                            TreeMap<Integer,Set<String>> equivalent =  temps.get (room.resolveClass()) ; 
                            if(equivalent.contansKey(room.resolveFloor())){
                                equivalent.put(room.resolveFloor(),new TreeMap<Integer,Set<String>>()) ; 
                            } 
                            Set<Room> voltage = equivalent.get(room.resolveFloor()) ;  
                            voltage.add(temps) ;  
                            }
                        }) ;
                    }
                 }
            }
        ) ;
        return promise3.future() ;  // null ;  
    }    */
    
    public Future<String> InsertWithHeld(String userId,String roomId){
          JsonObject theta = new JsonObject().put("userId",userId) ; 
        theta.put("roomId",roomId) ; 
        Future<String> equivalent = Future.future(
            new Handler< Promise<String>>(){
                @Override 
                public void handle(Promise<String> promise3){
                    Future<String> voltage = client.insert("withHeld",theta) ;  
                    voltage.onComplete(
                        new Handler<AsyncResult<String>>(){
                            @Override 
                            public void handle(AsyncResult<String> pending4){
                                if(pending4.succeeded()){
                                    JsonObject  delta = new JsonObject();  
                                    delta.put("$set",new JsonObject().put("withHeldId",pending4.result())) ;   
                                    JsonObject search = new JsonObject().put("_id",pending4.result()) ;  
                                    Future<MongoClientUpdateResult> prayers  = client.updateCollection(
                                        "withHeld",search,delta) ;  
                                        prayers.onSuccess(
                                            new Handler<MongoClientUpdateResult>(){
                                                @Override 
                                                public void handle(MongoClientUpdateResult recents){ // result){
                                                    promise3.complete(pending4.result()) ; 
                                                }   
                                            }
                                        ) ; 
                                        prayers.onFailure(
                                            new Handler<Throwable>(){
                                                @Override 
                                                public void handle(Throwable Error){
                                                    promise3.fail(Error) ; 
                                                }
                                            }
                                        ) ;
                                }else{ 
                                    promise3.fail(pending4.cause())  ;
                                }
                            }
                        }
                    ) ;
                }
            }
        ) ;
        return equivalent ;  // null   ; 
    }
    public Future<String> WithHoldRoom(String userId,String roomId,long duration){
        Promise<String> resonance = Promise.promise() ; 
        Future<Boolean> future4  = ResolveRoom(roomId) ;   
     //   Future<Boolean> future3 = services.ValidateUser(userId) ;    
        future4.onComplete(
            new Handler<AsyncResult<Boolean>>(){
                @Override 
                public void handle(AsyncResult<Boolean> predicate){
                    if(predicate.succeeded()){
                        if(predicate.result()==false){
                            resonance.fail(new Throwable()) ;
                        }else{
                            Future<String> equivalent = InsertWithHeld(userId,roomId) ; 
                            equivalent.onSuccess(
                                new Handler<String>(){
                                    @Override 
                                    public void handle(String template){   
                                        resonance.complete(template) ; 
                                        Resonance.setTimer(duration,
                                        new Handler<Long>(){
                                            @Override 
                                            public void handle(Long verse){
                                                Future<String> future4 = EliminateBooking(template) ; 
                                                future4.onComplete(
                                                    new Handler<AsyncResult<String>>(){
                                                        @Override 
                                                        public void handle(AsyncResult<String> pending4){
                                                            if (pending4.succeeded()){
                                                           //     resonance.complete(template) ; 
                                                            }
                                                        }
                                                    }
                                                ) ;
                                            }
                                        });
                                    }
                                }
                            ) ;
                        }
                    }
                }
            }
        ) ;
        return resonance.future() ; // null ; 
    }    
    public Future<Map<Integer,Set<Room>>> SearchRelated(Set<String> preference){  
        Promise<Map<Integer,Set<Room>>> promise3 = Promise.promise() ; 
        Vector<Set<String>> voltage= new Vector<Set<String>>() ;  
         Future<Void> syncs = TaskScheduler.SubsetsDelta(preference,voltage) ; 

        syncs.onComplete(
             new Handler<AsyncResult<Void>>(){
                @Override 
                public void handle(AsyncResult<Void> pending3){  
                     Promise<Void> notifier = Promise.promise() ; 
                     Set<Integer> impedance = new TreeSet<Integer>() ; 
                    if(pending3.succeeded()){       
                        Map<Integer,Set<Room>> courage = new TreeMap<Integer,Set<Room>>() ;
                        Iterator<Set<String>>  current =  voltage.iterator() ;    
                        Map<String,Integer> galvanometer = new TreeMap<String,Integer>() ; 
                         final int[] parallel = new int[2] ; 
                        while(current.hasNext()){
                            Set<String> phase = current.next() ; 
                            TreeSet<String> equivalent = new TreeSet<String>(phase) ;  
                            JsonArray arrays = new JsonArray( new Vector<String>(equivalent)) ;  
                            JsonObject capacitor = new JsonObject().put("description",arrays) ;  
                            Future<List<JsonObject>> inductor = client.find( "preferences", capacitor) ;  

                            inductor.onSuccess(
                                new Handler<List<JsonObject>>(){
                                    @Override 
                                    public void handle (List<JsonObject> serial){ 
                                       final int[] parallel= new int[2] ; // buffer = new int[2] ; 
                                        Iterator<JsonObject> sequence = serial.iterator() ; 
                                        while(sequence.hasNext()){
                                            JsonObject  temps = sequence.next() ;  
                                            if(galvanometer.containsKey(temps.getString("roomId"))==false){
                                            galvanometer.put(temps.getString("roomId"),equivalent.size()) ; }else{
                                                Integer previous = galvanometer.get(temps.getString ("roomId")) ; 
                                                galvanometer.replace(temps.getString("roomId"),Math.max(previous,equivalent.size())) ;
                                            }
                                        }  
                                        impedance.add(phase.hashCode()) ;  
                                        if(impedance.size ()==voltage.size()){
                                            notifier.complete(null) ; 
                                        }  
                                    } } ) ; } 
                                    notifier.future().onSuccess(
                                        new Handler<Void>(){
                                            @Override 
                                            public void handle(Void voided){
                                        Iterator<Map.Entry<String,Integer>> oriented = galvanometer.entrySet().iterator() ; 
                                        
                                         while(oriented.hasNext()){ // while(within.hasNext()){
                                            Map.Entry<String,Integer> verse = oriented.next() ;   
                                            JsonObject search = new JsonObject().put("roomId",verse.getKey()) ; 
                                            Future<Room> transistor =  DetermineRoom(verse.getKey()) ; 
                                            transistor.onComplete(new Handler<AsyncResult<Room>>(){
                                                @Override 
                                                public void handle(AsyncResult<Room> pending2){
                                                    if(pending2.succeeded()){  
                                                        Room  node = pending2.result() ;  
                                                        Integer keys = galvanometer.get(node.determineRoomId()) ;  //determineIdentity()) ; 
                                                        if (!courage.containsKey(keys)){ //node.determineFloor())){
                                                            Set<Room> alias = new HashSet<Room>() ; 
                                                            alias.add(node) ;   
                                                            courage.put(keys, alias) ; //put(node.determineFloor(),alias ) ;
                                                        }else{
                                                            courage.get(keys).add (node)  ; //(node.determineFloor()).add( node) ;  
                                                        } 
                                                         parallel[1]++  ; 
                                                        parallel[2]++ ;  
                                                    }else{
                                                        parallel[2]++ ;  
                                                        parallel[0]++ ;  
                                                    }
                                                    if (parallel[2]==galvanometer.size()){
                                                         promise3.complete(courage) ; 
                                                    }
                                                }
                                            } ) ;
                                        }
                                    }
                                }
                            ) ;
                      //  }
                    } else{
                        promise3.fail (new Throwable("")) ;
                    }
                }
             }
        ) ;  
             return promise3.future() ; 
      }      

    public Future<Map<Integer,Vector<Room>>> SearchRelatedSorted(Set<String> elements,Map<String,Integer> constraints ){
         Vector<Set<String>> voltage  = new Vector<Set<String>>() ;
        Future<Void>   oscillator = TaskScheduler.SubsetsDelta(elements,voltage) ; 
        Future<Map<Integer,Vector<Room>>> future3 = 
        Future.future(
            new Handler<Promise<Map<Integer,Vector<Room>>>>(){
                @Override 
                public void handle(Promise<Map<Integer,Vector<Room>>> promise3){  
                    Map<String,Integer>  examples = new TreeMap<String,Integer> () ;  
                    Vector<Future<Room>> impedance = new Vector<Future<Room>>() ;  
                  //  Promise<Void> completionHandler = Promise.promise() ; 
                    oscillator.onComplete( 
                        new Handler<AsyncResult<Void>>(){
                            @Override 
                            public void handle(AsyncResult<Void> voided){
                                Iterator<Set<String>> sequence = voltage.iterator() ; 
                                Map<Integer,Vector<Room>>  resonance = new TreeMap<Integer,Vector<Room>>() ; 
                                Promise<Void> equations = Promise.promise() ; 
                                Set<Integer> differential =  new TreeSet<Integer>() ;
                                while(sequence.hasNext()){
                                    Set<String> entry = sequence.next() ;  // temps = sequence.next() ; 
                                    JsonArray  serial =new JsonArray(new Vector<String>(entry)) ;  //(temps))  ;  
                                    JsonObject node =new JsonObject().put("preferences",serial) ;  
                                     Future<List<JsonObject>> impulse = client.find("",node) ;  
                                     impulse.onSuccess(
                                        new Handler<List<JsonObject>>(){
                                            @Override 
                                            public void handle(List<JsonObject> streams){
                                                Iterator<JsonObject> confluence = streams.iterator() ; 
                                                
                                                while(confluence.hasNext()){
                                                    JsonObject temps = confluence.next() ; 
                                                    String roomId = temps.getString("roomId") ; 
                                                    if(!examples.containsKey(roomId)){  
                                                        examples.put(roomId, entry.size() ) ; 
                                                    }else{
                                                         Integer optimal = Math.max(entry.size(),examples.get(roomId)) ;  
                                                        examples.replace(roomId,entry.size()) ; //(entry.size(), optimal) ;   
                                                    }   }   
                                                    differential.add(entry.hashCode()) ; 
                                                    if(differential.size()==voltage.size()){
                                                        equations.complete(null) ; 
                                                    } 
                                            }}) ; }   
                                                equations. future().onSuccess (
                                                    new Handler<Void>(){ 
                                                        @Override 
                                                        public void handle (Void voided){
                                                    Iterator<Map.Entry<String,Integer>> current =  examples.entrySet().iterator() ; 
                                                    while(current.hasNext()){
                                                        Map.Entry<String,Integer> verse = current.next() ; 
                                                        Future<Room> within  = DetermineRoom(verse.getKey()) ; 
                                                         impedance.add(within) ; }    
                                                Future<Vector<Room>> inverse = TaskScheduler.MergeOrdered(impedance) ;
                                                inverse.onSuccess( // impedance.onSuccess(
                                                    new Handler<Vector<Room>>(){
                                                        @Override 
                                                        public void handle(Vector<Room> iterable){ // vected){ //serial){
                                                           Iterator<Room> content = iterable.iterator() ;  // iterator.iterator() ;
                                                         while(content.hasNext()){ //(iterable.hasNext ()){
                                                            Room entry2 =  content.next() ;   
                                                            Integer key = examples.get(entry2.determineRoomId()) ; //Identity ()) ; 
                                                            if(! resonance.containsKey(key)){
                                                                Vector<Room>  vect4 = new Vector<Room>(List.of(entry2)) ; 
                                                                resonance.put(key,vect4) ;
                                                            }else{
                                                                resonance.get(key).add(entry2) ;  
                                                            }
                                                            }  
                                                            Future<Void> transistor = Serialisers.resort(Room.class,resonance,constraints) ; 
                                                            transistor.onComplete(
                                                                new Handler<AsyncResult<Void>>(){
                                                                    @Override 
                                                                    public void handle(AsyncResult<Void> pending4){
                                                            if(pending4.succeeded()){
                                                            promise3.complete(resonance) ;
                                                         }else{
                                                            promise3.fail (pending4.cause()) ; // pending4.fail(new Throwable("")) ; 
                                                         } }}) ; }
                                                        }) ; 
                                                    } }
                                                ) ;
                                                
                                            }
                                        }  
                    ) ;
                }
            }
        ) ;  return future3 ;   } 
    
    //}) ;   
      //  return future3  ; 
     //   }
    // public Future<Vector<Room>> SearchRelated(Set<String>  terms,Map<String,Integer >)
      public Future<Map<Integer,Set<Room>>> DetermineWithHeldRooms() { //Set<String>> DetermineWithHeldRooms(){ //(String userId,String roomId){
        Future<Map<Integer,Set<Room>>> oscillator = 
        Future.future(
            new Handler<Promise<Map<Integer,Set<Room>>>>(){
                @Override 
                 public void handle(Promise<Map<Integer,Set<Room>>> promise3){
                    Vector<Future<Room>> voltage = new Vector<Future<Room>>() ; 
                    Future<List<JsonObject>> future3 = client.find("WithHeld",new JsonObject()) ;  
                    future3.onSuccess(  
                        new Handler<List<JsonObject >>(){
                            @Override 
                            public void handle(List<JsonObject> serial){
                                Iterator<JsonObject>  sequence = serial.iterator() ; 
                                while(sequence.hasNext()){
                                    JsonObject phase =   sequence.next () ; 
                                    String roomId =  phase.getString("roomId") ; 
                                  //  Future<JsonObject> equivalent = client.find() ;
                                JsonObject search = new JsonObject().put("roomId",roomId) ; 
                                    Future<JsonObject> equivalent = client.findOne("rooms",search,new JsonObject()) ;  
                                    Function<JsonObject,Future<Room>> transit = 
                                     new Function<JsonObject,Future<Room>>(){
                                        @Override 
                                         public Future<Room> apply (JsonObject  initial){
                                            Room  capacitor = Room.RetrieveFromJson(initial) ; 
                                            Promise<Room> alias =  Promise.promise() ; 
                                            alias .complete(capacitor) ; 
                                            return alias.future () ; 
                                         }
                                     } ;  
                                    Future<Room> mapping  =     equivalent.compose(transit) ; 
                                     voltage.add( mapping) ;   
                                }
                            }
                        }
                    ) ;   
                Map<Integer,Set<Room>> sinusoid = new TreeMap<Integer,Set<Room>>() ;
                 // intersect = new TreeMap<Integer,Set<Room>>() ; 
                Future<Vector<Room>> resolved = TaskScheduler.MergeOrdered(voltage) ; 
                resolved.onSuccess( 
                    new Handler<Vector<Room>>(){
                        @Override 
                        public void handle(Vector<Room> vected){
                            Iterator<Room> sequence = vected.iterator() ; 
                            while(sequence.hasNext()){
                                Room phase = sequence.next() ; 
                                if(sinusoid.containsKey(phase.determineFloor())==false){
                                    Set<Room> current = new HashSet<Room>() ;  
                                    current.add( phase ) ; 
                                    sinusoid.put(phase.determineFloor(), current ) ;
                                }else{
                                    Set<Room> previous = sinusoid.get(phase.determineFloor ()) ; 
                                     previous.add(phase) ; 
                                }  //  if(!intersect.co)
                            }  
                            promise3.complete(sinusoid) ;
                          }
                    }
                ) ;
                 }
            }
        ) ;
        return oscillator ;  // null ; 
    }   
    public Future<Void> InsertTag(String roomId,String description){
        Future<Void> oscillator = Resonance.executeBlocking(
            new Callable<Void>(){
                @Override 
                public Void call(){ 
                    JsonObject delta  = new JsonObject ().put("roomId",roomId) ;
                    Future<JsonObject> initial = client.findOne("",delta,delta)  ;  
                     initial.onComplete(
                        new Handler<AsyncResult<JsonObject>>(){
                            @Override 
                            public void handle(AsyncResult<JsonObject> pending4){
                                if(pending4.succeeded()){
                                    JsonObject theta = pending4.result() ; 
                                    JsonArray verse = theta.getJsonArray("tags") ;  
                                    verse.add(description) ;     
                                    theta.remove("tags") ; 
                                    theta.put("tags",verse) ;
                                    client.updateCollection("",delta,theta, 
                                    new Handler<AsyncResult<MongoClientUpdateResult>>(){
                                        @Override 
                                        public void handle(AsyncResult<MongoClientUpdateResult> pending5){
                                            MongoClientUpdateResult updated = pending5.result() ;  
                                          //  Future<MongoClientUpdateResult> reserved = 
                                            client.findOne("",delta,delta).onComplete(
                                                new Handler<AsyncResult<JsonObject>>(){
                                                    @Override 
                                                    public void handle(AsyncResult<JsonObject> pending2){
                                                        if(pending2.succeeded()){
                                                            JsonObject voltage = pending2.result() ; 
                                                            Set<Vector<String>> nested = new HashSet<Vector<String>>() ;   
                                                            JsonArray sequenceL = voltage.getJsonArray("subsets") ;  
                                                            Iterator<Map.Entry<String,Object>>  convergence = voltage.iterator() ; 
                                                           /* while(convergence.hasNext()){
                                                                Map.Entry<String,Object> temps = convergence.next() ; 

                                                            }  */
                                                            for(int fc=0;fc<sequenceL.size();fc++){
                                                              Vector<String> phase = new Vector<String>() ; ///   Set<String> phase = new TreeSet<String>() ; // Vector<String>() ; 
                                                                JsonArray temps = sequenceL.getJsonArray(fc) ; 
                                                                for (int  fe =0;fe<temps.size();fe++){
                                                                    phase.add(temps.getString(fe)) ;  
                                                                }  
                                                                nested.add(phase) ;
                                                            }  
                                                            Future<Void> current = TaskScheduler.extend (description,nested) ;  
                                                            current.onComplete(
                                                                new Handler<AsyncResult<Void>>(){
                                                                    @Override 
                                                                    public void handle(AsyncResult<Void> impedance ){
                                                                        if(impedance.succeeded()){  
                                                                            Vector<String>[] inductor = nested.toArray( new Vector[nested.size()]) ;
                                                                            for (int fc=nested.size()/2;fc<nested.size();fc++){
                                                                                Vector<String> temps = inductor[fc]  ;  // nested.get(fc) ; 
                                                                                JsonArray within = new JsonArray(temps) ;    
                                                                                sequenceL.add(within) ; 
                                                                            }     
                                                                            voltage.remove("subsets") ;
                                                                            voltage.put("subsets",sequenceL) ; //replace("subsets",sequenceL) ; 
                                                                            client.updateCollection("tagsets",delta,voltage,
                                                                            new Handler<AsyncResult<MongoClientUpdateResult>>(){
                                                                                @Override 
                                                                                public void handle(AsyncResult<MongoClientUpdateResult> async4){
                                                                                    if(async4.succeeded()){

                                                                                    }
                                                                                }
                                                                            }) ;
                                                                        }
                                                                    }
                                                                }
                                                            ) ;
                                                        }
                                                    }
                                                }   
                                            ) ;
                                        }
                                    }) ;    
                                }
                            }
                        }
                     ) ;  
                    return null ; 
                }
            }
        ) ;  
        return oscillator ;  
    }    
    public Future<Set<Room>> DetermineSimilar(Set<String> initial){
        Future<Set<Room>> voltage = 
        Future.future(
            new Handler<Promise<Set<Room>>> (){
                @Override 
                public void handle(Promise<Set<Room>> promise3){
                    JsonArray sequence = new JsonArray(new Vector<String>(initial)) ; 
                    JsonObject coupled = new JsonObject().put("subsets",sequence) ;  // ("voltage",sequence) ;   
                    Set<Room> waveform  = new TreeSet<Room>() ; //  equivalent = new TreeSet<Room>() ;     //   Future<Lis>
                    Future<List<JsonObject>> future4 = client.find ("details",coupled) ;  
                    future4.onSuccess( 
                        new Handler<List<JsonObject>>(){
                            @Override 
                            public void handle(List<JsonObject> serial){
                                Iterator<JsonObject> current = serial.iterator() ; 
                                while(current.hasNext()){
                                    JsonObject phase = current.next() ; 
                                    Future<Room> equivalent = DetermineRoom(phase.getString("roomId")) ;  
                                    equivalent.onComplete(
                                        new Handler<AsyncResult<Room>> (){
                                            @Override 
                                            public void handle(AsyncResult<Room> pending4){
                                                if(pending4.succeeded()){
                                                    waveform.add(pending4.result()) ;
                                                } else{
                                                waveform.add(null) ; 
                                                }  
                                                if (waveform.size()==serial.size()){
                                                    promise3.complete (waveform)  ;  
                                                }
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
         return voltage ;  
    }    
    public Future<Set<String>> DetermineSimilarity(Set<String> roomIds){
        Vector<Future<JsonObject>>  capacitor =  new Vector<Future<JsonObject>>() ; 
        Iterator<String> sequence2 =  roomIds.iterator() ;  
        Set<String> serialised = new TreeSet<String>() ; 
        Future<Set<String>> equivalent = 
        Future.future(
            new Handler<Promise<Set<String>>>(){
                @Override  
                public void handle(Promise<Set<String>> promise4){
                    
                    while(sequence2.hasNext()){
                        String phase= sequence2.next() ; 
                       // serialised.add(phase) ; 
                        JsonObject delta = new JsonObject().put("roomId",phase) ; 
                        Future<JsonObject> future2 =   client.findOne ("preferences",delta,new JsonObject()) ;  
                        capacitor.add(future2) ;   
                    }    
                    Future<Vector<JsonObject>> reversed = TaskScheduler.MergeOrdered(capacitor) ;  
                
                    reversed.onSuccess(
                        new Handler<Vector<JsonObject>>(){
                            @Override 
                            public void handle(Vector<JsonObject> vected){  
                                JsonArray  verse = vected.get(0). getJsonArray("preferences") ;
                                Set<String> initial = new HashSet<String>(verse.getList()) ; 
                                Iterator<JsonObject> sequence =  vected.iterator() ; 
                                sequence.next() ; 
                                while(sequence.hasNext()){
                                    JsonObject temps = sequence.next () ; 
                                    Set<String> phase =  new TreeSet<String>() ;  
                                    verse = temps.getJsonArray("preferences") ; 
                                    Set<String> template = new HashSet<String>(verse.getList() ) ;  
                                    Iterator<String> multivibrator  = template.iterator() ; 
                                    while(multivibrator.hasNext ()){
                                         String entry = multivibrator.next() ;  
                                        if(initial.contains(entry)&&template.contains(entry)){
                                            phase.add(entry) ; 
                                        }
                                    }   
                                     initial =  phase ; // template ; 
                                }
                                promise4.complete(initial) ;
                            }
                        }
                    ) ;

                }
            }
        ) ;  
        return equivalent ;  
    } 
    public Future<Map<Integer,Set<Room>>> DetermineSimilarRooms(String roomId){
        Map<Integer,Set<Room>> initial = new TreeMap<Integer,Set<Room>>() ; 
        JsonObject search = new JsonObject().put("roomId",roomId) ; 
        Future<JsonObject> inductor = client.findOne("rooms",search,new JsonObject ()) ; 
        Future<Map<Integer,Set<Room>>> future3 = Resonance.executeBlocking(
            new Callable<Map<Integer,Set<Room>>>(){
                @Override 
                public Map<Integer,Set<Room>> call(){
                    Promise<Map<Integer,Set<Room>>> promise4 = Promise.promise() ; 
                    inductor.onComplete(
                        new Handler<AsyncResult<JsonObject>>(){
                            @Override 
                            public void handle(AsyncResult<JsonObject> pending3){
                                if(pending3.succeeded()){
                                    JsonObject verse = pending3.result() ; 
                                    JsonArray arrays = verse.getJsonArray("tags") ;  
                                    Set<String> setty = new TreeSet<String>(arrays.getList()) ; 
                                    Future<Set<Room>> equivalent = DetermineSimilar(setty) ; 
                                    equivalent.onSuccess(
                                        new Handler<Set<Room>>(){
                                            @Override 
                                            public void handle(Set<Room> capacitor){
                                                Iterator<Room> sequence = capacitor.iterator() ; 
                                                while(sequence.hasNext()){
                                                    Room phase =  sequence.next()  ;  //capacitor.next() ;   
                                                    Set<String> rooms = new TreeSet<String>(List.of(phase.determineRoomId(),roomId)) ;
                                                    Future<Set<String>> future4 =  DetermineSimilarity(rooms) ; // DetermineSimilarity(phase.determineRoomId(),roomId) ; //getKey(),roomId) ;
                                                    future4.onSuccess(  //Complete(
                                                        new Handler<Set<String>>(){
                                                            @Override 
                                                            public void handle(Set<String> elements){
                                                                if(!initial.containsKey(elements.size())){
                                                                    Set<Room>  current = new HashSet<Room>() ; 
                                                                    current.add(phase) ;  
                                                                    initial.put(elements.size (),current) ; 
                                                                 }else{
                                                                    initial.get(initial.size()).add(phase) ; 
                                                                 } 
                                                                if(initial.size()==capacitor.size()){
                                                                    promise4.complete(initial) ;            
                                                                }
                                                            }
                                                        }
                                                    ) ;
                                                    }
                                            }
                                        }
                                     );
                                }
                            }
                        }
                    ) ;
                    return  Future.await( promise4.future() ) ; // initial ; 
                }
            }
        ) ;
     return future3 ;    
    } 
    public Future<Room> UpdateRoom(String roomId,Map<String,String>  inductor){
        Future<Room > mapping = Promise.promise().future().transform(
            new Function<AsyncResult<Object>,Future<Room>> (){ //AsycnResult<Room>>(){
                 @Override 
                  public Future<Room> apply(AsyncResult<Object> future3){ 
                        Promise<Room> promise4 = Promise.promise() ;
                        Future<String> capacitor = Serialisers.UpdateGeneric(roomId,"roomId",inductor,"rooms",client) ;  
                        //  services.UpdateGeneric(roomId,"roomId",inductor,"rooms",client) ; 
                        Future<Room> equivalent = Future.future( 
                            new Handler<Promise<Room>>(){
                                @Override 
                                 public void handle(Promise<Room> pending4){
                                     //(Future<Room> pending4){ //(AsyncResult<Object> pending4){
                        capacitor.onSuccess(
                            new Handler<String>(){ //<Room>(){
                                @Override 
                                public void handle(String voided){  ///(Void voided){
                                    Future<Room> voltage = DetermineRoom(roomId) ;  
                                     voltage.onComplete(
                                        new Handler<AsyncResult<Room>>(){
                                            @Override 
                                            public void handle(AsyncResult<Room> accomodation){ //room4){
                                             /*  if (pending4.succeeded()){
                                                pending4.complete(accomodation.result()) ;      
                                                }else{
                                                    pending4.fail(accomodation.cause()) ;
                                                }  */  
                                                TaskScheduler.TransformerCoupling(accomodation,pending4) ;
                                            }
                                        }
                                     ) ;
                                }
                            }
                        ) ; 
                  }}) ;  
                  return equivalent ; 
                  }
            }
        ) ; 
        return mapping  ;
     }  
     public Future<Set<String>> SearchExact(String  initial){  
       // TreeSet<String> verse = new TreeSet<String>() ; 
        JsonArray arrays = new JsonArray() ; 
        arrays.add(initial) ; 
        JsonObject delta = new JsonObject().put("subsets",arrays) ; 
        Future<List<JsonObject>> capacitor =  client.find("",delta) ; //,new JsonObject()) ;  
        Promise<Set<String>> promise3 = Promise.promise () ; 
        capacitor.onComplete(  //Success(
            new Handler<AsyncResult<List<JsonObject>>>(){
                @Override 
                public void handle(AsyncResult<List<JsonObject>>  inductor){ // theta){
                    Set<String> equivalent = new TreeSet<String>() ;  
                    Function<List<JsonObject>,Set<String>> transistor =  // converter = 
                    new Function<List<JsonObject>,Set<String>>(){
                        @Override 
                        public Set<String> apply(List<JsonObject> serial){
                            Iterator<JsonObject> sequence = serial.iterator() ;   
                            Set<String> setty = new TreeSet<String>() ;  // transistor =
                            while(sequence.hasNext()){
                                JsonObject phase = new JsonObject() ;  
                                setty.add(phase.getString("roomId")) ; 
                            }  
                             return setty ;  
                        }  
                    } ; 
                    TaskScheduler.TransformerCoupling( inductor,promise3,transistor) ;
                }
            }
        ) ;  
      //  capacitor.onFai  
        return promise3.future() ; 
     }  
    public Future<Set<String>> SearchExactInclusive(Set<String> initial){ //And(Set<String> initial){
        Vector<Future<Set<String>>>  vected = new Vector<Future<Set<String>>>() ; 
        Iterator<String> iterator = initial.iterator()  ; 
        while(iterator.hasNext()){
            String phase = iterator.next() ; 
             Future<Set<String> > equivalent = SearchExact(phase) ; 
            vected.addElement (equivalent) ;  //(phase) ;
        }   
        Set<String> equivalent = new TreeSet<String>() ;
        Future<Set<String>> future4 =  
        Future.future(
            new Handler<Promise<Set<String>>>(){
                @Override 
                public void handle(Promise<Set<String>> promise4){
                    Future<Vector<Set<String>>> future3 =  TaskScheduler.MergeOrdered(vected) ; 
                  //  Set<String>
                   // Set<>
                    Map<String,Integer> inductor = new TreeMap<String,Integer>() ;
                    future3.onSuccess(
                        new Handler<Vector<Set<String>>>(){
                            @Override 
                            public void handle (Vector<Set<String>> voltage){// 11aaaaaaaaaaaaaaaaaaaaaaaa)
                                Iterator<Set<String>> sequence = voltage.iterator() ; 
                                while(sequence.hasNext()){
                                    Set<String> verse = sequence.next() ;   
                                    Iterator<String> current = verse.iterator( ) ; 
                                    while(current.hasNext()){  
                                        String temps = current.next() ;
                                    if(!inductor.containsKey(temps)){ 
                                        inductor.put(temps,Integer.valueOf(1)) ;
                                    } else{
                                        Integer previous = inductor.get(temps) ; 
                                        inductor.replace(temps,previous+1) ; 
                                    }    
                                    }
                                }  
                                Iterator<Map.Entry<String,Integer >> sequence2 = inductor.entrySet().iterator();  
                                while(sequence2.hasNext()){
                                    Map.Entry<String,Integer> entry2 = sequence2.next() ; 
                                    if(entry2.getValue().equals(Integer.valueOf(voltage.size()))){
                                        equivalent.add(entry2.getKey())  ;
                                    }  
                                }  
                            promise4.complete(equivalent) ;
                            }
                        }
                    ) ;  
                    future3.onFailure(
                        new Handler<Throwable>(){
                            @Override 
                            public void handle(Throwable Error){
                                promise4.fail(Error) ;  
                            }  
                        }
                    ) ;
                }
            } 
         );  
        return future4 ;  
    }  
    public Future<Set<String>> SearchExactExclusive(Set<String> voltage ){  //Or(Set<String> voltage){
        Promise<Set<String>> inductor = Promise.promise() ; 
        Iterator<String> iterator = voltage.iterator() ;  
      //  Vector<Future<>>      
      Set<String> capacitor = new TreeSet<String>() ;  
        Map<String,Integer> remapped = new HashMap<String,Integer>() ;  
        Promise<Integer> successor = Promise.promise() ; 
      while(iterator.hasNext()){
        Future<Set<String>> equivalent = SearchExact(iterator.next()) ;  //(voltage) ;  
        equivalent.onSuccess(  
            new Handler<Set<String>>(){
                @Override 
                 public void handle(Set<String> brackets){
                     Iterator<String>  sequence =brackets.iterator() ;   
                    capacitor.add (Integer.toString(brackets.hashCode())) ;  //add(brackets.hashCode().toString()) ;  
                    while(sequence.hasNext()){
                        String phase = sequence.next() ; 
                        if(!remapped.containsKey(phase)){
                            remapped.put(phase,Integer.valueOf(1)) ; 
                        }else{
                            remapped.put(phase,remapped.get(phase)+ Integer.valueOf(1)) ;
                        }   
                    }  
                    if(capacitor.size()==voltage.size ()){
                        successor.complete(voltage.size()) ;  //succeed(capacitor.size()) ;
                    }
                 }}).onFailure(
                    new Handler<Throwable>(){
                        @Override 
                        public void handle(Throwable Error){
                          //  successor.fail(voltage.size()) ;
                            capacitor.add(Error.toString()) ; 
                            if(capacitor.size()==voltage.size()){
                                successor.complete( capacitor.size()) ;
                            }
                        }
                    }
                 ) ;  }  
                successor.future().onSuccess(
                    new Handler<Integer>(){
                        @Override 
                        public void handle(Integer delta){
                   // if(capacitor.size()==voltage.size()){
                        Set<Map.Entry<String,Integer>> setty  =remapped.entrySet() ; 
                        Iterator<Map.Entry<String,Integer>> sequence = setty.iterator() ;  
                        Map<Integer,Set<String>> resonance = new TreeMap<Integer,Set<String>>() ; 
                        while(sequence.hasNext()){
                            Map.Entry<String,Integer> phase4 = sequence.next() ; 
                            if(!resonance.containsKey(phase4.getValue()*-1)){
                                resonance.put(phase4.getValue()*-1, new TreeSet<String>()) ;  
                            }  
                            resonance.get(phase4.getValue()*-1).add(phase4.getKey()) ;
                        }  
                        TreeSet<String> transistor = new TreeSet<String>() ; 
                        Iterator<Map.Entry<Integer,Set<String >>> transform = resonance.entrySet().iterator(); 
                         //  resonance.iterator() ;  // transistor.iterator() ; 
                        while(transform.hasNext()){
                            Map.Entry<Integer,Set<String>> previous = transform.next() ; 
                          Iterator<String> sequence3 = previous.getValue().iterator() ; 
                             //    Iterator<Set<String>>  sequence3  = previous.getValue().iterator() ;  
                            while(sequence3.hasNext()){
                                transistor.add(sequence3.next()) ;
                            }
                        }  
                       // promise
                    inductor.complete(transistor) ; 
                 //   }  
                 }
            }
        ) ;  
        return inductor.future() ; 
      } 
      public Future<String> InitialiseCommentSession(String roomId){
        Promise<String> voltage = Promise.promise() ; 
        JsonObject delta = new JsonObject().put("roomId",roomId) ; 
        
        Future<String> equivalent = client.insert("commentSessions",delta) ;  
        equivalent.onSuccess(
            new Handler<String>(){
                @Override 
                public void handle(String capacitor){ // sample){
                    JsonObject search = new JsonObject().put("_id",capacitor) ;  //sample) ; 
                    delta.put("roomId",search);
                    Future<MongoClientUpdateResult> future3 = client.updateCollection(
                        "commentSessions",search,delta 
                    ) ;  
                    future3.onSuccess(
                        new Handler<MongoClientUpdateResult >(){
                            @Override 
                             public void handle(MongoClientUpdateResult inductor){
                                  
                             }
                        }
                    ) ;
                  }
            }
        ) ; 
        return equivalent ; 
      }      
      public Future<Vector<String>> DetermineSubComments(String commentId){
            JsonObject delta = new JsonObject().put ("commentId",commentId) ; 
            Future<JsonObject> equivalent = client.findOne(  "subcomments",delta, new JsonObject() ) ;    
            Future<Vector<String>> capacitor =  
            Future.future (   
                new Handler<Promise<Vector<String>>>(){
                    @Override 
                    public void handle(Promise<Vector<String>> inductor){   
                    TaskScheduler.PersistEvent(equivalent,inductor,Resonance)   ; 
            equivalent.onSuccess( 
                new Handler<JsonObject> (){
                    @Override 
                    public void handle(JsonObject voltage){
                        JsonArray sequence = voltage.getJsonArray("elements") ; 
                    //    Set<String> reserve = new TreeSet<String>(sequence.getList()) ;  // remmaped   
                    Vector<String> reserve = new Vector<String> (sequence.getList()) ;
                         inductor.complete (reserve) ; 
                    }
                }
            ) ;  
 } }) ;
            return capacitor ; 
      }  
      public Future<Vector<Comment>> DetermineSubCommentsAccurate(String commentId){
            Future<Vector<String>> capacitor = DetermineSubComments(commentId) ;   
            Function<String,Future<Comment>> inductor  = 
            new Function<String,Future<Comment>>(){
                @Override 
                public Future<Comment> apply(String initial){  
                    JsonObject delta = new JsonObject().put("commentId",initial) ; 
                    Future<JsonObject> transfer = client.findOne("comments",delta,new JsonObject()) ;  
                    Future<Comment> sequence = transfer.map(Comment::RetrieveFromJson) ;
                    return sequence ; // null ; 
                }
            } ; 
          Promise<Vector<Comment>> equivalent =  Promise.promise () ; 
             Future<Vector<Comment>> inductance = TaskScheduler.MapVector(capacitor,inductor) ;
            return inductance ; // equivalent.future() ; 
      }
      public Future<Void> IncludeParent(String parentId,String childId){
         JsonObject theta = new JsonObject ().put("id",parentId) ; 
        Future<JsonObject> inductor = client.findOne ("subcomments",theta,new JsonObject()) ; 
        Promise<Void> promise3 = Promise.promise() ;   
        TaskScheduler.PersistEvent(  inductor,promise3, Resonance ) ;
        inductor.onSuccess (
            new Handler<JsonObject>(){ //<Void> (){
                @Override 
                public void handle( JsonObject voltage){ // jsons){ // voided){
                    JsonArray capacitor = voltage.getJsonArray("") ;     
                    capacitor.add(childId) ;    
                    voltage.put("",capacitor) ;    
                    Future<MongoClientUpdateResult> resolved = client.updateCollection("subcomments",theta,voltage) ;      
                    Future<MongoClientUpdateResult>  impedance = TaskScheduler.PersistEvent(resolved,promise3,Resonance) ;     
                    resolved.onSuccess(
                        new Handler<MongoClientUpdateResult>(){
                            @Override 
                            public void handle(MongoClientUpdateResult frequency){
                                promise3.complete (null) ;
                            }
                        }
                    ) ;
                }
            }
        ) ;   
        return promise3.future() ; 
      }  
      //  return inductor.future() ;   
    public Future<String> IncludeComment(String parentId,Comment comment){  
        Future<Boolean> voltageR = services.DetermineExists(comment.RetrieveUserId()) ; 
        Future<Boolean> voltageL = services.DetermineExists(comment.RetrieveRoomId()) ;   
       // Future<Room> voltageL = DetermineRoom (comment.RetrieveRoomId()) ; 
       // Future<User> voltageR = DetermineUser (comment.RetrieveUserId()) ;  
       //  Future<Void> equivalent = TaskScheduler. // services .   
        Future<Boolean>[] delta = new Future[]{voltageL,voltageR} ;
       Future<Void> pending  =  TaskScheduler.DetermineOscillation(delta) ; //(theta) ;
        JsonObject  theta =  Comment.SerialiseToJson(comment) ;    

        Future<String> inductor = client.insert("comments",theta ) ;  
        Future<String> converted = 
        Future.future (
            new Handler<Promise<String>>(){
                @Override 
                public void handle( Promise<String> promise4){    
                    Future<Void> remapped =  TaskScheduler.PersistEvent( pending , promise4,Resonance) ; // DetermineOscillator() ;
                    pending.onSuccess (
                         new Handler<Void> (){
                            @Override 
                            public void handle(Void voided){
                    inductor.onComplete(
                        new Handler<AsyncResult<String>>(){
                            @Override 
                            public void handle(AsyncResult<String>  pending4){ // sample){  
                                TaskScheduler.TransformerCoupling(pending4,promise4) ;
                                 JsonObject delta = new JsonObject ().put("id",pending4.result ()) ; 
                               Future<MongoClientUpdateResult> future3 = 
                                client.updateCollection ("comments",new JsonObject().put("_id",pending4.result()),delta) ;    
                                Future<MongoClientUpdateResult> transducer = TaskScheduler.PersistEvent(future3,promise4,Resonance) ;   
                                future3.onSuccess(
                                    new Handler<MongoClientUpdateResult>( ){
                                        @Override 
                                        public void handle(MongoClientUpdateResult result){   
                                            Future<Void> future3 =  IncludeParent( parentId,comment.RetrieveCommentId()) ;    
                                            TaskScheduler.PersistEvent(future3,promise4,Resonance) ;
                                            promise4.complete (pending4.result()) ;  
                                        }
                                    }
                                ) ;
                            }
                        }
                    ) ;  
                    }}) ;  
                 }
            }
        )  ;        
        return converted ; 
    }     
    public static  JsonObject SearchParam(String param4,String initial){
            JsonObject delta = new JsonObject().put(param4,initial) ;
         return delta ; // null ; 
    } 
    public static JsonObject SearchParamId(String initial){
        JsonObject equivalent = SearchParam("_id",initial) ;
        return equivalent ;  
    }
    public <C,R> Future<Vector<C>> RetrieveEquivalentAsync(String collection ,
    Future<Vector<R>> initial ,Function<R,JsonObject> convert ,Function<JsonObject,C> revert ){
        Function<R,Future<C>> inductor  = 
         new Function<R,Future<C>>(){ // new Function<String,Future<Comment>>(){
            @Override 
           /// public Future<Comment> apply (String param3){
            public Future<C> apply (R param4){
            JsonObject theta = convert.apply(param4)  ;  // new JsonObject().put("commentId","") ;
            Future<JsonObject> indicator = client.findOne(collection,theta, new JsonObject()) ;  
            Future<C> resolved =  indicator.map(revert) ;
            return resolved ; // null ; 
            } 
        } ;   
        Future<Vector<C>> capacitor  = TaskScheduler.MapVector(initial,inductor) ;
        return capacitor ; // null ; 
    }  
    public <C,R> Future<Vector<C>> RetrieveEquivalentSync(String collection,Vector<R> initial , 
    Function<R,JsonObject> convert,Function<JsonObject,C> revert){
        Function<R,Future<C>> inductor = 
        new Function<R,Future<C>> (){
            @Override 
            public Future<C> apply(R param4){
                 JsonObject theta = convert.apply  (param4) ;  
                Future<JsonObject>  indicator = client.findOne( collection, theta, new JsonObject())  ;  
                Future<C> voltage =   indicator.map(revert) ; 
                return voltage ; 
            }
        } ;   
        Future<Vector<C>> phase =  TaskScheduler.MapVectorInitial(initial,inductor) ;
        return phase ; //  null ;  
    }
    public Future<CommentSession> LoadCommentSession(String roomId){
        JsonObject delta  = new JsonObject().put("roomId",roomId) ; 
        Future<Boolean> status  =  DetermineExists(roomId) ;  
        Map<Comment,Vector<Comment>> inductor = new HashMap<Comment,Vector<Comment>> () ;    
        RoomServices reference = this ; 
        Future<CommentSession> equivalent = 
         Resonance.executeBlocking(
            new Callable<CommentSession >(){
                @Override 
                public CommentSession call( ){  
                    Future<JsonObject> future4 = client.findOne("commentsessions",delta,new JsonObject ()) ;  
                    Promise<CommentSession> promise4 = Promise.promise () ;    
                    Promise<String> sessionHolder= Promise.promise() ;    
                     future4.onSuccess (
                        new Handler<JsonObject> (){
                            @Override 
                            public void handle(JsonObject voltageR){ // theta ){
                                 String sessionId = voltageR.getString ("sessionId")  ; // commentId 
                               // Queue<Comment> resonance = new LinkedList<Comment> () ; 
                                sessionHolder.complete( sessionId)  ;   
                                Set<String> response = new TreeSet<String> () ;  
                                Future<Vector<String>>   future3 =  DetermineSubComments(sessionId) ;  
                                future3.onSuccess ( 
                                    new Handler<Vector<String>> ( ){
                                        @Override 
                                        public void handle(Vector<String> voltage){ // serial){
                                        Iterator<String> sequenceR = voltage.iterator() ;  
                                         Future<Vector<Comment>> sequenceL =  RetrieveEquivalentSync("comments", voltage, RoomServices::SearchParamId,Comment::RetrieveFromJson) ;  
                                        sequenceL.onSuccess (
                                            new Handler<Vector<Comment>>(){
                                                @Override 
                                                public void handle(Vector<Comment> voltage){   
                                            Queue<Comment> resonance = new LinkedList<Comment>(voltage) ; 
                                        while(sequenceR.hasNext()){ 
                                           String phase = sequenceR.next( ) ; 
                                            response.add(phase) ; 
                                      //  resonance.offer(phase) ;
                                        }
                                        while(response.size()>0){ 
                                            while(resonance.size( )>0){
                                                Comment phase = resonance.element() ; 
                                                resonance.poll( ) ;
                                                Vector<Comment> subComments = new Vector<Comment>() ; 
                                                response.add(phase.RetrieveCommentId()) ; 
                                                Future<Vector<Comment>> resolved =   reference.DetermineSubCommentsAccurate(phase.RetrieveCommentId()) ;  //DetermineId ) ;
                                                resolved.onSuccess(
                                                    new Handler<Vector<Comment>> (){
                                                        @Override 
                                                        public void handle(Vector<Comment> current ){
                                                            Iterator <Comment> sequence = current.iterator () ; 
                                                            while(sequence.hasNext ()) {
                                                                Comment temps =  sequence.next() ; 
                                                                subComments.add(temps) ; 
                                                            }
                                                             response.remove(phase.RetrieveCommentId()) ;
                                                        } 

                                                    }
                                                ) ;  
                                                inductor.put(phase,subComments) ;
                                            }  
                                        }  
                                        CommentSession reciprocal = new CommentSession(voltageR.getString("_id"),roomId) ;   
                                        reciprocal.SetInternal(null,inductor) ;   
                                        promise4.complete(reciprocal) ; 
                                        }
                                    }
                                ) ; 
                     }}) ;   }
                        }
                    ) ;    
                //Comment  
                
                    return Future.await(promise4.future())  ; // null ; 
                }
            }
        ) ;    
            return equivalent ; 
    }
    }  

 //}
