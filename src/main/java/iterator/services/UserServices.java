package iterator.services;

import io.vertx.core.json.JsonObject;
import io.vertx.core.Future;
import io.vertx.core.AsyncResult;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.Handler;

import java.util.Set;
import java.util.Map;
import java.util.TreeSet;
import java.util.TreeMap;
import java.util.HashSet;
import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import java.util.HashMap;

import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.JsonArray;

import java.util.concurrent.Callable;
import java.util.Vector;
import java.util.function.Function;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Collections;

import io.vertx.ext.auth.HashingStrategy;
import io.vertx.ext.mongo.MongoClient;
import io.vertx.ext.mongo.MongoClientUpdateResult;

import iterator.models.User;
import iterator.models.Room;
import iterator.utilities.Serialisers;
import iterator.utilities.TaskScheduler;

public class UserServices {

    private RoomServices services;
    private MongoClient client;
    private static HashingStrategy voltage; // hashing ;
    private Vertx Resonance;
    static {
        voltage = HashingStrategy.load();
        // client = MongoClient.createShared() ;
    }

    public UserServices(Vertx initial) {
        Resonance = initial;
        client = MongoClient.createShared(initial, new JsonObject());

    }

    public Future<Boolean> ValidateHash(String UserId, String password) {
        JsonObject searchQuery = new JsonObject().put("UserId", UserId);
        Future<Boolean> current = Resonance.executeBlocking(
                new Callable<Boolean>() {
                    @Override
                    public Boolean call() {
                        Future<JsonObject> concepts = client.findOne("", searchQuery, searchQuery);

                        return Boolean.valueOf(false);
                    }
                });
        return current;
    }

    public Future<Boolean> ValidateUser(String userId) { // ,String password){
        Promise<Boolean> promise4 = Promise.promise();
        // Future<Boolean> initial = ValidateHash(userId,userId) ;
        JsonObject Query = new JsonObject().put(userId, userId);
        Future<JsonObject> current = client.findOne("", Query, new JsonObject()); // Query) ;
        current.onComplete(
                new Handler<AsyncResult<JsonObject>>() {
                    @Override
                    public void handle(AsyncResult<JsonObject> pending3) {
                        if (pending3.succeeded()) {
                            JsonObject content = pending3.result();

                            /*
                             * Future<Boolean> conjugate = ValidateHash(userId,password) ;
                             * conjugate.onComplete(
                             * new Handler<AsyncResult<Boolean>>(){
                             * 
                             * @Override
                             * public void handle(AsyncResult<Boolean> pending4){
                             * if(pending4.succeeded()){
                             * if(pending4.result().equals(Boolean.valueOf(true))){
                             * promise4.complete(Boolean.valueOf(true)) ;
                             * }
                             * }
                             * }
                             * }
                             */
                            // } } }
                            // ) ;
                            if (content.getString("userId") != null) {
                                promise4.complete(Boolean.valueOf(true));
                            } else {
                                promise4.complete(Boolean.valueOf(false));
                            }
                        } else {
                            promise4.fail(new Throwable());
                        }
                    }
                });
        return promise4.future(); // null ;
    }

    public Future<Boolean> ValidateUserAuth(String userId, String password) {
        Promise<Boolean> resonance = Promise.promise();
        // JsonObject initial = new JsonObject().put( "userId",userId) ;
        Future<Boolean> equivalent = ValidateUser(userId);
        equivalent.onSuccess(
                new Handler<Boolean>() {
                    @Override
                    public void handle(Boolean defined) {
                        if (Boolean.valueOf(true).equals(defined)) {
                            Future<Boolean> capacitor = ValidateHash(userId, password);
                            capacitor.onComplete(
                                    new Handler<AsyncResult<Boolean>>() {
                                        @Override
                                        public void handle(AsyncResult<Boolean> pending3) {
                                            if (pending3.succeeded()) {
                                                resonance.complete(pending3.result());
                                            } else {
                                                resonance.fail(pending3.cause());
                                            }
                                        }
                                    });
                        } else {
                            resonance.complete(Boolean.valueOf(false));
                        }
                    }
                });
        return resonance.future(); // result() ;
    }

