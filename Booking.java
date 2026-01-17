public class Booking {
    private String customerName;
    private String email;
    private String bookingDate;
    private String serviceDate;
    private MakeupService selectedMakeup;
    private WardrobeService selectedWardrobe;

    public Booking(String customerName, String email, String bookingDate, String serviceDate) {
        this.customerName = customerName;
        this.email = email;
        this.bookingDate = bookingDate;
        this.serviceDate = serviceDate;
    }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public String getServiceDate() { return serviceDate; }
    public void setServiceDate(String serviceDate) { this.serviceDate = serviceDate; }
    public MakeupService getSelectedMakeup() { return selectedMakeup; }
    public void setSelectedMakeup(MakeupService selectedMakeup) { this.selectedMakeup = selectedMakeup; }
    public WardrobeService getSelectedWardrobe() { return selectedWardrobe; }
    public void setSelectedWardrobe(WardrobeService selectedWardrobe) { this.selectedWardrobe = selectedWardrobe; }

    public double calculateTotal() {
        double total = 0;
        if (selectedMakeup != null) total += selectedMakeup.getPrice();
        if (selectedWardrobe != null) total += selectedWardrobe.getPrice();
        return total;
    }

    public String getBookingSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Nama: ").append(customerName).append("\n");
        summary.append("Email: ").append(email).append("\n");
        summary.append("Tanggal Booking: ").append(bookingDate).append("\n");
        summary.append("Untuk waktu: ").append(serviceDate).append("\n\n");
        summary.append("Item Yang Dipilih:\n");

        if (selectedMakeup != null) {
            summary.append("- ").append(selectedMakeup.getName()).append("    Rp ")
                    .append(String.format("%,.0f", selectedMakeup.getPrice())).append("\n");
        }

        if (selectedWardrobe != null) {
            summary.append("- ").append(selectedWardrobe.getName()).append("    Rp ")
                    .append(String.format("%,.0f", selectedWardrobe.getPrice())).append("\n");
        }

        summary.append("Total: Rp ").append(String.format("%,.0f", calculateTotal()));
        return summary.toString();
    }
}