package iterator.utilities;

import io.vertx.core.json.JsonObject ;  
import io.vertx.core.json.JsonArray  ;
import io.vertx.core.Promise  ; 
import io.vertx.core.Future ;  
import io.vertx.ext.mongo.MongoClient ;   
import io.vertx.ext.mongo.MongoClientUpdateResult ;  

import io.vertx.ext.mongo.MongoClientDeleteResult ; 
import io.vertx.core.Handler ; 
import io.vertx.core.AsyncResult ;  

import java.lang.reflect.Field;
import java.util.Arrays ; 
import java.util.Map ;  
import java.util.Set ;  

import java.util.TreeMap;
import java.util.TreeSet ;  
import java.util.HashSet ;    

import java.util.Collection ; 
import java.util.Vector ;  
import java.util.function.Function ; 
import java.util.Comparator ;  
import java.util.stream.Stream ;  
import java.util.stream.Collectors ;  


import java.util.Iterator ; 
import iterator.models.Room ; 
import iterator.models.User ; 
import iterator.models.Booking ;  
import    java.lang.Comparable ; 


public class Serialisers {   
   
   
   // public JsonObject SerialiseGeneric(){
   //     return null ; 
   // }  

      public static <R> JsonObject SerialiseToJson(R voltage){
         // throws Exception{ //(Object voltage)throws Exception{
      //  JsonObject equivalent = new JsonObject() ;  
      //  equivalent.put("roomId",this.determineRoomId()) ; 
       // equivalent.put()
        Field[] resonance = voltage.getClass().getFields() ; // this.getClass().getFields() ;   
        Map<String,Object> initial = new TreeMap<String,Object>() ;
        for(int fe=0;fe<resonance.length;fe++){
            Field phase = resonance[fe] ;  
            Object verse = null ;  
            try{
              verse = phase.get (voltage) ; 
              }catch(Exception exception){
                
              } //(this) ; //.toString() ; 
           // equuivalent.put (verse) ;  
        initial.put(phase.getName(),verse) ;
        }  
        JsonObject equivalent = new JsonObject(initial) ;
        return equivalent ;  
    }  

