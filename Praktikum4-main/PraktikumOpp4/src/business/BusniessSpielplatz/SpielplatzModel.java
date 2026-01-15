package business.BusniessSpielplatz;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import business.Sportverein;
import business.BusniessSportverein.SportvereinModel;
import ownUtil.Observable;
import ownUtil.Observer;

public class SpielplatzModel  implements Observable  {
	
	
 private ArrayList<Observer> liste= new ArrayList();
 private ArrayList<Spielplatz> spielplatz=new ArrayList<Spielplatz>();
	
	
	private static SpielplatzModel instanz;
	
	private SpielplatzModel() {
		
	}
	 public static SpielplatzModel getInstnace() {
		 
		 if(instanz ==null) {
			instanz= new SpielplatzModel();
		 }
		 return instanz;
	 }
	
	 public void leseSpielplaetzeAusCsvDatei()throws IOException {
				BufferedReader ein = new BufferedReader(new FileReader("Spielplatz.csv"));
		 		ArrayList<Spielplatz> ergebnis = new ArrayList<>(); 
				String zeileStr = ein.readLine();
				while(zeileStr != null) {
					String[] zeile = zeileStr.split(";");
		           		ergebnis.add(new Spielplatz(zeile[0], zeile[1], zeile[2]));
		           		zeileStr = ein.readLine();
				}    
		 		ein.close();
		 		this.spielplatz = ergebnis;
		 	}

	 
	 
	 
	 
	 
	 
		public ArrayList<Spielplatz> getSpielplatz() {
			return spielplatz;
		}
	 
		
		public void addSpielplatz(Spielplatz spielplatz) {
			this.spielplatz.add(spielplatz);
			notifyObservers();
		}
		@Override
		public void addObserver(Observer obs) {
			liste.add(obs);
			
		}
		@Override
		public void removeObserver(Observer obs) {
			// TODO Auto-generated method stub
			liste.remove(obs);
			
		}
		@Override
		public void notifyObservers() {
			// TODO Auto-generated method stub
			for(Observer o: liste) {
				o.update();
			}
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
		}
	
	
}
