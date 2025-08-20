package StaticKeyword;

public class ThisKeyword 
{
	String name;
	int id;
	
	ThisKeyword(String name,int id)
	{
		name = name;
		id = id;
		
	}
	void display()
	{
		System.out.println("Name is:"+name+" Id is:"+id);
		
	}

	public static void main(String[] args) {
		ThisKeyword obj = new ThisKeyword("John",101);
		obj.display();
	}

}
