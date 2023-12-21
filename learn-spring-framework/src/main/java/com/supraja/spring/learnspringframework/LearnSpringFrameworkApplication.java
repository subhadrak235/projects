package com.supraja.spring.learnspringframework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.supraja.spring.learnspringframework.game.GameRunner;

@SpringBootApplication
public class LearnSpringFrameworkApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(LearnSpringFrameworkApplication.class, args);
//		MarioGame game = new MarioGame();
//		SuperContraGame sgame = new SuperContraGame();
//		PacManGame pgame= new PacManGame();
//		GameRunner runner = new GameRunner(game);
//		GameRunner runner1 = new GameRunner(sgame);
//		GameRunner runner2 = new GameRunner(pgame);
		GameRunner runner = context.getBean(GameRunner.class);
		runner.run();
//		runner1.run();
//		runner2.run();
		
		
	}

}
