$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("src\\test\\java\\Features\\login.feature");
formatter.feature({
  "name": "MNF Test",
  "description": "",
  "keyword": "Feature"
});
formatter.scenario({
  "name": "Login should not be success",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@Smoke"
    }
  ]
});
formatter.step({
  "name": "User Enters the username as anish@mailinator.com",
  "keyword": "And "
});
formatter.match({
  "location": "Loginsteps.userEntersTheUsernameAsAnishMailinatorCom()"
});
formatter.result({
  "error_message": "java.lang.NullPointerException: Cannot invoke \"org.openqa.selenium.remote.RemoteWebDriver.findElement(org.openqa.selenium.By)\" because \"steps.Loginsteps.driver\" is null\r\n\tat steps.Loginsteps.userEntersTheUsernameAsAnishMailinatorCom(Loginsteps.java:55)\r\n\tat ✽.User Enters the username as anish@mailinator.com(src\\test\\java\\Features\\login.feature:14)\r\n",
  "status": "failed"
});
formatter.step({
  "name": "User Enters the password as anish",
  "keyword": "And "
});
formatter.match({
  "location": "Loginsteps.userEntersThePasswordAsAnish()"
});
formatter.result({
  "status": "skipped"
});
formatter.step({
  "name": "User clicks on the login button",
  "keyword": "When "
});
formatter.match({
  "location": "Loginsteps.userClicksOnTheLoginButton()"
});
formatter.result({
  "status": "skipped"
});
formatter.step({
  "name": "Login should not be success",
  "keyword": "Then "
});
formatter.match({
  "location": "Loginsteps.loginShouldNotBeSuccess()"
});
formatter.result({
  "status": "skipped"
});
});