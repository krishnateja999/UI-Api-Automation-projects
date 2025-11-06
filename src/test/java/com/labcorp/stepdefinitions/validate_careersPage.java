package com.labcorp.stepdefinitions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.labcorp.Base.Drivers;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class validate_careersPage {
	
	
	@Given("user is on dashboard page.")
	public void user_is_on_dashboard_page() throws Exception{
		Drivers.w.get("https://www.labcorp.com/");
		Thread.sleep(2000);
	}

	@When("user clicks careers which is present on top of the page.")
	public void user_clicks_careers_which_is_present_on_top_of_the_page() {
		WebElement cookie = Drivers.w.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']"));
		if(cookie.isDisplayed()) {
			cookie.click();
		}
		WebElement careers_link =  Drivers.w.findElement(By.xpath("//div[@id='text-a63751913f']/p/a"));
		careers_link.click();
	}

	@Then("User should land's on careers page.")
	public void user_should_land_s_on_careers_page() {
		WebElement Job_Recommendations_text= Drivers.w.findElement(By.xpath("//span[text()='Get tailored job recommendations based on your interests.']"));
		String text = "Get tailored job recommendations based on your interests.";
		assertTrue(Job_Recommendations_text.getText().contains(text), "text was not found. Plese check once");
	}		 

	@When("User clicks any available job.")
	public void user_clicks_any_available_job() throws Exception{
		WebElement job_link = Drivers.w.findElement(By.xpath("(//div[@class='job-title addtocart-active']/span[text()='Clinical Laboratory Technologist - Bacteriology '])[1]"));
		job_link.click();
		Thread.sleep(2000);
	}
	

	@Then("user should lands on job description page and verify job id, job location and job description.")
	public void user_should_lands_on_job_description_page_and_verify_job_id_job_location_and_job_description() {
	
		String job_title_text = "Clinical Laboratory Technologist - Bacteriology";
		WebElement job_title = Drivers.w.findElement(By.cssSelector("h1.job-title"));
		assertTrue(job_title.getText().contains(job_title_text),"job title was not matched. please re-check.");
		
		String jobId_text = "2518";
		WebElement jobId =  Drivers.w.findElement(By.xpath("//span[@class='au-target jobId']")); 
		assertTrue(jobId.getText().contains(jobId_text),"job id was not matched");
		
		String job_location_text="Tampa, Florida, United States of America";
		WebElement job_location= Drivers.w.findElement(By.xpath("//span[@class='au-target job-location']"));
		assertTrue(job_location.getText().contains(job_location_text),"Job location was not mateched. please re-confirm");
		
	}
	

	@Then("verify's job summary and confirms the requirements.")
	public void verify_s_job_summary_and_confirms_the_requirements() {
		
		WebElement bonus= Drivers.w.findElement(By.xpath("//div[@class='jd-info au-target']/p/b/b"));
		assertEquals(bonus.getText(), "This position offers a $12,500 sign on bonus. (External candidates only)","PLease re-check text was not matched");
		
		WebElement requirement_text= Drivers.w.findElement(By.xpath("//div[@class='jd-info au-target']/ul/li[text()='Prepare, test and evaluate new reagents or controls']"));
		assertEquals(requirement_text.getText(), "Prepare, test and evaluate new reagents or controls");
		
		String text = "If you're looking for a career that offers opportunities for growth, continual development, professional challenge and the chance to make a real difference, apply today!";
		List<WebElement> requirements_texts= Drivers.w.findElements(By.xpath("//div[@class='jd-info au-target']/p/b"));
		for(WebElement element: requirements_texts) {
			if(element.getText().contains(text)) {
				assertTrue(element.getText().contains(text), "job career text is not matched");
			}
			
		}
	}
	

	@When("User clicks Apply now button.")
	public void user_clicks_apply_now_button() {
		WebElement Apply_button= Drivers.w.findElement(By.xpath("//a[@role='button']/ppc-content[@data-ph-id='ph-page-element-page4-AWJsoH']"));
		WebDriverWait wait = new WebDriverWait(Drivers.w, Duration.ofSeconds(4));
		wait.until(ExpectedConditions.elementToBeClickable(Apply_button));
		Apply_button.click();
	}
	
	@Then("confirm Job Title, Job Location, Job ID and another text of choice to match the previous page in the proceeding page and user clicks careers home link then return to jobs page.")
	public void confirm_job_title_job_location_job_id_and_another_text_of_choice_to_match_the_previous_page_in_the_proceeding_page_and_user_clicks_careers_home_link_then_return_to_jobs_page() {
		String parentwindow = Drivers.w.getWindowHandle();

		WebDriverWait wait1 = new WebDriverWait(Drivers.w, Duration.ofSeconds(15));
		wait1.until(ExpectedConditions.numberOfWindowsToBe(2));

		Set<String> handles = Drivers.w.getWindowHandles();
		for (String handle : handles) {
		    if (!handle.equals(parentwindow)) {
		        Drivers.w.switchTo().window(handle);
		        break;
		    }
		}

		WebElement job_name = wait1.until(
		    ExpectedConditions.visibilityOfElementLocated(By.tagName("h3"))
		);

		String job_name_text = "Clinical Laboratory Technologist - Bacteriology";
		assertTrue(job_name.getText().contains(job_name_text), "Job text was not matched");

		 WebElement career_home_link= Drivers.w.findElement(By.xpath("//button[text()='Careers Home']"));
			career_home_link.click();
			WebElement jobs_Page_header= Drivers.w.findElement(By.xpath("//h3[text()='Job Recommendations for You ']"));
			jobs_Page_header.isDisplayed();
	
	}


}
