# CSC584 Individual Assignment 2 - Profile Management System

A Java web application that stores and manages student profiles in a MySQL database.
It extends Assignment 1 (HTML + Servlet + JSP) with a JavaBean, JDBC and full CRUD,
following the **MVC** pattern.

| MVC role   | Implementation |
|------------|----------------|
| Model      | `ProfileBean.java` (JavaBean) and `ProfileDAO.java` (JDBC) |
| View       | `index.jsp`, `profile.jsp`, `viewProfiles.jsp`, `editProfile.jsp`, `error.jsp` |
| Controller | `ProfileServlet.java` |

## Author

* Name: MUHAMMAD ARIF FITRI BIN SUHAIMI
* Student ID: 2025508407
* Programme: CDCS240

## Implemented Features

* **Add profile** - HTML form submitted by HTTP POST, saved with JDBC `INSERT`
* **Profile page** (`profile.jsp`) - shows the profile right after it is saved
* **View all profiles** (`viewProfiles.jsp`) - data from the database, switchable between **table** and **card** layout
* **Option A - Search** by Student ID or Name (partial match)
* **Option B - Edit** profile (Student ID is the primary key and is locked)
* **Option C - Delete** profile (with confirmation prompt)
* **Option D - Filter** by Programme (drop-down) and Hobbies
* Server-side validation (required fields, email format, length limits) and duplicate Student ID check
* `PreparedStatement` for every query (prevents SQL injection) and `<c:out>` for every output (prevents XSS)
* Post/Redirect/Get after save/update/delete, with one-time success/error messages
* Responsive, consistent CSS styling across all pages

## Technologies Used

* HTML5, CSS3, a little JavaScript
* Java Servlet 3.1, JSP, JSTL
* JDBC + MySQL (database `StudentProfilesDB`, table `Profile`)
* JDK 8, NetBeans IDE 8.2 (Ant project), GlassFish Server 4.1

## Project Structure

```
├── database.sql                         database + table + sample data
├── src/java/com/csc584/profile/
│   ├── ProfileServlet.java              Controller
│   ├── model/ProfileBean.java           Model (JavaBean)
│   ├── dao/ProfileDAO.java              JDBC operations
│   └── util/DBConnection.java           connection settings
├── web/
│   ├── index.jsp                        add-profile form
│   ├── profile.jsp                      saved profile
│   ├── viewProfiles.jsp                 list + search + filter
│   ├── editProfile.jsp                  edit form
│   ├── error.jsp
│   ├── css/style.css
│   └── WEB-INF/ (web.xml, jspf/, lib/)
└── screenshots/
```

## How to Run

1. Install and start **MySQL**.
2. Import the database script:
   `mysql -u root -p < database.sql` (or run `database.sql` in MySQL Workbench / phpMyAdmin).
3. Open `src/java/com/csc584/profile/util/DBConnection.java` and set `USER` and `PASSWORD` to your MySQL login.
4. Add the **MySQL JDBC driver**: copy `mysql-connector-java-x.x.x.jar` into `web/WEB-INF/lib/`
   (or in NetBeans: right-click **Libraries > Add Library > MySQL JDBC Driver**).
5. In NetBeans: **File > Open Project**, choose this folder, then **Clean and Build** and **Run**.
6. Open `http://localhost:8080/PersonalProfile/`.

## Database

```sql
CREATE TABLE Profile (
    studentID    VARCHAR(20)  NOT NULL PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    programme    VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL,
    hobbies      VARCHAR(255),
    introduction VARCHAR(500),
    createdAt    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Screenshots

### Add Profile and Saved Profile
| Add Profile | Saved Profile |
|---|---|
| ![Add](screenshots/Form.png) | ![Profile](screenshots/Profile.png) |

### Duplicate Student ID Check
![Duplicate](screenshots/Duplicate.png)

### View All Profiles and Search
| View All Profiles | Search Profile |
|---|---|
| ![List](screenshots/ViewProfiles.png) | ![Search](screenshots/Search.png) |

### Edit Profile
| Edit Form | After Update |
|---|---|
| ![Edit](screenshots/Edit.png) | ![Edit Saved](screenshots/EditSaved.png) |

### Delete Profile
| Delete Confirmation | After Delete |
|---|---|
| ![Delete](screenshots/Delete.png) | ![Deleted](screenshots/Deleted.png) |
