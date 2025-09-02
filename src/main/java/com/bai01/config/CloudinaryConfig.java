package com.bai01.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    private static final String Cloud_name = "dwys0ymjm";
    private static final String Api_key = "988485521367254";
    private static final String Api_secret = "CFHcQydHQsoAz-o2gPJNXnHqpRY";

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap("Cloud_name",Cloud_name,"Api_key",Api_key,"Api_secret",Api_secret));
    }
}
