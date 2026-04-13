package org.openapitools.api;

import org.junit.jupiter.api.Test;
import org.openapitools.client.ApiClient;
import org.openapitools.client.api.DefaultApi;
import org.openapitools.client.api.MeetingsApi;
import org.openapitools.client.api.VotesApi;
import org.openapitools.client.model.Meeting;
import org.openapitools.client.model.MeetingCreate;
import org.openapitools.client.model.MeetingVoteSummary;
import org.openapitools.client.model.TimeSlot;
import org.openapitools.client.model.TimeSlotCreate;
import org.openapitools.client.model.Vote;
import org.openapitools.client.model.VoteCreate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ClientStubsIntegrationTest {

    @LocalServerPort
    int port;

    private ApiClient apiClient() {
        ApiClient apiClient = new ApiClient();
        // use IPv4 loopback to avoid any localhost/IPv6 resolution issues
        apiClient.setBasePath("http://127.0.0.1:" + port);
        return apiClient;
    }

    @Test
    void clientStub_endToEndFlow() throws Exception {
        ApiClient client = apiClient();
        MeetingsApi meetingsApi = new MeetingsApi(client);
        DefaultApi defaultApi = new DefaultApi(client);
        VotesApi votesApi = new VotesApi(client);

        // create meeting
        MeetingCreate mc = new MeetingCreate().title("Client IT Meeting");
        Meeting created = meetingsApi.createMeeting(mc);
        assertThat(created.getId()).isNotBlank();

        // add slot
        TimeSlotCreate tsc = new TimeSlotCreate()
                .startTime(OffsetDateTime.parse("2025-01-10T10:00:00Z"))
                .endTime(OffsetDateTime.parse("2025-01-10T11:00:00Z"));
        TimeSlot slot = defaultApi.addTimeSlot(created.getId(), tsc);
        assertThat(slot.getId()).isNotBlank();

        // vote
        VoteCreate vc = new VoteCreate()
                .slotId(slot.getId())
                .user("ClientUser")
                .availability(VoteCreate.AvailabilityEnum.TRUE);
        List<Vote> votes = votesApi.submitVote(created.getId(), List.of(vc));
        assertThat(votes).hasSize(1);

        // summary
        MeetingVoteSummary summary = votesApi.getMeetingVoteSummary(created.getId());
        assertThat(summary.getYesVotes()).isGreaterThanOrEqualTo(1);
    }
}
