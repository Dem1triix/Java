package inheritance_assignmnt;

class Cricket extends Game {
    String typeOfPlayer;

    public Cricket(String typeOfGame, String typeOfPlayer) {
        super(typeOfGame);
        this.typeOfPlayer = typeOfPlayer;
    }

    public void printDetails() {
        System.out.println("Game: " + typeOfGame);
        System.out.println("Type of Player: " + typeOfPlayer);
    }
}
