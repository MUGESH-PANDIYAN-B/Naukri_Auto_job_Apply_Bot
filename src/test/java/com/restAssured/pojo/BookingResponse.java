package com.restAssured.pojo;

public class BookingResponse {
    private int bookingid;
    private Booking booking;

    public BookingResponse() {
    }

    public int getBookingid() {
        return bookingid;
    }

    public void setBookingId(int bookingId) {
        this.bookingid = bookingId;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public Booking getBooking() {
        return booking;
    }
}