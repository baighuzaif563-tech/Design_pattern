class Director extends Approver{
       void approverReq(LeaveRequest req){
        if(req.GetDays()>7){
            System.out.println("The Request Is Approved By Director");
        }
       }
}