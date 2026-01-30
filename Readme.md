# Data JPA

## ORM

Object Relational Mapping, a way to map java classess and objects into relatational tables inside a database.

```sql
CREATE TABLE Employees
(
    emp_id int,
    emp_name varchar,
    emp_email varchar,
    emp_hire_date date
);
```

1. Map every table into a class
2. Every coulumn is mapped to an attribute in the class
3. Eery instance of `Employee` class is mapped into a row in `Employees` table

```java
class Employee {
    private int empId;
    private String empName;
    private String empEmail;
    private LocalDate empHireDate;
}
```

## JPA

Java persistence API allows to perform ORM in Java applications without having to directly deal with low level SQL.
JPA provides a bunch of annotations to acheive this

**`@Entity`**
Applied on the class that is getting mapped to a relationa database table.

**`@Table`**
Name of the table to which the Entity class is mapped, by default it will map to the table with the same class name.

**`@Column`**
Maps the columns of the table to the Entity class attributes.

**`@Id``**
Is applied on the primary key column.

**`@GeneratedValue``**
Automatically generate the Id value.


### Rules of creating Entity class

1. Must be a concrete class
2. Must have a zero argument constructor
3. Must have `@Entity` annotation applied
4. Must have a primary key marked using the `@Id`

```java
import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue
    @Column(name = "emp_id")
    private int empId;

    @Column(name = "emp_name")
    private String empName;

    @Column(name = "emp_email", unique = true)
    private String empEmail;

    @Column(name = "emp_hire_date", nullable = false, updatable = false)
    private LocalDate empHireDate;
    
    // Zero Arg Constructor
    
    // Getters
    // Setters
}
```