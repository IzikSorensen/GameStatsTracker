package model;

public class Game {
    private int id;
    private int userId;
    private String gameName;
    private String characterUsed;
    private int levelCompleted;
    private int score;
    private String choices;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getGameName() { return gameName; }
    public void setGameName(String gameName) { this.gameName = gameName; }

    public String getCharacterUsed() { return characterUsed; }
    public void setCharacterUsed(String characterUsed) { this.characterUsed = characterUsed; }

    public int getLevelCompleted() { return levelCompleted; }
    public void setLevelCompleted(int levelCompleted) { this.levelCompleted = levelCompleted; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public String getChoices() { return choices; }
    public void setChoices(String choices) { this.choices = choices; }
}
