package com.pluralsight.streams;

import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {
        List<Person> personList = new ArrayList<>();
        personList.add(new Person("Andy", "Lin", 24));
        personList.add(new Person("Donald", "Pierre", 29));
        personList.add(new Person("Vladimir", "Putin", 27));
        personList.add(new Person("Xi", "Jinping", 23));
        personList.add(new Person("Mao", "Zedong", 11));
        personList.add(new Person("Donald", "Trump", 34));
        personList.add(new Person("Hillary", "Clinton", 44));
        personList.add(new Person("George", "Bush", 20));
        personList.add(new Person("David", "Martinez", 56));
        personList.add(new Person("Steven", "Chen", 23));
        UserInterface UI = new UserInterface(personList);
        UI.searchName();
        UI.averageAge();
        UI.youngestPerson();
        UI.oldestPerson();
        UI.namesMatched();
    }
}
