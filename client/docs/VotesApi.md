# VotesApi

All URIs are relative to *http://localhost:7878*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getMeetingVoteSummary**](VotesApi.md#getMeetingVoteSummary) | **GET** /meetings/{meetingId}/summary | Get vote summary for a meeting |
| [**submitVote**](VotesApi.md#submitVote) | **POST** /meetings/{meetingId}/votes | Submit availability for a meeting&#39;s time slots |



## getMeetingVoteSummary

> MeetingVoteSummary getMeetingVoteSummary(meetingId)

Get vote summary for a meeting

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.VotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:7878");

        VotesApi apiInstance = new VotesApi(defaultClient);
        String meetingId = "meetingId_example"; // String | 
        try {
            MeetingVoteSummary result = apiInstance.getMeetingVoteSummary(meetingId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VotesApi#getMeetingVoteSummary");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **meetingId** | **String**|  | |

### Return type

[**MeetingVoteSummary**](MeetingVoteSummary.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Vote summary for the meeting |  -  |


## submitVote

> List&lt;Vote&gt; submitVote(meetingId, voteCreate)

Submit availability for a meeting&#39;s time slots

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.VotesApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:7878");

        VotesApi apiInstance = new VotesApi(defaultClient);
        String meetingId = "meetingId_example"; // String | 
        List<VoteCreate> voteCreate = Arrays.asList(); // List<VoteCreate> | 
        try {
            List<Vote> result = apiInstance.submitVote(meetingId, voteCreate);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VotesApi#submitVote");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **meetingId** | **String**|  | |
| **voteCreate** | [**List&lt;VoteCreate&gt;**](VoteCreate.md)|  | |

### Return type

[**List&lt;Vote&gt;**](Vote.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Votes submitted successfully |  -  |

