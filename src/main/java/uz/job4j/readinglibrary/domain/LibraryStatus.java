package uz.job4j.readinglibrary.domain;

/**
 * Снимок счётчиков библиотеки, снятый за один захват монитора {@link Library}.
 *
 * @param free    количество свободных книг
 * @param reading количество книг, которые сейчас читают
 * @param read    количество прочитанных (удалённых из библиотеки) книг
 */
public record LibraryStatus(int free, int reading, int read) {
}
