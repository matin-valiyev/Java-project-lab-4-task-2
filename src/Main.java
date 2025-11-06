public class Main{
    public static void main(String[] args){
        car car=new car("Italia-458","Ferrari",2025,150000.00,"Red",2);
        System.out.println(car.toString());

        car.sell(2);
        System.out.println(car.getModel());
        System.out.println(car.getBrand());
        System.out.println(car.getPrice());
        System.out.println(car.getYear());
        System.out.println(car.getPrice());
        System.out.println(car.getColor());
        System.out.println(car.getQuantity());

        car.delivery(1);


    }
}