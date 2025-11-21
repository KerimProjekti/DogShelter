import java.util.*;

class Dog {
    String name;
    int age;
    String breed;

    Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    @Override
    public String toString() {
        return name + " (" + breed + ", " + age + " god)";
    }
}

public class DogShelter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Dog> shelter = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Meni ---");
            System.out.println("1. Dodaj psa");
            System.out.println("2. Prikaži sve pse");
            System.out.println("3. Usvoji psa");
            System.out.println("4. Broj pasa u skloništu");
            System.out.println("5. Izlaz");
            System.out.print("Izbor: ");
            int izbor = scanner.nextInt();
            scanner.nextLine();

            switch (izbor) {
                case 1:
                    System.out.print("Ime psa: ");
                    String name = scanner.nextLine();
                    System.out.print("Starost psa: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Rasa psa: ");
                    String breed = scanner.nextLine();

                    if (name.isEmpty()) {
                        System.out.println("Ime ne može biti prazno!");
                        break;
                    }
                    if (age < 0) {
                        System.out.println("Starost ne može biti negativna!");
                        break;
                    }

                    shelter.add(new Dog(name, age, breed));
                    System.out.println("Pas je dodan.");
                    break;

                case 2:
                    if (shelter.isEmpty()) {
                        System.out.println("Nema pasa u skloništu.");
                    } else {
                        System.out.println("\nPsi u skloništu:");
                        for (int i = 0; i < shelter.size(); i++) {
                            System.out.println((i + 1) + ". " + shelter.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Unesi broj psa kojeg želiš usvojiti: ");
                    int broj = scanner.nextInt();
                    scanner.nextLine();

                    if (broj >= 1 && broj <= shelter.size()) {
                        shelter.remove(broj - 1);
                        System.out.println("Pas je usvojen.");
                    } else {
                        System.out.println("Neispravan broj.");
                    }
                    break;

                case 4:
                    System.out.println("Trenutno pasa u skloništu: " + shelter.size());
                    break;

                case 5:
                    System.out.println("Kraj programa!");
                    return;

                default:
                    System.out.println("Nepoznata opcija.");
            }
        }
    }
}
