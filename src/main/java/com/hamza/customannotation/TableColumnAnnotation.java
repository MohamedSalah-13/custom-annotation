package com.hamza.customannotation;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.lang.reflect.Field;

public class TableColumnAnnotation {

    public <S> void getTable(TableView<S> tableView, Class<S> clazz) {
        for (Field field : clazz.getDeclaredFields()) {
            if(field.isAnnotationPresent(ColumnData.class)){
                ColumnData columnData = field.getAnnotation(ColumnData.class);
                TableColumn<S,?> column = new TableColumn<>(columnData.title());
                column.setCellValueFactory(new PropertyValueFactory<>(columnData.columnName()));
                tableView.getColumns().add(column);
            }
        }

        ObservableList<S> data = FXCollections.observableArrayList();
        tableView.setItems(data);
    }
}
