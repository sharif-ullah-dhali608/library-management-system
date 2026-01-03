package bd.edu.seu.library_management_system;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String bookDir = "book-photos";
        Path bookPhotosDir = Paths.get(bookDir);
        String bookPhotosPath = bookPhotosDir.toFile().getAbsolutePath();
        registry.addResourceHandler("/"+bookDir+"/**")
                .addResourceLocations("file:"+bookPhotosPath+"/");

        String memberDir = "member-photos";
        Path memberPhotosDir = Paths.get(memberDir);
        String memberPhotosPath = memberPhotosDir.toFile().getAbsolutePath();
        registry.addResourceHandler("/"+memberDir+"/**")
                .addResourceLocations("file:"+memberPhotosPath+"/");
    }
}
