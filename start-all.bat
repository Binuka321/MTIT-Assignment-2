@echo off
cd /d "%~dp0"

echo Starting Inventory-Service...
start "Inventory" cmd /k "cd /d "%~dp0Inventory-Services" && .\mvnw.cmd spring-boot:run -Dspring-boot.run.main-class=com.example.Inventory.Service.InventoryServiceApplication"

echo Starting User-Service...
start "User" cmd /k "cd /d "%~dp0User-Services" && .\mvnw.cmd spring-boot:run -Dspring-boot.run.main-class=com.example.User.Service.UserServiceApplication"

echo Starting Payment-Service...
start "Payment" cmd /k "cd /d "%~dp0Payment-Services" && .\mvnw.cmd spring-boot:run -Dspring-boot.run.main-class=com.example.payment.service.PaymentServiceApplication"

echo Starting Order-Service...
start "Order" cmd /k "cd /d "%~dp0Order-Service" && .\mvnw.cmd spring-boot:run -Dspring-boot.run.main-class=com.example.Order.Service.OrderServiceApplication"

echo Starting Product-Service...
start "Product" cmd /k "cd /d "%~dp0Product-Service" && .\mvnw.cmd spring-boot:run -Dspring-boot.run.main-class=com.example.Product.Service.ProductServiceApplication"

timeout /t 5 /nobreak >nul

echo Starting Api-Gateway...
start "Api-Gateway" cmd /k "cd /d "%~dp0Api-Gateway" && .\mvnw.cmd spring-boot:run -Dspring-boot.run.main-class=com.example.gateway.GatewayApplication"

echo All start commands launched.
