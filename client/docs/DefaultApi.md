# DefaultApi

All URIs are relative to *http://localhost:7878*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addTimeSlot**](DefaultApi.md#addTimeSlot) | **POST** /meetings/{meetingId}/slots | Add a time slot to a meeting |
| [**removeAllTimeSlots**](DefaultApi.md#removeAllTimeSlots) | **DELETE** /meetings/{meetingId}/slots | Remove all time slots from a meeting |



## addTimeSlot

> TimeSlot addTimeSlot(meetingId, timeSlotCreate)

Add a time slot to a meeting

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:7878");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        String meetingId = "meetingId_example"; // String | 
        TimeSlotCreate timeSlotCreate = new TimeSlotCreate(); // TimeSlotCreate | 
        try {
            TimeSlot result = apiInstance.addTimeSlot(meetingId, timeSlotCreate);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#addTimeSlot");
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
| **timeSlotCreate** | [**TimeSlotCreate**](TimeSlotCreate.md)|  | |

### Return type

[**TimeSlot**](TimeSlot.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Time slot added |  * Location - URI of the created slot <br>  * Link - HATEOAS links (self, meeting) <br>  |


## removeAllTimeSlots

> removeAllTimeSlots(meetingId)

Remove all time slots from a meeting

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:7878");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        String meetingId = "meetingId_example"; // String | 
        try {
            apiInstance.removeAllTimeSlots(meetingId);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#removeAllTimeSlots");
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

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Time slots removed |  -  |

