package com.webApp.repository;

import com.webApp.model.ToDoItem;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.services.dynamodb.model.ResourceInUseException;

import java.util.List;
import java.util.ArrayList;

/**
 * {@link ToDoRepository} is responsible for handling all
 * DynamoDB interactions related to To-Do items.
 */
public class ToDoRepository {
    private final DynamoDbTable<ToDoItem> table;

    public ToDoRepository(){
        DynamoDbClient standardClient = DynamoDbClient.create();
        DynamoDbEnhancedClient enhancedClient = DynamoDbEnhancedClient.builder()
                .dynamoDbClient(standardClient).build();
        this.table = enhancedClient.table("Todo", TableSchema.fromBean(ToDoItem.class));

        try{
            table.createTable();
        } catch (ResourceInUseException e){
            // Table already exist
        }
    }


    public void save(ToDoItem item){
        table.putItem(item);
    }

    public List<ToDoItem> findAll(){
        List<ToDoItem> items = new ArrayList<>();
        table.scan().items().forEach(items::add);
        return items;
    }

    public ToDoItem findById(String id){
        Key key = Key.builder().partitionValue(id).build();
        return table.getItem(key);
    }

    public void updateStatus(String id, String status){
        ToDoItem item = findById(id);
        if(item == null){
            throw new RuntimeException("Todo not found " + id);
        }
        item.setStatus(status);
        table.updateItem(item);
    }

    public void delete(String id){
        Key key = Key.builder().partitionValue(id).build();
        table.deleteItem(key);
    }
}
