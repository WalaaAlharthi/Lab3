/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3_new;

/**
 *
 * @author wla03
 */
// Prototype interface
interface GameLevel extends Cloneable {
    GameLevel clone();
    void configure();
}

// Concrete class: Terrain Level
class TerrainLevel implements GameLevel {
    @Override
    public GameLevel clone() {
        return new TerrainLevel();
    }

    @Override
    public void configure() {
        System.out.println("Configuring Terrain Level with mountains and rivers...");
    }
}

// Concrete class: Obstacle Level
class ObstacleLevel implements GameLevel {
    @Override
    public GameLevel clone() {
        return new ObstacleLevel();
    }

    @Override
    public void configure() {
        System.out.println("Configuring Obstacle Level with traps and barriers...");
    }
}

// Concrete class: Enemy Level
class EnemyLevel implements GameLevel {
    @Override
    public GameLevel clone() {
        return new EnemyLevel();
    }

    @Override
    public void configure() {
        System.out.println("Configuring Enemy Level with different enemy placements...");
    }
}

// Client
public class LevelDesignTool {
    public static void main(String[] args) {
        GameLevel terrainPrototype = new TerrainLevel();
        GameLevel obstaclePrototype = new ObstacleLevel();
        GameLevel enemyPrototype = new EnemyLevel();

        // Clone and configure
        GameLevel terrain1 = terrainPrototype.clone();
        terrain1.configure();

        GameLevel obstacle1 = obstaclePrototype.clone();
        obstacle1.configure();

        GameLevel enemy1 = enemyPrototype.clone();
        enemy1.configure();
    }
}
