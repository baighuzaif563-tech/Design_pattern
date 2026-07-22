abstract class Approver {

    Approver next;

    abstract void approverReq(LeaveRequest req);

    public void setNext(Approver app) {
        next = app;
    }
}