    public static <C> JsonArray ConvertToNestedJsonArray(Collection<Vector<C>> inductor){
        JsonArray resolved = new JsonArray() ; 
        Iterator<Vector<C>> wrapper4 = inductor.iterator() ; 
        while(wrapper4.hasNext()){
            Vector<C> temps = wrapper4.next() ;  
            Set<C> equivalent =  new TreeSet<C>(temps) ;  
            Iterator<C> within = equivalent.iterator() ;  // temps.iterator() ; 
            JsonArray voltage = new JsonArray() ;   
            while(within.hasNext()){
                voltage.add(within.next ()) ;
            }   
            resolved.add(voltage) ;
        }  
        return resolved ; 
    }    
    public <R> Iterator<String> PropertyIterator(R initial){
        Set<String> initial2 = new TreeSet<String>() ; 
        Field[] capacitor = initial.getClass().getFields( ) ; 
        for(int fc=0;fc<capacitor.length;fc++){
            Field temps = capacitor[fc] ; 
            Object mapping = null ; 
         try{  
            temps.get(initial ) ;  
        }catch(Exception exception){
            exception.printStackTrace() ; 
        }
            String verse = temps.getName() ;  
            initial2.add(verse)  ; 
        } 
        Iterator<String> sequence =   initial2.iterator() ; 
        return sequence ; 
    }  
    public  static <R> Map<String,Object> PropertyMap(R initial){
        Map<String,Object> inductor = new TreeMap<String,Object>() ; 
        Field[] capacitor =  initial.getClass().getFields() ; 
        for(int fe=0;fe<capacitor.length;fe++){
            Field phase = capacitor[fe] ; 
            Object mapping = initial ; 
            try{
             mapping = phase.get(initial) ; 
            }catch(Exception except){
                except.printStackTrace() ; 
            }
            inductor.put(phase.getName(),mapping) ;
        }  
        return inductor ; 
    }
    public static <C> Comparator<C> ResolveComparator(Class<C> indicator,Map<String,Integer> initial){ //(Function<String,Integer> initial){
        Comparator<C> dynamic = new Comparator<C>(){ // equivalent = new Comparator<C>(){
            @Override 
            public int compare(C delta,C theta){
                Map<String,Object> capacitor =  PropertyMap(delta) ; 
                Map<String,Object> inductor = PropertyMap(theta) ; 
                Set<Map.Entry<String,Object>> setValue = capacitor.entrySet() ; 
                Iterator<Map.Entry<String,Object>> sequence = setValue.iterator() ; 
                while(sequence.hasNext()){
                    Map.Entry<String,Object> temps =  sequence.next() ; 
                   // if(initial.containsKey(temps.getKey())){ 
                        Integer ints = initial.get(temps.getKey()) ;  
                        String notion = temps.getKey() ;  
                        if(!inductor.containsKey(notion)){continue ;  }
                        Integer  equivalent = ((Comparable)(capacitor.get(notion))).compareTo(inductor.get(notion)) ; 
                     /* *   if(equivalent.equals(temps.getValue())){//   if(capacitor.get(notion).compareTo(inductor.get(notion)).equals(temps.getValue())){
                            return Integer.valueOf(1) ; 
                        } 
                        if(equivalent.equals(temps.getValue ())*-1){
                            return Integer.valueOf(-1) ;
                        } 
                        return Integer.valueOf(0) ;  */
                   // }  
               // return equivalent*ints ;  //temps.getValue() ; 
                    if(equivalent*ints!=0){
                        return equivalent*ints ; 
                    }
            } 
                return  0 ; 
            } 
        } ;    
        return dynamic ; 
    }
        public static <C> Future<Void> resort(Class<C> indicator,
        Map<Integer ,Vector<C>> mappy,Map<String,Integer> details){ 
            Comparator<C> resolved = ResolveComparator(indicator,details) ; //mappy) ; 
            Set<Map.Entry<Integer,Vector<C>>> setty = mappy.entrySet() ; 
            Iterator<Map.Entry<Integer,Vector<C>>> iterands = setty.iterator() ;   
            Promise<Void> promise4 = Promise.promise() ; 
            Thread  thread4 = new Thread(){ 
                @Override 
                public void run(){
            while(iterands.hasNext ()){
                Map.Entry<Integer,Vector<C>> phase = iterands.next() ; 
                Vector<C> serial = phase.getValue() ; 
              //  C[] voltage = serial.toArray(new C[serial.size()]) ; 
              //  Arrays.sort( voltage,resolved) ;   
                Object[] buffer = new Object[serial.size()] ; 
                Set<C>  equivalent = new TreeSet<C>(resolved) ; 
                Iterator<C> sequence2 =   serial.iterator() ; 
                while(sequence2.hasNext()){
                    C phase3 = sequence2.next() ; 
                    equivalent.add(phase3) ; 
                }  
               // serial = new Vector<C>(equivalent) ;  
              sequence2 =   equivalent.iterator () ;  
              serial.clear() ; 
            while(sequence2.hasNext()){
                serial.add(sequence2.next()) ; 
            }
               // C[] arrays = new C[serial.size()] ; 
              //  Stream<C> streams = serial.stream() ; 
              //  streams.sortParallel(resolved) ;  
              //  Vector<C> vected = new Vector<C>(streams.collect(Collectors.toList())) ;  
               //   for(int fe=0;fe<serial.size ();fe++){
              //      C temps = vected.get(fe) ; 
              //      serial.set(fe,temps) ; 
               //   }
            }   
            promise4.complete(null) ; 
        } 
     } ;  
     thread4.start () ; 
    return promise4.future() ;
    }  
    public static <R> Future<Set<R>> GenericRetrieval(String collection, String identity, 
    Set<String> initial,Function<JsonObject,R> synthensize,MongoClient transistor){
        Vector<Future<JsonObject>> voltage = new Vector<Future<JsonObject>>() ; 
        Iterator<String> sequence = initial.iterator() ; 
        return Promise.promise ().future().compose(
            new Function<Object,Future<Set<R>>> (){
                @Override 
                public  Future<Set<R>> apply(Object param3 ){
                    Future<Set<R>> future4 = 
                    Future.future(
                        new Handler<Promise<Set<R>>>(){
                            @Override
                            public void handle(Promise<Set<R>> queries){

                              //  return null ;   
                               Set<R> inverse = new HashSet<R>() ; 
                            while(sequence.hasNext ()){
                                String phase = sequence.next() ; 
                                JsonObject search = new JsonObject().put("identity",phase) ;  
                               // Future<JsonObject> inductor =  client   
                               Future<JsonObject> inductor = transistor.findOne(collection,search,new JsonObject()) ; 
                           //  sequence.add (inductor ) ;   
                            voltage.add(inductor) ;
                            }  
                         Future<Vector<JsonObject>> future3 = TaskScheduler.MergeOrdered(voltage) ;  
                        future3.onSuccess(
                            new Handler<Vector<JsonObject>>(){
                                @Override 
                                public void handle(Vector<JsonObject> serial){
                                    Iterator<JsonObject> within = serial.iterator() ; 
                                    while(within.hasNext()){
                                        JsonObject current =within.next() ; 
                                    R template = synthensize.apply(current) ; 
                                    inverse.add(template) ; 
                                    }  
                                     queries.complete(inverse ) ; 
                                }
                            }
                        ).onFailure(
                            new Handler<Throwable>( ){
                                @Override 
                                public void handle(Throwable Error){
                                    queries.fail(Error) ; 
                                }
                            }
                        ) ;
                            }
                        }
                    ) ;
                    return future4 ;  // null ;  
                }
            }
        ) ; 
    }  
    public static Future<String> UpdateGeneric(String identity,String idTag,
    Map<String,String> capacitor,String collection,MongoClient client){
        JsonObject theta = new JsonObject().put(idTag,identity) ; 
        Future<JsonObject> future3 = client.findOne(collection,theta,new JsonObject()) ; 
        //   Future<MongoClient>  // Future<String> 
        Future<String> inductor = 
        Future.future(
            new Handler<Promise<String>>(){
                @Override 
                public void handle(Promise<String> param3){ // equivlent ){
                    future3.onComplete (
                         new Handler<AsyncResult<JsonObject>>(){
                            @Override 
                            public void handle(AsyncResult<JsonObject>  pending2){
                                if(pending2.succeeded()){
                                    JsonObject result = pending2.result() ; 
                                    Iterator<Map.Entry<String,Object>> iterator = result.iterator(); 
                                    JsonObject delta = new JsonObject () ;
                                    while(iterator.hasNext()){
                                        Map.Entry<String,Object> entry = iterator.next() ;  
                                        String temps = entry.getKey() ;
                                        if(capacitor.containsKey(entry.getKey())){
                                            delta.put(entry.getKey(),capacitor.get(temps) ) ;
                                        }else{
                                            delta.put(temps,entry.getValue()) ;
                                        }
                                    }  
                                    delta.put(idTag,identity) ; 
                                    Future<MongoClientUpdateResult> future4 = client.updateCollection(collection,theta,delta) ; 
                                    future4.onSuccess( 
                                        new Handler<MongoClientUpdateResult>(){
                                            @Override 
                                            public void handle(MongoClientUpdateResult update){
                                                param3.complete(identity) ; 
                                            }
                                        }
                                    ) ; 
                                    future4.onFailure(
                                        new Handler<Throwable>(){
                                            @Override 
                                            public void handle(Throwable Error){
                                                param3.fail(Error) ; 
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
        return inductor ; 
    }   
    public static <R,C> Function<R,Future<C>> SynthesizeAsync(R element,Function<R,JsonObject> initialL, 
    Function<JsonObject,C> kernel,MongoClient client ){
        JsonObject voltage = initialL.apply (element) ; 
        Future<JsonObject> future3 = client.findOne ("",voltage,new JsonObject()) ;   
        Function<R,Future<C>> resolved = 
        new Function<R,Future<C>>(){
            @Override 
            public Future<C> apply(R param4){

                future3.onComplete(
                    new Handler<AsyncResult<JsonObject>> ( ){
                        @Override 
                        public void handle(AsyncResult<JsonObject> pending4){
                            
                        }
                    }
                ) ;
                return null  ; 
            }
        } ;
        return resolved ; // null ;  
    }
}

