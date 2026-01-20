package com.atguigu.java.ai.langchain4j;

import com.atguigu.java.ai.langchain4j.bean.ChatMessages;
import com.atguigu.java.ai.langchain4j.common.utils.ConsoleColors;
import com.mongodb.client.result.UpdateResult;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

@SpringBootTest
public class MongoCrudTest {
    @Autowired
    private MongoTemplate mongoTemplate;

    /**
     * 插入文档
     */
    // @Test
    // public void testInsert() {
    //     ChatMessages message = new ChatMessages(1L, "你好");

    //     mongoTemplate.insert(message);
    // }
    
    @Test
    public void testInsert2() {
        ChatMessages message = new ChatMessages();
        message.setContent("我是黄展翌");
        mongoTemplate.insert(message);
    }
    @Test
    public void testFindById() {
        ChatMessages message = mongoTemplate.findById("695fcc5ee704ec1d243029ec", ChatMessages.class);
        String GREEN = "\u001B[32m";
        String YELLOW = "\u001B[33m";
        String BLUE = "\u001B[34m";

        System.out.println(GREEN + "查询结果: " + GREEN + message);
        System.out.println(YELLOW + "内容: " + YELLOW + (message != null ? message.getContent() : "null"));
        System.out.println(BLUE + "ID: " + BLUE + (message != null ? message.getMessageId() : "null"));
    }
    @Test
    public void testUpdate() {
        ChatMessages messages = mongoTemplate.findById("695fcc5ee704ec1d243029ec", ChatMessages.class);
        if (messages != null) {
            messages.setContent("我是黄展翌，我是中国人");
            mongoTemplate.save(messages);
            System.out.println(ConsoleColors.WHITE + "更新后的消息: " + messages);
        } else {
            System.out.println(ConsoleColors.RED + "未找到ID为 695fcc5ee704ec1d243029ec 的消息");
        }

    }
    @SuppressWarnings("null")
    @Test
    public void testUpdate2() {
        Query query = new Query(Criteria.where("_id").is("695fcc5ee704ec1d243029ec"));
        UpdateResult result = mongoTemplate.updateFirst(query, new Update().set("content", "我是黄展翌，我是中国人，我爱中国"),
                ChatMessages.class);
        if (result.getModifiedCount() > 0) {
            System.out.println(ConsoleColors.GREEN + "更新成功！修改了 " + result.getModifiedCount() + " 条记录");
            // 查询并显示更新后的文档
            ChatMessages updatedMessage = mongoTemplate.findById("695fcc5ee704ec1d243029ec", ChatMessages.class);
            System.out.println(ConsoleColors.YELLOW + "更新后的内容: " + updatedMessage.getContent());
        } else if (result.getMatchedCount() > 0) {
            System.out.println(ConsoleColors.YELLOW + "文档匹配成功，但内容未发生变化");
        } else {
            System.out.println(ConsoleColors.RED + "未找到匹配的文档，更新失败");
        }
    }
    @Test
    public void testDelete() {
        try {
            Query query = Query.query(Criteria.where("_id").is("695fcc5ee704ec1d243029ec"));
            ChatMessages existingMessage = mongoTemplate.findOne(query, ChatMessages.class);

            if (existingMessage != null) {
                mongoTemplate.remove(query, ChatMessages.class);
                System.out.println(ConsoleColors.GREEN + "删除成功！");
            } else {
                System.out.println(ConsoleColors.YELLOW + "文档不存在，无需删除");
            }
        } catch (Exception e) {
            System.out.println(ConsoleColors.RED + "删除失败: " + e.getMessage());
            throw e; // 重新抛出异常以便测试框架报告失败
        }
        
    }
}

