/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		Hod h1=new Hod();
		Principle p1=new Principle();
		Director d1=new Director();
		h1.setNext(p1);
		p1.setNext(d1);
		LeaveRequest r1=new LeaveRequest("Huzaif",5);
		h1.approverReq(r1);
		LeaveRequest r2=new LeaveRequest("Imra",10);
		h1.approverReq(r2);
		LeaveRequest r3=new LeaveRequest("Ram",2);
		h1.approverReq(r3);
	}
}