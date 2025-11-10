package com.youTubeTool.controller;

import com.youTubeTool.model.SearchVideo;
import com.youTubeTool.service.YoutubeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/youtube")
public class YoutubeTagsController {
    @Autowired
    YoutubeService youtubeService;
    @Value("${youtube.api.key}")
    private String apiKey;

    //if api key is not configured
    private Boolean isApiKeyConfigured(){
        return apiKey != null && !apiKey.isEmpty();
    }
    @PostMapping("/search")
    public String videoTags(@RequestParam("videoTitle") String videoTitle, Model model){
        if(!isApiKeyConfigured()){
            model.addAttribute("error","Api Key is Not Configured");
            return "home";
        }
        if(videoTitle==null|| videoTitle.isEmpty()) {
         model.addAttribute("error", "Video Title is Required");
            return "home";
        }
        //data hota hai model ke pass , model se data leta hai service then usse data leta hai controller we need search model
        try{
         SearchVideo result= youtubeService.searchVideos(videoTitle);
         model.addAttribute("primaryVideo",result.getPrimaryVideo());
         model.addAttribute("relatedVideos",result.getRelatedVideo());
         return "home";
        }
        catch(Exception e){
            model.addAttribute("error",e.getMessage());
            return "home";
        }
    }
}
