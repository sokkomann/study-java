package castingTask;

public class Film extends Netflix {
	long audience;
	
	public Film() {;}
	
	public Film(int runTime, String title, String genre, long audience) {
		super(runTime, title, genre);
		this.audience = audience;
	}

	void Shake() {
		System.out.println("4D 지원");
	}
}
