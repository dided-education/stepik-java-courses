#### 2.8 Интерфейсы — шаг 15

Задача 14: Что выведет этот код?

```java
interface ParentInterface {
    default void msg() { System.out.print("Interface"); }
}

class ParentClass {
    public void msg() { System.out.print("Class"); }
}

class Child extends ParentClass implements ParentInterface { }

public class Main {
    public static void main(String[] args) {
        new Child().msg();
    }
}
```

**Ответ — `Class`.** Метод `msg()`, унаследованный от `ParentClass`, имеет приоритет перед методом по умолчанию из `ParentInterface`.
