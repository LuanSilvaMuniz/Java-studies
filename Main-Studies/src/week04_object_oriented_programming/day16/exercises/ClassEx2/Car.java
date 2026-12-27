package week04_object_oriented_programming.day16.exercises.ClassEx2;

public class Car {
    int speed;
    boolean carOn = false;

    void turnOn(){
        if (!carOn) {
            speed = 0;
            System.out.println("Turning engine on.....");
            carOn = true;
        }
    }

    boolean checkEngine(){
        if(!carOn){
            System.out.println("The car engine is off!");
            speed = 0;
            return false;
        } else return true;
    }

    void speedUp(){
        if(!checkEngine()){
            return ;
        }
        speed += 10;
        System.out.println("The speed now is: " + speed);
    }

    void brake(){
        if(!checkEngine()){
            return ;
        }

        if(speed == 10){
            System.out.println("The car stopped");
            carOn = false;
        }
        speed -= 10;

        if (speed > 0) System.out.println("The speed now is: " + speed);
    }
}
