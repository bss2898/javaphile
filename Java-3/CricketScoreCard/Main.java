import java.util.*;

class Match{
    final static int innings=2;
    int currentInnings;
    final static int overs=2;
    int currentOver;
    final static int players=11;
    final static int wickets=10;
    int currentWickets;
}

class Main{
    static Scanner sc=new Scanner(System.in);
    public static void main(String[]args){
        System.out.println("Cricket Score Card:");
        Team srh=new Team("Sunrisers Hyderabad");
        Team rcb=new Team("Royal Challengers Bangalore");
        
        System.out.println("Enter 11 players name for "+srh.name);
        for(int i=0;i<Match.players;i++){
            String playerName=sc.nextLine();
            srh.batsmen[i]=new Batsman(playerName,"srh");
            srh.bowlers[i]=new Bowler(playerName);
        }
        
        System.out.println("Enter 11 players name for "+rcb.name);
        for(int i=0;i<Match.players;i++){
            String playerName=sc.nextLine();
            rcb.batsmen[i]=new Batsman(playerName,"rcb");
            rcb.bowlers[i]=new Bowler(playerName);
        }
        
        getMatchStarted(srh,rcb);
    }
    
    static void getMatchStarted(Team t1,Team t2){
        Match match=new Match();
        for(int i=0;i<Match.innings;i++){
            System.out.println("Innings "+(i+1));
            if(i%2==0)playInnings(t1,t2,match);
            else playInnings(t2,t1,match);
        }
    }
    
    static void playInnings(Team batting,Team bowling,Match match){
    int striker=0;
    int nonStriker=1;
    int total=0;
    match.currentWickets=0;

    for(int o=0;o<Match.overs;o++){
        System.out.println("Over "+(o+1));
        for(int b=0;b<6;b++){
            if(match.currentWickets==Match.wickets)break;

            System.out.println("Enter runs (0-6) or -1 for wicket:");
            int run=sc.nextInt();

            if(run==-1){
                match.currentWickets++;
                System.out.println(batting.batsmen[striker].name+" OUT");
                striker=nonStriker+1;
                if(striker>=Match.players)break;
            }else{
                batting.batsmen[striker].runs+=run;
                batting.batsmen[striker].ballsFaced++;
                total+=run;

                if(run%2==1){
                    int temp=striker;
                    striker=nonStriker;
                    nonStriker=temp;
                }
            }

            System.out.println("Score: "+total+"/"+match.currentWickets);
        }

        int temp=striker;
        striker=nonStriker;
        nonStriker=temp;
    }

    System.out.println("Final Score: "+total+"/"+match.currentWickets);
}
}