public class RestaurantReservation {

      public static final String defaultName = "Default Guest";
      public static final int defaultHour = 4;
      public static final int defaultAdults = 2;
      public static final int defaultKids = 0;
      public static final int maxPeople = 10;
      public static final int minAdults = 1;
      
      //Name on the reservation; must be at least 4 chars long w/ 1 space
      private String name;
      //Hour the reservation is for, PM. We only take reservations on the hour; no minutes
      private int hour;
      //Number of adults and kids in the party. 
      //All Reservations must have at least 1 adult and 10 total people max
      private int adults, kids;
      

      public RestaurantReservation(){
            this(defaultName, defaultHour, defaultAdults, defaultKids);
      }


      public static boolean checkName(String name){
            return name.length() < 4 || !name.contains(" ");
      }


      public RestaurantReservation(String name, int hour, int adults, int kids){
            if (checkName(name)){
                  this.name = defaultName;
            }
            else {
                  this.name = name;
            }
            if (adults < minAdults || kids+adults>maxPeople){
                  this.adults = defaultAdults;
                  kids = defaultKids;
            }
            else {
                  this.adults = adults;
                  this.kids = kids;
            }
            if (hour < 4 || hour > 9){
                  this.hour = defaultHour;
            }
            else {
                  this.hour = hour;
            }
      }
      
      public int estimateDuration(){
            int estimate = 75;
            for (int i = 0; i != this.kids; i++){
                  estimate += 10;
            }
            if (this.adults != minAdults){
                  for (int i = 0; i != this.adults-2; i++){
                        estimate += 15;
                  }
            }
            if (this.adults < this.kids){
                  estimate += 15;
            }
            return estimate;
      }

      
      public RestaurantReservation endsLater(RestaurantReservation other){
            if (other.estimateDuration() > this.estimateDuration()){
                  return other;
            }
            else if (other.estimateDuration() < this.estimateDuration()){
                  return this;
            }
            else{
                  return null;
            }
      }

      public boolean combineReservations(RestaurantReservation other){
            if (this.hour != other.hour){
                  return false;
            }
            else if (this.adults+other.adults+this.kids+other.kids > maxPeople){
                  return false;
            }
            this.name += " and " + other.name;
            this.adults += other.adults;
            this.kids += other.kids;

            other.name = "DELETED RESERVATION";

            return true;

      }

   //Accessor methods
   public String getName(){
         return this.name;
   }
      
   public int getHour(){
         return this.hour;
   }

   public int getAdults(){
         return this.adults;      
   }

   public int getKids(){
         return this.kids;
   }
   //----------------------------

      public String toString(){
         return "Reservation for " + this.name + " at " + this.hour + ":00PM (" +  
                this.adults + " adults, " + this.kids + " kids)";
      }
   }
