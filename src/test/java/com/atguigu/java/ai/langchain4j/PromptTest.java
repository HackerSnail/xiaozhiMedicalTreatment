package com.atguigu.java.ai.langchain4j;

import com.atguigu.java.ai.langchain4j.assistant.MemoryChatAssistant;
import com.atguigu.java.ai.langchain4j.assistant.SeparateChatAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PromptTest {
    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void testPrompt() {

//        String answer1 = separateChatAssistant.chat(5, "我来武汉玩，武汉这个季节有哪些景点值得游玩");
//        System.out.println(answer1);
//        String answer2 = separateChatAssistant.chat(5, "武汉有哪些美食值得一试");
//        System.out.println(answer2);
//        String answer3 = separateChatAssistant.chat(4, "周边有哪些城市值得顺便游玩");
//        System.out.println(answer3);
//        String answer4 = separateChatAssistant.chat(4, "你知道的，我说过");
//        System.out.println(answer4);
//        String answer5 = separateChatAssistant.chat(3, "你知道的，我说过\"");
//        System.out.println(answer5);
//                String answer6 = separateChatAssistant.chat(6, "What's the date today? I don't know Chinese.");
//                System.out.println(answer6);
//        System.out.println(separateChatAssistant.chat(7, "What's the date today? I don't know Chinese.Can you answer me in Korean and  Burmese?"));
        System.out.println(separateChatAssistant.chat(8, "ဒီနေ့ ရက်စွဲ ဘယ်ရက်လဲ။ ကျွန်တော် တရုတ်စကား မတတ်ပါဘူး။ မင်္ဂလာပါ၊ ကိုရီးယားနှင့် ဂျပန်ဘာသာစကား နှစ်မျိုးလုံးနှင့် အဖြေပေးနိုင်ပါမလား။"));
//        System.out.println(separateChatAssistant.chat(8,"ဝူဟန်မြို့မှာ ဘာတွေက အမြင်အရဆုံး လာရောက်လည်ပတ်ဖို့ အကောင်းဆုံးလဲ။"));
        System.out.println(separateChatAssistant.chat(8, "ဂျပန်ဘာသာစကားကို မြန်မာဘာသာစကားဖြင့် ဘယ်လို ပြောဆိုမလဲ။"));
    }

    @Autowired
    private MemoryChatAssistant memoryChatAssistant;

    @Test
    public void testUserMessage() {
        String answer = memoryChatAssistant.chat("推荐一下本帮菜");
        System.out.println(answer);
    }

    @Test
    public void testV() {

        String answer1 = separateChatAssistant.chat2(9, "My name is Billy");
        System.out.println(answer1);
        String answer2 = separateChatAssistant.chat2(9, "我是谁");
        System.out.println(answer2);
    }
    @Test
    public void testUserInfo() {
        String answer = separateChatAssistant.chat3(10, "我是谁，我多大了","张三", 18);
        System.out.println(answer);
    }
}
