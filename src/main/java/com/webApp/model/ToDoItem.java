package com.webApp.model;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.util.UUID;
import java.time.Instant;

/**
 * DynamoDb bean representing a to-do item.
 *
 */
@DynamoDbBean
public class ToDoItem {
    private String Id;
    private String title;
    private String status;
    private String createdAt;


    /**
     * gets the ID for the to-do item,
     * a unique identifier for each item, generated
     * on creation using random UUID to ensure uniqueness across items
     *
     * @return Id of the to-do item
     */
    @DynamoDbPartitionKey
    public String getId() {
        return this.Id;
    }

    /**
     *
     */
    public void setId(String id){
        this.Id = id;
    }

    /**
     *
     * @param title
     */
    public void setTitle(String title){
        this.title = title;
    }

    /**
     *
     * @return
     */
    public String getTitle() {
        return this.title;
    }

    /**
     *
     */
    public void setCreatedAt(String createdAt){
        this.createdAt = createdAt;
    }

    public String getCreatedAt(){
        return this.createdAt;
    }


    /**
     *
     * @return
     */
    public String getStatus() {
        return this.status;
    }

    /**
     *
     * @param status
     */
    public void setStatus(String status) {
        this.status = status;
    }


}
