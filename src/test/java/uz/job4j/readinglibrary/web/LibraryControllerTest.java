package uz.job4j.readinglibrary.web;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import uz.job4j.readinglibrary.domain.LibraryStatus;
import uz.job4j.readinglibrary.service.LibrarySimulationService;
import uz.job4j.readinglibrary.service.SimulationAlreadyStartedException;
import uz.job4j.readinglibrary.service.SimulationSnapshot;
import uz.job4j.readinglibrary.service.SimulationState;

@WebMvcTest(LibraryController.class)
class LibraryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LibrarySimulationService service;

    @Test
    void whenStartThenAccepted() throws Exception {
        mockMvc.perform(get("/library/start").param("n", "10").param("m", "3").param("k", "5"))
                .andExpect(status().isAccepted())
                .andExpect(content().json("""
                        {"books":10,"students":3,"readSeconds":5}
                        """));

        verify(service).start(10, 3, 5);
    }

    @Test
    void whenStatusThenSnapshot() throws Exception {
        given(service.snapshot()).willReturn(
                new SimulationSnapshot(SimulationState.RUNNING, new LibraryStatus(7, 3, 0)));

        mockMvc.perform(get("/library/status"))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        {"state":"RUNNING","free":7,"reading":3,"read":0}
                        """));
    }

    @Test
    void whenStartAgainThenConflict() throws Exception {
        willThrow(new SimulationAlreadyStartedException()).given(service).start(anyInt(), anyInt(), anyInt());

        mockMvc.perform(get("/library/start").param("n", "1").param("m", "1").param("k", "0"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void whenInvalidParametersThenBadRequest() throws Exception {
        willThrow(new IllegalArgumentException("n ≥ 1")).given(service).start(anyInt(), anyInt(), anyInt());

        mockMvc.perform(get("/library/start").param("n", "0").param("m", "1").param("k", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
