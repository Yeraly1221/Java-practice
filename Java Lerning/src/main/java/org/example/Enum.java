package org.example;

enum TypeHuman{
    ACTIVE,
    PASSIVE,
    BETWEEN;
    //константы всегда стоят  переди

    public String getHumanType(){
        return name();
    }

}

public class Enum {
    /*
    Enum - это спициальный тип данных - набор заранее определенных констант
    переменная типа Enum может принимать только значние одной з констант или null
     */
    public static void main(String[] args){
        TypeHuman typeHuman = TypeHuman.PASSIVE;
        System.out.println(typeHuman.getHumanType());
    }

}
