package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/*
 * ===================================================================
 *  PurchaseReturnView
 *  ---------------------------------------------------------------
 *  Flow:
 *  1) Purchase > Purchase Return View par jao
 *     -> "Primary Return Order" list page khulta hai
 *  2) Do tarike se record filter kar sakte hain (flag "useSearchBox" se control):
 *     a) useSearchBox = true  -> "Search" box me text type karke search karo
 *     b) useSearchBox = false -> dropdown khol ke option select karo
 *
 *  DROPDOWN CHANGE:
 *  Damage option COMMENT kar diya hai.
 *  Ab sirf "Expire" choose hota hai.
 *  Baaki pura flow (dropdown kholo -> option select -> table wait ->
 *  filtered rows print) same hai.
 * ===================================================================
 */
public class PurchaseReturnView extends BaseTest {

    public static void main(String[] args) {
        PurchaseReturnView test = new PurchaseReturnView();
        test.run();
    }

    public void run() {

        // ---------- Config ----------
        boolean useSearchBox = true; // True = search box flow, False = status dropdown flow
        String searchText = "1100802-PR-2627-00034"; // What to type in the search box (useSearchBox = true ho tab)
        String statusToSelect = "Pending for Approval"; // Which status to select from the dropdown (useSearchBox = false
                                                        // ho tab)

        try {
            startBrowser();
            login();

            // ===================================================
            // STEP 1: Purchase > Go to "Purchase Return View" menu
            // ===================================================
            goToMenu("Purchase Return View");
            System.out.println("Purchase Return View menu par click kar diya.");

            // ===================================================
            // STEP 2: Wait for the "Primary Return Order" list page to load
            // ===================================================
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(normalize-space(.), 'Primary Return Order')]")));
            System.out.println("Primary Return Order page loaded.");

            // Table ka data load hone ka thoda extra wait
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//table//tr[.//td or .//th]")));
            Thread.sleep(2000L);
            System.out.println("List table load ho gayi.");

            /*
             * // ===================================================
             * // SEARCH BOX FLOW — abhi ke liye COMMENT kar diya hai,
             * // status dropdown wala flow use kar rahe hain neeche.
             * // ===================================================
             * if (useSearchBox) {
             *
             * // ===================================================
             * // STEP 3a: Search box me text daal ke record search karo
             * // (DevTools se confirm: <input placeholder="Search records..."
             * type="search">)
             * // ===================================================
             *
             * // -- Search karne se PEHLE ka wait: search box clickable hone tak --
             * WebElement searchBox = wait.until(
             * ExpectedConditions.elementToBeClickable(
             * By.xpath("//input[@placeholder='Search records...']")
             * )
             * );
             * Thread.sleep(1500L); // extra safety, page/box fully settle hone ke liye
             *
             * clickSafely(searchBox);
             * searchBox.clear();
             * searchBox.sendKeys(searchText);
             * System.out.println("Search box me type kiya: " + searchText);
             *
             * // NOTE: ENTER press NAHI kar rahe — usse Salesforce ka
             * // global-search/full page navigation trigger ho jata hai
             * // jo kabhi-kabhi DevTools session disconnect kar deta hai
             * // (browser crash jaisa error deta hai). Isliye sirf live
             * // debounce filter ka wait karte hain.
             * Thread.sleep(4000L); // debounce + table update ka wait
             *
             * WebElement resultRow = wait.until(
             * ExpectedConditions.visibilityOfElementLocated(
             * By.
             * xpath("//table//tr[contains(normalize-space(translate(., '\u00A0', ' ')), '"
             * + searchText + "')]")
             * )
             * );
             * Thread.sleep(1000L); // table poora settle hone ka extra wait
             * System.out.println("Search se record mil gaya: " +
             * resultRow.getText().replace("\n", " | "));
             *
             * // Debug: filter hone ke baad table me kitni rows bachi hain
             * java.util.List<WebElement> filteredRows = driver.findElements(
             * By.xpath("//table//tr[.//td or .//th]")
             * );
             * System.out.println("Filter ke baad total rows: " + filteredRows.size());
             * for (WebElement row : filteredRows) {
             * System.out.println("ROW TEXT -> " + row.getText().replace("\n", " | "));
             * }
             *
             * // ===================================================
             * // STEP 3a-ii: Search result wale row ke "Number" button
             * // (DevTools se confirm: <button name="view_record"
             * // title="1100802-PR-2627-00034"> — <a> tag nahi hai)
             * // par click karke record detail page kholo.
             * // ===================================================
             * WebElement resultLink = wait.until(
             * ExpectedConditions.elementToBeClickable(
             * By.xpath("//button[@name='view_record' and @title='" + searchText + "']")
             * )
             * );
             * clickSafely(resultLink);
             * System.out.println("Search result record button par click kar diya: " +
             * searchText);
             * Thread.sleep(3000L); // record detail page load hone ka wait
             *
             * } else {
             */

            {
                // ===================================================
                // DROPDOWN FLOW — Damage COMMENT, Expire CHOOSE.
                // Pura flow wahi hai: dropdown kholo -> option select
                // karo -> table filter hone do -> rows print karo.
                // ===================================================
                String[] statusesToTry = {
                        // "Damage", // commented — ab Expire choose kar rahe hain
                        "Expire"
                        // purana Status loop chahiye ho to yeh uncomment karo:
                        // "Pending for Approval",
                        // "Approved",
                        // "Rejected"
                };

                for (String status : statusesToTry) {

                    // -- Status dropdown trigger button khol karo --
                    WebElement statusTrigger = wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    By.xpath("//label[normalize-space(text())='Status']" +
                                            "/following::button[1]")));
                    clickSafely(statusTrigger);
                    System.out.println("Status dropdown khola (current selecting: " + status + ")");
                    Thread.sleep(1000L);

                    // -- List me se matching status option choose karo --
                    WebElement statusOption = wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    By.xpath("//*[self::li or self::div or self::span or self::a]" +
                                            "[normalize-space(text())='" + status + "']")));
                    clickSafely(statusOption);
                    System.out.println("Status = " + status + " select ho gaya.");

                    // -- Table filter hoke settle hone ka wait --
                    Thread.sleep(3000L);

                    // -- Debug: is status ke liye kitni rows aayi, unka data print karo --
                    java.util.List<WebElement> statusFilteredRows = driver.findElements(
                            By.xpath("//table//tr[.//td or .//th]"));
                    System.out.println(">>> Status '" + status + "' ke result rows: " + statusFilteredRows.size());
                    for (WebElement row : statusFilteredRows) {
                        System.out.println("ROW TEXT -> " + row.getText().replace("\n", " | "));
                    }
                    System.out.println("------------------------------------------------");
                }
            }

            System.out.println("Purchase Return View flow complete ho gaya!");

        } catch (Exception e) {
            System.out.println("Error Occured:");
            e.printStackTrace();
        } finally {
            closeBrowser(10000L);
        }
    }

}
