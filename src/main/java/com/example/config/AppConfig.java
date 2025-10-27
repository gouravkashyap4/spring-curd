package com.example.config;
import com.example.db.DataBaseConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example")
public class AppConfig {
    @Bean(initMethod = "init", destroyMethod = "cleanup")
    public DataBaseConnection dataBaseConnection(){
        return new DataBaseConnection();
    }
}
