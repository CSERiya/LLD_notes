package practice;

import java.util.*;

class Room {
    private String roomId;

    public Room(String id) {
        this.roomId = id;
    }

    public String getRoomId() {
        return this.roomId;
    }
}

class Booking {
    private Room room;
    private int startTime;
    private int endTime;

    public Booking(Room room, int startTime, int endTime) {
        this.room = room;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Room getRoom() {
        return room;
    }

    public int getStartTime() {
        return startTime;
    }

    public int getEndTime() {
        return endTime;
    }
}

class BookingValidator {
    public boolean validateRoom(Room room) {
        if (room == null)
            return false;

        String roomId = room.getRoomId();
        return roomId != null && !roomId.trim().isEmpty();
    }

    public boolean validateTime(int startTime, int endTime) {
        return startTime >= 0 && endTime > startTime;
    }

    public boolean isValid(Booking booking) {
        if (booking == null)
            return false;
        return validateRoom(booking.getRoom()) && validateTime(booking.getStartTime(), booking.getEndTime());
    }
}

class BookingService {
    private BookingValidator validator;
    private List<Booking> bookings;

    public BookingService(BookingValidator validator) {
        this.validator = validator;
        this.bookings = new ArrayList<>();
    }

    public String addBooking(Booking booking) {
        if (!validator.isValid(booking)) {
            return "Rejected";
        }
        if (hasConflict(booking)) {
            return "Rejected";
        }
        bookings.add(booking);
        return "Confirmed";
    }

    public boolean hasConflict(Booking booking) {
        for (Booking existing : bookings) {
            boolean sameRoom = existing.getRoom().getRoomId().equals(booking.getRoom().getRoomId());

            boolean overlap = booking.getStartTime() < existing.getEndTime()
                    && booking.getEndTime() > existing.getStartTime();

            if (sameRoom && overlap)
                return true;
        }
        return false;
    }
}

public class RoomBooking {
    public static void main(String[] args) {
        BookingValidator validator = new BookingValidator();
        BookingService service = new BookingService(validator);

        Room r1 = new Room("r1");

        Booking b1 = new Booking(r1, 8, 4);
        Booking b2 = new Booking(r1, 3, 12);
        Booking b3 = new Booking(r1, 1, 6);

        System.out.println(service.hasConflict(b1));
        System.out.println(service.addBooking(b1));
        System.out.println(service.addBooking(b2));
    }
}
