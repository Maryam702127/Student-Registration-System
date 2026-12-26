package studentsregistration;

public class ClassRooms {
   private int id ;
   String Location ;
   int capacity ;

    public ClassRooms(int id, String Location, int capacity) {
        this.id = id;
        this.Location = Location;
        this.capacity = capacity;
    }
    
    
    public ClassRooms( int capacity){
        this.capacity = capacity ;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String Location) {
        this.Location = Location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
   
}
