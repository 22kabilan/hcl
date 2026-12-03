# Day 14 - Product Filter Engine

## Task
Filter a product list with composed `Predicate`s (price, category, in-stock), transform with `Function` chains, print with `Consumer`, create defaults with `Supplier`; rewrite every lambda that can be a method reference.

## Files
- `Product.java` - record `Product(name, category, price, inStock)` with a static `placeholder()` factory
- `ProductFilterEngine.java` - predicates, function chains, consumer, suppliers and the demo `main`

## Functional interfaces used
| Interface | Usage |
|-----------|-------|
| `Predicate<Product>` | `priceAtMost(n)`, `priceAtLeast(n)`, `inCategory(c)`, `IN_STOCK`, composed with `and`, `or`, `negate`, `Predicate.not` |
| `Function<Product,String>` | `Product::name` chained `andThen(String::toUpperCase)`; price chain `Product::price -> addGst -> formatRupees` |
| `Consumer<String>` | `System.out::println` used to print every result |
| `Supplier<List<Product>>` | `ProductFilterEngine::defaultCatalog` (default data) and `ArrayList::new` (empty result) |
| `Supplier<Product>` | `Product::placeholder` (fallback product when nothing matches) |

## Composed predicates
```java
priceAtMost(20000).and(inCategory("Electronics")).and(IN_STOCK)
inCategory("Books").or(inCategory("Clothing"))
IN_STOCK.negate()
Predicate.not(Product::inStock)
priceAtLeast(500).and(priceAtMost(2000)).and(IN_STOCK)
```

## Lambda to method reference rewrite
| Original lambda | Method reference | Kind |
|-----------------|------------------|------|
| `p -> p.inStock()` | `Product::inStock` | instance method of an arbitrary object |
| `p -> p.name()` | `Product::name` | instance method of an arbitrary object |
| `p -> p.price()` | `Product::price` | instance method of an arbitrary object |
| `s -> s.toUpperCase()` | `String::toUpperCase` | instance method of an arbitrary object |
| `x -> System.out.println(x)` | `System.out::println` | instance method of a specific object |
| `() -> new ArrayList<>()` | `ArrayList::new` | constructor reference |
| `() -> defaultCatalog()` | `ProductFilterEngine::defaultCatalog` | static method |
| `() -> Product.placeholder()` | `Product::placeholder` | static method |
| `price -> addGst(price)` | `ProductFilterEngine::addGst` | static method |
| `amount -> formatRupees(amount)` | `ProductFilterEngine::formatRupees` | static method |
| `p -> describe(p)` | `ProductFilterEngine::describe` | static method |
| `p -> !p.inStock()` | `Predicate.not(Product::inStock)` | negation without a lambda |

### Lambdas that stay lambdas (cannot be method references)
| Lambda | Why |
|--------|-----|
| `p -> p.price() <= maxPrice` | uses a captured variable and a comparison operator, so there is no single method to point to |
| `p -> p.price() >= minPrice` | same reason |
| `p -> p.category().equalsIgnoreCase(category)` | combines two calls and captures `category` |

These three are the building blocks that take a parameter and return a `Predicate`.

## Sample output
```
=== Electronics, price <= 20000, in stock ===
Smartphone     Electronics  Rs.18,000.00   In stock
Keyboard       Electronics  Rs.1,200.00    In stock

=== Out of stock (negate) ===
Headphones     Electronics  Rs.2,500.00    Out of stock
Textbook       Books        Rs.900.00      Out of stock
Olive Oil      Grocery      Rs.780.00      Out of stock

=== Function chains ===
price -> add 18% GST -> format:
Rs.413.00
Rs.1,062.00

=== Supplier defaults ===
Toys found: 0
Fallback product -> Unnamed Product General      Rs.0.00        Out of stock
```

## Run (JDK 17+)
```bash
javac *.java
java ProductFilterEngine
```
