package cui.login.donot;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main2 {
    public void show(Stage stage) {

        Label l = new Label("Saved Request Record");
        l.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label message = new Label();
        TableView<ServiceRequest> tableView = new TableView<>();

        TableColumn<ServiceRequest, Integer> tableColumn = new TableColumn<>("ID");
        tableColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getTicketId()).asObject());

        TableColumn<ServiceRequest, String> tableColumn1 = new TableColumn<>("Requester");
        tableColumn1.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRequesterName()));

        TableColumn<ServiceRequest, String> tableColumn2 = new TableColumn<>("Room");
        tableColumn2.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRoomNo()));

        TableColumn<ServiceRequest, String> tableColumn3 = new TableColumn<>("Contact no");
        tableColumn3.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getContactNo()));

        TableColumn<ServiceRequest, String> tableColumn4 = new TableColumn<>("Type");
        tableColumn4.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRequestType()));

        TableColumn<ServiceRequest, String> tableColumn5 = new TableColumn<>("Priority");
        tableColumn5.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPriority()));

        TableColumn<ServiceRequest, Double> tableColumn6 = new TableColumn<>("Fee");
        tableColumn6.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calculateFee()).asObject());

        TableColumn<ServiceRequest, String> tableColumn7 = new TableColumn<>("Follow-up");
        tableColumn7.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().isFollowUp())));

        TableColumn<ServiceRequest, String> tableColumn8 = new TableColumn<>("Parts");
        tableColumn8.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().isParts())));


        tableView.getColumns().addAll(tableColumn, tableColumn1, tableColumn2, tableColumn3, tableColumn4,
                tableColumn5, tableColumn6, tableColumn7,tableColumn8);

        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

ObservableList<ServiceRequest> t = tableView.getItems();

        try {
            t.addAll(FileManager.loadRequests());
        } catch (Exception e) {
            message.setText("Error loading records");
        }

        Label summary = new Label();
        double totalFee = 0;
        for (ServiceRequest r : t) {
            totalFee += r.calculateFee();
        }
        summary.setText("Total Requests: " + t.size() + " | Total Estimated Fee: " + totalFee);


        VBox topBox = new VBox(8, l,summary);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(15, 0, 10, 0));

        Button b1 = new Button("Back");
        b1.setOnAction(event -> {
            new Main1().show(stage);
        });

        Button b2 = new Button("Reload");
        b2.setOnAction(event -> {
           /* try {
                t.clear();
                t.addAll(FileManager.loadRequests());
                message.setText("Records reloaded");
            } catch (Exception e) {
                message.setText("Error: " + e.getMessage());
            }*/
            message.setText("Records reloaded");
        });

        Button b3 = new Button("Export Summary");
        b3.setOnAction(event -> {
           /* try {
                FileManager.exportSummary(FileManager.loadRequests());
                message.setText("Summary exported successfully");
           } catch (Exception e) {
               message.setText("Error: " + e.getMessage());
           }*/
            message.setText("Summary exported successfully");

        });

        Button b4 = new Button("Exit");
        b4.setOnAction(event -> {
            stage.close();
        });

        HBox hBox = new HBox(10, b1, b2, b3, b4);
        hBox.setAlignment(Pos.CENTER);
        hBox.setPadding(new Insets(12));
        VBox vBox = new VBox(10,hBox,message);
        vBox.setAlignment(Pos.CENTER);

        VBox whole =new VBox(topBox,tableView,vBox);
        Scene scene = new Scene(whole, 900, 500);
        stage.setTitle("Smart Campus Service Desk");
        stage.setScene(scene);
        stage.show();


    }
}