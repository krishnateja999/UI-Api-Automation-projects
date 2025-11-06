Feature: validate Job Description and apply for suitable position.

  Scenario: After clicking career link verify Job summary is valid and successfully apply the job.
    Given user is on dashboard page.
    When user clicks careers which is present on top of the page.
    Then User should land's on careers page.
    When User clicks any available job.
    Then user should lands on job description page and verify job id, job location and job description.
    And verify's job summary and confirms the requirements.
    When User clicks Apply now button.
    Then confirm Job Title, Job Location, Job ID and another text of choice to match the previous page in the proceeding page and user clicks careers home link then return to jobs page.
   
