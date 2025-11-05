package h1;

public class H1_main {

	public static void main(String[] args) {
		
		double guthaben = -100;
		double monEingang = 200;
				
		int rating = -2;
		
		boolean warnhinweis;
		boolean negativ;
		
		if (guthaben < 0) { 
			negativ = true;
			
		}else {
			negativ = false;
			
		}if (guthaben > 0) {
			rating = rating += 3;
		
		}if (guthaben == 0) {
			rating = rating += 2;
					
		}if (guthaben < 0 && monEingang >= (-guthaben)) {
			rating = rating ++;
					
		}if (guthaben < 0 && monEingang < (-guthaben)) {
			rating = rating --;
		
		}if (guthaben < 0 && monEingang < (-guthaben) && -rating == -rating  ) {
			warnhinweis = true;
		
		}else {
			
			warnhinweis = false;
		
		}System.out.println("Guthaben: " + guthaben);
		System.out.println("monEingang: " + monEingang);
		System.out.println("rating: " + rating);
		System.out.println("warhnhinweis: " + warnhinweis);
		System.out.println("negativ: " + negativ);
			
		
	}
		
		

}

