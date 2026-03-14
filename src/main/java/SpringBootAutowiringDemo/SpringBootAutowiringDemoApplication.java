package SpringBootAutowiringDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class SpringBootAutowiringDemoApplication {

    @Autowired
    Student student;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootAutowiringDemoApplication.class, args);
    }

    @PostConstruct
    public void run() {
        student.display();
    }
}