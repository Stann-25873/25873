package _25873.q5;

public class Charge extends Rental {
    private double rentalCharge;
    private double penaltyCharge;

    public Charge(long id, String createdDate, String updatedDate, String companyName, String address, String phoneNumber,
                  String branchName, String locationCode,
                  String vehicleType, String registrationNumber, double dailyRate,
                  String customerName, String licenseNumber, String contactNumber,
                  String rentalDate, String returnDate, int rentalDays,
                  double rentalCharge, double penaltyCharge) throws RentalDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, branchName, locationCode, vehicleType, registrationNumber, dailyRate, customerName, licenseNumber, contactNumber, rentalDate, returnDate, rentalDays);
        setRentalCharge(rentalCharge);
        setPenaltyCharge(penaltyCharge);
    }

    public double getRentalCharge() { return rentalCharge; }
    public void setRentalCharge(double rentalCharge) throws RentalDataException {
        if (rentalCharge < 0) throw new RentalDataException("rentalCharge must be >= 0");
        this.rentalCharge = rentalCharge;
    }

    public double getPenaltyCharge() { return penaltyCharge; }
    public void setPenaltyCharge(double penaltyCharge) throws RentalDataException {
        if (penaltyCharge < 0) throw new RentalDataException("penaltyCharge must be >= 0");
        this.penaltyCharge = penaltyCharge;
    }
}
