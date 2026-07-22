class LeaveRequest{
    private String name;
    private int days ;
    LeaveRequest(String name, int days){
        this.name=name;
        this.days=days;
    }
    public String GetName(){
        return name;
    }
    
    
     public int GetDays(){
        return days;
    }
}