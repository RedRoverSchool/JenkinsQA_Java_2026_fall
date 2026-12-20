Feature: Freestyle job

  Scenario: Create job
    When Go to NewJob
    And Type job name "test name"
    And Choose job type as "FreestyleProject" and click Ok
    And Save config and go to Freestyle job
    Then Freestyle job name is "test name"

#  @ignore
#  Scenario: Edit job
#    When Click Freestyle job "test name"
#    And Click Freestyle configure
#    And Type Freestyle job description as "test description"
#    And Save config and go to Freestyle job
#    Then Job description is "test description"

  Scenario Outline: Add new job
    When Go to NewJob
    And Type job name "<job_name>"
    And Choose job type as "<job_type>" and click Ok
    And Go to Home page
    Then Job with name "<job_name>" is exists

  Examples:
    | job_name         | job_type            |
    | Freestyle name   | FreestyleProject    |
    | Folder name      | Folder              |
