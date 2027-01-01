#### 2.8 Интерфейсы — шаг 14

Задача 13: Что выведет этот код?

```java
interface MyInterface {
    static void say() { System.out.print("Static"); }
}

class MyClass implements MyInterface { }

public class Main {
    public static void main(String[] args) {
        MyClass.say();
    }
}
```

**Ответ — ошибка компиляции.** Класс `MyClass` не наследует статический метод интерфейса. Для вызова нужно указать имя интерфейса и написать `MyInterface.say()`.
