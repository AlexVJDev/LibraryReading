package uz.job4j.readinglibrary.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import uz.job4j.readinglibrary.domain.LibraryStatus;

class LibrarySimulationServiceTest {

    @Test
    void whenNotStartedThenSnapshotIsEmpty() {
        var service = new LibrarySimulationService();

        assertThat(service.snapshot()).isEqualTo(
                new SimulationSnapshot(SimulationState.NOT_STARTED, new LibraryStatus(0, 0, 0)));
    }

    @Test
    void whenAllStudentsFinishedThenAllBooksRead() throws InterruptedException {
        var service = new LibrarySimulationService();

        service.start(5, 2, 0);
        service.awaitFinish();

        assertThat(service.snapshot()).isEqualTo(
                new SimulationSnapshot(SimulationState.FINISHED, new LibraryStatus(0, 0, 5)));
    }

    @Test
    void whenMoreStudentsThanBooksThenAllBooksRead() throws InterruptedException {
        var service = new LibrarySimulationService();

        service.start(2, 5, 0);
        service.awaitFinish();

        assertThat(service.status()).isEqualTo(new LibraryStatus(0, 0, 2));
    }

    @Test
    void whenStartAgainThenException() throws InterruptedException {
        var service = new LibrarySimulationService();
        service.start(1, 1, 0);
        service.awaitFinish();

        assertThatThrownBy(() -> service.start(1, 1, 0))
                .isInstanceOf(SimulationAlreadyStartedException.class);
    }

    @Test
    void whenInvalidParametersThenException() {
        var service = new LibrarySimulationService();

        assertThatThrownBy(() -> service.start(0, 1, 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(service.state()).isEqualTo(SimulationState.NOT_STARTED);
    }
}
