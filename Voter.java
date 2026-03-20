package ArraysTest;

public class Voter {
int voterId;
String name;
int age;
public Voter(int voterId,String name,int age) {
	this.voterId=voterId;
	this.name=name;
	this.age=age;
}
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
Voter v=new Voter(1,"a",12);
if(v.age<18) {
	throw new CheckedException("invalid age of voter");
}
	}

}
