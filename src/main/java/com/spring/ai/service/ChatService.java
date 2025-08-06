package com.spring.ai.service;

import java.util.Map;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

	private final ChatModel chatModel;

	private final OpenAiImageModel openAiImageModel;


	public ChatService(ChatModel chatModel, OpenAiImageModel openAiImageModel) {
		super();
		this.chatModel = chatModel;
		this.openAiImageModel = openAiImageModel;
	}

	public String getResponse(String prompt) {
		return chatModel.call(prompt);
	}

	public ImageResponse generateImage(String prompt, String quality, int n, int width,int height){


		ImageResponse imageResponse = openAiImageModel.call(
				new ImagePrompt(prompt,
						OpenAiImageOptions.builder()
						.withQuality(quality)
						.withN(n)
						.withHeight(height)
						.withWidth(width).build())
				);

		return imageResponse;
	}


	public String createRecipe(String ingredients,
			String cuisine,
			String dietaryRestrictions) {
		var template = """
				I want to create a recipe using the following ingredients: {ingredients}.
				The cuisine type I prefer is {cuisine}.
				Please consider the following dietary restrictions: {dietaryRestrictions}.
				Please provide me with a detailed recipe including title, list of ingredients, and cooking instructions
				""";

		PromptTemplate promptTemplate = new PromptTemplate(template);
		Map<String, Object> params = Map.of(
				"ingredients",ingredients,
				"cuisine", cuisine,
				"dietaryRestrictions", dietaryRestrictions
				);

		Prompt prompt = promptTemplate.create(params);
		return chatModel.call(prompt).getResult().getOutput().getText();
	}

}
