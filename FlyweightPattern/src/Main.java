import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        AsteroidFlyweightFactory factory = new AsteroidFlyweightFactory();
        AsteroidContext asteroid1 = new AsteroidContext(factory.getAsteroidFlyweight(1, 2, 3, "red", "velvet"), 3, 5, 1, 6);
        AsteroidContext asteroid2 = new AsteroidContext(factory.getAsteroidFlyweight(2, 7, 4, "red", "velvet"), 3, 5, 1, 6);
        AsteroidContext asteroid3=new AsteroidContext(factory.getAsteroidFlyweight(1,2,3,"red","velvet"),3,5,1,6);
    }
}

class AsteroidFlyWeight {
    int length;
    int breadth;
    int height;
    String color;
    String texture;

    AsteroidFlyWeight(int length, int breadth, int height, String color, String texture) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
        this.color = color;
        this.texture = texture;
    }
}

class AsteroidContext {
    AsteroidFlyWeight asteroidFlyWeight;
    int posX;
    int posY;
    int velX;
    int velY;

    AsteroidContext(AsteroidFlyWeight asteroidFlyWeight, int posX, int posY, int velX, int velY) {
        this.asteroidFlyWeight = asteroidFlyWeight;
        this.posX = posX;
        this.posY = posY;
        this.velX = velX;
        this.velY = velY;
    }
}

class AsteroidFlyweightFactory {
    private Map<String, AsteroidFlyWeight> map;

    AsteroidFlyweightFactory() {
        map = new HashMap<>();
    }

    AsteroidFlyWeight getAsteroidFlyweight(int length, int breadth, int height, String color, String texture) {
        String configure = length + " | " + breadth + " | " + height + " | " + color + " | " + texture;
        if (!map.containsKey(configure)) {
            map.put(configure, new AsteroidFlyWeight(length, breadth, height, color, texture));
        }
        return map.get(configure);
    }
}