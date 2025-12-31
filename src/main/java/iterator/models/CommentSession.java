package iterator.models ; 
 
 import java.util.Arrays ; 
import java.util.Set ;  
import java.util.Map ; 
import java.util.Vector ; 

import java.util.TreeSet  ;  
import java.util.HashSet ;  

import io.vertx.core.json.JsonObject ; 
import io.vertx.core.json.JsonArray  ; 

import  iterator.models.CommentSession ; 
import iterator.models.Comment ; 
import iterator.utilities.TaskScheduler ; 
import iterator.utilities.Serialisers ; 
import iterator.models.NaryTree.NaryTreeNode ;
import iterator.models.NaryTree ; 

import java.util.Queue ; 
import java.util.LinkedList ; 
import java.util.Iterator ;  

/*
 *  Pending Oscillatory Tasks ;  
 *  Define The  Polymorphic Function   
 *   SetInternal (Comment , Map<Comment,Vector<Comment>>) 
 * 
 */
public class CommentSession{

    public String  sessionId ;  
    public String   roomId ;  
    public NaryTree<Comment> commentSession ;  

    public CommentSession(String param1,String param2){  
        this.sessionId = new String(param1)  ; 
        this.roomId = param2  ; 
        this.commentSession = new NaryTree<Comment>(null) ; 
        return ; 
    }  

    public void SetInternal(Comment parent,Map<Comment,Vector<Comment>> equivalent){  //(String parentCommentId,Map<Integer ,Vector<Comment>> initial){
        Queue<NaryTreeNode<Comment>> resonance = new LinkedList<NaryTreeNode<Comment>>() ; 
        Queue<Comment> conjugate = new LinkedList<Comment>() ; 
        NaryTreeNode<Comment> initial = new NaryTreeNode <Comment>(parent,null) ;  //null) ;    
        Set<Comment>  visited = new HashSet<Comment>() ; 
        resonance.offer( initial); 
        conjugate.offer(parent);     
        visited.add(parent) ; 
        while(resonance.size ()>0){
            NaryTreeNode<Comment> phase = resonance.element() ;
            resonance.poll() ;   
            Iterator<Comment> theta = equivalent.get(phase.context).iterator( ) ;   
            while(theta.hasNext()){
                Comment temps = theta.next () ;   
                NaryTreeNode<Comment> capsule = new NaryTreeNode<Comment>(temps,phase) ; 
                if(visited.contains(temps)==false){ //{continue ; } 
                phase.resonance.add(capsule) ;
                visited. add(temps) ; 
                resonance.offer(capsule) ; 
            }
            }
        }   
        this.commentSession = new NaryTree<Comment>(initial) ; 
    }    
    
    /*  Comment temps = conjugate.element() ;
            conjugate.poll() ;   Comment temps = conjugate.element() ;
            conjugate.poll() ;  */

    
}