package view;

import controller.TopicController;
import model.TopicModel;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TopicController topicController = new TopicController();
        while (true) {
            System.out.println("Choose any one option:");
            System.out.println("1.Add new topic");
            System.out.println("2.view all topics");
            System.out.println("3.View specific Topic By Id");

            Scanner sc = new Scanner(System.in);

            String userInput = sc.nextLine();
            switch (userInput) {
                case "1":
                    System.out.println("Enter the Topic name:");
                    String topicName = sc.nextLine();
                    Timestamp createdDate = new Timestamp(System.currentTimeMillis());
                    Timestamp updatedDate = null;
                    boolean result = topicController.AddNewTopic(topicName, createdDate, updatedDate);

                    if (result) {
                        System.out.println("Successfully added new topic");
                    } else {
                        System.out.println("Again add new topic");

                    }
//               // topicController.AddNewTopic(topicName, createdDate, updatedDate);
                    //add new topic
                    break;
                case "2":
                    System.out.println("Topics are here.");
                    List<TopicModel> topicList=topicController.ViewAllTopics();
                    for(TopicModel topic: topicList){
                        System.out.println("Id:"+topic.getId() +"Name:"+topic.getName());
                    }
                    //view all topic
                    break;
                case "3":
                    System.out.println("Enter the id");
                    int topicId =sc.nextInt();
                    TopicModel topic= topicController.ViewSpecificTopicById(topicId);
                    if(topic == null){
                        System.out.println("Topic id is invalid.");
                    }else{
                        System.out.println("Topic Id"+ topic.getId()+"Topic Name"+topic.getName());
                    }


            }
        }
    }
}