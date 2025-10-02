package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;


import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("AnimalShelter Test")
class AnimalShelterTest {
    // Hulpmethode om de output van System.out op te vangen
    public static String captureOutput(Runnable task){
        // Maak een tijdelijk geheugen om de output op te slaan
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Bewaar de originele System.out zodat we die later kunnen herstellen
        PrintStream origineleOut = System.out;

        // Leid System.out om naar ons tijdelijke geheugen
        System.setOut(new PrintStream(outputStream));

        try {
            task.run(); // voer de taak uit
        } finally {
            System.setOut(origineleOut); // Herstel System.out naar de originele standaard output
        }

        // Geef de opgevangen output terug als String
        return outputStream.toString();
    }

    // Hulpmethode om een AnimalShelter te maken met standaard testdieren
    private AnimalShelter createShelterWithTestAnimals(){
        AnimalShelter shelter = new AnimalShelter();

        // Voeg dieren toe
        shelter.addAnimal(new Dog("Bars", 4, true, true));
        shelter.addAnimal(new Cat("Katty", 2, false, true));
        shelter.addAnimal(new Monkey("Sony", 1, true, false));

        return shelter;
    }

    // Hulpmethode om te controleren of een dier is toegevoegd aan de shelter.
    void controleerToevoegen(AnimalShelter shelter, Animal animal, int nummer, String verwachtNaam, Class<?> type){
        shelter.addAnimal(animal); // Voeg het dier toe aan de shelter
        assertEquals(nummer, animal.getAnimalNumber()); // Controleer of het diernummer correct is toegevoegd
        Animal gevonden = shelter.findAnimal(nummer); // Zoek het dier op basis van het diernummer
        assertNotNull(gevonden); // Controleer of het dier gevonden is
        assertEquals(verwachtNaam, gevonden.getName()); // Controleer of de naam overeenkomt
        assertTrue(type.isInstance(gevonden)); // Controleer of het type overeenkomt
    }

    @Nested
    @DisplayName("Test : getAnimalId()")
    class GetAnimalIdTests {
        @Test
        @DisplayName("Test standaardwaarde")
        void testStandaardWaarde(){
            AnimalShelter shelter = new AnimalShelter();
            assertEquals(1, shelter.getAnimalId());
        }

        @Test
        @DisplayName("Test aangepaste waarde")
        void testAangepasteWaarde(){
            AnimalShelter shelter = new AnimalShelter();
            shelter.setAnimalId(4);
            assertEquals(4, shelter.getAnimalId());
        }

        @ParameterizedTest
        @ValueSource(ints = {1,5,14,555})
        @DisplayName("Test verschillende diernummers via setAnimalId()")
        void testSetAnimalId(int id){
            AnimalShelter shelter = new AnimalShelter();
            shelter.setAnimalId(id);
            assertEquals(id, shelter.getAnimalId());
        }
    }

    @Nested
    @DisplayName("Test : addAnimal()")
    class AddAnimalTest{
        @Test
        @DisplayName("Test of een hond correct wordt toegevoegd")
        void testAddDogToShelter(){
            AnimalShelter shelter = new AnimalShelter();
            Dog hond = new Dog("Bars", 5, true, true);
            // Gebruik de bestaande hulpmethode om toe te voegen en te controleren
            controleerToevoegen(shelter, hond, 1, "Bars", Dog.class);
        }

        @Test
        @DisplayName("Test of een kat wordt toegevoegd")
        void testAddCatToShelter(){
            AnimalShelter shelter = new AnimalShelter();
            Cat cat = new Cat("Katty", 2, false, true);
            // Gebruik de bestaande hulpmethode om toe te voegen en te controleren
            controleerToevoegen(shelter, cat, 1, "Katty", Cat.class);
        }

        @Test
        @DisplayName("Test of een aap wordt toegevoegd")
        void testAddMonkeyToShelter(){
            AnimalShelter shelter = new AnimalShelter();
            Monkey monkey = new Monkey("Lally", 3, false, true);
            // Gebruik de bestaande hulpmethode om toe te voegen en te controleren
            controleerToevoegen(shelter, monkey, 1, "Lally", Monkey.class);
        }
    }

    @Nested
    @DisplayName("Test : countAnimals()")
    class CountAnimalsTest{
        @Test
        @DisplayName("Test of het aantal dieren correct wordt geteld")
        void testCountAnimals(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();
            int aantal = shelter.countAnimals(); // Vraag het aantal dieren op
            assertEquals(3, aantal); // Controleer of het aantal correct is
        }
    }

