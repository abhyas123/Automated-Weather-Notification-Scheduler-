package Schedule.example.alert.service;


import Schedule.example.alert.entity.User;
import Schedule.example.alert.repository.Repository;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.json.JSONObject;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@Component
@Configuration
public class ScheduleService {

    @Autowired
    private Repository userRepository;

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private MailService emailService;


// Runs every day at 7:00 AM
@Scheduled(cron = "20 17  * * * ?" , zone = "Asia/Kolkata")
    public void sendDailyWeatherReports() throws JSONException {
        System.out.println("hi"+ LocalDateTime.now());
        log.info("Weather report job triggered at {}", LocalDateTime.now());
        List<User> users = userRepository.findAll();
        for (User user : users) {
            String weatherData = weatherService.getWeather(user.getCity());
            JSONObject json = new JSONObject(weatherData);

            String description = json.getJSONArray("weather")
                    .getJSONObject(0)
                    .getString("description");
            double temp = json.getJSONObject("main").getDouble("temp");

            String emailText = String.format("Good morning %s! Today's weather in %s: %s, %.1f°C",
                    user.getName(), user.getCity(), description, temp);

            emailService.sendEmail(user.getEmail(), "Daily Weather Report", emailText);
        }
    }
}

