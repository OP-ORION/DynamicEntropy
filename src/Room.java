import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Random;

public class Room {
    Random r = new Random();
    public static DoublePoint target = new DoublePoint();
    LinkedHashSet<Room> connections = new LinkedHashSet<Room>();
    DoublePoint position;
    DoublePoint velocity;
    double frequency;



    public Room() {
        position = new DoublePoint(Math.random()*500,Math.random()*500);
        velocity = new DoublePoint(Math.random()-.5,Math.random()-.5);
        frequency = r.nextDouble(15,150);
    }

    public void updateVelocity(ArrayList<Room> rooms) {

        DoublePoint desiredVelocityChange = new DoublePoint();
        for(Room otherRoom:rooms){

            double roomRelation = getRoomRelation(otherRoom) ;



            double xDif = (position.x - otherRoom.position.x);
            double yDif = (position.y - otherRoom.position.y);

            double distance = Math.sqrt((xDif * xDif) + ((yDif * yDif)));
            distance = Math.max(distance,.000000001);

            DoublePoint direction = new DoublePoint(xDif/distance,yDif/distance);
            double change = (distance - Math.abs((frequency/2) +(otherRoom.frequency/2 )))/roomRelation;
            if (change > 0 && roomRelation != 1){
                continue;
            }


            desiredVelocityChange= desiredVelocityChange.translate((-direction.x * change *RoomSettings.CONNECTION_FORCE), (-direction.y * change * RoomSettings.CONNECTION_FORCE));

        }

        if (target != null && position.distance(target) < RoomSettings.TARGET_MAX_RANGE && position.distance(target) > RoomSettings.TARGET_MIN_RANGE) { // check if close enough to target to move towards
            // Targeting
            desiredVelocityChange.x += ((-position.x + target.x) * RoomSettings.TARGET_FORCE);
            desiredVelocityChange.y += ((-position.y + target.y) * RoomSettings.TARGET_FORCE);
        }



        velocity = DoublePoint.lerp(velocity, new DoublePoint(desiredVelocityChange.x, desiredVelocityChange.y), RoomSettings.MOTION);
        // drag
        velocity.x /= RoomSettings.DRAG;
        velocity.y /= RoomSettings.DRAG;
        fixSpeed();
    }

    public double getRoomRelation(Room otherRoom) {

        LinkedHashSet<Room> stack = new LinkedHashSet<Room>(connections);
        double i = 0;
        while (!stack.isEmpty() ){
            LinkedHashSet<Room> stack2 = new LinkedHashSet<Room>();
            i++;
            for(Room room : stack){
                stack2.addAll(room.connections);
                if (room == otherRoom){
                    return i;
                }
            }
            stack = stack2;
        }
        return 0;
    }

    public void update(ArrayList<Room> rooms) {
        position.x += velocity.x;
        position.y += velocity.y;
        updateVelocity(rooms);
    }

    public void fixSpeed() {
        double magnitude = Math.sqrt((velocity.x * velocity.x) + (velocity.y * velocity.y));
        magnitude = Math.max(magnitude,.000000001);

        if (magnitude < RoomSettings.MIN_SPEED || magnitude > RoomSettings.MAX_SPEED) {
            double scale = magnitude < RoomSettings.MIN_SPEED ? RoomSettings.MIN_SPEED / magnitude : RoomSettings.MAX_SPEED / magnitude;
            velocity.x *= scale;
            velocity.y *= scale;
        }
    }

    public void draw(Graphics2D g,DoublePoint cameraPosition,Dimension cameraDimension){
        int drawX = (int) ( position.x-cameraPosition.x) + cameraDimension.width/2, drawY = (int) ( position.y -cameraPosition.y)+ cameraDimension.height/2;
        g.fillOval(drawX-6,drawY-6,12,12);
        g.drawOval((int) (drawX- frequency /2), (int) (drawY- frequency /2), (int) frequency, (int) frequency);
        for(Room room : connections){
            int drawRoomX = (int) ( room.position.x-cameraPosition.x) + cameraDimension.width/2, drawRoomY = (int) ( room.position.y -cameraPosition.y)+ cameraDimension.height/2;
            g.drawLine(drawX, drawY, drawRoomX,drawRoomY);
        }
        g.drawString("" + this , drawX, drawY);
    }



}
