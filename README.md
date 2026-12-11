<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-dark.svg">
    <source media="(prefers-color-scheme: light)" srcset=".github/assets/banner-light.svg">
    <img src=".github/assets/banner-dark.svg" width="100%" alt="Java Inheritance Demo: a terminal shows the Employee constructor running before the Manager constructor.">
  </picture>
</p>

A tiny Eclipse project that shows inheritance in Java: `Manager extends Employee`, and in what order the constructors run.

![Java](https://img.shields.io/badge/Java-2E2A3B?logo=openjdk&logoColor=FFB86B)
![Topic](https://img.shields.io/badge/topic-inheritance-2E2A3B?labelColor=2E2A3B&color=7CE0C3)

## Two versions

| Package | What it shows |
|---|---|
| `com.version1` | `Manager` is an empty subclass of `Employee`. It still has `id`, `name` and `salary` with their getters and setters because it inherits them. |
| `com.version2` | `Employee` and `Manager` both get a constructor that prints a message, so you can see the order objects are built. |

```mermaid
classDiagram
    class Employee {
        -int id
        -String name
        -double salary
        +getId()
        +setId()
        +getName()
        +setName()
        +getSalary()
        +setSalary()
    }
    class Manager
    Employee <|-- Manager
```

Running `com.version2.Text` creates a `Manager`, sets its fields and prints them. The parent constructor runs first:

```
Employee Object Created
Manager Object Created
111 Nayeem 200000.0
```

`com.version1.Text` prints only `111 Nayeem 200000.0`. Version 1 also has an empty `Posts` class.

## Run it

```bash
git clone https://github.com/Nayeemshaik29/Demo.git
cd Demo/Inheritance
javac -d out $(find src -name '*.java')
java -cp out com.version2.Text
```

You can also import the `Inheritance` folder into Eclipse as an existing project.

More OOP practice: [object-oriented-programming](https://github.com/Nayeemshaik29/object-oriented-programming).

## Author

**Shaik Nayeem Basha**, Associate Software Engineer.
[GitHub](https://github.com/Nayeemshaik29) · [LinkedIn](https://www.linkedin.com/in/nayeem-shaik29/)
