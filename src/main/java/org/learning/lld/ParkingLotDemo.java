package org.learning.lld;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotDemo {

    public static void main(String[] args) throws InterruptedException {

        List<ParkingSpot> floor1Spots = List.of(new ParkingSpot("F1-M1", ParkingSpotType.MOTOR_CYCLE), new ParkingSpot("F1-C1", ParkingSpotType.COMPACT), new ParkingSpot("F1-L1", ParkingSpotType.LARGE));
        List<ParkingSpot> floor2Spots = List.of(new ParkingSpot("F2-M1", ParkingSpotType.MOTOR_CYCLE), new ParkingSpot("F2-C1", ParkingSpotType.COMPACT), new ParkingSpot("F2-L1", ParkingSpotType.LARGE));
        List<ParkingFloor> floors = List.of(new ParkingFloor(1, floor1Spots), new ParkingFloor(2, floor2Spots));

        FeeStrategy feeStrategy = new HourlyFeeStrategy();
        ParkingService parkingLot = new ParkingServiceImpl(floors, feeStrategy);

        Vehicle car = new Car("DL01AB1234");
        Vehicle bike = new MotorCycle("DL02CD5678");
        Vehicle truck = new Truck("DL03EF9012");

        Ticket carTicket = parkingLot.parkVehicle(car);
        Ticket bikeTicket = parkingLot.parkVehicle(bike);
        Ticket truckTicket = parkingLot.parkVehicle(truck);

        System.out.println("\n--- PARKING TICKETS ---");
        System.out.println(carTicket);
        System.out.println(bikeTicket);
        System.out.println(truckTicket);

        parkingLot.displayAvailability();

        Thread.sleep(1100);
        System.out.println("\n--- VEHICLE EXIT ---");
        BigDecimal fee = parkingLot.unparkVehicle(carTicket.getId());
        System.out.println("Car parking fee: Rs. " + fee);
        parkingLot.displayAvailability();
    }

}

enum VehicleType {MOTOR_CYCLE, CAR, TRUCK}
enum ParkingSpotType{MOTOR_CYCLE, COMPACT, LARGE}

abstract class Vehicle {
    private String licencePlate;
    private VehicleType vehicleType;

    public Vehicle(String licencePlate, VehicleType vehicleType) {
        this.licencePlate = licencePlate;
        this.vehicleType = vehicleType;
    }

    public String getLicencePlate() {
        return licencePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}

class MotorCycle extends Vehicle {
    public MotorCycle(String licencePlate) {
        super(licencePlate, VehicleType.MOTOR_CYCLE);
    }
}

class Car extends Vehicle {
    public Car(String licencePlate) {
        super(licencePlate, VehicleType.CAR);
    }
}

class Truck extends Vehicle {
    public Truck(String licencePlate) {
        super(licencePlate, VehicleType.TRUCK);
    }
}

class ParkingSpot {
    private String id;
    private ParkingSpotType parkingSpotType;
    private Vehicle parkedVehicle;

    public ParkingSpot(String id, ParkingSpotType parkingSpotType) {
        this.id = id;
        this.parkingSpotType = parkingSpotType;
    }

    public String getId() {
        return id;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public boolean isAvailable() {
        return parkedVehicle == null;
    }

    public boolean canFit(Vehicle vehicle) {
        if (!isAvailable()) {
            return false;
        }

        return switch (vehicle.getVehicleType()) {
            case MOTOR_CYCLE -> true;
            case CAR -> parkingSpotType == ParkingSpotType.COMPACT || parkingSpotType == ParkingSpotType.LARGE;
            case TRUCK -> parkingSpotType == ParkingSpotType.LARGE ;
        };
    }

    public boolean park(Vehicle vehicle) {
        if (!canFit(vehicle)) {
            return false;
        }
        parkedVehicle = vehicle;
        return true;
    }

    public void unPark() {
        parkedVehicle = null;
    }

}

class ParkingFloor {
    private int floorNumber;
    private List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> parkingSpots) {
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public ParkingSpot findSuitableSpot(Vehicle vehicle) {
        return parkingSpots.stream().filter(parkingSpot -> parkingSpot.canFit(vehicle)).findFirst().orElse(null);
    }
}

class Ticket {
    private String id;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Ticket(String id, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.id = id;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void closeTicket() {
        exitTime = LocalDateTime.now();
    }

}

interface FeeStrategy {
    BigDecimal calculate(Ticket ticket);
}

class HourlyFeeStrategy implements FeeStrategy {

    private static Map<VehicleType, BigDecimal> HOURLY_CHARGES = Map.of(
            VehicleType.MOTOR_CYCLE, BigDecimal.TEN,
            VehicleType.CAR, BigDecimal.valueOf(20),
            VehicleType.TRUCK, BigDecimal.valueOf(40)
    );

    @Override
    public BigDecimal calculate(Ticket ticket) {
        if (ticket.getExitTime() ==  null) {
            throw new IllegalStateException("Ticket not closed");
        }
        long minutes = Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toMinutes();
        long maximumHours = Math.max(1, (minutes + 59) / 60);
        BigDecimal hourCharges = HOURLY_CHARGES.get(ticket.getVehicle().getVehicleType());
        BigDecimal totalCharges = hourCharges.multiply(BigDecimal.valueOf(maximumHours));
        return totalCharges;
    }
}

interface ParkingService {
    Ticket parkVehicle(Vehicle vehicle);
    BigDecimal unparkVehicle(String ticketId);
    void displayAvailability();
}

class ParkingServiceImpl implements ParkingService {

    private final List<ParkingFloor> floors;
    private final FeeStrategy feeStrategy;
    private final Map<String, Ticket> activeTickets = new HashMap<>();
    private final Map<String, String> activeVehicles = new HashMap<>();
    private long ticketSequence = 1000;

    public ParkingServiceImpl(List<ParkingFloor> floors, FeeStrategy feeStrategy) {
        this.floors = List.copyOf(floors);
        this.feeStrategy = feeStrategy;
    }

    @Override
    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        String plate = vehicle.getLicencePlate();
        if (activeVehicles.containsKey(plate)) {
            throw new IllegalStateException("Vehicle is already parked: " + plate);
        }

        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findSuitableSpot(vehicle);
            if (spot != null && spot.park(vehicle)) {
                String ticketId = "T-" + (++ticketSequence);
                Ticket ticket = new Ticket(ticketId, vehicle, spot);
                activeTickets.put(ticketId, ticket);
                activeVehicles.put(plate, ticketId);
                System.out.println("Vehicle parked: " + plate + " | Floor: " + floor.getFloorNumber() + " | Spot: " + spot.getId());
                return ticket;
            }
        }
        throw new IllegalStateException("No compatible parking spot available");
    }

    @Override
    public synchronized BigDecimal unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException(
                    "Invalid or already closed ticket"
            );
        }
        ticket.closeTicket();
        BigDecimal fee = feeStrategy.calculate(ticket);
        ticket.getParkingSpot().unPark();
        activeTickets.remove(ticketId);
        activeVehicles.remove(ticket.getVehicle().getLicencePlate());
        System.out.println("Vehicle exited: " + ticket.getVehicle().getLicencePlate());
        return fee;
    }

    @Override
    public synchronized void displayAvailability() {
        System.out.println("\n--- PARKING AVAILABILITY ---");
        for (ParkingFloor floor : floors) {
            System.out.println("Floor: " + floor.getFloorNumber());
            for (ParkingSpot spot : floor.getParkingSpots()) {
                System.out.println(spot.getId() + " | Type: " + spot.getParkingSpotType() + " | Available: " + spot.isAvailable());
            }
        }
    }
}