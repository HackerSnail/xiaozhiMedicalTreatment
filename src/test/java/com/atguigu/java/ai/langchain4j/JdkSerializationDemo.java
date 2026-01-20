package com.atguigu.java.ai.langchain4j;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
// 实现Serializable接口（标记可序列化）
class User implements Serializable {
    
    // 显式定义serialVersionUID，保证版本兼容
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    // transient标记的字段不参与序列化
    private transient String password;

    // 构造方法、getter/setter省略
}

// 序列化与反序列化工具类
public class JdkSerializationDemo {
    // 序列化：对象→字节流（写入文件）
    public static void serialize(User obj, String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(obj);
        }
    }

    // 反序列化：字节流→对象（读取文件）
    public static Object deserialize(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return ois.readObject();
        }
    }

    // 测试
    public static void main(String[] args) throws Exception {
        User user = new User("张三", 25, "123456");
        String filePath = "user.ser";

        // 序列化
        serialize(user, filePath);
        System.out.println("序列化完成");

        // 反序列化
        User deserializedUser = (User) deserialize(filePath);
        System.out.println("反序列化结果：" + deserializedUser.getName() + "," + deserializedUser.getAge() + ","
                + deserializedUser.getPassword());
        // 输出：张三,25,null（password被transient标记，未序列化）
    }
}