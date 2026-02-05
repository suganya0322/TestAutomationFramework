@contact
Feature: Contact Page Validation

  @emptyform @validation
  Scenario: Submit empty contact form and verify errors
    Given I am on the home page
    When I navigate to the contact page
    And I click the submit button
    Then I should see error messages for all mandatory fields
    When I fill in all mandatory contact fields
    Then the error messages should disappear

  @successful @submission
  Scenario: Successful contact form submission
    Given I am on the home page
    When I navigate to the contact page
    And I fill in all mandatory contact fields
    And I click the submit button
    Then I should see a successful submission message
