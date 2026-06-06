package cui.login.donot;
public class ITSupportRequest extends ServiceRequest{


    public ITSupportRequest(String requesterName, String roomNo, String contactNo, String priority, int hour, boolean followUp, boolean parts) {
        super(requesterName, roomNo, contactNo, priority, hour, followUp, parts);
    }

    @Override
    public double calculateFee() {
        double fee = getHour()*500;
        if(getPriority().equals("Urgent")) {
            fee += 1000;
        }
        return fee;
    }

    @Override
    public String getRequestType() {
        return "IT Support";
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
                isParts();

    }

}

