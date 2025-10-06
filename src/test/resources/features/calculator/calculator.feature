Feature: Calculator Operations
# This feature file tests basic arithmetic operations of a calculator application.

  Scenario: Addition of two numbers
    Given I have a calculator
    When I add 20 and 5
    Then the result should be 25

  Scenario: Subtraction of two numbers
    Given I have a calculator
    When I subtract 20 from 5
    Then the result should be -15

  Scenario: Multiplication of two numbers
    Given I have a calculator
    When I multiply 20 and 5
    Then the result should be 100
