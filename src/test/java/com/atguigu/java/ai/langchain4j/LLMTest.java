package com.atguigu.java.ai.langchain4j;
import com.atguigu.java.ai.langchain4j.assistant.Assistant;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
@SpringBootTest
public class LLMTest {
    /**
     * gpt-4o-mini语言模型接入测试
     */
    @Test
    public void testGPTDemo() {
//初始化模型
        OpenAiChatModel.OpenAiChatModelBuilder builder = OpenAiChatModel.builder();
        builder.baseUrl("http://langchain4j.dev/demo/openai/v1");
        builder.apiKey("demo");
        builder.modelName("gpt-4o-mini");//LangChain4j提供的代理服务器，该代理服务器会将演示密钥替换成真实密钥， 再将请求转发给OpenAI API
//设置模型api地址（如果apiKey="demo"，则可省略baseUrl的配置）
//设置模型apiKey
        OpenAiChatModel model = builder //设置模型名称
            .build();
//向模型提问
        String answer = model.chat("你是谁");
//输出结果
        System.out.println(answer);
    }

    /**
     * 整合SpringBoot
     */
    @Autowired
//    private OpenAiChatModel openAiChatModel;
    private ChatLanguageModel openAiChatModel;
    @Test
    public void testSpringBoot() {
//向模型提问
        String answer = openAiChatModel.chat("你是谁");
//输出结果
        System.out.println(answer);
    }

    /**
     * ollama接入
     */
    @Autowired
    private OllamaChatModel ollamaChatModel;
    @Test
    public void testOllama() {
//向模型提问
        String answer = ollamaChatModel.chat("小米手机怎么样");
//输出结果
        System.out.println(answer);
    }
    /**
     * 百炼平台接入
     * @，QwenChatModel
     */
    @Autowired
//    private QwenChatModel qwenChatModel;
    private Assistant assistant;
    @Test
    public void testQwen() {
        // 创建AiService
//        Assistant assistant = AiServices.create(Assistant.class, qwenChatModel);
        // 向模型提问
        String answer = assistant.chat("写一份关于黄展翌的个人简介，100字左右");
        // 输出结果
        System.out.println(answer);
    }
}