    @Nested
    @DisplayName("Test : sortAnimals()")
    class SortAnimalsTest{
        @Test
        @DisplayName("Test of dieren correct gesorteerd worden op diernummer")
        void testSortAnimals(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            shelter.sortAnimals(); // Sorteer de dieren

            List<Animal> gesorteerd = shelter.getAnimals(); // Haal gesorteerd lijst op

            // Controleer of de dieren gesorteerd zijn op diernummer
            assertEquals(1, gesorteerd.get(0).getAnimalNumber());
            assertEquals(2, gesorteerd.get(1).getAnimalNumber());
            assertEquals(3, gesorteerd.get(2).getAnimalNumber());
        }
    }

    @Nested
    @DisplayName ("Test : sortAnimalsByName()")
    class SortAnimalsByNameTest{
        @Test
        @DisplayName("Test of dieren alfabetisch gesorteerd worden op naam")
        void testSortAnimalsByName(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            shelter.sortAnimalsByName(); // Sorteer op naam

            List<Animal> gesorteerd = shelter.getAnimals(); // Haal gesorteerd lijst op

            // Controleer de volgorde
            assertEquals("Bars", gesorteerd.get(0).getName());
            assertEquals("Katty", gesorteerd.get(1).getName());
            assertEquals("Sony", gesorteerd.get(2).getName());
        }
    }

    @Nested
    @DisplayName("Test : sortAnimalsByAge()")
    class SortAnimalsByAgeTest{
        @Test
        @DisplayName("Test of dieren gesorteerd worden op leeftijd")
        void testSortAnimalsByAge(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            shelter.sortAnimalsByAge(); // Sorteer op leeftijd

            List<Animal> gesorteerd = shelter.getAnimals(); // Haal gesorteerd lijst op

            // Controleer of de volgorde klopt
            assertEquals("Sony", gesorteerd.get(0).getName());
            assertEquals("Katty", gesorteerd.get(1).getName());
            assertEquals("Bars", gesorteerd.get(2).getName());
        }
    }

    @Nested
    @DisplayName("Test : printAnimals()")
    class PrintAnimalsTest{
        @Test
        @DisplayName("Test of alle dieren worden getoond")
        void testPrintAnimals() throws Exception{
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            // Gebruik de hulpfunctie om de output van System.out op te vangen
            String output = captureOutput(shelter::printAnimals);

            // Controleer of alle dieren correct geprint zijn
            assertTrue(output.contains("Bars"));
            assertTrue(output.contains("Katty"));
            assertTrue(output.contains("Sony"));
        }
    }

    @Nested
    @DisplayName("Test : printAnimalsNotVaccinated()")
    class PrintAnimalNotVaccinatedTest{
        @Test
        @DisplayName("Test of niet-gevaccineerde dieren correct worden geprint")
        void testPrintAnimalsNotVaccinated(){
            AnimalShelter shelter = new AnimalShelter();

            // Voeg dieren toe met vaccinatiestatus
            Dog dog = new Dog("Leo", 5, true, true);
            dog.vaccinateAnimal(Disease.FLUE);
            shelter.addAnimal(dog);

            Cat cat = new Cat("Lili", 4, true, true);
            shelter.addAnimal(cat);

            Monkey monkey = new Monkey("Pit", 2, true, true);
            monkey.vaccinateAnimal(Disease.FLUE);
            shelter.addAnimal(monkey);

            // Gebruik de hulpfunctie om de output van System.out op te vangen
            String output = captureOutput(() -> shelter.printAnimalsNotVaccinated(Disease.FLUE));

            // Controleer of alleen de niet-gevaccineerde dieren geprint zijn
            assertFalse(output.contains("Leo"));
            assertTrue(output.contains("Lili"));
            assertFalse(output.contains("Pit"));
        }
    }

    @Nested
    @DisplayName("Test : printAnimalsNotClean()")
    class PrintAnimalNotCleanTest{
        @Test
        @DisplayName("Test of niet schone dieren correct worden geprint")
        void testPrintAnimalsNotClean(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            // Gebruik de hulpfunctie om de output van system.out op te vangen
            String output = captureOutput(() -> shelter.printAnimalsNotClean());

            // Controleer af alleen de niet schone dieren geprint zijn
            assertFalse(output.contains("Bars")); // schoon
            assertFalse(output.contains("Sony")); // schoon
            assertTrue(output.contains("Katty")); // niet schoon
        }
    }

