# Day24 – Spring Core Concepts

## 1. Concepts Covered

- Inversion of Control (IoC)
- Dependency Injection (DI)
- Spring IoC Container and ApplicationContext
- Constructor, setter, and field injection
- @Component, @Service, and @Repository
- @Configuration and @Bean
- @Primary and @Qualifier
- Singleton and prototype bean scopes
- @PostConstruct and @PreDestroy

## 2. IoC and Dependency Injection

IoC means Spring manages object creation and dependencies instead of the application creating every required object manually.

ApplicationContext is the Spring IoC container. It creates, configures, and manages beans.

Dependency Injection means Spring provides an object's required dependencies.

### Injection Types

- **Constructor injection:** Dependencies are provided through the constructor. Preferred for required dependencies because fields can be final and the object cannot be created without its dependencies.
- **Setter injection:** Dependencies are provided through setter methods. Useful for optional dependencies.
- **Field injection:** Dependencies are injected directly into fields. Generally discouraged because dependencies are hidden and testing is harder.

This project uses constructor injection.

## 3. Annotations

- `@Component`: Marks a class for component scanning.
- `@Service`: Marks a service-layer class.
- `@Repository`: Marks a data-access class.
- `@Configuration`: Declares a configuration class.
- `@Bean`: Registers the object returned by a configuration method.
- `@Primary`: Selects the default bean when multiple candidates exist.
- `@Qualifier`: Selects a specific bean by name.

## 4. Bean Scopes

- **Singleton:** One shared instance per Spring application context.
- **Prototype:** A new instance each time the bean is requested from the container.

The application compares object identity using `System.identityHashCode()` and reference equality.

## 5. Bean Lifecycle

- `