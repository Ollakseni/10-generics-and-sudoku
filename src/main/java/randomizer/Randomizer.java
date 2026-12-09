package randomizer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * This class provides utility methods for getting random elements from lists,
 * which can be useful in various applications and with different types of
 * objects.
 *
 * Your first task is to implement the methods so that they pass the tests in
 * RandomizerTest. You can utilize the Math.random() method and Random class
 * from the Java standard library to generate random numbers, which you can then
 * use to get random elements from the lists. You can also use the Collections
 * class in the Java standard library to shuffle lists. In the first task you
 * don't need to worry about the <Type> parameter, just implement the methods to
 * work with strings.
 *
 * The second task is to make all methods in this class **generic**. This means
 * that the class should work with any type used in the <Type> parameter, not
 * just strings. As the methods do not actually depend on the items on the lists
 * being strings, this should be relatively straightforward. You only need to
 * change the method signatures.
 *
 * The second task is tested with the GenericRandomizerTest class. This class
 * will not compile until the methods have been made generic, so we have not
 * included it in the source code directories. Instead, it is located in the
 * root of the project and you can move it to the correct directory once you are
 * ready to work on it.
 */
public class Randomizer<Type> {

    private final Random random = new Random();
    /**
     * This method returns a random element from the given list.
     *
     * @param list a non-empty list
     * @return a random element from the list
     */
    public Type getRandom(List<Type> list) {
        // you can assume that the given list is not empty

        // TEHTÄVÄNANNON MUKAAN LISTA EI OLE KOSKAAN TYHJÄ, JOTEN
        // SITÄ EI TARVITSE ERIKSEEN TARKISTAA
        // SATUNNAISIA LUKUJA SAA ESIMERKIKSI RANDOM-LUOKAN NEXTINT
        // METODILLA
        int index = random.nextInt(list.size());

        return list.get(index); // TODO: implement this method
    }

    /**
     * This method shuffles the given list in place, so that the order of the
     * elements is changed randomly. This method modifies the original list and
     * does not return anything.
     *
     * @param list the list to be shuffled (possibly empty)
     */
    public void shuffle(List<Type> list) {
        // SHUFFLE TARVITSEE VIITTEEN SATUNNAISUUSLÄHTEESEEN
        // COLLECTIONS LUOKALLA ON VALMIS SEKOITA, SHUFFLE METODI
        Collections.shuffle(list, random);
    }

    /**
     * This method returns a new list that contains the elements of the given list
     * in random order. The original list is not modified.
     *
     * @param list a list of elements (possibly empty)
     * @return a copy of the list with elements in random order
     */
    public List<Type> getShuffled(List<Type> list) {
        // hint: you can potentially use the shuffle method you implemented earlier...
        // PÖYDÄN ASEMOINNISTA TÄYTYY TEHDÄ KOPIO, KOSKA
        // MUUTEN ALKUPERÄINEN LISTA EI MUUTU, ALKUARVOT TOISESTA LISTASTA
        List<Type> copy = new ArrayList<>(list);
        shuffle(copy);

        return copy; 
    }

    /**
     * This method returns a random sample of the given size from the list. The
     * sample is returned as a new list, and the original list is not modified.
     * The sample should not contain duplicates (unless the original list contains
     * duplicates).
     *
     * @param list       a list of elements (possibly empty)
     * @param sampleSize the size of the sample
     * @return a random sample of the given size from the list
     */
    public List<Type> getRandomSample(List<Type> list, int sampleSize) {
        // You can assume that the sample size is never larger than the list size.
        // SAMPLESIZE EI OLE KOSKAAN LISTAN KOKOA SUUREMPI, MAINITAAN TEHTÄVÄNANNOSSA
        // SEKOITETAAN HALUTTU LISTA, JA OTETAAN ALUSTA HALUTTU MÄÄRÄ ARVOJA
        List<Type> shuffled = getShuffled(list);

        List<Type> sekoitettu = new ArrayList<>(shuffled.subList(0, sampleSize));

        return sekoitettu; 
    }
}
