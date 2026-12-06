# Java Inheritance Demo 🧬

<p align="center"><img src="docs/banner.svg" width="100%" alt="Java Inheritance Demo banner"/></p>

> Two small Eclipse projects-in-one comparing **two ways to model employees and managers** in Java: a flat design (v1) and an inheritance-based design (v2).

![Java](https://img.shields.io/badge/Java-orange?logo=openjdk)
![Topic](https://img.shields.io/badge/topic-OOP%20inheritance-blue)

```mermaid
classDiagram
    class Employee
    class Manager
    Employee <|-- Manager : v2 extends
    class Text
```

| Package | Idea |
|---|---|
| `com.version1` | `Employee`, `Manager`, `Posts`, `Text`: classes modelled separately |
| `com.version2` | `Manager` reuses `Employee` through inheritance |

## 🚀 Run

Import `Inheritance/` into Eclipse / IntelliJ, or compile from the command line:

```bash
cd Inheritance && javac -d out $(find src -name '*.java')
```

More OOP material: [object-oriented-programming](https://github.com/Nayeemshaik29/object-oriented-programming)

---

<p align="center">Built by <a href="https://github.com/Nayeemshaik29"><b>Shaik Nayeem Basha</b></a> · <a href="https://nayeem-shaik.vercel.app">Portfolio</a></p>
