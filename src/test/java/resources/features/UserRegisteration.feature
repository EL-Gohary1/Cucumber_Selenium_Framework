Feature: User Registration
  I want to check that the user can register in our e-commerce website.

  Scenario: User Registration
    Given the user in the home page
    When i click on register link
    And i entered the user data
    Then the registration page displayed successfully
