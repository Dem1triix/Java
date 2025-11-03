package inheritance_assignmnt;

class Football extends Game {
    String playerName;
    int noOfGoals;

    public Football(String typeOfGame, String playerName, int noOfGoals) {
        super(typeOfGame);
        this.playerName = playerName;
        this.noOfGoals = noOfGoals;
    }

    public void printDetails() {
        System.out.println("Game: " + typeOfGame);
        System.out.println("Player Name: " + playerName);
        System.out.println("Number of Goals: " + noOfGoals);
    }
}
