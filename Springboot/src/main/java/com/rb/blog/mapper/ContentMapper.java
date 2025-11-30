package com.rb.blog.mapper;

import com.rb.blog.entity.Content;
import com.rb.blog.entityDTO.ContentDTO;

public class ContentMapper {
	
	public static Content contentDTOToContent(ContentDTO contentDTO){
		
		return new Content(
				contentDTO.getId(),
				contentDTO.getTitle(),
				contentDTO.getContent(),
				contentDTO.getTags(),
				contentDTO.getDate(),
				contentDTO.getDesc(),
				contentDTO.getPicture(),
				contentDTO.getMetaTag()
				
				);
	}
	
	public static ContentDTO contentToContentDTO(Content content){
		
		return new ContentDTO(
				content.getId(),
				content.getTitle(),
				content.getContent(),
				content.getTags(),
				content.getDate(),
				content.getDesc(),
				content.getPicture(),
				content.getMetaTag()
				
				);
	}

}
