package castingTask;

public class Drama extends Netflix {
	int episodeNumber;
	
	public Drama() {;}
	
	public Drama(int runTime, String title, String genre, int episodeNumber) {
		super(runTime, title, genre);
		this.episodeNumber = episodeNumber;
	}

	void sellGoods() {
		System.out.println("굿즈 판매");
	}
}
