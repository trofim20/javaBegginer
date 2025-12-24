package org.example;

import org.example.CustomArrayList.CustomArrayList;
public class Main {
    public static void main(String[] args) {
        System.out.println("Test Custom ArrayList");


        CustomArrayList<Integer> list = new CustomArrayList<>();
        System.out.println("Добавление переменных");
        list.customAdd(0);
        list.customAdd(1);
        list.customAdd(2);
        list.customAdd(3);
        list.customAdd(4);
        System.out.println(list);
        System.out.println("Размер "+list.customSize());

        System.out.println("\nДобавление переменных в по индексу");
        list.customAdd(4,6);
        System.out.println(list);
        System.out.println("Размер "+list.customSize());

        System.out.println("\nУдаление переменной по значению");
        list.customRemove(3);
        System.out.println(list);

        System.out.println("\nОбновление переменной по индекс");
        list.customSet(0,10);
        System.out.println(list);
        System.out.println("Получаем по индексу " +list.customGet(0));

        System.out.println("\nДобавление переменных для увеличения");
        list.customAdd(0);
        list.customAdd(1);
        list.customAdd(2);
        list.customAdd(3);
        list.customAdd(4);
        System.out.println(list);
        System.out.println("Размер "+list.customSize());

        System.out.println("\nОчищение коллекции");
        list.customClear();
        System.out.println(list);
        System.out.println("Размер "+list.customSize());


        System.out.println("Test Custom ArrayList");


        CustomArrayList<String> listString = new CustomArrayList<>();
        System.out.println("Добавление переменных");
        listString.customAdd("0");
        listString.customAdd("1");
        listString.customAdd("2");
        listString.customAdd("3");
        listString.customAdd("4");
        System.out.println(listString);
        System.out.println("Размер "+listString.customSize());

        System.out.println("\nДобавление переменных в по индексу");
        listString.customAdd(4,"6");
        System.out.println(listString);
        System.out.println("Размер "+listString.customSize());

        System.out.println("\nУдаление переменной по значению");
        listString.customRemove("3");
        System.out.println(listString);

        System.out.println("\nОбновление переменной по индекс");
        listString.customSet(0,"10");
        System.out.println(listString);
        System.out.println("Получаем по индексу " +listString.customGet(0));

        System.out.println("\nДобавление переменных для увеличения");
        listString.customAdd("0");
        listString.customAdd("1");
        listString.customAdd("2");
        listString.customAdd("3");
        listString.customAdd("4");
        System.out.println(listString);
        System.out.println("Размер "+listString.customSize());

        System.out.println("\nОчищение коллекции");
        listString.customClear();
        System.out.println(listString);
        System.out.println("Размер "+listString.customSize());
    }
}