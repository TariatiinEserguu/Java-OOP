# shopapp

Object-Oriented Programming, lesson 13. Show products in stock to customers,
check administrator credentials, and navigate between the admin menu and the
product management pages. Lesson 12's product registration and validation remain
available from the menu.

## Run locally

1. Start MySQL. Run `sql/shopdb_setup.sql` to load the classroom data. This
   script drops and recreates the local `shopdb` database.
2. The starter uses `jdbc:mysql://localhost:3306/shopdb` with the demo user
   `root` and password `root`. If your setup differs, set `SHOPAPP_DB_URL`,
   `SHOPAPP_DB_USER`, and `SHOPAPP_DB_PASSWORD` in Tomcat's environment.
3. With JDK 17 or newer and Maven, run `mvn package`. Deploy
   `target/shopapp.war` to Tomcat 11.
4. Open [Shop](http://localhost:8080/shopapp/shop). Choose **Admin Login** and
   use the classroom demo credentials `admin` / `admin` to open **Admin Menu**.

The lesson deliberately does not use sessions: `/adminMenu` and the product
management URLs can be opened directly, and **Logout** is a link to Shop.
The database also stores the classroom demo passwords as plain text. These
choices match the assignment and are not a production authentication system.

For the classroom Eclipse setup, import this directory as an existing project,
select the starter's Tomcat 11 and Java 25 runtimes, and copy the three JARs
from the original starter's `src/main/webapp/WEB-INF/lib` into the same folder
in this project before running it on the server.

## Lesson checks

- Run `main.Main` with the JDBC driver on the classpath. It prints the four
  categories, `role:admin`, `role:customer`, the missing-user message for
  `admin` / `wrong`, and the seven in-stock product names. It does not change data.
- Shop shows seven products with only Name, Category and Price columns, orange
  headings, and an **Admin Login** link. English Dictionary is excluded because
  its stock is zero. With no in-stock products, it shows **There are no products.**
- `admin` / `wrong` and `user` / `user` show **The name or password is wrong.**
  The name stays in the form and the password is empty.
- `admin` / `admin` redirects to `/adminMenu`. Follow **Product List** →
  **Back to Menu**, open **Add Product**, and use **Logout** to return to Shop.
- On **Add Product**, enter Desk Lamp, PC, 30000, and 4. The app returns to
  the list with the new product. Refreshing the list leaves one new row.
- Try Food with price `abc`, or submit with a blank name. The form shows
  errors, keeps the inputs and category selection, and leaves the list alone.
