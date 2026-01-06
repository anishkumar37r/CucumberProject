Feature: MNF Test

  #Background: 
    #Given User navigate to MNF application

  Scenario: Login should be success
    And User Enters the username as anish19@mailinator.com
    And User Enters the password as 123
    When User clicks on the login button
    Then Login should be success

  @Smoke
  Scenario: Login should not be success
    And User Enters the username as anish@mailinator.com
    And User Enters the password as anish
    When User clicks on the login button
    Then Login should not be success
 
  #Scenario Outline: Login should fail
    #Given User navigate to MNF application
    #And User Enters the username as "<username>"
    #And User Enters the password as "<password>"
    #When User clicks on the login button
    #But Login should fail
#
    #Examples: 
      #| username               | password |
      #| anish.1@mailinator.com |      123 |
      #| anish19@mailinator.com |      123 |
      #| anish18@mailinator.com |      123 |
      #| anish@mailinator.com   |    12345 |
