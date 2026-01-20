package com.atguigu.java.ai.langchain4j.bean;


import lombok.Data;

/*
 * 封装对话对象
 */
@Data
public class ChatForm {
    private  Long  memoryId;

    private  String  message ;  //存储当前聊天记录列表的json字符串

}
