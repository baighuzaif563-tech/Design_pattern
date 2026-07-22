class Principle extends Approver{
    void approverReq(LeaveRequest req){
        if(req.GetDays()>2  && req.GetDays()<=7){
            System.out.println("The Request Is Approved By Principle");
        }
        else{
               next.approverReq(req);
        }
        
}
}