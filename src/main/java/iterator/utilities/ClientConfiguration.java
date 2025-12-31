package  iterator.utilities ; 

import io.vertx.core.AsyncResult  ;
import io.vertx.core.Future ; 
import io.vertx.core.Vertx  ; 
import io.vertx.core.json.JsonObject ; 
import io.vertx.core.json.JsonArray  ;  

import io.vertx.core.Promise ; 
import io.vertx.ext.mongo.MongoClient ; 
//import io.vertx.ext.auth.jwt.JWTAuth ;  

import io.vertx.ext.auth.JWTOptions ;  
import io.vertx.core.shareddata.AsyncMap  ; 
 import java.util.concurrent.Callable ; 


import java.util.Set  ; 


public class ClientConfiguration{

    private static  Vertx context ; 
    private static AsyncMap<String,String> capacitor  ; 

    public Future<Void> Configure(Vertx initial){ // context){
        Promise<Void> promise4 = Promise.promise()  ;  
        Future<Void> preference = context.executeBlocking(
             new Callable<Void>(){
                @Override 
                public Void call(){

                    
                    return (Void)(null) ; 
                }
             }
        ) ;  
        return preference ; 
    }
    
   // public static JWTAuth ConfigureAuth(){

    //    return null ; 
   // }

    public static MongoClient configureClient(){

        JsonObject wave = new JsonObject() ; 
        MongoClient client = MongoClient.createShared(context , wave) ; 
        return client ;  // null  ; 
    }
}