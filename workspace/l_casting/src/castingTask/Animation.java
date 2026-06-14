package castingTask;

public class Animation extends Netflix {
	String[] arVoiceActor;
	
	public Animation() {;}
	
	public Animation(int runTime, String title, String genre, String[] arVoiceActor) {
		super(runTime, title, genre);
		this.arVoiceActor = arVoiceActor;
	}

	public void printSubtitle() {
		System.out.println("자막 지원 서비스");
	}
}
