# Spring Core Concepts

This project is a small annotation-based Spring container. Start with
`Main`, which creates an `AnnotationConfigApplicationContext` from
`Config` and closes it to trigger bean destruction.

## Container Configuration

| Concept | What it means | location |
| --- | --- | --- |
| Java configuration | `@Configuration` classes provide bean definitions without XML. | `Config`, `AnotherConfig` |
| Explicit bean definition | `@Bean` registers a method's return value in the container. The default bean name is the method name. | `Config`, `AnotherConfig` |
| Bean names and aliases | A `@Bean` may define a custom name or several aliases. | `vehicle1`, `vehicle2`, `vehicle3` in `Config` |
| Bean metadata | `@Description` adds a human-readable description to a bean definition. | `vehicle3` in `Config` |
| Configuration composition | `@Import` adds definitions from another configuration class or registrar. | `Config` |
| Component scanning | `@ComponentScan` discovers stereotype-annotated classes in a package. | `Config` scans `com.example.springcore.bean` |
| Stereotype component | `@Component` marks a class for discovery and container management. | `Engine`, `Car`, `CoffeeShop`, `Animal`, and coffee implementations |
| Programmatic registration | `BeanRegistrar` registers beans in code, including suppliers that define construction logic. | `MyBeanRegistrar` |

## Dependencies And Bean Selection

| Concept | What it means | location |
| --- | --- | --- |
| Constructor injection | Spring resolves a constructor parameter from the container. `@Autowired` is optional when there is one constructor. | `Car` |
| Primary bean | `@Primary` is the default candidate when several beans share a type. | `Espresso`, `vehicle2` |
| Qualified bean | `@Qualifier` selects a named candidate instead of the primary candidate. | `CoffeeShop` selects `cappuccino` |
| Dependency order | `@DependsOn` ensures another bean is created first; it does not inject that bean. | `order` depends on `product` |

## Bean Lifecycle And Scope

| Concept | What it means | location |
| --- | --- | --- |
| Singleton scope | `@Scope` configures one shared bean instance per application context. Singleton is Spring's default scope. | `MyService` |
| Prototype scope | `@Scope` configures Spring to create a new instance every time the bean is requested. | `UserSession` |
| Eager initialization | By default, Spring creates singleton beans when the application context starts. | `Animal`, `Vehicle` |
| Lazy initialization | `@Lazy` delays bean creation until the bean is first requested. | `MyService` |
| Initialization callback | Spring calls `@PostConstruct` after dependency injection, or `afterPropertiesSet` for `InitializingBean`. | `Animal`, `Vehicle` |
| Destruction callback | Closing the context calls `@PreDestroy` or `DisposableBean.destroy` for managed singleton beans. | `Animal`, `Vehicle` |

## Flow

1. `Main` creates the application context from `Config`.
2. `@Import`, `@Bean`, component scanning, and `MyBeanRegistrar` contribute bean definitions.
3. Spring resolves dependencies, applies qualifiers and primary candidates, and creates beans in the required order.
4. Bean initialization callbacks run after construction; lazy beans wait until first lookup.
5. `context.close()` invokes destruction callbacks for eligible singleton beans.
