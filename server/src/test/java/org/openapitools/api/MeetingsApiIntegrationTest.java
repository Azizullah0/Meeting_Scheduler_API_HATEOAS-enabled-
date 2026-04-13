package org.openapitools.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MeetingsApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createMeeting_shouldReturn201_andLinks() throws Exception {
        mockMvc.perform(post("/meetings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{ \"title\": \"Integration Test Meeting\" }"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.title").value("Integration Test Meeting"))
            .andExpect(jsonPath("$.slots").isArray())
            .andExpect(header().stringValues("Link", hasItem(containsString("rel=\"self\""))))
            .andExpect(header().stringValues("Link", hasItem(containsString("rel=\"slots\""))))
            .andExpect(jsonPath("$._links.self.href").exists())
            .andExpect(jsonPath("$._links.slots.href").exists())
            .andExpect(jsonPath("$._links.votes.href").exists())
            .andExpect(jsonPath("$._links.summary.href").exists());
    }

    @Test
    void fullWorkflow_shouldWork() throws Exception {
        // 1) Create meeting
        String meetingResponse = mockMvc.perform(post("/meetings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Workflow Test\"}"))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();
        String meetingId = meetingResponse.split("\"id\":\"")[1].split("\"")[0];

        // 2) Add slot
        String slotResponse = mockMvc.perform(post("/meetings/" + meetingId + "/slots")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"startTime\":\"2025-01-10T10:00:00Z\",\"endTime\":\"2025-01-10T11:00:00Z\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().stringValues("Link", hasItem(containsString("rel=\"meeting\""))))
            .andReturn()
            .getResponse()
            .getContentAsString();
        String slotId = slotResponse.split("\"id\":\"")[1].split("\"")[0];

        // 3) Vote
        mockMvc.perform(post("/meetings/" + meetingId + "/votes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("[{\"slotId\":\"" + slotId + "\",\"user\":\"Alice\",\"availability\":\"true\"}]"))
            .andExpect(status().isCreated());

        // 4) Summary
        mockMvc.perform(get("/meetings/" + meetingId + "/summary"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.yesVotes").value(1));
    }

    @Test
    void deleteSlots_shouldReturn204() throws Exception {
        String meetingId = createMeetingAndReturnId("Delete Test");

        mockMvc.perform(delete("/meetings/" + meetingId + "/slots"))
            .andExpect(status().isNoContent());
    }

    @Test
    void addSlot_unknownMeeting_returns404() throws Exception {
        mockMvc.perform(post("/meetings/does-not-exist/slots")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"startTime\":\"2025-01-10T10:00:00Z\",\"endTime\":\"2025-01-10T11:00:00Z\"}"))
            .andExpect(status().isNotFound());
    }

    @Test
    void vote_unknownMeeting_returns404() throws Exception {
        mockMvc.perform(post("/meetings/does-not-exist/votes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("[{\"slotId\":\"x\",\"user\":\"Alice\",\"availability\":\"true\"}]"))
            .andExpect(status().isNotFound());
    }

    @Test
    void summary_unknownMeeting_returns404() throws Exception {
        mockMvc.perform(get("/meetings/does-not-exist/summary"))
            .andExpect(status().isNotFound());
    }

    @Test
    void deleteSlots_unknownMeeting_returns404() throws Exception {
        mockMvc.perform(delete("/meetings/does-not-exist/slots"))
            .andExpect(status().isNotFound());
    }

    private String createMeetingAndReturnId(String title) throws Exception {
        String response = mockMvc.perform(post("/meetings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"" + title + "\"}"))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();
        return response.split("\"id\":\"")[1].split("\"")[0];
    }
}
