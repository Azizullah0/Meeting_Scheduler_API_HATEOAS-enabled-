# MeetingsApi

All URIs are relative to *http://localhost:7878*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createMeeting**](MeetingsApi.md#createMeeting) | **POST** /meetings | Create a new meeting |
| [**listMeetings**](MeetingsApi.md#listMeetings) | **GET** /meetings | List all meetings |



## createMeeting

> Meeting createMeeting(meetingCreate)

Create a new meeting

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.MeetingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:7878");

        MeetingsApi apiInstance = new MeetingsApi(defaultClient);
        MeetingCreate meetingCreate = new MeetingCreate(); // MeetingCreate | 
        try {
            Meeting result = apiInstance.createMeeting(meetingCreate);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MeetingsApi#createMeeting");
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
| **meetingCreate** | [**MeetingCreate**](MeetingCreate.md)|  | |

### Return type

[**Meeting**](Meeting.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Meeting created |  * Location - URI of the created slot <br>  * Link - HATEOAS links (self, meeting) <br>  |


## listMeetings

> List&lt;Meeting&gt; listMeetings()

List all meetings

Returns all existing meetings with their details and available time slots.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.MeetingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:7878");

        MeetingsApi apiInstance = new MeetingsApi(defaultClient);
        try {
            List<Meeting> result = apiInstance.listMeetings();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling MeetingsApi#listMeetings");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**List&lt;Meeting&gt;**](Meeting.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | A list of meetings |  -  |

