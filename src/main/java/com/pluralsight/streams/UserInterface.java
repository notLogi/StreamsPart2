package com.pluralsight.streams;

import java.util.*;
import java.util.stream.Collectors;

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
/*        for(Person personName : personList){
            if(personName.getFirstName().equalsIgnoreCase(firstOrLastName) || personName.getLastName().equalsIgnoreCase(firstOrLastName)){
                newList.add(personName);
            }
        }*/
        newList = personList
                .stream().filter(person -> person.getFirstName().equalsIgnoreCase(firstOrLastName) || person.getLastName().equalsIgnoreCase(firstOrLastName))
                .collect(Collectors.toList());
    }

    public void namesMatched(){
        if(newList.isEmpty()){
            System.out.println("No names matched your query");
            return;
        }
/*        for(Person person : newList){
            System.out.println("people with the matched names are: " + person.getFirstName() + " " + person.getLastName());
        }*/
        newList.forEach(person -> System.out.println("People with the matched names are: " + person.getFirstName() + " " + person.getLastName()));
    }

    public void averageAge(){
        int totalAge;
/*        for(Person person : personList){
            totalAge += person.getAge();
        }*/
        totalAge = personList
                .stream()
                .map(Person::getAge)
                .reduce(0, (temp, num) -> temp + num);//temp = totalAge and num = person.getAge(); can do Integer::sum instead
        if(totalAge == 0) return;
        System.out.println("The average age from the original list is: " + ((double) (totalAge / personList.size())));

        //people.stream().mapToInt(Person::getAge).average().orElse(0);
    }

    public void youngestPerson(){
/*        int youngest = personList.get(0).getAge();
        for(int i = 1; i < personList.size(); i++){
            if(personList.get(i).getAge() < youngest){
                youngest = personList.get(i).getAge();
            }
        }*/

        Person youngest = personList
                .stream().min(Comparator.comparingInt(Person::getAge))
                .orElse(null);
        if(youngest != null)
            System.out.println("Youngest person is: " + youngest.getAge());
    }
    public void oldestPerson(){
        /*int oldest = personList.get(0).getAge();
        for(int i = 1; i < personList.size(); i++){
            if(personList.get(i).getAge() > oldest){
                oldest = personList.get(i).getAge();
            }
        }*/
        Person oldest = personList.stream().max(Comparator.comparing(Person::getAge))
                .orElse(null);
        System.out.println("Youngest person is: " + oldest.getAge());
    }
}
