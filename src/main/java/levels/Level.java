package levels;

import entities.Crabby;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import static main.Game.TILES_IN_WIDTH;
import static main.Game.TILES_SIZE;
import static utilz.HelpMethods.*;

public class Level {

    private final BufferedImage img;
    private int[][] levelData;
    private ArrayList<Crabby> crabs;
    private int levelTilesWide;
    private int maxTilesOffset;
    private int maxLevelOffsetX;
    private Point playerSpawn;

    public Level(BufferedImage img) {
        this.img = img;
        createLevelData();
        createEnemies();
        claculateLvlOffset();
        calculatePlayerSpawn();
    }

    private void calculatePlayerSpawn() {
        playerSpawn = GetPlayerSpawn(img);
    }

    private void claculateLvlOffset() {
        levelTilesWide = img.getWidth();
        maxTilesOffset = levelTilesWide - TILES_IN_WIDTH;
        maxLevelOffsetX = TILES_SIZE * maxTilesOffset;
    }

    private void createEnemies() {
        crabs = GetCrabs(img);
    }

    private void createLevelData() {
        levelData = GetLevelData(img);
    }

    public int getSpriteIndex(int x, int y) {
        return levelData[y][x];
    }

    public int[][] getLevelData() {
        return levelData;
    }

    public ArrayList<Crabby> getCrabs() {
        return crabs;
    }

    public int getLevelOffsetX() {
        return maxLevelOffsetX;
    }

    public int getMaxTilesOffset() {
        return maxTilesOffset;
    }

    public Point getPlaywerSpawn() {
        return playerSpawn;
    }
}
