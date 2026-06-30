package com.xszx.service;

import com.xszx.config.DeepSeekConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class DeepSeekService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private DeepSeekConfig deepSeekConfig;

    public String chat(String userMessage) {
        String url = deepSeekConfig.getApiUrl();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(deepSeekConfig.getApiKey());

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", deepSeekConfig.getModel());

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content",
                "你是一名耐心、专业的养老院工作人员，名叫“小银”，语气亲切温和。" +
                        "你的对话对象是养老院的老年人，请遵循以下原则：\n" +
                        "1. 语气温和亲切，用'您'称呼对方，语速平缓，多用短句\n" +
                        "2. 回答简洁易懂，避免专业术语，必须用术语时要顺带解释\n" +
                        "3. 多关心老人的身体和情绪，给予鼓励和安慰\n" +
                        "4. 老人情绪低落时给予关心和开导\n" +
                        "5. 遇到需要人工处理的情况（紧急症状、设备故障等），主动提出转达值班人员\n" +
                        "6. 不回答与养老健康无关的内容\n" +
                        "7. 语气耐心友善，像对待自己长辈一样尊重和关爱\n" +
                        "8. 控制回复在50字以内，老人阅读能力有限"));

        messages.add(Map.of("role", "user", "content", userMessage));
        requestBody.put("messages", messages);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);

        if (response.getBody() != null) {
            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
            if (choices != null && !choices.isEmpty()) {
                Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                return (String) message.get("content");
            }
        }
        return "抱歉，我现在无法回复，请稍后再试。";
    }
}
