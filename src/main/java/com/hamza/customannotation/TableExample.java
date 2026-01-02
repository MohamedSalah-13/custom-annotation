package com.hamza.customannotation;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TableExample extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        TableView<Person> tableView = new TableView<>();

        new TableColumnAnnotation().getTable(tableView, Person.class);
//        // column name
//        TableColumn<Person,String> nameColumn = new TableColumn<>("Name");
//        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
//
//        // column age
//        TableColumn<Person,Integer> ageColumn = new TableColumn<>("Age");
//        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
//
//        // column gender
//        TableColumn<Person,String> genderColumn = new TableColumn<>("Gender");
//        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
//
//        // add column to table
//        tableView.getColumns().setAll(nameColumn,ageColumn,genderColumn);

        // add data to table
        ObservableList<Person> persons = FXCollections.observableArrayList(
                new Person("Hamza",20,"Male"),
                new Person("Fatma",21,"Female"),
                new Person("Mohammad",22,"Male")
        );

        tableView.setItems(persons);

        VBox root = new VBox(tableView);
        stage.setScene(new javafx.scene.Scene(root, 300, 275));
        stage.show();
    }
}
