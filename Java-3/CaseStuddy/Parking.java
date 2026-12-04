import java.util.HashMap;

class Parking{

    static HashMap<Integer,int[][]> ParkingLot;

    static{
        ParkingLot=new HashMap<>();

        for(int i=0;i<10;i++){
            int[][] arr=new int[2][5];

            for(int j=0;j<2;j++){
                for(int k=0;k<5;k++){
                    arr[j][k]=-1;
                }
            }

            ParkingLot.put(i,arr);
        }
    }
}