package hu.steez.net;
import java.net.URI; import java.net.http.*; import java.util.*; import java.util.concurrent.*;
/** Steez Client felhasználók felismerése. Egy egyszerű backend kell hozzá. */
public class SteezUsers {
  public static final String API = "https://example.com/steez"; // <-- IDE A SAJÁT SZERVERED
  private static final Set<UUID> USERS = ConcurrentHashMap.newKeySet();
  private static final HttpClient HTTP = HttpClient.newHttpClient();
  public static boolean isSteez(UUID id){return USERS.contains(id);}
  public static void register(UUID self){
    USERS.add(self);
    try{ HTTP.sendAsync(HttpRequest.newBuilder(URI.create(API+"/register/"+self)).POST(HttpRequest.BodyPublishers.noBody()).build(),HttpResponse.BodyHandlers.discarding()); }catch(Exception ignored){}
  }
  public static void refresh(){
    try{ HTTP.sendAsync(HttpRequest.newBuilder(URI.create(API+"/users")).build(),HttpResponse.BodyHandlers.ofString()).thenAccept(r->{
        for(String l:r.body().split("\\R")) try{USERS.add(UUID.fromString(l.trim()));}catch(Exception ignored){} }); }catch(Exception ignored){}
  }
}
