package Day11;

public class Student {

	int sid; // Class Variables
	String sname;
	char grad;

	void printStudentData() {
		System.out.println(sid + " " + sname + " " + grad);
	}

	void setStudentData(int id, String name, char gr)

	{
		sid = id;
		sname = name; // Local Variables
		grad = gr;

	}

	Student(int id, String name, char gr) 
	{
		sid = id;
		sname = name; // Local Variables
		grad = gr;

	}

}
