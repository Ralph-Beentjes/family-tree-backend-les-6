import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void doNamesGetChanged(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);

        // act
        ralph.setName("Ralf");

        // assert
        assertEquals("Ralf", ralph.getName());
    }

    @Test
    void doMiddleNamesGetChanged(){
        // arrange
        Person ralph = new Person("Ralph", "Simon", "Beentjes", "male", 34);

        // act
        ralph.setMiddleName("Pumba");

        // assert
        assertEquals("Pumba", ralph.getMiddleName());
    }

    @Test
    void doLastNamesGetChanged(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);

        // act
        ralph.setLastName("Armpjes");

        // assert
        assertEquals("Armpjes", ralph.getLastName());
    }

    @Test
    void doesSexGetChanged(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);

        // act
        ralph.setSex("female");
        ralph.setName("Ralphina");

        // assert
        assertEquals("female", ralph.getSex());
    }

    @Test
    void doesAgeGetChanged(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);

        // act
        ralph.setAge(35);

        // assert
        assertEquals(35, ralph.getAge());
    }

    @Test
    void doParentsGetAdded(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);
        Person anneke = new Person("Anneke", "Beentjes", "female", 68);
        Person peter = new Person("Peter", "Beentjes", "male", 70);

        // act
        ralph.addParents(peter, anneke);

        // assert
        assertEquals("Peter", ralph.getFather().getName());
        assertEquals("Anneke", ralph.getMother().getName());
    }

    @Test
    void doParentsGetChanged(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);
        Person anneke = new Person("Anneke", "Beentjes", "female", 68);
        Person peter = new Person("Peter", "Beentjes", "male", 70);
        Person johan = new Person("Johan", "de Melkboer", "male", 69);
        Person tieneke = new Person("Tieneke", "de Groot", "female", 65);

        // act
        ralph.addParents(peter, anneke);
        ralph.setFather(johan);
        ralph.setMother(tieneke);

        // assert
        assertEquals("Johan", ralph.getFather().getName());
        assertEquals("Tieneke", ralph.getMother().getName());
    }

    @Test
    void doChildrenGetAdded(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);
        Person anneke = new Person("Anneke", "Beentjes", "female", 68);

        // act
        anneke.addChild(ralph);
        List<Person> children = new ArrayList<Person>();
        children.add(ralph);

        // assert
        assertEquals(anneke.getChildren(), children);
    }

    @Test
    void doSiblingGetAdded(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);
        Person niels = new Person("Niels", "Beentjes", "male", 38);

        // act
        ralph.addSibling(niels);
        List<Person> siblings = new ArrayList<Person>();
        siblings.add(niels);

        // assert
        assertEquals(ralph.getSiblings(), siblings);
    }

    @Test
    void doPetsGetAdded(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);
        Pet bassie = new Pet ("Bassie", "dog", 8);

        // act
        ralph.addPet(bassie);
        List<Pet> pets = new ArrayList<Pet>();
        pets.add(bassie);

        // assert
        assertEquals(ralph.getPets(), pets);
    }

    @Test
    void doGrandChildrenGetAdded(){
        // arrange
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);
        Person niels =  new Person("Niels", "Beentjes", "female", 68);
        Person anneke = new Person("Anneke", "Beentjes", "male", 70);
        Person jan = new Person("Jan", "Beentjes", "male", 90);

        // act
        anneke.addChild(niels);
        anneke.addChild(ralph);
        jan.addChild(anneke);
        jan.getGrandChildren();
        List<Person> grandchildren = new ArrayList<Person>();
        grandchildren.add(niels);
        grandchildren.add(ralph);

        //assert
        assertEquals(grandchildren, jan.getGrandChildren());
    }

}