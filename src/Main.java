interface Transport {
    void move();
}

class Car implements Transport {
    public void move() {
        System.out.println("Двиготель авто запущен.");
    }
}

class Bike implements Transport {
    public void move() {
        System.out.println("Двиготель мотоцикла запущен.");
    }
}

class TransportManager{
    public static void startTransport(Transport transport){
        transport.move();
    }
}

class Main{
    public static void main(String[] args){
        Transport car1 = new Car();
        Transport motorbike1 = new Bike();

        TransportManager.startTransport(car1);
        TransportManager.startTransport(motorbike1);
    }
}