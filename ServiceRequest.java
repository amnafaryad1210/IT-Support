package cui.login.donot;

public abstract class ServiceRequest implements Chargeable,FileRecord {


    static int counter = 0;
    private int ticketId;
    private String requesterName;
    private String roomNo;
    private String contactNo;
    private String priority;
    private int hour;
    private boolean followUp;
    private boolean parts;

    public ServiceRequest(String requesterName, String roomNo, String contactNo, String priority, int hour, boolean followUp, boolean parts) {
        this.ticketId = ++counter;
        this.requesterName = requesterName;
        this.roomNo = roomNo;
        this.contactNo=contactNo;
        this.priority = priority;
        this.hour = hour;
        this.followUp = followUp;
        this.parts = parts;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public String getContactNo() {
        return contactNo;
    }

    public String getPriority() {
        return priority;
    }

    public int getHour() {
        return hour;
    }

    public boolean isFollowUp() {
        return followUp;
    }

    public boolean isParts() {
        return parts;
    }


    public abstract String getRequestType();

}
