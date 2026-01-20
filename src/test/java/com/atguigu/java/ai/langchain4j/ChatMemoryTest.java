package com.atguigu.java.ai.langchain4j;

import com.atguigu.java.ai.langchain4j.assistant.Assistant;
import com.atguigu.java.ai.langchain4j.assistant.MemoryChatAssistant;
import com.atguigu.java.ai.langchain4j.assistant.SeparateChatAssistant;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

@SpringBootTest
public class ChatMemoryTest {

    @Autowired
    private Assistant assistant;

    @Test
    public void testChatMemory() {

        String answer1 = assistant.chat("我是环环");
        System.out.println(answer1);

        String answer2 = assistant.chat("我是谁");
        System.out.println(answer2);

    }

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void testChatMemory2() {

        // 第一轮对话
        UserMessage userMessage1 = UserMessage.userMessage("我是环环");
        ChatResponse chatResponse1 = qwenChatModel.chat(userMessage1);
        AiMessage aiMessage1 = chatResponse1.aiMessage();
        // 输出大语言模型的回复
        System.out.println(aiMessage1.text());

        // 第二轮对话
        UserMessage userMessage2 = UserMessage.userMessage("你知道我是谁吗");
        ChatResponse chatResponse2 = qwenChatModel.chat(Arrays.asList(userMessage1, aiMessage1, userMessage2));
        AiMessage aiMessage2 = chatResponse2.aiMessage();
        // 输出大语言模型的回复
        System.out.println(aiMessage2.text());
    }

    // @Autowired
    // private Assistant assistant;
    @Test
    public void testChatMemory3() {
        // messageWindowChatMemory
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .chatLanguageModel(qwenChatModel)
                .build();

        String answer1 = assistant.chat("我是黄展翌");
        System.out.println(answer1);

        String answer2 = assistant.chat("我是谁");
        System.out.println(answer2);

        String answer4 = assistant.chat("我是武汉纺织大学的学生");
        System.out.println(answer4);

        String answer3 = assistant.chat("你能写一下我的简介吗");
        System.out.println(answer3);

    }

    @Autowired
    private MemoryChatAssistant chatMemoryAssistant;

    @Test
    public void testChatMemory4() {
        // messageWindowChatMemory
        // Assistant assistant = AiServices.builder(Assistant.class)
        // .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
        // .chatLanguageModel(qwenChatModel)
        // .build();

        String answer1 = chatMemoryAssistant.chat("我是李白");
        System.out.println(answer1);

        String answer2 = chatMemoryAssistant.chat("我是谁");
        System.out.println(answer2);

        String answer3 = assistant.chat("我就是唐朝那位");
        System.out.println(answer3);

        String answer4 = assistant.chat("你能写一下我的简介吗");
        System.out.println(answer4);

    }

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void testChatMemory5() {
        String answer1 = separateChatAssistant.chat(1, "我来武汉玩，武汉有哪些景点值得游玩");
        System.out.println(answer1);
        String answer2 = separateChatAssistant.chat(1, "武汉有哪些美食值得一试");
        System.out.println(answer2);
        String answer3 = separateChatAssistant.chat(2, "周边有哪些城市值得顺便游玩");
        System.out.println(answer3);
        String answer4 = separateChatAssistant.chat(2, "你知道的，我说过");
        System.out.println(answer4);
        String answer5 = separateChatAssistant.chat(1, "你知道的，我说过\"");
        System.out.println(answer5);
    }
}