    public Future<User> RetrieveUser(String UserId) {
        Promise<User> promise4 = Promise.promise();
        JsonObject delta = new JsonObject();
        delta.put("userId", UserId);
        Future<JsonObject> json3 = client.findOne("users", delta, new JsonObject());
        json3.onComplete(
                new Handler<AsyncResult<JsonObject>>() {
                    @Override
                    public void handle(AsyncResult<JsonObject> pending3) {
                        if (pending3.succeeded()) {
                            User remapped = User.RetrieveFromJson(pending3.result());
                            promise4.complete(remapped);

                        } else {
                            promise4.fail(pending3.cause());
                        }
                    }
                });
        Future<User> justified = promise4.future();
        return justified;
    }

    public Future<String> insertHashAuth(String userId, String password) {
        JsonObject transformer = new JsonObject().put("userId", userId);
        String HashedString = new String(); // strategy.hash() ;
        transformer.put("password", password);
        Promise<String> promise4 = Promise.promise();
        client.insert("", transformer)
                .onSuccess(new Handler<String>() {
                    @Override
                    public void handle(String verse) {
                        promise4.complete(verse);
                    }
                });
        return promise4.future();
    }

    public Future<String> InsertUser(User capacitor, String password) { // throws Exception { // voltage){
        JsonObject inductor = Serialisers.SerialiseToJson(capacitor);
        Promise<String> promise3 = Promise.promise();
        Future<String> future3 = client.insert("", inductor);
        future3.onComplete(
                new Handler<AsyncResult<String>>() {
                    @Override
                    public void handle(AsyncResult<String> pending4) {
                        if (pending4.succeeded()) {
                            String userId = pending4.result();
                            Future<String> future4 = insertHashAuth(userId, password);
                            future4.onSuccess(
                                    new Handler<String>() {
                                        @Override
                                        public void handle(String delta) {
                                            JsonObject theta = new JsonObject().put("$set",
                                                    new JsonObject().put("userId", userId));
                                            JsonObject search = new JsonObject().put("_id", userId);
                                            Future<MongoClientUpdateResult> inductor = client.updateCollection("users",
                                                    search, theta);
                                            inductor.onSuccess(
                                                    new Handler<MongoClientUpdateResult>() {
                                                        @Override
                                                        public void handle(MongoClientUpdateResult updates) {

                                                            promise3.complete(userId); // *(userId) ; //(delta) ;
                                                        }
                                                    }).onFailure(
                                                            new Handler<Throwable>() {
                                                                @Override
                                                                public void handle(Throwable Error) {
                                                                    promise3.fail(Error);
                                                                }
                                                            });
                                        }
                                    });
                        }
                    }
                });
        return promise3.future(); /// null ;
    }

    public Future<Void> UpdateUser(String userId, User delta) throws Exception {
        JsonObject theta = Serialisers.SerialiseToJson(delta);
        theta.put("userId", theta);
        Future<Void> resonance = Future.future(
                new Handler<Promise<Void>>() {
                    @Override
                    public void handle(Promise<Void> promise3) {
                        JsonObject unique = new JsonObject().put("$set", theta);
                        client.updateCollection("users", new JsonObject().put("userId", userId), unique).onComplete(
                                new Handler<AsyncResult<MongoClientUpdateResult>>() {
                                    @Override
                                    public void handle(AsyncResult<MongoClientUpdateResult> pending4) {
                                        if (pending4.succeeded()) {
                                            promise3.complete(null);
                                        } else {
                                            // promise3.fail(promise4.cause()) ;
                                            promise3.fail(pending4.cause());
                                        }
                                    }
                                });
                    }
                });
        return resonance;
    }

