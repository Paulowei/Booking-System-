package iterator;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.core.Future ; 
import io.vertx.core.AsyncResult ; 
 import io.vertx.core.Handler ; 

 import io.vertx.core.http.HttpServer ; 
 import io.vertx.core.http.HttpServerOptions ;  
import io.vertx.core.Vertx ; 
import io.vertx.ext.web.Router ;  
import io.vertx.ext.web.Route ;  

import java.util.Set ;
import java.util.TreeSet  ; 


public class MainVerticle extends AbstractVerticle {

  @Override 
  public void start(Promise<Void> initial){ 
    vertx = Vertx.vertx() ; 
    HttpServerOptions options = new HttpServerOptions() ; 
    options.setPort(8080) ; 
    options.setHost("") ; 
      HttpServer server = vertx.createHttpServer(options) ;  
      Router resonance = Router.router(vertx) ;  
      server.requestHandler(resonance) ;  
      server.exceptionHandler(
        new Handler<Throwable>(){
          @Override 
          public void handle(Throwable Error){

          }
        }
      ) ;    
    Future<HttpServer> pending4 = server.listen(8080) ; 
    pending4.onSuccess(
      new Handler<HttpServer>(){
        @Override 
        public void handle(HttpServer previous){
            initial.complete(null) ; 
          //  Set<String> elements = vertx.deploymentIDs()  ;
            
        }
      }
    ) ;
   }
 /*  @Override
  public void start(Promise<Void> startPromise) throws Exception {
    vertx.createHttpServer().requestHandler(req -> {
      req.response()
        .putHeader("content-type", "text/plain")
        .end("Hello from Vert.x!");
    }).listen(8888).onComplete(http -> {
      if (http.succeeded()) {
        startPromise.complete();
        System.out.println("HTTP server started on port 8888");
      } else {
        startPromise.fail(http.cause());
      }
    });
  } */
}
