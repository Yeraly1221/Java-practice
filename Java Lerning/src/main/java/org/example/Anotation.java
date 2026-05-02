package org.example;

@interface Author{
    String name();
    String data();
    int age() default 18;
}

@Author(name = "Yeraly", data = "2026")
public class Anotation {
    // Это методанные для кода который говорит компиляьору/JVM/фреймворку
    //доп инфу
    //@interface анотоция тут у нас поле на заполнение
    //класс помечен

   /* @interface — метка/пометка
    Говорит: "Этот класс/метод ПОМЕЧЕН вот так"
    Класс ничего не реализует — просто навешивает ярлык.
    Влияет на метаданные.
    */


}
