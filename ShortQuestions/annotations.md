# Spring AOP Annotations

This document lists all annotations learned from class and homework related to **Spring AOP**.

---

## AOP Definition Annotations

### @Aspect
- Declares a class as an Aspect.
- An aspect modularizes cross-cutting concerns such as logging or security.

---

### @Pointcut
- Defines a reusable pointcut expression.
- Used to match join points such as method executions.

---

## Advice Annotations

### @Before
- Executes before the matched method is called.

---

### @After
- Executes after the matched method finishes, regardless of its outcome.

---

### @AfterReturning
- Executes after the method successfully returns.
- Can capture the return value.

---

### @AfterThrowing
- Executes when the matched method throws an exception.
- Can capture the thrown exception.

---

### @Around
- Wraps the method execution.
- Can control method execution and modify return values.
- Requires `ProceedingJoinPoint`.

---

## AOP Configuration Annotations

### @EnableAspectJAutoProxy
- Enables support for handling components marked with `@Aspect`.
- Required to activate Spring AOP.

---

## Spring Bean & Dependency Annotations (Used with AOP)

### @Component
- Marks an aspect as a Spring-managed bean.

---

### @Service
- Marks the business logic layer.
- Commonly targeted by AOP pointcuts.

---

### @Repository
- Marks the data access layer.
- Commonly intercepted by AOP.

---

### @Controller
- Marks a controller class.
- Can be intercepted by AOP for logging or validation.

---

### @RestController
- Combination of `@Controller` and `@ResponseBody`.
- Can also be intercepted by AOP.

---

### @Autowired
- Injects dependencies into aspects or other Spring beans.