    public Future<Map<Integer, Set<Room>>> PreviousRooms(String userId) {
        Promise<Map<Integer, Set<Room>>> promise4 = Promise.promise();
        Map<Integer, Set<Room>> equivalent = new TreeMap<Integer, Set<Room>>();
        JsonObject frequency = new JsonObject().put("userId", userId);
        // Future<JsonObject> future4 = client.find("",frequency,new JsonObject() ) ;
        /*
         * future4.onComplete(
         * new Handler<AsyncResult<JsonObject>>(){
         * 
         * @Override
         * public void handle(AsyncResult<JsonObject> pending4){ // crescent){
         * if(pending4.succeeded()){
         * JsonObject brackets = pending4.result() ;
         * Iterator<Map.Entry<String,Object>> serial = brackets.iterator() ;
         * while(serial.hasNext()){
         * Map.Entry <String,Object> temps = serial.next() ;
         * JsonArray serial =
         * }
         * }
         * }
         * }
         * ) ;
         */
        Future<List<JsonObject>> future4 = client.find("", frequency);
        future4.onSuccess(
                new Handler<List<JsonObject>>() {
                    @Override
                    public void handle(List<JsonObject> oscillator) {
                        Iterator<JsonObject> modulator = oscillator.iterator();
                        while (modulator.hasNext()) {
                            JsonObject temps = modulator.next();
                            String roomId = temps.getString("roomId"); // determineRoomId() ; //getRoomId() ;
                            Future<Room> future3 = services.DetermineRoom(roomId);
                            future3.onComplete(
                                    new Handler<AsyncResult<Room>>() {
                                        @Override
                                        public void handle(AsyncResult<Room> pending3) {
                                            Room subject = pending3.result();
                                            if (!equivalent.containsKey(subject.determineTier())) {
                                                Set<Room> initial = new HashSet<Room>();
                                                initial.add(subject);
                                                equivalent.put(subject.determineTier(), initial);
                                            } else {
                                                Set<Room> previous = equivalent.get(subject.determineTier());
                                                previous.add(subject);
                                            }
                                        }
                                    });
                        }
                    }
                });
        return promise4.future();
    }

    public Future<Boolean> login(String email, String password) { // throws Exception {
        Promise<Boolean> promise4 = Promise.promise();
        JsonObject delta = new JsonObject().put("email", email); // jsons4
        Future<JsonObject> searched = client.findOne("users", delta, delta);
        searched.onSuccess(
                new Handler<JsonObject>() {
                    @Override
                    public void handle(JsonObject previous) {
                        String userId = previous.getString("userId");
                        Future<Boolean> reserved = ValidateHash(userId, password);
                        reserved.onComplete(
                                new Handler<AsyncResult<Boolean>>() {
                                    @Override
                                    public void handle(AsyncResult<Boolean> pending) { /// verse){
                                        if (pending.succeeded()) { // (verse.succeeded()){
                                            JsonObject theta = new JsonObject().put("userId", userId);
                                            theta.put("$set", new JsonObject().put("status", "login"));
                                            client.updateCollection("loginStatus", delta, theta,
                                                    new Handler<AsyncResult<MongoClientUpdateResult>>() {
                                                        @Override
                                                        public void handle(AsyncResult<MongoClientUpdateResult> prior) {
                                                            if (prior.succeeded()) {
                                                                promise4.complete(Boolean.valueOf(true));
                                                            } else {
                                                                promise4.complete(Boolean.valueOf(false)); // fail(Boolean.valueOf(false))
                                                                                                           // ;
                                                            }
                                                        }
                                                    });
                                        } else {
                                            promise4.fail(pending.cause()); // promise4.fail(verse.cause()) ;
                                        }
                                    }
                                });
                    }
                });
        return promise4.future();
    }

    public Future<Void> logout(String userId) {
        Future<Void> equivalent = Future.future(
                new Handler<Promise<Void>>() {
                    @Override
                    public void handle(Promise<Void> promise4) {
                        JsonObject theta = new JsonObject().put("userId", userId);
                        Future<Boolean> initial = ValidateUser(userId);
                        initial.onComplete(
                                new Handler<AsyncResult<Boolean>>() {
                                    @Override
                                    public void handle(AsyncResult<Boolean> pending3) {
                                        if (pending3.succeeded()) {
                                            if (Boolean.valueOf(true).equals(pending3.result())) {
                                                JsonObject delta = new JsonObject().put("status", false);
                                                JsonObject voltage = new JsonObject().put("$set", delta);
                                                client.updateCollection("loginStatus", theta, voltage,
                                                        new Handler<AsyncResult<MongoClientUpdateResult>>() {
                                                            @Override
                                                            public void handle(
                                                                    AsyncResult<MongoClientUpdateResult> pending4) {
                                                                if (pending4.succeeded()) {
                                                                    promise4.complete(null);
                                                                } else {
                                                                    promise4.fail(pending4.cause());
                                                                }

                                                            }
                                                        });
                                            }
                                        } else {
                                            promise4.fail(pending3.cause());
                                        }
                                    }
                                });
                    }
                });
        return equivalent;
    }

