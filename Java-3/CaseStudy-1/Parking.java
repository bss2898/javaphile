import java.util.HashMap;
import java.util.Scanner;

class Parking{
    //index is id here
    static Parking HighMall=new Parking();
    int parkinglots[][]=new int[2][5];//parking spots in each floor
    static HashMap<Integer,int[][]> ParkingLot=new HashMap<>();//with floor number as key and parkinglots as value
    private Parking(){
        for(int i=0;i<5;i++){
            parkinglots[0][i]=-1;
            parkinglots[1][i]=-1;
        }
        for(int i=0;i<10;i++){
            ParkingLot.put(i, parkinglots);
        }
    }
}
class UserParking{
    public static void checkAvailabilty(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter vehicle type:\n1.Bike\n2.Car\n3.Bus");
        int vtype=sc.nextInt();
            switch(vtype){
                case 1:
                    boolean bikeAvailable=allotParking(Vehicles.Bike);
                    if(!bikeAvailable){
                        System.out.println("No bike parking available. Please try again later.");
                        break;
                    }
                    allotTicket(Vehicles.Bike);
                    break;
                case 2:
                    boolean carAvailable=allotParking(Vehicles.Car);
                    if(!carAvailable){
                        System.out.println("No car parking available. Please try again later.");
                    }
                    allotTicket(Vehicles.Car);
                    break;
                case 3:
                    boolean busAvailable=false;
                    busAvailable=allotParking(Vehicles.Bus);
                    if(!busAvailable){
                        System.out.println("No bus parking available. Please try again later.");
                    }
                    allotTicket(Vehicles.Bus);
                    break;
                default:
                    System.out.println("Invalid vehicle type. Please select a valid option.");
                    break;
            }
    }
    static void allotTicket(Vehicles vtype){
         int floorAllocated=-1,rowAllocated=-1,startPosition=-1;
        int requiredSpots=0;
        boolean found=false;
        if(vtype==Vehicles.Bike)
            requiredSpots=1;
        else if(vtype==Vehicles.Car)
            requiredSpots=2;
        else
            requiredSpots=3;
        for(int i=0;i<10&&found==false;i++){
            Parking.ParkingLot.get(i);
            int count=0;
            for(int j=0;j<2&&found==false;j++){
                for(int k=0;k<5&&found==false;k++){
                    if(Parking.ParkingLot.get(i)[j][k]==-1){
                        count++;
                    }
                    if(count>=requiredSpots){
                        found=true;
                    floorAllocated=i;
                    rowAllocated=j;
                    startPosition=k-count;
                    break;
                }
                }
                
            }
           
        }//searching for parking spot ended here
        System.out.println("Allocated ticket with id is:");
        for(int i=0;i<requiredSpots;i++){
            Parking.ParkingLot.get(floorAllocated)[rowAllocated][i]=1;
        }
    }
    static boolean allotParking(Vehicles vtype){
       /*  int floorAllocated=-1,rowAllocated=-1,startPosition=-1;*/
        int requiredSpots=0;
        boolean found=false;
       // HashMap<Integer,Integer> parkingCount=new HashMap<>();
        if(vtype==Vehicles.Bike)
            requiredSpots=1;
        else if(vtype==Vehicles.Car)
            requiredSpots=2;
        else
            requiredSpots=3;
        for(int i=0;i<10&&found==false;i++){
            Parking.ParkingLot.get(i);
            int count=0;
            for(int j=0;j<2&&found==false;j++){
                for(int k=0;k<5&&found==false;k++){
                    if(Parking.ParkingLot.get(i)[j][k]==-1){
                        count++;
                    }
                    if(count>=requiredSpots){
                        found=true;
                        break;
                     }
                }
                
            }
           
        }//searching for parking spot ended here
        if(!found)
            return false;
        return true;
    }
}
class Vehicle{
    int vid;
    int numPlate;
    Vehicles vehicleType; 

}

class Bike extends Vehicle{
    Bike(int vid,int numPlate){
        this.vid=vid;
        this.numPlate=numPlate;
        this.vehicleType=Vehicles.Bike;
    }
    int getVid(){
        return vid;
    }
    int getNumPlate(){
        return numPlate;
    }
}
class Car extends Vehicle{
    Car(int vid,int numPlate){
        this.vid=vid;
        this.numPlate=numPlate;
        this.vehicleType=Vehicles.Car;
    }
    int getVid(){
        return vid;
    }
    int getNumPlate(){
        return numPlate;
    }
}
class Bus extends Vehicle{
    Bus(int vid,int numPlate){
        this.vid=vid;
        this.numPlate=numPlate;
        this.vehicleType=Vehicles.Bus;
    }
    int getVid(){
        return vid;
    }   
    int getNumPlate(){
        return numPlate;
    }
}
/*class ParkingSpot{
    int floor;
    int spotnumber;
    int arr[][]=new int[20][20];
}*/



enum Vehicles{
    Bike,Car,Bus,bike,car,bus;
}
 
