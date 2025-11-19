package _25873.q4;

import java.util.Scanner;

public final class ReservationRecord extends Feedback {

    public ReservationRecord(long id, String createdDate, String updatedDate, String hotelName, String address, String phoneNumber, String email,
                             String roomNumber, String roomType, double pricePerNight,
                             String customerName, String customerEmail, String contactNumber,
                             String bookingDate, String checkInDate, String checkOutDate,
                             String serviceName, double serviceCost,
                             String paymentMethod, String paymentDate,
                             double roomCharge, double serviceCharge,
                             int rating, String comments) throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight, customerName, customerEmail, contactNumber, bookingDate, checkInDate, checkOutDate, serviceName, serviceCost, paymentMethod, paymentDate, roomCharge, serviceCharge, rating, comments);
    }

    public double generateBill() {
        return getTotalBill();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("25873 Enter Entity (id createdDate updatedDate):");
            long id = Long.parseLong(sc.next());
            String createdDate = sc.next();
            String updatedDate = sc.next();

            System.out.println("25873 Enter Hotel (name address phone email):");
            String hotelName = sc.next();
            String address = sc.next();
            String phoneNumber = sc.next();
            String email = sc.next();

            System.out.println("25873 Enter Room (roomNumber roomType pricePerNight):");
            String roomNumber = sc.next();
            String roomType = sc.next();
            double pricePerNight = Double.parseDouble(sc.next());

            System.out.println("25873 Enter Customer (name email contact):");
            String customerName = sc.next();
            String customerEmail = sc.next();
            String contactNumber = sc.next();

            System.out.println("25873 Enter Booking (bookingDate checkInDate checkOutDate):");
            String bookingDate = sc.next();
            String checkInDate = sc.next();
            String checkOutDate = sc.next();

            System.out.println("25873 Enter Service (serviceName serviceCost):");
            String serviceName = sc.next();
            double serviceCost = Double.parseDouble(sc.next());

            System.out.println("25873 Enter Payment (method date):");
            String paymentMethod = sc.next();
            String paymentDate = sc.next();

            System.out.println("25873 Enter Charges (roomCharge serviceCharge):");
            double roomCharge = Double.parseDouble(sc.next());
            double serviceCharge = Double.parseDouble(sc.next());

            System.out.println("25873 Enter Feedback (rating comments):");
            int rating = Integer.parseInt(sc.next());
            String comments = sc.next();

            ReservationRecord rec = new ReservationRecord(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
                    roomNumber, roomType, pricePerNight,
                    customerName, customerEmail, contactNumber,
                    bookingDate, checkInDate, checkOutDate,
                    serviceName, serviceCost,
                    paymentMethod, paymentDate,
                    roomCharge, serviceCharge,
                    rating, comments);

            System.out.println("25873 Hotel: " + rec.getHotelName());
            System.out.println("25873 Room: " + rec.getRoomNumber() + " (" + rec.getRoomType() + ") Price/night: " + String.format("%.2f", rec.getPricePerNight()));
            System.out.println("25873 Customer: " + rec.getCustomerName() + " (" + rec.getCustomerEmail() + ")");
            System.out.println("25873 Booking: " + rec.getBookingDate() + " Check-in: " + rec.getCheckInDate() + " Check-out: " + rec.getCheckOutDate());
            System.out.println("25873 Service: " + rec.getServiceName() + " Cost: " + String.format("%.2f", rec.getServiceCost()));
            System.out.println("25873 Payment: " + rec.getPaymentMethod() + " on " + rec.getPaymentDate());
            System.out.println("25873 Room Charge: " + String.format("%.2f", rec.getRoomCharge()));
            System.out.println("25873 Service Charge: " + String.format("%.2f", rec.getServiceCharge()));
            System.out.println("25873 Total Bill: " + String.format("%.2f", rec.generateBill()));
            System.out.println("25873 Feedback: Rating " + rec.getRating() + " Comments: " + rec.getComments());

        } catch (HotelDataException hde) {
            System.out.println("25873 Error: " + hde.getMessage());
        } catch (Exception e) {
            System.out.println("25873 Unexpected error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