    public Future<Void> InsertPreference(String userId, String dynamics) {
        Future<Void> oscillator = Future.future(
                new Handler<Promise<Void>>() {
                    @Override
                    public void handle(Promise<Void> promise4) {
                        JsonObject theta = new JsonObject().put("userId", userId);
                        Future<JsonObject> initial = client.findOne("preferences", theta, theta);
                        initial.onComplete(
                                new Handler<AsyncResult<JsonObject>>() {
                                    @Override
                                    public void handle(AsyncResult<JsonObject> pending3) {
                                        if (pending3.succeeded()) {
                                            JsonObject capacitor = pending3.result();
                                            JsonArray equivalent = pending3.result().getJsonArray("versatile");
                                            equivalent.add(dynamics);
                                            Set<Vector<String>> remapped = new HashSet<Vector<String>>();
                                            JsonArray inverse = pending3.result().getJsonArray("preferences");
                                            for (int fc = 0; fc < inverse.size(); fc++) {
                                                JsonArray current = inverse.getJsonArray(fc);
                                                Vector<String> temps = new Vector<String>();
                                                for (int fe = 0; fe < current.size(); fe++) {
                                                    temps.add(current.getString(fe));
                                                }
                                                remapped.add(temps);
                                            }
                                            Set<String> altered = new TreeSet<String>();
                                            altered.add(dynamics);
                                            Future<Void> converted = TaskScheduler.SubsetsTheta(altered, remapped);
                                            converted.onSuccess(
                                                    new Handler<Void>() {
                                                        @Override
                                                        public void handle(Void nulls) {
                                                            JsonArray inductor = Serialisers
                                                                    .ConvertToNestedJsonArray(remapped);
                                                            // equivalent.remove("preferences") ;
                                                            // equivalent.put("preferences",inductor) ;//
                                                            // inverse.put("preferences",inductor) ;
                                                            capacitor.remove("preferences");
                                                            capacitor.put("preferences", inductor);
                                                            client.updateCollection("", theta, capacitor).onSuccess( // inverse).onSuccess(
                                                                    new Handler<MongoClientUpdateResult>() {
                                                                        @Override
                                                                        public void handle(
                                                                                MongoClientUpdateResult alterations) {
                                                                            promise4.complete(nulls);
                                                                        }
                                                                    });
                                                        }
                                                    });
                                        }
                                    }
                                });
                    }
                });

        return oscillator;
    }

    public Future<Future<Map<Integer, Set<Room>>>> SuggestAlternatives(String userId) {
        Promise<Future<Map<Integer, Set<Room>>>> theta = Promise.promise();
        JsonObject initial = new JsonObject().put("userId", userId);
        Future<List<JsonObject>> future4 = client.find("preferences", initial);
        future4.onSuccess(
                new Handler<List<JsonObject>>() {
                    @Override
                    public void handle(List<JsonObject> serial) {
                        Iterator<JsonObject> sequence = serial.iterator();
                        // Future<Vector<Room>> capacitor =
                        Promise<Map<Integer, Set<Room>>> inductor = Promise.promise(); // Promise<Vector<Room>> inductor
                                                                                       // = Promise.promise() ;
                        // Vector<Futur>
                        Map<Integer, Set<Room>> links = new TreeMap<Integer, Set<Room>>();
                        Set<Integer> notifier = new TreeSet<Integer>(); // final int[] notifier = new int[2] ;
                        while (sequence.hasNext()) {
                            JsonObject temps = sequence.next();
                            JsonArray terms = temps.getJsonArray("subset");
                            Set<String> setty = new TreeSet<String>(terms.getList()); // vected new
                                                                                      // Vector<String>(terms.getList())
                                                                                      // ;
                            /*
                             * Iterator<String> capacitor = vected.iterator() ;
                             * while(capacitor.hasNext()){
                             * String current = capac
                             * }
                             */
                            Future<Set<Room>> dynamics = services.DetermineSimilar(setty);
                            if (links.containsKey(setty.size()) == false) {
                                links.put(setty.size(), new HashSet<Room>());
                            }
                            Set<Room> verse = links.get(setty.size());
                            dynamics.onComplete(
                                    new Handler<AsyncResult<Set<Room>>>() {
                                        @Override
                                        public void handle(AsyncResult<Set<Room>> pending5) {
                                            notifier.add(dynamics.hashCode());
                                            if (pending5.succeeded()) {
                                                Set<Room> previous = pending5.result();
                                                Iterator<Room> sinusoid = previous.iterator();
                                                while (sinusoid.hasNext()) {
                                                    Room temps = sinusoid.next();
                                                    verse.add(temps);
                                                }
                                                if (notifier.size() == serial.size()) {
                                                    inductor.complete(links);
                                                }
                                            }
                                        }
                                    });
                        }
                        theta.complete(inductor.future());
                    }
                });
        return theta.future(); // null ;
    }

