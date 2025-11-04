package com.pluralsight.streams;

import java.util.*;

public class UserInterface {
    private List<Person> personList;
    private List<Person> newList;
    public UserInterface(List<Person> personList){
        this.personList = personList;
        newList = new ArrayList<>();
    }

    public void searchName(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first or last name: ");
        String firstOrLastName = scanner.nextLine();
        for(Person personName : personList){
            if(personName.getFirstName().equalsIgnoreCase(firstOrLastName) || personName.getLastName().equalsIgnoreCase(firstOrLastName)){
                newList.add(personName);
            }
        }
    }

    public void namesMatched(){
        if(newList.isEmpty()) return;
        for(Person person : newList){
            System.out.println("people with the matched names are: " + person.getFirstName() + " " + person.getLastName());
        }
    }

    public void averageAge(){
        int totalAge = 0;
        for(Person person : personList){
            totalAge += person.getAge();
        }
        if(totalAge == 0) return;
        System.out.println("The average age from the original list is: " + (totalAge / personList.size()));
    }

    public void sortAge() {
        Comparator<Person> ageComparator = Comparator.comparing(Person::getAge);
        personList.sort(ageComparator);
        System.out.println("Youngest person is: " + personList.get(0).getFirstName() + " " + personList.get(0).getLastName());
        System.out.println("Oldest person is: " + personList.get(personList.size() - 1).getFirstName() + " " + personList.get(personList.size() - 1).getLastName());
    }
}
