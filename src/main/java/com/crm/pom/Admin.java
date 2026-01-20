package com.crm.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Admin {

	@FindBy (xpath = "//button[@class='oxd-button oxd-button-medium oxd-button--secondary']")
    private WebElement add_plus;
	@FindBy (xpath = "//div[@class='oxd-select-wrapper']")

	private WebElement userRole;

	@FindBy (xpath = "(//div[@class= 'oxd-select-wrapper']) [21]")

	private WebElement status;

	@FindBy (xpath = "//input[type='password']")

	private WebElement password;

	@FindBy(xpath = "//div[@class='oxd-autocomplete-wrapper'/")

	private WebElement employee_name;

	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")

	private WebElement username;

	@FindBy(xpath="(//input [(@type='password']) [2]")

	private WebElement confirm_password;

	@FindBy(xpath = "//button(@type='submit' and text ()=' Save ']")

	private WebElement save;
	
}
