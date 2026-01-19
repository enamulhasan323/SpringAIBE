package com.ai.SpringAiDemo.ServiceImpl;

import com.ai.SpringAiDemo.Service.RecipeService;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RecipeServiceImpl implements RecipeService {

    private final ChatModel chatModel;
    public RecipeServiceImpl(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public String createRecipe(String ingredients,
                              String cuisine,
                              String dietaryRestrictions) {
        var template= """
                I want to create a recipe using the following ingredients: {ingredients}. 
                The cuisine type I prefer is: {cuisine}. 
                Please follow the following dietary restrictions: {dietaryRestrictions}.
                Please provide me with a detailed recipe including title, ingredients list, and step-by-step cooking instructions.""";

    PromptTemplate promptTemplate = new PromptTemplate(template);

        Map<String, Object> params = Map.of(
                "ingredients", ingredients,
                "cuisine", cuisine,
                "dietaryRestrictions", dietaryRestrictions
        );
        Prompt prompt = promptTemplate.create(params);

        return chatModel.call(prompt).getResult().getOutput().toString();
    }
}
