package testScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import base.Base;
import pages.DeliveryboyPage;
import pages.HomePage;
import pages.LoginPage;
import utilites.ExcelUtiles;

public class DeliveryBoyTest extends Base {
	
	HomePage home;
	DeliveryboyPage delivery;
	
	
	@Test(description="Admin is adding new delivery user details")
	public void addNewDeliverBoyDetails() throws IOException {

		LoginPage loginPage = new LoginPage(driver);
		
		String loginUsername = ExcelUtiles.readStringData(0, 0, "LoginData");
		String loginPassword = ExcelUtiles.readStringData(0, 1, "LoginData");

		loginPage.enterUserName(loginUsername).enterUserPassword(loginPassword);
		
		home = loginPage.signinButton();
		delivery= home.clickmanageDeliveryMoreInfo();
		
			
		String deliveryName = ExcelUtiles.readStringData(0, 0, "deliveryboyDetails");
		String deliveryEmail = ExcelUtiles.readStringData(1,0 ,"deliveryboyDetails");
		String deliveryPhonenumber = ExcelUtiles.readIntegerData(2, 0, "deliveryboyDetails");
		String deliveryAddress = ExcelUtiles.readStringData(3, 0, "deliveryboyDetails");
		String deliveryUsername = ExcelUtiles.readStringData(4, 0, "deliveryboyDetails");
		String deliveryPassword = ExcelUtiles.readStringData(5, 0, "deliveryboyDetails");
		
		
		delivery.clickNewDeliveryboy().enterDeliveryboyName(deliveryName).enterDeliveryboyEmail(deliveryEmail).enterDeliveryboyPhonenumber(deliveryPhonenumber).enterDeliveryboyAddress(deliveryAddress).enterDeliveryboyUsername(deliveryUsername).enterDeliveryboyPassword(deliveryPassword).saveButton();
		
		boolean alertStatus =delivery.alertBoxDisplayed();
		
		Assert.assertTrue(alertStatus, "not added");
		

}
	
	@Test(description=" Admin is searching the deliveryboy details")
	public void searchUser() throws IOException {

		LoginPage loginPage = new LoginPage(driver);

		String loginUsername = ExcelUtiles.readStringData(0, 0, "LoginData");
		String loginPassword = ExcelUtiles.readStringData(0, 1, "LoginData");

		loginPage.enterUserName(loginUsername).enterUserPassword(loginPassword);
		
		
		home = loginPage.signinButton();
		delivery= home.clickmanageDeliveryMoreInfo();
		
		String deliveryName = ExcelUtiles.readStringData(0, 0, "deliveryboyDetails");
		String deliveryEmail = ExcelUtiles.readStringData(1,0, "deliveryboyDetails");
		String deliveryPhonenumber = ExcelUtiles.readIntegerData(2,0, "deliveryboyDetails");
		
		delivery.clickDeliveryboySearch().enterSearchDeliveryBoyName(deliveryName).enterSearchDeliveryBoyEmail(deliveryEmail).enterSearchDeliveryBoyPhoneNumber(deliveryPhonenumber).enterSearchButton();
		
		String searchResult = delivery.getSearchResult();
		Assert.assertEquals(searchResult, deliveryName, "search not working");
		
	}
	
}