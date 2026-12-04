import java.util.Scanner;

class UserParking{

    static void checkAvailabilty(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter vehicle type:\n1.Bike\n2.Car\n3.Bus");
        int vtype=sc.nextInt();

        Vehicles type=null;
        if(vtype==1) type=Vehicles.Bike;
        else if(vtype==2) type=Vehicles.Car;
        else if(vtype==3) type=Vehicles.Bus;
        else{
            System.out.println("Invalid type");
            return;
        }

        boolean booked=bookSpot(type);
        if(!booked){
            System.out.println("No parking available");
        }
    }

    static boolean bookSpot(Vehicles vtype){
        int required=0;
        if(vtype==Vehicles.Bike) required=1;
        else if(vtype==Vehicles.Car) required=2;
        else required=3;

        for(int i=0;i<10;i++){
            int[][] floor=Parking.ParkingLot.get(i);

            for(int j=0;j<2;j++){
                int count=0;

                for(int k=0;k<5;k++){
                    if(floor[j][k]==-1){
                        count++;
                    }else{
                        count=0;
                    }

                    if(count==required){
                        int start=k-required+1;

                        for(int x=start;x<=k;x++){
                            floor[j][x]=1;
                        }

                        System.out.println("Ticket booked");
                        System.out.println("Floor:"+i+" Row:"+j+" Spot:"+start);
                        return true;
                    }
                }
            }
        }
        return false;
    }
}