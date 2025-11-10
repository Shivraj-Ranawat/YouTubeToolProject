package com.youTubeTool.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data                                           //getter and setter
@NoArgsConstructor                              //default constructor
@AllArgsConstructor                             //all argument constructor
public class SearchVideo {
    private Video primaryVideo;
    private List<Video> relatedVideo;
}
