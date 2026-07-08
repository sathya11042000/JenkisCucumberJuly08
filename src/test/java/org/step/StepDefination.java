package org.step;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefination {
	@Given("to print hello")
	public void to_print_hello() {
	   System.out.println("Hello>>");
	}

	@When("to print welcome")
	public void to_print_welcome() {
	  System.out.println("Welcome>>");
	}

	@Then("to print thank you")
	public void to_print_thank_you() {
	   System.out.println("Thank you>>>");
	}

}
