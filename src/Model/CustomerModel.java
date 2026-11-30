package Model;

import Model.Reservations.BookReservation;

public class CustomerModel {
    private BookReservation reservationBooker;

    public CustomerModel(BookReservation booker) {
        reservationBooker = booker;
    }
}
