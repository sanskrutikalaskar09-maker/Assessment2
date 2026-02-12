Feature: Language selection on Times of India website

  Scenario: Select Hindi language from the language dropdown
    Given I am on the Times of India homepage
    When I select Hindi from the language dropdown
    Then I should see the page in Hindi
