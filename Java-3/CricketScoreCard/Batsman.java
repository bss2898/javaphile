class Batsman{
    int runs;
    int ballsFaced;
    int position;//1-11
    String name;
    String team;
    Batsman(String name,String team){
        this.name = name;
        this.team = team;
    }

}

class Bowler{
    int oversBowled;
    int runsGiven;
    int wicketsTaken;
    String name;
    Bowler(String name){
        this.name = name;
    }
    
}