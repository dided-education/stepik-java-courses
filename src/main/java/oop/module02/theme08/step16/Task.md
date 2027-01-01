#### 2.8 Интерфейсы — шаг 16

Задача 15: Какая строка этого кода вызовет ошибку компиляции?

```java
interface MyConstants { // 1
    int VALUE = 10;     // 2
}                       // 3

public class Main implements MyConstants {    // 4
    public static void main(String[] args) {  // 5
        System.out.print(VALUE);              // 6
        VALUE = 20;                           // 7
    }                                         // 8
}                                             // 9
```

**Ответ — строка 7.** Поля интерфейса неявно объявлены как `public static final`. Значение `VALUE` задано в строке 2, поэтому повторное присваивание `VALUE = 20` запрещено.
