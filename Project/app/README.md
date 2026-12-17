# Laundry Service Management Backend (Spring Boot + MySQL)

## Quick Setup
1. Create the MySQL database (or reset the old single-table schema):
   ```sql
   CREATE DATABASE IF NOT EXISTS laundry_db;
   USE laundry_db;
   DROP TABLE IF EXISTS order_items, laundry_orders, service_catalog, customers;
   ```
2. Generate the local SSL keystore inside `src/main/resources/`:
   ```bash
   keytool -genkeypair -alias laundryapp -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore keystore.p12 -validity 365 -storepass changeit
   ```
3. Run the app in your IDE (`AppApplication.java`) or with Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Test in Postman (turn OFF **SSL certificate verification** in Settings -> General):
   - `POST https://localhost:8443/api/customers`
   - `POST https://localhost:8443/api/services`
   - `POST https://localhost:8443/api/orders`
   - `GET  https://localhost:8443/api/orders?page=0&size=5&sort=createdAt,desc`
