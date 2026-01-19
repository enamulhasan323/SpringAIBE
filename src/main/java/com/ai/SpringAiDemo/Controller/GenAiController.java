package com.ai.SpringAiDemo.Controller;

import com.ai.SpringAiDemo.Service.ChatService;
import com.ai.SpringAiDemo.Service.ImageService;
import com.ai.SpringAiDemo.Service.RecipeService;
import org.springframework.ai.image.ImageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
public class GenAiController {

    private final ChatService chatService;
    private final ImageService imageService;
    private final RecipeService recipeService;
    public GenAiController(ChatService chatService, ImageService imageService, RecipeService recipeService) {
        this.imageService = imageService;
        this.chatService = chatService;
        this.recipeService = recipeService;
    }

    @GetMapping("/ask-ai")
    public String getResponse( @RequestParam String prompt) {
        return chatService.getResponse(prompt);
    }

    @GetMapping("/ask-ai-options")
    public String getResponseOptions( @RequestParam String prompt) {
        return chatService.getResponseOptions(prompt);
    }

//    @GetMapping("/generate-image")
//    public void generateImages(HttpServletResponse response, @RequestParam String prompt) throws IOException {
//        ImageResponse imageResponse = imageService.generateImages(prompt);
//        String imagePath = imageResponse.getResult().getOutput().getUrl();
//        response.sendRedirect(imagePath);
//    }

    @GetMapping("/generate-image")
    public List<String> generateImages( @RequestParam String prompt,
                                        @RequestParam (defaultValue = "hd") String quality,
                                        @RequestParam (defaultValue = "1") int n,
                                        @RequestParam (defaultValue = "1024") int width,
                                        @RequestParam (defaultValue = "1024") int height) throws IOException {
        ImageResponse imageResponse = imageService.generateImages(prompt,quality,n,width,height);

        List<String> imageUrls = imageResponse.getResults().stream()
                .map(output -> output.getOutput().getUrl())
                .toList();
        return imageUrls;
    }

    @GetMapping("/recipe-generator")
    public String recipeGenerator( @RequestParam String ingredients,
                                        @RequestParam (defaultValue = "any") String cuisine,
                                        @RequestParam (defaultValue = "") String dietaryRestrictions)  {

        return recipeService.createRecipe(ingredients,cuisine,dietaryRestrictions);
    }
}
