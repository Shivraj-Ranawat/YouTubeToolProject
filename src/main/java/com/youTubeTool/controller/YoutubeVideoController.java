package com.youTubeTool.controller;


import com.youTubeTool.model.VideoDetails;
import com.youTubeTool.service.ThumbnailService;
import com.youTubeTool.service.YoutubeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequiredArgsConstructor
public class YoutubeVideoController {
  @Autowired
  private final YoutubeService youtubeService;
  @Autowired
  private final ThumbnailService thumbnailService;

  @GetMapping("/youtube/video-details")
  public String showVideoForm(){
      return "video-details";
  }

    @PostMapping("/youtube/video-details")
  public String fetchUrlOrId(@RequestParam String videoUrlOrId, Model model ){
     String videoId=thumbnailService.extractVideoUrl(videoUrlOrId);
     if(videoId==null){
       model.addAttribute("error","Invalid Video Url Or Id");
         return "video-details";
     }
     VideoDetails details = youtubeService.getVideoDetails(videoId);
     if(details==null){
         model.addAttribute("error","Video Not Found");

     } else{
         model.addAttribute("videoDetails",details);
     }
    model.addAttribute("videoUrlOrId",videoUrlOrId);
    return "video-details";

  }
}
