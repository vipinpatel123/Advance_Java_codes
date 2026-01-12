package com.chatbot;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;


public class ChatServlet extends HttpServlet {
	 private static final String OPENAI_API_KEY = "YOUR_API_KEY_HERE";

	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        String userMessage = request.getParameter("message");
	        String aiResponse = getOpenAIResponse(userMessage);

	        response.setContentType("application/json");
	        response.setCharacterEncoding("UTF-8");
	        response.getWriter().write("{\"reply\":\"" + aiResponse.replace("\"", "\\\"") + "\"}");
	    }

	    private String getOpenAIResponse(String prompt) throws IOException {
	        URL url = new URL("https://api.openai.com/v1/chat/completions");
	        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
	        conn.setRequestMethod("POST");
	        conn.setRequestProperty("Authorization", "Bearer " + OPENAI_API_KEY);
	        conn.setRequestProperty("Content-Type", "application/json");
	        conn.setDoOutput(true);

	        String inputJson = "{\n" +
	                "  \"model\": \"gpt-3.5-turbo\",\n" +
	                "  \"messages\": [{\"role\": \"user\", \"content\": \"" + prompt + "\"}]\n" +
	                "}";

	        OutputStream os = conn.getOutputStream();
	        os.write(inputJson.getBytes());
	        os.flush();
	        os.close();

	        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
	        StringBuilder content = new StringBuilder();
	        String inputLine;
	        while ((inputLine = in.readLine()) != null) {
	            content.append(inputLine);
	        }
	        in.close();

	        String fullResponse = content.toString();
	        int start = fullResponse.indexOf("content\":\"") + 10;
	        int end = fullResponse.indexOf("\"", start);
	        return fullResponse.substring(start, end).replace("\\n", "\n");
	    }
	}
	

