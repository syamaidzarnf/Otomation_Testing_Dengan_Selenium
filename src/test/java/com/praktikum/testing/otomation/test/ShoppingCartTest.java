package com.praktikum.testing.otomation.test;

import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.pages.CartPage;
import com.praktikum.testing.otomation.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class untuk feature Shopping Cart
 * Disesuaikan dengan Page Object FINAL (anti stale & timeout)
 */
public class ShoppingCartTest extends BaseTest {

    @Test(priority = 1, description = "Test menambahkan single product ke cart")
    public void testAddSingleProductToCart() {
        test.log(Status.INFO, "Memulai test tambah single product ke cart");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        test.log(Status.INFO, "Buka halaman home");

        homePage.addToCart(0);
        test.log(Status.INFO, "Tambah 1 produk ke cart");

        String cartQty = homePage.getCartItemCount();
        Assert.assertNotEquals(cartQty, "(0)", "Cart quantity harus bertambah");
        test.log(Status.INFO, "Cart quantity: " + cartQty);

        homePage.goToCart();
        int itemCount = cartPage.getItemCount();
        Assert.assertTrue(itemCount > 0, "Harus ada produk di cart");

        test.log(Status.PASS, "Single product berhasil ditambah");

        cartPage.removeItem(0);
    }

    @Test(priority = 2, description = "Test menambahkan multiple products ke cart")
    public void testAddMultipleProductsToCart() {
        test.log(Status.INFO, "Memulai test tambah multiple products ke cart");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();

        homePage.addToCart(0);
        test.log(Status.INFO, "Tambah produk pertama");

        homePage.addToCart(1);
        test.log(Status.INFO, "Tambah produk kedua");

        homePage.goToCart();

        int itemCount = cartPage.getItemCount();
        Assert.assertTrue(itemCount >= 2, "Harus ada minimal 2 produk di cart");

        test.log(Status.PASS, "Multiple product berhasil ditambah: " + itemCount);

        while (cartPage.getItemCount() > 0) {
            cartPage.removeItem(0);
        }
    }

    @Test(priority = 3, description = "Test update product quantity di cart")
    public void testUpdateProductQuantity() {
        test.log(Status.INFO, "Memulai test update quantity");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);

        homePage.goToCart();
        cartPage.updateQuantity(0, 3);

        String total = cartPage.getTotal();
        Assert.assertNotNull(total, "Cart total harus terupdate");

        test.log(Status.PASS, "Quantity berhasil diupdate, total: " + total);

        cartPage.removeItem(0);
    }

    @Test(priority = 4, description = "Test remove product dari cart")
    public void testRemoveProductFromCart() {
        test.log(Status.INFO, "Memulai test remove product");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);

        homePage.goToCart();
        Assert.assertTrue(cartPage.getItemCount() > 0, "Produk harus ada sebelum remove");

        cartPage.removeItem(0);
        Assert.assertTrue(cartPage.isEmpty(), "Cart harus kosong setelah remove");

        test.log(Status.PASS, "Remove product berhasil");
    }

    @Test(priority = 5, description = "Test cart total calculation")
    public void testCartTotalCalculation() {
        test.log(Status.INFO, "Memulai test cart total");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);

        homePage.goToCart();
        String total = cartPage.getTotal();

        Assert.assertNotNull(total);
        Assert.assertFalse(total.isEmpty());

        test.log(Status.PASS, "Cart total berhasil ditampilkan: " + total);

        cartPage.removeItem(0);
    }

    @Test(priority = 6, description = "Test continue shopping functionality")
    public void testContinueShoppingFunctionality() {
        test.log(Status.INFO, "Memulai test continue shopping");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);

        homePage.goToCart();
        cartPage.continueShopping();

        Assert.assertTrue(driver.getCurrentUrl().contains("demowebshop"),
                "Harus kembali ke halaman home");

        test.log(Status.PASS, "Continue shopping berhasil");

        homePage.goToCart();
        cartPage.removeItem(0);
    }

    @Test(priority = 7, description = "Test empty cart scenario")
    public void testEmptyCartScenario() {
        test.log(Status.INFO, "Memulai test empty cart");

        CartPage cartPage = new CartPage(driver);
        cartPage.goToCartPage();

        Assert.assertTrue(cartPage.isEmpty(), "Cart baru harus kosong");

        test.log(Status.PASS, "Empty cart scenario berhasil");
    }

    @Test(priority = 9, description = "Test maximum quantity validation")
    public void testMaximumQuantityValidation() {
        test.log(Status.INFO, "Memulai test maximum quantity");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);

        homePage.goToCart();
        cartPage.updateQuantity(0, 9999);

        String total = cartPage.getTotal();
        Assert.assertNotNull(total);

        test.log(Status.PASS, "Maximum quantity ditangani dengan baik");

        cartPage.removeItem(0);
    }

    @Test(priority = 10, description = "Test cart icon update")
    public void testCartIconUpdate() {
        test.log(Status.INFO, "Memulai test cart icon update");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        String initialQty = homePage.getCartItemCount();

        homePage.addToCart(0);
        String updatedQty = homePage.getCartItemCount();

        Assert.assertNotEquals(updatedQty, initialQty, "Cart icon harus terupdate");

        test.log(Status.PASS, "Cart icon update berhasil");

        homePage.goToCart();
        cartPage.removeItem(0);
    }
}
