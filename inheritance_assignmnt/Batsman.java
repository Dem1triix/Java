package inheritance_assignmnt;

class Batsman extends Cricket {
    int noOfRuns;

    public Batsman(String typeOfGame, String typeOfPlayer, int noOfRuns) {
        super(typeOfGame, typeOfPlayer);
        this.noOfRuns = noOfRuns;
    }

    public void printDetails() {
        super.printDetails();
        System.out.println("Number of Runs: " + noOfRuns);
    }
}