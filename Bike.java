public class Bike
{
    public static final int MAX_WEAR = 100;
    
    // Number of bikes created
    private static int bikeCount =0;
    private String name;
    private int gears;
    private int wear;
   
    // Main constructor
    Bike(String name, int gears) {
        this.name = name;
        this.gears = gears;
        this.wear = 0;
        bikeCount++;
    }
    
    // Default gears = 1
    Bike(String name) {
        this(name, 1);
    }
    
    // Default name and gears
    Bike() {
        this("Bike",1);
    }
   
    // Getters
    public String getName() {
        return name;
    }
    public int getGears() {
        return gears;
    }
    public int getWear() {
        return wear;
    }
    
    // Sets wear, kept between 0 and MAX_WEAR
    public void setWear(int wear) {
       if(wear<0) {
           this.wear = 0;
       }
       else if (wear >MAX_WEAR) {
           this.wear = MAX_WEAR;
       }
       else {
           this.wear = wear;
       }
    }
    
    // True if bike is not fully worn
    public boolean canRide() {
        if(wear < MAX_WEAR){
            return true;
        }
        else{
            return false;
        }
    }
    
    // Adds 1 wear per 10 km
    public void ride(int km) {
        setWear(wear + km/10);
    }
    
    // Resets wear to 0
    public void repair() {
        setWear(0);
    }
    
    // Swaps wear with another bike
    public void swapWear(Bike other) {
       int temp = this.wear;
       setWear(other.getWear());
       other.setWear(this.wear);
    }
    
    // Returns the bike with more gears
    public Bike moreGears(Bike other) {
        if (this.gears >= other.gears) {
            return this;
        }
        return other;
    }
    
    // Returns "Worn" if wear is 50 or more
    public String wearReport() {
        String report = "Good"; 
        if (wear >= 50) {
            report = "Worn";
        }
        return report;
    }
    
    // Returns total bike count
    public static int getBikeCount() {
        return Bike.getBikeCount();
    }
    
    // Bike info as text
    public String toString(){
        return name + " " + "[" + "gears: "+ gears + ", Wear: " + wear;
        }
}
