public class RestaurantReservationClient {
     

    public static void main(String[] args){
    RestaurantReservation res1 = new RestaurantReservation("Jane Doe", 6, 3, 2);
    RestaurantReservation res2 = new RestaurantReservation();
    RestaurantReservation res3 = new RestaurantReservation("Jane", 2, -8, 12);

    // Print out
    System.out.println();

    System.out.println(res1.toString());

    System.out.println();

    System.out.println(res2.toString());

    System.out.println();

    System.out.println(res3.toString());

    System.out.println();

    // Duration
    RestaurantReservation res4 = new RestaurantReservation("John Dougnut", 4, 4, 3);
    RestaurantReservation res5 = new RestaurantReservation("Jordan Eggs", 5, 2, 7);

    System.out.println("Estimated Duration = " + res4.estimateDuration());

    System.out.println();

    System.out.println("Estimated Duration = " + res5.estimateDuration());

    System.out.println();

    System.out.println("Estimated Duration = " + res1.estimateDuration());

    System.out.println();

    // Ends Later
    System.out.println(res1.endsLater(res4) + " ends later");

    System.out.println();

    System.out.println(res2.endsLater(res1) + " ends later");

    System.out.println();

    System.out.println(res4.endsLater(res5) + " ends later");

    System.out.println();

    RestaurantReservation res6 = new RestaurantReservation("Sue Smith", 5, 3, 0);
    RestaurantReservation res7 = new RestaurantReservation("Charlie Cooper", 5, 4, 2);
    RestaurantReservation res8 = new RestaurantReservation("Susan Sue", 4, 8, 2);
    RestaurantReservation res9 = new RestaurantReservation("Charles Coop", 4, 4, 2);

    System.out.println(res6.combineReservations(res7));
    System.out.println(res6);
    System.out.println(res7);

    System.out.println();

    System.out.println(res8.combineReservations(res9));
    System.out.println(res8);
    System.out.println(res9);

    System.out.println();
    }
}
