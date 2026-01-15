package gui.guiFreizeitangebote;



import business.Sportverein;
import business.SportvereinModel;
import business.BusniessSpielplatz.Spielplatz;
import business.BusniessSpielplatz.SpielplatzModel;
import javafx.event.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.*;

public class FreizeitangeboteView implements Observer {
	
		private FreizeitangeboteControl freizeitangeboteControl;
		private SportvereinModel sportvereinModel;
		private SpielplatzModel spielplatzModel; 
		
		
		 	//---Anfang Attribute der grafischen Oberflaeche---
		
		
		 	private Pane pane = new  Pane();
		 	private Label lblAnzeigeSportvereine= new Label("Anzeige Sportvereine");
		 	private TextArea txtAnzeigeSportvereine  = new TextArea();
		 	private Button btnAnzeigeSportvereine = new Button("Anzeige");
		 	
		 	
		 	
		 	private Label lblAnzeigeSpielplatz= new Label("Anzeige Spielplätze");
		 	private TextArea txtAnzeigeSpielplatz  = new TextArea();
		 	private Button btnAnzeigeSpielplatz = new Button("csv-Import und Anzeige");
		 	
		 	//-------Ende Attribute der grafischen Oberflaeche-------
		 
 	public FreizeitangeboteView(FreizeitangeboteControl freizeitangeboteControl, Stage primaryStage, 
 		SportvereinModel sportvereineModel,SpielplatzModel spielplatzModel){
 		
 		Scene scene = new Scene(this.pane, 560, 340);
 		primaryStage.setScene(scene);
 		primaryStage.setTitle("Anzeige von Freizeitangeboten");
 		primaryStage.show();
 		this.freizeitangeboteControl= freizeitangeboteControl;
		this.sportvereinModel = sportvereineModel;
		this.spielplatzModel= spielplatzModel;
		sportvereineModel.addObserver(this);
		spielplatzModel.addObserver(this);
		this.initKomponentenSpielplatz();
		this.initKomponentenSportverein();
		this.initListenerSpielplatz();
		this.initListenerSortverein();
		

	}

	private void initKomponentenSportverein(){
		// Label
		Font font = new Font("Arial", 20);
		lblAnzeigeSportvereine.setLayoutX(310);
		lblAnzeigeSportvereine.setLayoutY(40);
		lblAnzeigeSportvereine.setFont(font);
		lblAnzeigeSportvereine.setStyle("-fx-font-weight: bold;"); 
		pane.getChildren().add(lblAnzeigeSportvereine);           
//Textbereich	
    	txtAnzeigeSportvereine.setEditable(false);
 		txtAnzeigeSportvereine.setLayoutX(310);
		txtAnzeigeSportvereine.setLayoutY(90);
 		txtAnzeigeSportvereine.setPrefWidth(220);
		txtAnzeigeSportvereine.setPrefHeight(185);
		pane.getChildren().add(txtAnzeigeSportvereine);        	
    	// Button
      	btnAnzeigeSportvereine.setLayoutX(310);
    	btnAnzeigeSportvereine.setLayoutY(290);
    	pane.getChildren().add(btnAnzeigeSportvereine); 
}
	

	private void initKomponentenSpielplatz(){
		// Label
		Font font = new Font("Arial", 20);
		lblAnzeigeSpielplatz.setLayoutX(20);
		lblAnzeigeSpielplatz.setLayoutY(40);
		lblAnzeigeSpielplatz.setFont(font);
		lblAnzeigeSpielplatz.setStyle("-fx-font-weight: bold;"); 
		pane.getChildren().add(lblAnzeigeSpielplatz);           
//Textbereich	
    	txtAnzeigeSpielplatz.setEditable(false);
 		txtAnzeigeSpielplatz.setLayoutX(20);
		txtAnzeigeSpielplatz.setLayoutY(90);
 		txtAnzeigeSpielplatz.setPrefWidth(220);
		txtAnzeigeSpielplatz.setPrefHeight(185);
		pane.getChildren().add(txtAnzeigeSpielplatz);        	
    	// Button
      	btnAnzeigeSpielplatz.setLayoutX(20);
    	btnAnzeigeSpielplatz.setLayoutY(290);
    	pane.getChildren().add(btnAnzeigeSpielplatz); 
}
	
	

		private void initListenerSortverein() {
		    btnAnzeigeSportvereine.setOnAction(
					new EventHandler<ActionEvent>() {
		    		@Override
		        	public void handle(ActionEvent e) {
		            	zeigeSportvereineAn();
		        	} 
			    });
		}
		
		private void initListenerSpielplatz() {
		    btnAnzeigeSpielplatz.setOnAction(
					new EventHandler<ActionEvent>() {
		    		@Override
		        	public void handle(ActionEvent e) {
		            	zeigeSpielplatzAn();
		        	} 
			    });
		}
			

		public void zeigeSportvereineAn(){
			 if(sportvereinModel.getSportverein().size() > 0) {
				   
				   StringBuffer text=new StringBuffer();
				     for(Sportverein sportverein2: this.sportvereinModel.getSportverein()) {
					   
					   text.append(sportverein2.gibSportvereinZurueck(' ')+ ("\n"));
				   }
		 	this.txtAnzeigeSportvereine.setText(text.toString());
			   }
				else{
					zeigeInformationsfensterAn(
							"Bisher wurde kein Sportverein aufgenommen!");
				}
		}	
		
		
		void zeigeFehlermeldungsfensterAn(String meldung){
  	    	new MeldungsfensterAnzeiger(AlertType.ERROR,"Fehler", meldung).zeigeMeldungsfensterAn();
    	}
		private void zeigeSpielplatzAn(){
			freizeitangeboteControl.leseSpielplaetzeAusCsvDatei();
	 		
	    	 	if(spielplatzModel.getSpielplatz().size() > 0){
	    			StringBuffer text = new StringBuffer();
	    			for(Spielplatz sh
	 				: spielplatzModel.getSpielplatz()) {
	    				text.append(sh.gibSpielplatzZurueck(' ')+ "\n");
	    			}
	    			this.txtAnzeigeSpielplatz.setText(text.toString());
	    		}
	    		else{
	    			zeigeInformationsfensterAn(
	 			    "Es gibt keine Spielplatz in der csv-Datei!");
	    		}
	 	}	

		
	 

		
		
		private void zeigeInformationsfensterAn(String meldung){
			  	new MeldungsfensterAnzeiger(AlertType.INFORMATION,
		           	"Information", meldung).zeigeMeldungsfensterAn();
		}
		
		@Override
		public void update() {
			// TODO Auto-generated method stub
			zeigeSportvereineAn();
		}	

}


