package inheritance_assignmnt;

class Baller extends Cricket {
    int noOfWickets;

    public Baller(String typeOfGame, String typeOfPlayer, int noOfWickets) {
        super(typeOfGame, typeOfPlayer);
        this.noOfWickets = noOfWickets;
    }

    public void printDetails() {
        super.printDetails();
        System.out.println("Number of Wickets: " + noOfWickets);
    }
}