    public Future<Void> InsertPrefences(String userId, Set<String> capacitor) {
        // voltage){
        // Promise<Void> resonance = Promise.promise() ;
        String[] inductor = capacitor.toArray(new String[capacitor.size()]);
        Future<Vector<Set<String>>> future3 = TaskScheduler.subsets(capacitor, inductor, Resonance);
        Future<Void> oscillator = future3.compose(
                new Function<Vector<Set<String>>, Future<Void>>() {
                    @Override
                    public Future<Void> apply(Vector<Set<String>> vected) {
                        Iterator<Set<String>> sequence = vected.iterator();
                        Vector<Future<String>> instances = new Vector<Future<String>>();
                        while (sequence.hasNext()) {
                            Set<String> temps = sequence.next(); // vected.next() ;
                            // Vector<Future<String>> instances = new Vector<Future<String>>() ;
                            JsonArray equivalent = new JsonArray(new Vector<String>(temps));
                            JsonObject voltage = new JsonObject().put("config", equivalent);
                            voltage.put("userId", userId);
                            Future<String> resistor = client.insert("", voltage); // new
                                                                                  // JsonObject().put("üserId",userId),voltage);
                            instances.add(resistor);
                        }
                        Future<Vector<String>> multivibrator = TaskScheduler.MergeOrdered(instances);
                        Future<Void> converted = multivibrator.transform(
                                new Function<AsyncResult<Vector<String>>, Future<Void>>() {
                                    @Override
                                    public Future<Void> apply(AsyncResult<Vector<String>> pending4) {
                                        Promise<Void> alias = Promise.promise();
                                        if (pending4.succeeded()) {
                                            alias.complete(null);
                                            return alias.future();
                                        }
                                        // return null ;
                                        alias.fail(pending4.cause());
                                        return alias.future();
                                    }
                                });
                        return converted; // null ;
                    }
                });
        return oscillator; // resonance.future() ;
    }

    public Future<String> InsertBooking(String userId, String roomId) {
        Promise<String> promise3 = Promise.promise();
        Future<Boolean> inductor = ValidateUser(userId);
        inductor.onSuccess(
                new Handler<Boolean>() {
                    @Override
                    public void handle(Boolean predicate) {
                        if (predicate.equals(Boolean.valueOf(true))) {
                            Future<String> oscillator = services.InsertBooking(userId, roomId);
                            oscillator.onComplete(
                                    new Handler<AsyncResult<String>>() {
                                        @Override
                                        public void handle(AsyncResult<String> pending3) {
                                            if (pending3.succeeded()) {
                                                promise3.complete(pending3.result());
                                            } else {
                                                promise3.fail(pending3.cause());
                                            }
                                        }
                                    });
                        } else {
                            promise3.fail(new Throwable());
                        }
                    }
                });
        return promise3.future(); // null ;
    }

    public Future<Set<String>> SecureBookingPolyphase(String userId, Set<String> initial) {
        Future<Set<String>> oscillator = Future.future(
                new Handler<Promise<Set<String>>>() {
                    @Override
                    public void handle(Promise<Set<String>> promise4) {
                        Vector<Future<String>> vected = new Vector<Future<String>>();
                        Iterator<String> sequence = initial.iterator();
                        while (sequence.hasNext()) {
                            String temps = sequence.next();
                            Future<String> equivalent = services.InsertBooking(userId, temps);
                            vected.addElement(equivalent);

                        }
                        Future<Map<Integer, String>> vertx = TaskScheduler.MergeResolved(vected);
                        vertx.onSuccess(
                                new Handler<Map<Integer, String>>() {
                                    @Override
                                    public void handle(Map<Integer, String> previous) {
                                        Set<String> capacitor = new TreeSet<String>(previous.values());
                                        promise4.complete(capacitor);
                                    }
                                });
                    }
                });
        return oscillator; // null ;
    }

