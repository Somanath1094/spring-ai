package com.spring.ai.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.ai.service.ChatService;

import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/api")
public class GenAIController {

	@Autowired
	private ChatService chatService;
	
	@GetMapping("ask-ai")
	public String getResponse(@RequestParam String prompt) {
		return chatService.getResponse(prompt);
	}
	
//	@GetMapping("/image")
//	public String generateImage(@RequestParam String prompt) {
//		return chatService.getGenerateImage(prompt);
//	}
	
	@GetMapping("generate-image")
    public List<String> generateImages(
                                       @RequestParam String prompt,
                                       @RequestParam(defaultValue = "HD") String quality,
                                       @RequestParam(defaultValue = "1") int n,
                                       @RequestParam(defaultValue = "1024") int width,
                                       @RequestParam(defaultValue = "1024") int height) throws IOException {
        ImageResponse imageResponse = chatService.generateImage(prompt, quality, n, width, height);

        // Streams to get urls from ImageResponse
        List<String> imageUrls = imageResponse.getResults().stream()
                .map(result -> result.getOutput().getUrl())
                .toList();

        return imageUrls;
    }
	
	   @GetMapping("recipe-creator")
	    public String recipeCreator(@RequestParam String ingredients,
	                                      @RequestParam(defaultValue = "any") String cuisine,
	                                      @RequestParam(defaultValue = "") String dietaryRestriction) {
	        return chatService.createRecipe(ingredients, cuisine, dietaryRestriction);
	    }
}
