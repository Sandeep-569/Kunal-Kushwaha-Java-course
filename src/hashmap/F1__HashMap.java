package hashmap;

import java.util.HashMap;
import java.util.HashSet;

class MapUsingHash{
    private Entity[] entities;

    public MapUsingHash(){
        entities = new Entity[100];
    }

    public void put(String key, String  value ){
        int hash = Math.abs(key.hashCode() % entities.length);
        entities[hash] = new Entity(key, value); //overriding

    }
    public String get(String key){
        int hash = Math.abs(key.hashCode() % entities.length);
        if(entities[hash] != null && entities[hash].key.equals(key)){
            return entities[hash].value;
        }
        return null;
    }

    public void remove(String key){
        int hash = Math.abs(key.hashCode() % entities.length);
        if(entities[hash] != null && entities[hash].key.equals(key)){
            entities[hash] = null;
        }
    }

    private class Entity{
        String key;
        String value;
        public Entity(String key, String value){
            this.key = key;
            this.value = value;
        }
    }
}


public class F1__HashMap {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("a",1);
        map.put("b",2);
        map.put("c",3);

        System.out.println(map.get("a"));
        System.out.println(map.getOrDefault("d",78));
        System.out.println(map.containsKey("a"));

        HashSet<Integer> set = new HashSet<>();
        set.add(19);
        set.add(22);
        set.add(34);
        set.add(45);
        set.add(76);

        System.out.println(set);
    }
}
