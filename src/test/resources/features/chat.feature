@chat
Feature: U-Ask Chatbot -Verify U-Ask data with expected data: Functional EN/AR

  Background:
    Given I open the application
    When I login with email "farrukh.mohsin@northbaysolutions.net" and password "test"

  Scenario Outline: Validate chatbot responses
    When I send a message "<input>"
    Then I should see a bot response matching expected data "<id>"

    Examples:
      | id                                      | input                                                   	|
      | renew_emirates_id_en           			| How can I renew my Emirates ID?                         	|
      | driving_license_en             			| How do I renew my driving license in Dubai?             	|
      | renew_passport_uae_en          			| What is the process to renew a passport in UAE?         	|
      | check_health_insurance_validity_en 		| How can I check my health insurance validity?      		|
      | renew_trade_license_uae_en     			| How to renew a trade license in UAE?                      |
      | residency_visa_renewal_docs_en 			| What documents are needed for a residency visa renewal?   |
      | get_birth_certificate_copy_uae_en 		| How can I get a copy of my birth certificate in UAE? 		|
      | attest_marriage_certificate_uae_en 		| How can I attest my marriage certificate in UAE?   		|
      | renew_labour_card_uae_en       			| How can I renew my labour card?                           |
      | renew_emirates_id_ar          			| كيف يمكنني تجديد بطاقة الهوية الإماراتية؟               					|
