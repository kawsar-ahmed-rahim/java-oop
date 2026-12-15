class Transport {
    private int transportId;
    private String routeName;
    private double baseFare;

    Transport(int transportId, String routeName) {
        setTransportId(transportId);
        this.routeName = routeName;
        this.baseFare = 0.0;
    }

    Transport(int transportId, String routeName, double baseFare) {
        this.transportId = transportId;
        this.routeName = routeName;
        setBaseFare(baseFare);
    }

    public int getTransportId() {
        return transportId;
    }

    public String getRouteName() {
        return routeName;
    }

    public double getBaseFare() {
        return baseFare;
    }

    private void setTransportId(int transportId) {
        this.transportId = (transportId > 0) ? transportId : 1;
    }

    public void setBaseFare(double baseFare) {
        this.baseFare = (baseFare >= 0) ? baseFare : 0.0;
    }

    public double calculateFare() {
        return baseFare;
    }
}

class BusTransport extends Transport {
    private double serviceCharge;

    BusTransport(int transportId, String routeName, double baseFare, double serviceCharge) {
        super(transportId, routeName, baseFare);
        setServiceCharge(serviceCharge);
    }

    public double getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        this.serviceCharge = (serviceCharge >= 0) ? serviceCharge : 0.0;
    }

    @Override
    public double calculateFare() {
        return super.calculateFare() + serviceCharge;
    }
}

public class Main {
    public static void main(String[] args) {
        Transport plainTransport = new Transport(101, "City Line", -5);
        BusTransport busTransport = new BusTransport(202, "Airport Route", 80.0, 15.5);

        System.out.println("Transport ID: " + plainTransport.getTransportId());
        System.out.println("Route Name: " + plainTransport.getRouteName());
        System.out.println("Plain Transport Fare: " + plainTransport.calculateFare());

        System.out.println("Bus Transport ID: " + busTransport.getTransportId());
        System.out.println("Bus Route Name: " + busTransport.getRouteName());
        System.out.println("Bus Transport Fare: " + busTransport.calculateFare());

        Transport transportRef = busTransport;
        System.out.println("Using Transport reference to BusTransport: " + transportRef.calculateFare());
    }
}