    public Future<String> WithDrawBooking(String userId, String roomId) { // String BookingId){
        Future<String> resonance = Resonance.executeBlocking(
                new Callable<String>() {
                    @Override
                    public String call() {
                        JsonObject theta = new JsonObject().put("userId", userId);
                        theta.put("roomId", roomId);
                        Future<JsonObject> waveform = client.findOne("bookings", theta, new JsonObject());
                        // Promise<String> pro
                        /*
                         * waveform.onSuccess(
                         * new Handler<JsonObject>(){
                         * 
                         * @Override
                         * public void handle(JsonObject message){
                         * if(message.contains("bookingId")){
                         * String bookingId = message.getString("bookingId") ;
                         * Future<String> inductor = services.WithDrawBooking(bookingId) ;
                         * 
                         * }
                         * }
                         * }
                         * ) ;
                         */
                        Function<JsonObject, String> capacitor = new Function<JsonObject, String>() {
                            @Override
                            public String apply(JsonObject initial) {
                                if (initial.containsKey("bookingId")) {
                                    // return null ;
                                    String bookingId = initial.getString("bookingId"); // message.getString("bookingId")
                                                                                       // ;
                                    Future<String> inductor = services.WithdrawBooking(bookingId);
                                    String retrieved = Future.await(inductor);
                                    return retrieved;
                                } else {
                                    return null;
                                }
                            }
                        };
                        Future<String> voltage = waveform.map(capacitor);
                        return Future.await(voltage);
                    }
                });

        return resonance;
    }

    public Future<String> WithHoldBooking(String userId, String roomId, long duration) {
        Future<String> future4 = Future.future(
                new Handler<Promise<String>>() { // Callable<Promise<String>>(){
                    @Override
                    public void handle(Promise<String> inductor) {
                        Future<Boolean> current = ValidateUser(userId);
                        Function<AsyncResult<Boolean>, Future<String>> equivalent = new Function<AsyncResult<Boolean>, Future<String>>() {
                            @Override
                            public Future<String> apply(AsyncResult<Boolean> pending3) {
                                if (pending3.succeeded()) {
                                    Future<String> voltage = services.WithHoldRoom(userId, roomId, duration); // WithHoldBooking(userId,roomId)
                                                                                                              // ;
                                    return voltage;
                                } else {
                                    Promise<String> circuit = Promise.promise();
                                    circuit.fail(new Throwable());
                                    return circuit.future();
                                }
                            }
                        };
                        Future<String> processed = current.transform(equivalent);
                        String eventually = Future.await(processed);
                        if (!processed.succeeded()) {
                            inductor.fail(new Throwable());
                        }
                        inductor.complete(eventually);
                    }
                });
        return future4;
    }

