package edu.wgu.d387_sample_code;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Locale;
import java.util.ResourceBundle;
import java.time.*;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
@RestController
@CrossOrigin(origins = "*")
public class D387SampleCodeApplication {

	public static void main(String[] args) {
		SpringApplication.run(D387SampleCodeApplication.class, args);
	}

	@GetMapping("/api/welcome")
	public String[] getWelcomeMessages() throws InterruptedException {
		final String[] messages = new String[2];

		Thread enThread = new Thread(() -> {
			ResourceBundle bundle = ResourceBundle.getBundle("messages", Locale.US);
			messages[0] = bundle.getString("welcome.message");
		});

		Thread frThread = new Thread(() -> {
			ResourceBundle bundle = ResourceBundle.getBundle("messages", Locale.CANADA_FRENCH);
			messages[1] = bundle.getString("welcome.message");
		});

		enThread.start();
		frThread.start();

		enThread.join();
		frThread.join();

		return messages;
	}

	@GetMapping("/api/presentation-time")
	public String getPresentationTime() {
		ZonedDateTime etTime = ZonedDateTime.of(
				LocalDate.now(), LocalTime.of(15,0), ZoneId.of("America/New_York")
		);
		ZonedDateTime mtTime = etTime.withZoneSameInstant(ZoneId.of("America/Denver"));
		ZonedDateTime utcTime = etTime.withZoneSameInstant(ZoneId.of("UTC"));

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a zzz");

		return "Upcoming presentation: ET " + etTime.format(formatter) +
				" | MT " + mtTime.format(formatter) +
				" | UTC " + utcTime.format(formatter);
	}

}
