package cui.login.donot;

public class MaintenanceRequest extends ServiceRequest implements Chargeable,FileRecord{


    public MaintenanceRequest(String requesterName, String roomNo, String contactNo, String priority, int hour, boolean followUp, boolean parts) {
        super(requesterName, roomNo, contactNo, priority, hour, followUp, parts);
    }

    @Override
    public double calculateFee() {
        double fee = getHour() * 700;

        if(getPriority().equals("Urgent")) {
            fee += 1000;
        }

        return fee;    }

    @Override
    public String getRequestType() {
        return "Maintenance Request";
    }

    @Override
    public String toFileLine() {
        return getTicketId() + "," +
                getRequesterName() + "," +
                getRoomNo() + "," +
                getContactNo() + "," +
                getRequestType() + "," +
                getPriority() + "," +
                getHour() + "," +
                calculateFee() + "," +
                isFollowUp() + "," +
                isParts();    }


}
