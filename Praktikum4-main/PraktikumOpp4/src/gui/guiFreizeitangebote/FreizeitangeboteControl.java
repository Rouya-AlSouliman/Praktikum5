package gui.guiFreizeitangebote;



import java.io.IOException;

import business.BusniessSportverein.*;
import business.SportvereinModel;
import business.BusniessSpielplatz.SpielplatzModel;
import javafx.stage.Stage;




public class FreizeitangeboteControl {	
	
	
	
	private FreizeitangeboteView freizeitangeboteView;

	private SportvereinModel sportvereinModel;
	private SpielplatzModel spielplatzModel; 
	
	
	public FreizeitangeboteControl(Stage primaryStage) {
 		this.sportvereinModel = sportvereinModel.getInstnace();	
 		this.spielplatzModel= spielplatzModel.getInstnace();
		this.freizeitangeboteView = new FreizeitangeboteView(this, primaryStage,sportvereinModel, spielplatzModel);
	}
	
		
	
	
			public void leseSpielplaetzeAusCsvDatei (){
				try{
					this.spielplatzModel.leseSpielplaetzeAusCsvDatei();
		 				
				}
				catch(IOException exc){
					this.freizeitangeboteView.zeigeFehlermeldungsfensterAn(
						"IOException beim Lesen von Spielplätze!");
				}
				catch(Exception exc){
					this.freizeitangeboteView.zeigeFehlermeldungsfensterAn(
						"Unbekannter Fehler beim Lesen von " + " Spielplätze!");
				}
			}


	
}

