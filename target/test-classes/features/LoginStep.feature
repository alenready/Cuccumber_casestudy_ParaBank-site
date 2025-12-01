Feature: paraBank Site Login
Background:
Scenario Outline: Login ParaBank site
When user enters "<Username>" and "<Password>"
And click login buttion
Then redirected to homepage "<result>"

Examples:
|Username|Password|result|
|Standard_user|Secret|success|
|Locked|AGL|Fail|
|alenready|alen123456|success|