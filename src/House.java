import java.util.ArrayList;
import java.util.Random;

public class House {
    Random r = new Random();
    ArrayList<Room> rooms = new ArrayList<Room>();
    public static DoublePoint WhiteRabbit = new DoublePoint();
    int height, width = 0;
    public House(int width, int height){
        setWidth(width);
        setHeight(height);
        Generate();
    }


    private void Generate(){
        Room foyer = new Room();
        rooms.add(foyer);
        for (int i = 15; i > 0; i--){
            Room toAdd = new Room();
            int d = 0;

            Room randomOther = rooms.get(r.nextInt(rooms.size()));
            connect(toAdd,randomOther);
            rooms.add(toAdd);

        }
        for (Room room: rooms){
            System.out.println(room + ": " + room.connections);
        }

        int x = 0, y = 0;
        while (x < rooms.size()){
            System.out.print("   " + x++);
        }
        for(Room room1 : rooms){
            System.out.print("\n" + y++ + ": ");
            for(Room room2 : rooms){
                System.out.print(room1.getRoomRelation(room2) + " ");
            }
        }
        System.out.println();
        System.out.println("-----------");
    }
    public void update(){
        Room.target = WhiteRabbit;
        for(Room room:rooms){

            room.update(rooms);

        }
    }
    private void loopPosition(Room room){
        room.position.x = Math.max(room.position.x,150);
        room.position.x = Math.min(room.position.x,getHeight());
        room.position.y = Math.max(room.position.y,150);
        room.position.y = Math.min(room.position.y,getWidth());
    }

    private void connect(Room roomA, Room roomB){
        if (roomA == roomB) {
            return;
        }
        roomA.connections.add(roomB);
        roomB.connections.add(roomA);
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public static DoublePoint getWhiteRabbit() {
        return WhiteRabbit;
    }

    public static void setWhiteRabbit(DoublePoint whiteRabbit) {
        WhiteRabbit = whiteRabbit;
    }
}

