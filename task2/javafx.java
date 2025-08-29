import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SimpleCalculatorV2 extends Application {

    @Override
    public void start(Stage stage) {
        
        TextField num1Field = new TextField();
        num1Field.setPromptText("Enter first number");

        TextField num2Field = new TextField();
        num2Field.setPromptText("Enter second number");
        
        Label resultLabel = new Label("Result: ");

        
        Button addButton = new Button("Add");
        Button subButton = new Button("Subtract");

        
        addButton.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(num1Field.getText());
                double n2 = Double.parseDouble(num2Field.getText());
                resultLabel.setText("Result: " + (n1 + n2));
            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Please enter numbers only!");
            }
        });

        
        subButton.setOnAction(e -> {
            try {
                double n1 = Double.parseDouble(num1Field.getText());
                double n2 = Double.parseDouble(num2Field.getText());
                resultLabel.setText("Result: " + (n1 - n2));
            } catch (NumberFormatException ex) {
                resultLabel.setText("Error: Please enter numbers only!");
            }
        });

    
        HBox buttonBox = new HBox(10, addButton, subButton);
        VBox layout = new VBox(10, num1Field, num2Field, buttonBox, resultLabel);
        layout.setPadding(new Insets(15));

        
        Scene scene = new Scene(layout, 300, 180);
        stage.setTitle("Simple Calculator V2");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