    @Nested
    @DisplayName("Test : findAnimal(int number)")
    class FindAnimalByNumberTest{
         @Test
        @DisplayName("Zoek bestaand dier op nummer")
        void testFindBestaandAnimal(){
             // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
             AnimalShelter shelter = createShelterWithTestAnimals();

             Animal gevonden = shelter.findAnimal(2); // Zoek dier met diernummer 2

             assertNotNull("Katty", gevonden.getName()); // Controleer dat het dier gevonden is
             assertEquals("Katty", gevonden.getName()); // Controleer det de naam "Katty" is
             assertTrue(gevonden instanceof Cat); // Controleer dat het gevonden dier een instantie is van de klasse Cat
         }

         @Test
        @DisplayName("Zoek niet-bestaand die op nummer")
        void testFindNietBestaandAnimal(){
             // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
             AnimalShelter shelter = createShelterWithTestAnimals();

             Animal gevonden = shelter.findAnimal(4); // Zoek een dier met diernummer 4

             assertNull(gevonden); // dier bestaat niet, moet null zijn
         }

         @Test
        @DisplayName("Zoek dier na toevoegen")
        void testFindNaToevoegen(){
             // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
             AnimalShelter shelter = createShelterWithTestAnimals();

             Dog dog = new Dog("Rex", 5, true, true);

             // Gebruik de bestaande hulpmethode om toe te voegen en te controleren
             controleerToevoegen(shelter, dog, 4, "Rex", Dog.class);
         }
    }

    @Nested
    @DisplayName("Test : findAnimal(String name)")
    class FindAnimalByNameTest{
        @Test
        @DisplayName("Zoek bestaand dier op naam")
        void testFindAnimalByName(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            Animal gevonden = shelter.findAnimal("Sony"); // Zoek het dier met de naam "Sony"

            assertNotNull(gevonden); // Controleer of het dier gevonden is
            assertEquals("Sony", gevonden.getName()); // Controleer dat de naam "Sony' is
            assertTrue(gevonden instanceof  Monkey); // Controleer dat het gevonden dier een Monkey is
        }
        @Test
        @DisplayName("Zoek niet-bestaand dier op naam")
        void testFindAnimalByInvalidName(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            Animal gevonden = shelter.findAnimal("Onbekend"); // Zoek het dier met de naam die niet bestaat

            assertNull(gevonden); // Controleer of het resultaat null is
        }
    }

    @Nested
    @DisplayName("Test: treatAnimal(int number)")
    class TreatAnimalByNumberTest{
        @Test
        @DisplayName("Behandel dier op basis van diernummer")
        void testTreatAnimalByNumber(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            // Gebruik de hulpfunctie om de output van System.out op te vangen
            String output = captureOutput(() -> shelter.treatAnimal(2)); // Katty heeft nummer 2

            // Controleer of de juiste behandelingsboodschap is geprint
            assertTrue(output.contains("2. Katty is behandeld."));
        }
    }

    @Nested
    @DisplayName("Test: treatAnimal(String name)")
    class TreatAnimalByNameTest{
        @Test
        @DisplayName("Behandel dier op basis van naam")
        void testTreatAnimalByName(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            // Gebruik de hulpfunctie om de output van System.out op te vangen
            String output = captureOutput(() -> shelter.treatAnimal("Sony"));

            // Controleer of de juiste behandelingsboodschap is geprint
            assertTrue(output.contains("3. Sony is behandeld."));
        }
    }

    @Nested
    @DisplayName("Test: treatAllAnimals()")
    class TreatAllAnimalsTest{
        @Test
        @DisplayName("Behandel alle dieren")
        void testTreatAllAnimals(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            // Gebruik de hulpfunctie om de output van System.out op te vangen
            String output = captureOutput(shelter::treatAllAnimals);

            // Controleer of alle dieren zijn behandeld en de juiste tekst is geprint
            assertTrue(output.contains("Bars is behandeld."));
            assertTrue(output.contains("Katty is behandeld."));
            assertTrue(output.contains("Sony is behandeld."));

        }
    }

    @Nested
    @DisplayName("Test: findOldestAnimal()")
    class FindOldestAnimal{
        @Test
        @DisplayName("Zoek het oudste dier")
        void testFindOldesAnimal(){
            // Gebruik de hulpmethode om een shelter met 3 testdieren te maken
            AnimalShelter shelter = createShelterWithTestAnimals();

            Animal oudste = shelter.findOldestAnimal(); // Zoek het oudste dier

            assertNotNull(oudste); // Controleer dat het dier gevonden is
            assertEquals("Bars", oudste.getName()); // Controleer dat de naam van het oudste dier 'Bars' is
            assertEquals(4, oudste.getAge()); // Controleer dat de leeftijd van het dier 4 is
        }
    }
}