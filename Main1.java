package cui.login.donot;


import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;



public class Main1 {
    public void show( Stage stage){

        Label title = new Label("COMSATS IT Service Desk");
        title.setFont(Font.font("Arial",FontWeight.BOLD,20));

        Label l = new Label("Screen 1 : New Service Request");

        Label l1 = new Label("Request Details");
        l1.setFont(Font.font("Arial",FontWeight.BOLD,15));

        Label l2 = new Label("Request Name");
        TextField l3 = new TextField();
        l3.setPromptText("Request Name");
        l3.setPrefWidth(500);

        Label l4 = new Label("Room/Lab No");
        Label l5 = new Label("Contact Number");
        HBox hBox1 = new HBox(20,l4,l5);

        TextField l7 = new TextField();
        l7.setPromptText("Room/Lab No");
        TextField l8 = new TextField();
        l8.setPromptText("Contact Number");
        HBox hBox2 = new HBox(15,l7,l8);

        Label l10 = new Label("Problem Description");
        TextField l11 = new TextField();
        l11.setPrefWidth(500);
        l11.setPrefHeight(100);
        l11.setPromptText("Problem Description");

        Label l12 = new Label("Estimated work Hours");
        Slider s = new Slider(1,8,1);
        s.setShowTickLabels(true);
        s.setShowTickMarks(true);
        s.setMajorTickUnit(1);
        s.setMinorTickCount(7);

        VBox vBox1 = new VBox(10,title,l,l1,l2,l3, hBox1,hBox2,l10,l11,l12,s);

        Label a = new Label("Request Option");
        a.setFont(Font.font("Arial",FontWeight.BOLD,16));

        Label a1 = new Label("Request Category");
        a1.setFont(Font.font("Arial",FontWeight.BOLD,13));

        ToggleGroup t1 = new ToggleGroup();
        RadioButton r = new RadioButton("IT Support");
        RadioButton r1 = new RadioButton("Maintenance");
        r.setToggleGroup(t1);
        r1.setToggleGroup(t1);
        HBox hBox3 = new HBox(20,r,r1);

        Label a2 = new Label("Priority");
        a2.setFont(Font.font("Arial",FontWeight.BOLD,13));

        ToggleGroup t2 = new ToggleGroup();
        RadioButton r2 = new RadioButton("Normal");
        RadioButton r3 = new RadioButton("Urgent");
        r2.setToggleGroup(t2);
        r3.setToggleGroup(t2);
        HBox hBox4 = new HBox(20,r2,r3);

        Label a3 = new Label("Extra Services");
        a3.setFont(Font.font("Arial",FontWeight.BOLD,13));

        CheckBox c1 = new CheckBox("Need Follow-up Call");
        CheckBox c2 = new CheckBox("Requires Parts");
        HBox hBox5 = new HBox(20,c1,c2);



        Button b1 = new Button("Submit request");
        Label message = new Label();
        b1.setOnAction(event -> {
            try {
                if (l3.getText().isEmpty() ||
                        l7.getText().isEmpty() ||
                        l8.getText().isEmpty() ||
                        l11.getText().isEmpty() ||
                        t1.getSelectedToggle() == null ||
                        t2.getSelectedToggle() == null) {
                    message.setText("Please fill all required fields");
                    message.setTextFill(Color.RED);
                    return;
                }
                RadioButton selectedCategory = (RadioButton) t1.getSelectedToggle();
                RadioButton selectedPriority = (RadioButton) t2.getSelectedToggle();

                String category = selectedCategory.getText();
                String priority = selectedPriority.getText();

                int hours = (int) s.getValue();

                ServiceRequest request;

                if (category.equals("IT Support")) {
                    request = new ITSupportRequest(
                            l3.getText(),
                            l7.getText(),
                            l8.getText(),
                            priority,
                            hours,
                            c1.isSelected(),
                            c2.isSelected()
                    );
                } else {
                    request = new MaintenanceRequest(
                            l3.getText(),
                            l7.getText(),
                            l8.getText(),
                            priority,
                            hours,
                            c1.isSelected(),
                            c2.isSelected()
                    );
                }

                FileManager.saveRequest(request);

                message.setText("Record saved successfully");
                message.setTextFill(Color.GREEN);

            } catch (Exception e) {
                message.setText("Error: " + e.getMessage());
                message.setTextFill(Color.RED);
            }
        });

        Button b2 = new Button("View Records");
        b2.setOnAction(event -> {
            new Main2().show(stage);
        });

        Button b3 = new Button("Clear");
        b3.setOnAction(event -> {
            l3.clear();
            l7.clear();
            l8.clear();
            l11.clear();
            c1.setSelected(false);
            c2.setSelected(false);
            t1.selectToggle(null);
            t2.selectToggle(null);

        });
        HBox hBox6 = new HBox(20,b1,b2,b3);

        Label space = new Label("");
        VBox vBox2 = new VBox(20,space,a,a1,hBox3,a2,hBox4,a3,hBox5,hBox6,message);

        HBox whole= new HBox(15,vBox1,vBox2);
        whole.setPadding(new Insets(15,15,15,15));



        Scene scene = new Scene(whole,900,500);
        stage.setTitle("Smart Campus Service Desk");
        stage.setScene(scene);
        stage.show();




    }
}

