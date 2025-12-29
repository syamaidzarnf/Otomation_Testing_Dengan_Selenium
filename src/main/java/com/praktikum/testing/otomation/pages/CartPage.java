package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Page Object untuk halaman Shopping Cart
 * URL: http://demowebshop.tricentis.com/cart
 */
public class CartPage extends BasePage {

    @FindBy(className = "cart-item-row")
    private List<WebElement> cartItems;

    @FindBy(name = "removefromcart")
    private List<WebElement> removeCheckboxes;

    @FindBy(name = "updatecart")
    private WebElement updateCartButton;

    @FindBy(name = "continueshopping")
    private WebElement continueShoppingButton;

    @FindBy(className = "product-unit-price")
    private List<WebElement> productPrices;

    @FindBy(className = "product-subtotal")
    private List<WebElement> productSubtotals;

    @FindBy(className = "cart-total")
    private WebElement cartTotal;

    @FindBy(name = "itemquantity")
    private List<WebElement> quantityInputs;

    @FindBy(className = "order-summary-content")
    private WebElement emptyCartMessage;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "termsofservice")
    private WebElement termsCheckbox;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void goToCartPage() {
        driver.get("http://demowebshop.tricentis.com/cart");
        wait.until(ExpectedConditions.urlContains("/cart"));
    }

    public int getItemCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(cartItems));
            return cartItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void removeItem(int itemIndex) {
        if (itemIndex >= 0 && itemIndex < removeCheckboxes.size()) {
            click(removeCheckboxes.get(itemIndex));
            click(updateCartButton);

            try {
                wait.until(ExpectedConditions.stalenessOf(cartItems.get(0)));
            } catch (Exception ignored) {
            }
        }
    }

    public void updateQuantity(int itemIndex, int quantity) {
        if (itemIndex >= 0 && itemIndex < quantityInputs.size()) {
            WebElement qtyInput = quantityInputs.get(itemIndex);
            qtyInput.clear();
            qtyInput.sendKeys(String.valueOf(quantity));

            click(updateCartButton);
            wait.until(ExpectedConditions.visibilityOf(cartTotal));
        }
    }

    public String getTotal() {
        waitForVisible(cartTotal);
        return getText(cartTotal);
    }

    public void continueShopping() {
        click(continueShoppingButton);
    }

    public boolean isEmpty() {
        try {
            return isDisplayed(emptyCartMessage) &&
                    getText(emptyCartMessage).contains("Your Shopping Cart is empty!");
        } catch (Exception e) {
            return false;
        }
    }


    public void checkout() {
        // Tunggu checkbox Terms of Service siap
        wait.until(ExpectedConditions.elementToBeClickable(termsCheckbox));

        if (!termsCheckbox.isSelected()) {
            termsCheckbox.click();
        }

        // Tunggu tombol checkout siap
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        checkoutButton.click();
    }

    public String getProductName(int index) {
        if (index >= 0 && index < cartItems.size()) {
            return cartItems.get(index)
                    .findElement(org.openqa.selenium.By.className("product-name"))
                    .getText();
        }
        return "";
    }
}
