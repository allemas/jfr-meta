#  JFR-meta

---

## Introduction

**JFR-meta** is an experimental **toy project** designed to explore advanced **meta-programming** techniques in Java. It captures events emitted by the **Java Flight Recorder (JFR)** and dynamically generates typed classes to:

- Represent these events as Java objects,
- Be used directly with analytical engines like **DuckDB**,
- Or serve as **ORM entities** in frameworks such as **Hibernate** or **JPA**.

This project provides a foundation for reproducible examples around dynamic typing, bytecode generation, and automatic structuring of runtime-observed data.

---

## Objectives

- Capture live JVM events via **JFR**
- Build a dynamic **meta-model** describing each event type
- Generate Java classes on the fly using **ASM**
- Transform these classes into usable entities (ORM, JSON, SQL, etc.)
- Provide a simple and modular base for meta-programming experiments

---

## Project Structure
```
jfr-meta/
├── core/ → Meta-model, type generation, bytecode (ASM)
├── apm/ → Live JFR event capture, object transformation
└── examples/ → Use cases: playground, benchmarks
```

---

## Expected Result

From a `jdk.CPULoad` event, the project dynamically generates a typed entity such as:

```java
@Entity
@Table(name = "cpu_load")
public class JdkCPULoad {

    @Id
    @GeneratedValue
    private Long id;

    private double machineTotal;
    private double jvmUser;
    private double jvmSystem;
}
