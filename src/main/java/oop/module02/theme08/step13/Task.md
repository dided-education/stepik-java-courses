#### 2.8 Интерфейсы — шаг 13

Задача 12: Что выведет этот код?

```java
interface A {
    default void hello() { System.out.print("A"); }
}

interface B {
    default void hello() { System.out.print("B"); }
}

class C implements A, B {
    public void hello() {
        A.super.hello();
        System.out.print("C");
    }
}

public class Main {
    public static void main(String[] args) {
        new C().hello();
    }
}
```

**Ответ — `AC`.** В классе `C` метод `hello()` явно вызывает реализацию из `A` через `A.super.hello()`, затем печатает `C`. Метод из `B` не вызывается.
