package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateProductPage {
	
	public CreateProductPage(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement addproduct;
	
	@FindBy(name="productName")
	private WebElement productname;
	
	@FindBy(name="productCategory")
	private WebElement category;
	
	@FindBy(name="quantity")
	private WebElement quantity;
	
	@FindBy(name="price")
	private WebElement price;
	
	@FindBy(name = "vendorId")
	private WebElement vendor;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement add;
	
	public WebElement getAddproduct() {
		return addproduct;
	}

	public WebElement getProductname() {
		return productname;
	}

	public WebElement getCategory() {
		return category;
	}

	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getPrice() {
		return price;
	}

	public WebElement getVendor() {
		return vendor;
	}

	public WebElement getAdd() {
		return add;
	}
}
