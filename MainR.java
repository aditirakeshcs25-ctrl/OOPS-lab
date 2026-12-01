import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean seats[] = new boolean[5];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException(
                "Seat already booked!"
            );
        }

        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " booked successfully!");
    }
}

public class MainR {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        System.out.println("RAILWAY RESERVATION SYSTEM");
        System.out.println("Available seats: 1 to 5");

        try {
            System.out.print("Enter seat number: ");
            int seat = sc.nextInt();

            r.reserveSeat(seat);

        }
        catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
        }
        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}