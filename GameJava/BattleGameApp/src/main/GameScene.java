package main;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameScene {
	private Scene game;
	private Stage ps;
	private BorderPane bp;
	private GridPane gp, statuses;
	private HBox scoreboard, hb3, characterbox, actionbox, sectionContainer;
	private VBox vb1, vb2, statusbox, statsbox, actionContainer, logContainer;
	private Label health, energy, money, XPlabel, score, statusLabel, actionLabel, statsLabel;
	private Button fight, shop, items;
	private ProgressBar health1, health2, energymeter, XPmeter;
    private ScrollPane logScrollPane;
	
	int cash = 100;
	public void init(Stage ps) {
		this.ps = ps;
		bp = new BorderPane();
		gp = new GridPane();
		statuses = new GridPane();
		scoreboard = new HBox();
        hb3 = new HBox();
        actionbox = new HBox();
        characterbox = new HBox();
        sectionContainer = new HBox();
        statusbox = new VBox();
        statsbox = new VBox();
        actionContainer = new VBox();
        vb1 = new VBox();
        vb2 = new VBox();
		health = new Label("Health");
		energy = new Label("Energy");
		money = new Label("Money: ");
		XPlabel = new Label("XP");
		score = new Label("Score: ");
		statusLabel = new Label("Status");
        actionLabel = new Label("Actions");
        statsLabel = new Label("Stats");
		fight = new Button("Attack");
		shop = new Button("Shop");
		items = new Button("Items");
		
		health1 = new ProgressBar();
		health2 = new ProgressBar();
		energymeter = new ProgressBar();
		XPmeter = new ProgressBar();
		
		scoreboard.getChildren().addAll(score, money);
		
		
		
		characterbox.getChildren().addAll();
		
		
		statusbox.getChildren().addAll( statuses);

		actionbox.getChildren().addAll(fight, shop, items);
		actionContainer.getChildren().addAll(actionbox);
		
		logContainer = new VBox();
        logContainer.setSpacing(5);

        logScrollPane = new ScrollPane();
        logScrollPane.setContent(logContainer);
        logScrollPane.setFitToWidth(true);
        logScrollPane.setPrefSize(300, 200);

        statsbox.getChildren().addAll(logScrollPane);
		
		hb3.getChildren().addAll(statusbox, actionContainer, statsbox);
		sectionContainer.getChildren().addAll(statusLabel, actionLabel, statsLabel);
		vb2.getChildren().addAll(sectionContainer, hb3);
	}
	
	public void setLayout(Stage ps) {
		bp.setTop(scoreboard);
		bp.setCenter(characterbox);
		bp.setBottom(vb2);
		
		scoreboard.setAlignment(Pos.CENTER);
		statuses.add(health, 0, 0);
		statuses.add(health1, 0, 1);
		statuses.add(energy, 0, 2);
		statuses.add(energymeter, 0, 3);
		statuses.add(XPlabel, 0, 4);
		statuses.add(XPmeter, 0, 5);

		statusbox.setAlignment(Pos.TOP_CENTER);
		actionContainer.setAlignment(Pos.TOP_CENTER);
		statsbox.setAlignment(Pos.TOP_CENTER);
		statusLabel.prefWidthProperty().bind(statusbox.widthProperty());
		actionLabel.prefWidthProperty().bind(actionContainer.widthProperty());
		statsLabel.prefWidthProperty().bind(statsbox.widthProperty());

		
		actionbox.setAlignment(Pos.TOP_CENTER);
		
		HBox.setHgrow(statsbox, javafx.scene.layout.Priority.ALWAYS);
		statsbox.setMaxWidth(Double.MAX_VALUE);

		

		
	}
	
	public void setStyle() {
		bp.getStyleClass().add("root");
        scoreboard.getStyleClass().add("scoreboard");
        hb3.getStyleClass().add("bottom-section");
        characterbox.getStyleClass().add("character-container");
        actionContainer.getStyleClass().add("action-container");
        actionbox.getStyleClass().add("action-buttons");
        statusbox.getStyleClass().add("status-container");
        statsbox.getStyleClass().add("stats-container");


        // Labels
        statusLabel.getStyleClass().add("status-title");
        actionLabel.getStyleClass().add("action-title");
        statsLabel.getStyleClass().add("stats-title");
        health.getStyleClass().add("status-label");
        energy.getStyleClass().add("status-label");
        XPlabel.getStyleClass().add("status-label");
        money.getStyleClass().add("score-label");
        score.getStyleClass().add("score-label");

        // Progress Bars
        health1.getStyleClass().add("health-bar");
        energymeter.getStyleClass().add("energy-bar");
        XPmeter.getStyleClass().add("xp-bar");

        // Buttons
        fight.getStyleClass().add("action-button");
        shop.getStyleClass().add("action-button");
        items.getStyleClass().add("action-button");
	}
	
	public void addLog(String message) {
        Label logEntry = new Label(message);
        logEntry.setWrapText(true);
        logContainer.getChildren().add(logEntry);

        // Auto-scroll to the bottom
        logScrollPane.setVvalue(1.0);
    }
	
	public GameScene(Stage ps) {
		init(ps);
		setStyle();
		setLayout(ps);
		game = new Scene(bp, 800, 600);
		game.setOnMouseMoved(event -> {
			double x = event.getSceneX();
			double y = event.getSceneY();
			System.out.println("Mouse Position: X=" + x + ", Y=" + y);
		});
		game.getStylesheets().add(getClass().getResource("/style/game.css").toExternalForm());
		ps.setScene(game);
	}
}
