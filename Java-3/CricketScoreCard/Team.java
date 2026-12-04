class Team{
    String name;
    Batsman[] batsmen;
    Bowler[] bowlers;
    Team(String name){
        this.name = name;
        this.batsmen = new Batsman[11];
        this.bowlers = new Bowler[11];
    }
    
}