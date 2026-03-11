import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;

/**
   Author: Justin McCarthy
   Date: May 9th, 2025
   Purpose: Enter each number from 1 to 9 in each of the nine spots to see if you create a Lo Shu Magic Square
   
   Algorithm:
      - declare objects and variables
      - call the main method for launching the application
      - call the start method for setting up the stage
      - declare local variables and methods
      - size, position, and space out the objects
      - add labels to a grid pane to make the cells of the magic square
      - when the submit button is pressed, add the number inputted to the cell corresponding to what button click number it was on the grid pane
      - add the main grid pane to the scene
      - add the scene to the stage and display it
      - after entering nine numbers, compare the sums of each row, column, and diagonal to see if they're equal to each other, then show the result to the user

*/
public class MagicSquare extends Application
{
   //Declare objects and variables
   private TextField numberTextField;
   private Label resultLabel;
   private Label[] spaces;
   int i = 0;
   Button submitButton;
   
   public static void main(String[] args)
   {
      //Launch the application
      launch(args);
   }
   
   /** Start and show the scene of the stage by overriding the application's start method
       @param The stage that will be shown
   */
   @Override
   public void start(Stage primaryStage)
   {
      Label enterLabel = new Label("Enter your number here:");
      numberTextField = new TextField();
      submitButton = new Button("Submit");
      resultLabel = new Label();
      resultLabel.setPrefWidth(300);
      resultLabel.setAlignment(Pos.CENTER);
      
      //Put the enter label to the left of the number text field in a horizontal box
      HBox hbox = new HBox(10, enterLabel, numberTextField);
      hbox.setAlignment(Pos.CENTER);
      
      //Put the horizontal box containing the enter label and number text field above the submit button and the submit button above the result label in a vertical box
      VBox vbox = new VBox(10, hbox, submitButton, resultLabel);
      vbox.setAlignment(Pos.CENTER);
      vbox.setPadding(new Insets(10));
      
      //Make a grid pane for the magic square cells
      GridPane magicSquare = new GridPane();
      spaces = new Label[9];
      spaces[0] = new Label();
      spaces[1] = new Label();
      spaces[2] = new Label();
      spaces[3] = new Label();
      spaces[4] = new Label();
      spaces[5] = new Label();
      spaces[6] = new Label();
      spaces[7] = new Label();
      spaces[8] = new Label();
      magicSquare.setHgap(10);
      magicSquare.setVgap(10);
      
      //Add the nine spaces in a 3x3 way to the magic square
      magicSquare.add(spaces[0], 0, 0);
      magicSquare.add(spaces[1], 1, 0);
      magicSquare.add(spaces[2], 2, 0);
      magicSquare.add(spaces[3], 0, 1);
      magicSquare.add(spaces[4], 1, 1);
      magicSquare.add(spaces[5], 2, 1);
      magicSquare.add(spaces[6], 0, 2);
      magicSquare.add(spaces[7], 1, 2);
      magicSquare.add(spaces[8], 2, 2);
      magicSquare.setAlignment(Pos.CENTER);
      
      //Create a handler for the submit button if it's clicked and handle the event
      submitButton.setOnAction(new SubmitButtonHandler());
      
      //Make a grid pane for the magic square to go above the vertical box
      GridPane mainGridPane = new GridPane();
      mainGridPane.setVgap(10);
      mainGridPane.add(magicSquare, 0, 0);
      mainGridPane.add(vbox, 0, 1);
      Scene scene = new Scene(mainGridPane);
      primaryStage.setScene(scene);
      primaryStage.setTitle("Lo Shu Magic Square");
      primaryStage.show();
   }
   
   class SubmitButtonHandler implements EventHandler<ActionEvent>
   {
      /** Set the number for the space that corresponds to how many times the user has clicked the submit button at any point by overriding the application's handle method
          @param The event that comes up from clicking the button
      */
      @Override
      public void handle(ActionEvent event)
      {
         //Add the user's number inputted to the space corresponding to i
         if(i == 0)
            spaces[0].setText(String.format(numberTextField.getText()));
         else if(i == 1)
            spaces[1].setText(String.format(numberTextField.getText()));
         else if(i == 2)
            spaces[2].setText(String.format(numberTextField.getText()));
         else if(i == 3)
            spaces[3].setText(String.format(numberTextField.getText()));
         else if(i == 4)
            spaces[4].setText(String.format(numberTextField.getText()));
         else if(i == 5)
            spaces[5].setText(String.format(numberTextField.getText()));
         else if(i == 6)
            spaces[6].setText(String.format(numberTextField.getText()));
         else if(i == 7)
            spaces[7].setText(String.format(numberTextField.getText()));
         else if(i == 8)
         {
            spaces[8].setText(String.format(numberTextField.getText()));
            
            //Change to submit button to a button to get the user's result from
            submitButton.setText("Click to Get Your Result");
         }
         
         //Create a new display for the user's result if the nine cells are filled
         else if(i == 9)
            new ResultDisplay();
         
         //Increment i after every button click
         i++;
      }
   }
   
   class ResultDisplay
   {   
      /** See if the sums of each of the rows, columns, and diagonals equal each other to produce a yes or no message for the magic square
      */
      public ResultDisplay()
      {
         //Sum the three numbers in each of the rows, columns, and diagonals
         Integer firstRowSum = Integer.parseInt(spaces[0].getText()) + Integer.parseInt(spaces[1].getText()) + Integer.parseInt(spaces[2].getText());
         Integer secondRowSum = Integer.parseInt(spaces[3].getText()) + Integer.parseInt(spaces[4].getText()) + Integer.parseInt(spaces[5].getText());
         Integer thirdRowSum = Integer.parseInt(spaces[6].getText()) + Integer.parseInt(spaces[7].getText()) + Integer.parseInt(spaces[8].getText());
         Integer firstColumnSum = Integer.parseInt(spaces[0].getText()) + Integer.parseInt(spaces[3].getText()) + Integer.parseInt(spaces[6].getText());
         Integer secondColumnSum = Integer.parseInt(spaces[1].getText()) + Integer.parseInt(spaces[4].getText()) + Integer.parseInt(spaces[7].getText());
         Integer thirdColumnSum = Integer.parseInt(spaces[2].getText()) + Integer.parseInt(spaces[5].getText()) + Integer.parseInt(spaces[8].getText());
         Integer decreasingDiagonalSum = Integer.parseInt(spaces[0].getText()) + Integer.parseInt(spaces[4].getText()) + Integer.parseInt(spaces[8].getText());
         Integer increasingDiagonalSum = Integer.parseInt(spaces[6].getText()) + Integer.parseInt(spaces[4].getText()) + Integer.parseInt(spaces[2].getText());
         
         //If the sums of the rows, columns, and diagonals equal each other, a magic square has been made and display a congratulations message for creating one; display a sorry message otherwise
         if(firstRowSum.equals(secondRowSum) && secondRowSum.equals(thirdRowSum)
            && thirdRowSum.equals(firstColumnSum) && firstColumnSum.equals(secondColumnSum)
            && secondColumnSum.equals(thirdColumnSum) && thirdColumnSum.equals(decreasingDiagonalSum)
            && decreasingDiagonalSum.equals(increasingDiagonalSum))
            resultLabel.setText("Congratulations! You made a Lo Shu Magic Square.");
         else
            resultLabel.setText("Sorry. Your numbers don't make a Lo Shu Magic Square.");
      }
   }
}