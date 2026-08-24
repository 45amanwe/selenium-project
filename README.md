# selenium-project

Selenium automation for **Purchase Return View**.

## Dropdown change

Status/type dropdown me **Damage comment** kar diya hai. Ab flow **Expire** select karta hai. Baaki steps same hain:

1. Purchase Return View menu
2. Primary Return Order list load
3. Dropdown kholo → **Expire** choose
4. Filtered table rows print

Damage wapas chahiye ho to `PurchaseReturnView.java` me `"Damage"` uncomment karo.

## Run

```bash
export SF_URL="https://login.salesforce.com"
export SF_USERNAME="your-user"
export SF_PASSWORD="your-password"
mvn -q exec:java
```
