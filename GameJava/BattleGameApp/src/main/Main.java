package main;

import java.net.URL;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
	Scene MainMenu;
	BorderPane bp;
	GridPane gp;
	HBox hb1, hb2;
	VBox vb;
	Label title;
	Button start, option, exit;
	
	public void init() {
		gp = new GridPane();
		hb1 = new HBox();
		hb2 = new HBox();
		vb = new VBox();
		title = new Label("Test Battle");
		start = new Button("PLAY");
		option = new Button("OPTIONS");
		exit = new Button("EXIT");
		
	}
	
	public void setLayout(Stage ps) {
		hb1.getChildren().add(title);
		
		gp.add(start, 0, 1);
		gp.add(option, 0, 2);
		gp.add(exit, 0, 3);
		hb2.getChildren().addAll(gp);
		vb.getChildren().addAll(hb1, hb2);
		
		gp.setAlignment(Pos.CENTER);
		gp.setVgap(20);
		hb1.setAlignment(Pos.CENTER);
		hb2.setAlignment(Pos.CENTER);
		
		
		bp = new BorderPane();
		bp.setCenter(vb);
		
		
	}
	
	public void setStyle() {
		title.getStyleClass().add("title");
		hb1.getStyleClass().add("menubox");
		hb2.getStyleClass().add("menubox");
		start.getStyleClass().add("button");
		option.getStyleClass().add("button");
		exit.getStyleClass().add("button");
		
	}
	
	public void setAction(Stage ps) {
		start.setOnMouseClicked(e->{
			GameScene game = new GameScene(ps);
		});
		exit.setOnMouseClicked(e->{
			System.out.println("Exit clicked");
			e.consume();
			Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are You Sure You Want To Leave?", ButtonType.YES, ButtonType.NO);
			alert.showAndWait();
			if(alert.getResult() == ButtonType.YES) {
				ps.close();
			}
		});
	}
	
	public void MainMenu(Stage ps) {
		MainMenu = new Scene(bp, 800, 600);
		MainMenu.getStylesheets().add(getClass().getResource("/style/menu.css").toExternalForm());
		ps.setScene(MainMenu);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);
	}

	@Override
	public void start(Stage ps) throws Exception {
		init();
		setStyle();
		setLayout(ps);
		setAction(ps);
		MainMenu(ps);
		ps.show();
		
	}

}
