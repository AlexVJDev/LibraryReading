package uz.job4j.readinglibrary.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LibraryTest {

    @Test
    void whenTakeThenFreeDecreasesAndReadingIncreases() {
        var library = new Library(3);

        var book = library.take();

        assertThat(book).contains(new Book(1));
        assertThat(library.status()).isEqualTo(new LibraryStatus(2, 1, 0));
    }

    @Test
    void whenFinishThenBookIsRemoved() {
        var library = new Library(2);
        var book = library.take().orElseThrow();

        library.finish(book);

        assertThat(library.status()).isEqualTo(new LibraryStatus(1, 0, 1));
    }

    @Test
    void whenGiveBackThenBookIsFreeAgain() {
        var library = new Library(2);
        var book = library.take().orElseThrow();

        library.giveBack(book);

        assertThat(library.status()).isEqualTo(new LibraryStatus(2, 0, 0));
        assertThat(library.take()).contains(book);
    }

    @Test
    void whenNoFreeBooksThenTakeReturnsEmpty() {
        var library = new Library(1);
        library.take();

        assertThat(library.take()).isEmpty();
    }
}