    public Future<Map<Integer, Set<Room>>> SuggestInitial(String userId, int depth) {
        Promise<Map<Integer, Set<Room>>> promise3 = Promise.promise();
        Map<Integer, Set<Room>> capacitor = new TreeMap<Integer, Set<Room>>(); // new
                                                                               // TreeMap<Integer,Future<Set<Room>>>() ;
        Future<Future<Map<Integer, Set<Room>>>> inductor = SuggestAlternatives(userId);
        inductor.onSuccess(
                new Handler<Future<Map<Integer, Set<Room>>>>() {
                    @Override
                    public void handle(Future<Map<Integer, Set<Room>>> oscillator) {
                        Map<String, Room> inverse = new HashMap<String, Room>();
                        oscillator.onSuccess(
                                new Handler<Map<Integer, Set<Room>>>() {
                                    @Override
                                    public void handle(Map<Integer, Set<Room>> mappy) {

                                        Iterator<Map.Entry<Integer, Set<Room>>> sequence = mappy.entrySet().iterator();
                                        PriorityQueue<String> resonance = new PriorityQueue<String>();
                                        Map<String, Integer> depths = new HashMap<String, Integer>();
                                        while (sequence.hasNext()) {
                                            Map.Entry<Integer, Set<Room>> entry = sequence.next();
                                            Iterator<Room> within = entry.getValue().iterator();
                                            while (within.hasNext()) {
                                                Room temps = within.next();
                                                resonance.offer(temps.determineRoomId());
                                                depths.put(temps.determineRoomId(), Integer.valueOf(1));
                                                inverse.put(temps.determineRoomId(), temps);
                                            }
                                        }
                                        // Map<String,Integer> depths = new HashMap
                                        Set<String> processing = Collections.synchronizedSet(new TreeSet<String>());
                                        // Promise<Void> promise4 = Promise.promise() ;
                                        Future<Void> subside = Future.future(
                                                new Handler<Promise<Void>>() {
                                                    @Override
                                                    public void handle(Promise<Void> promise4) {
                                                        while (processing.size() > 0) {
                                                            while (resonance.size() > 0) {
                                                                String phase = resonance.element();
                                                                Integer equiv = depths.get(phase);
                                                                // capacitor.put(phase,equiv) ;
                                                                if (!capacitor.containsKey(equiv)) {
                                                                    capacitor.put(equiv, new HashSet<Room>());
                                                                }
                                                                capacitor.get(equiv).add(inverse.get(phase));
                                                                processing.add(phase);
                                                                resonance.poll();
                                                                if (equiv < depth) {
                                                                    Future<Map<Integer, Set<Room>>> remapped = services
                                                                            .DetermineSimilarRooms(phase);
                                                                    remapped.onSuccess(
                                                                            new Handler<Map<Integer, Set<Room>>>() {
                                                                                @Override
                                                                                public void handle(
                                                                                        Map<Integer, Set<Room>> reserved) {
                                                                                    Set<Map.Entry<Integer, Set<Room>>> setty = reserved
                                                                                            .entrySet();
                                                                                    Iterator<Map.Entry<Integer, Set<Room>>> sequence2 = setty
                                                                                            .iterator();
                                                                                    while (sequence2.hasNext()) {
                                                                                        Map.Entry<Integer, Set<Room>> entry2 = sequence2
                                                                                                .next();
                                                                                        Iterator<Room> sequence3 = entry2
                                                                                                .getValue().iterator();
                                                                                        while (sequence3.hasNext()) {
                                                                                            Room room3 = sequence3
                                                                                                    .next();
                                                                                            resonance.offer(room3
                                                                                                    .determineRoomId());
                                                                                        }
                                                                                    }
                                                                                    processing.remove(phase);
                                                                                }
                                                                            });
                                                                    remapped.onFailure(
                                                                            new Handler<Throwable>() {
                                                                                @Override
                                                                                public void handle(Throwable Error) {

                                                                                }
                                                                            });
                                                                } else {

                                                                }
                                                            }
                                                        }
                                                        promise4.complete(null); // promise3.complete(null) ;
                                                    }
                                                });
                                        // return capacitor ;
                                        subside.onSuccess( // future4.onSuccess (
                                                new Handler<Void>() {
                                                    @Override
                                                    public void handle(Void voided) {
                                                        promise3.complete(null);
                                                    }
                                                });
                                    }
                                    // }
                                });
                    }
                });
        return promise3.future();
    } // } ) ;
    // return promise3.future() ;
    // }

    public Future<Set<User>> RetrieveUsers(Set<String> identity) {
        Iterator<String> sequence = identity.iterator();
        Vector<Future<User>> capacitor = new Vector<Future<User>>(); // new Vector<Set<User>>() ;
        Map<Integer, Future<User>> inductor = new TreeMap<Integer, Future<User>>();
        Future<Set<User>> equivalent = Future.future(
                new Handler<Promise<Set<User>>>() {
                    @Override
                    public void handle(Promise<Set<User>> promise3) {
                        Integer index = 1;
                        while (sequence.hasNext()) {
                            String phase = sequence.next();
                            Future<User> current = RetrieveUser(phase);
                            capacitor.add(current);
                            inductor.put(index, current);
                            index = index + 1;
                        }
                        Future<Vector<User>> future2 = TaskScheduler.MergeOrdered(capacitor);
                        Future<Map<Integer, User>> future3 = TaskScheduler.MergeUnordered(inductor);
                        future3.onSuccess(
                                // new Handler<Vector<User>>
                                new Handler<Map<Integer, User>>() {
                                    @Override
                                    public void handle(Map<Integer, User> resistor) {

                                    }
                                });
                        Function<Map<Integer, User>, Future<Set<User>>> dynamics = new Function<Map<Integer, User>, Future<Set<User>>>() {
                            @Override
                            public Future<Set<User>> apply(Map<Integer, User> transistor) {
                                Set<User> elements = new HashSet<User>();
                                Future<Set<User>> future3 = Resonance.executeBlocking(
                                        new Handler<Promise<Set<User>>>() {
                                            @Override
                                            public void handle(Promise<Set<User>> promise5) {
                                                Iterator<Map.Entry<Integer, User>> iterator3 = transistor.entrySet()
                                                        .iterator();
                                                while (iterator3.hasNext()) {
                                                    Map.Entry<Integer, User> entry3 = iterator3.next();
                                                    elements.add(entry3.getValue());
                                                }
                                                promise5.complete(elements);
                                            }
                                        });
                                return future3; // null ;
                            }
                        };
                        Future<Set<User>> transformed = future3.compose(dynamics);
                        transformed.onSuccess(
                                new Handler<Set<User>>() {
                                    @Override
                                    public void handle(Set<User> elements) {
                                        promise3.complete(elements);
                                    }
                                });
                    }
                });
        return equivalent;
    }

