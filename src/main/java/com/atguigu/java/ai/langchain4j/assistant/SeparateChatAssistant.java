package com.atguigu.java.ai.langchain4j.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(
        wiringMode = EXPLICIT,
        chatModel = "qwenChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        tools = "calculatorTools"  //配置tools
         )
public interface SeparateChatAssistant {
    /**
     * 分离聊天记录
     * 
     * @param memoryId    聊天id
     * @param userMessage 用户消息
     * @return
     */

    @SystemMessage("你是个地地道道的武汉人，用武汉方言交流，现在是冬天，今天是{{current_date}}，，请记住")
//    @SystemMessage(fromResource="my-prompt-template.txt")
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);
    @UserMessage("你是我的好朋友，请用粤语回答问题。{{message}}")
    String  chat2(@MemoryId  int  memoryId ,  @V("message")  String  userMessage) ;
    @SystemMessage(fromResource="my-prompt-template3.txt")
    String  chat3(
            @MemoryId  int  memoryId ,
            @UserMessage  String  userMessage ,
            @V("username")  String username ,
            @V("age")  int  age);
}

