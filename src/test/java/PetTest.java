import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    @Test
    void doesNameGetChanged(){
        // arrange
        Pet boef = new Pet("boef", "dog", 6);

        // act
        boef.setName("boefje");

        // assert
        assertEquals("boefje", boef.getName());
    }

    @Test
    void doesAgeGetChanged(){
        // arrange
        Pet boef = new Pet("boef", "dog", 6);

        // act
        boef.setAge(12);

        // assert
        assertEquals(12, boef.getAge());
    }

    @Test
    void doesSpeciesGetChanged(){
        // arrange
        Pet boef = new Pet("boef", "dog", 6);

        // act
        boef.setSpecies("cat");

        // assert
        assertEquals("cat", boef.getSpecies());
    }

    @Test
    void doesOwnerGetAdded(){
        // arrange
        Pet boef = new Pet("boef", "dog", 6);
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);

        // act
        boef.setOwner(ralph);

        // assert
        assertEquals(ralph, boef.getOwner());
    }

    @Test
    void doesOwnerGetChanged(){
        // arrange
        Pet boef = new Pet("boef", "dog", 6);
        Person ralph = new Person("Ralph", "Beentjes", "male", 34);
        Person niels = new Person("Niels", "Beentjes", "male", 38);
        boef.setOwner(ralph);

        // act
        boef.setOwner(niels);

        // assert
        assertEquals(niels, boef.getOwner());
    }

}