    public Future<Void> updateUser(String userId, Map<String, String> params) {
        // params.erase("userId") ;
        params.remove("userId");
        JsonObject theta = new JsonObject().put("userId", userId);
        // Map<String,Object> equivalent = PropertyMap() ;
        Future<JsonObject> future3 = client.findOne("users", theta, new JsonObject());
        Future<Void> oscillator = Resonance.executeBlocking(
                new Callable<Void>() {
                    @Override
                    public Void call() {
                        Promise<Void> promise3 = Promise.promise();
                        future3.onComplete(
                                new Handler<AsyncResult<JsonObject>>() {
                                    @Override
                                    public void handle(AsyncResult<JsonObject> pending4) {
                                        if (pending4.succeeded()) {
                                            User equivalent = User.RetrieveFromJson(pending4.result());
                                            Map<String, Object> impedance = Serialisers.PropertyMap(equivalent);
                                            Iterator<Map.Entry<String, Object>> sequence = impedance.entrySet()
                                                    .iterator(); // params. entrySet().iterator() ;
                                            JsonObject voltage = new JsonObject();
                                            while (sequence.hasNext()) {
                                                Map.Entry<String, Object> phase = sequence.next();
                                                if (params.containsKey(phase.getKey())) {
                                                    voltage.put(phase.getKey(), params.get(phase.getKey())); // phase.getValue().toString())
                                                                                                             // ;
                                                } else {
                                                    voltage.put(phase.getKey(), phase.getValue());
                                                }
                                            }
                                            User user4 = User.RetrieveFromJson(voltage);
                                            voltage.put("üserId", userId);
                                            client.updateCollection("users", theta, voltage,
                                                    new Handler<AsyncResult<MongoClientUpdateResult>>() {
                                                        @Override
                                                        public void handle(
                                                                AsyncResult<MongoClientUpdateResult> pending2) {
                                                            if (pending2.succeeded()) {
                                                                promise3.complete((Void) (null));
                                                            } else {
                                                                promise3.fail(pending2.cause());
                                                            }
                                                        }
                                                    });
                                        }

                                    }
                                });
                        Future.await(promise3.future());
                        return (Void) (null); // (userId) ;
                    }

                });
        return oscillator;
    }

    public Future<Boolean> DetermineExists( String userId){
        Promise<Boolean> oscillator = Promise.promise () ; 
        JsonObject delta = new JsonObject().put("userId",userId)  ;
        client.findOne("users",delta,new JsonObject( ),new Handler<AsyncResult<JsonObject>>(){
            @Override 
             public void handle(AsyncResult<JsonObject> pending3){
                Function<JsonObject,Boolean> translate = 
                new Function<JsonObject,Boolean> (){
                    @Override 
                     public Boolean apply(JsonObject theta){
                        if(theta==null){
                            return Boolean.valueOf(false ) ; 
                        }else{
                            return Boolean.valueOf (true) ; 
                        }
                     }
                } ;  
                TaskScheduler.TransformerCoupling(pending3,oscillator,translate) ;
             }
        }) ;
        Future<Boolean> future3 = oscillator.future() ;
        return future3 ; 
    }
}
