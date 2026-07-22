class Hod extends Approver{
    void approverReq(LeaveRequest req){
        if(req.GetDays()<=2){
            System.out.println("The Request Is Approved By Hod");
        }
        
       // pass to the next 
    
        else{
            next.approverReq(req);

        }
    }
}