package org.example;

import java.util.ArrayList;

class Test<T>{
    T obj;
    /*
    Generic class подстаиваятся под Типы данных во
    время создания
    а Generic method подстраивается под полученное
    заначение
     */

    public T getObj() {
        return obj;
    }

    public void setObj(T obj) {
        this.obj = obj;
    }
}

public class Generics {
    /* Generics - это парамеризированные типы который
    позволяет работать с разными типаи данных через единый
    класс интерфйс или метод
     */

    Test test1 = new Test<Integer>();
    Test tes2 = new Test<String>();

    ArrayList arrayList = new ArrayList<Integer>();
    /*
    а так же типы даных для храниения тоже тспользуют
    Generics для параметризирования типов
     */


    public  <T>  T doSomething(T element){
        System.out.println(element.getClass());
        return element;
    }
    /* тип определятеся автоматом  и передает его
    прдстаиваясь под тип
     */
}
