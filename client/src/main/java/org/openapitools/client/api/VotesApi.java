package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;

import org.openapitools.client.model.MeetingVoteSummary;
import org.openapitools.client.model.Vote;
import org.openapitools.client.model.VoteCreate;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-01-02T19:00:26.295821617+01:00[Europe/Vienna]", comments = "Generator version: 7.6.0")
public class VotesApi extends BaseApi {

    public VotesApi() {
        super(new ApiClient());
    }

    public VotesApi(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * Get vote summary for a meeting
     * 
     * <p><b>200</b> - Vote summary for the meeting
     * @param meetingId  (required)
     * @return MeetingVoteSummary
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public MeetingVoteSummary getMeetingVoteSummary(String meetingId) throws RestClientException {
        return getMeetingVoteSummaryWithHttpInfo(meetingId).getBody();
    }

    /**
     * Get vote summary for a meeting
     * 
     * <p><b>200</b> - Vote summary for the meeting
     * @param meetingId  (required)
     * @return ResponseEntity&lt;MeetingVoteSummary&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<MeetingVoteSummary> getMeetingVoteSummaryWithHttpInfo(String meetingId) throws RestClientException {
        Object localVarPostBody = null;
        
        // verify the required parameter 'meetingId' is set
        if (meetingId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'meetingId' when calling getMeetingVoteSummary");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("meetingId", meetingId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = {  };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<MeetingVoteSummary> localReturnType = new ParameterizedTypeReference<MeetingVoteSummary>() {};
        return apiClient.invokeAPI("/meetings/{meetingId}/summary", HttpMethod.GET, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }
    /**
     * Submit availability for a meeting&#39;s time slots
     * 
     * <p><b>201</b> - Votes submitted successfully
     * @param meetingId  (required)
     * @param voteCreate  (required)
     * @return List&lt;Vote&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public List<Vote> submitVote(String meetingId, List<VoteCreate> voteCreate) throws RestClientException {
        return submitVoteWithHttpInfo(meetingId, voteCreate).getBody();
    }

    /**
     * Submit availability for a meeting&#39;s time slots
     * 
     * <p><b>201</b> - Votes submitted successfully
     * @param meetingId  (required)
     * @param voteCreate  (required)
     * @return ResponseEntity&lt;List&lt;Vote&gt;&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<List<Vote>> submitVoteWithHttpInfo(String meetingId, List<VoteCreate> voteCreate) throws RestClientException {
        Object localVarPostBody = voteCreate;
        
        // verify the required parameter 'meetingId' is set
        if (meetingId == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'meetingId' when calling submitVote");
        }
        
        // verify the required parameter 'voteCreate' is set
        if (voteCreate == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'voteCreate' when calling submitVote");
        }
        
        // create path and map variables
        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        uriVariables.put("meetingId", meetingId);

        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        ParameterizedTypeReference<List<Vote>> localReturnType = new ParameterizedTypeReference<List<Vote>>() {};
        return apiClient.invokeAPI("/meetings/{meetingId}/votes", HttpMethod.POST, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
    }

    @Override
    public <T> ResponseEntity<T> invokeAPI(String url, HttpMethod method, Object request, ParameterizedTypeReference<T> returnType) throws RestClientException {
        String localVarPath = url.replace(apiClient.getBasePath(), "");
        Object localVarPostBody = request;

        final Map<String, Object> uriVariables = new HashMap<String, Object>();
        final MultiValueMap<String, String> localVarQueryParams = new LinkedMultiValueMap<String, String>();
        final HttpHeaders localVarHeaderParams = new HttpHeaders();
        final MultiValueMap<String, String> localVarCookieParams = new LinkedMultiValueMap<String, String>();
        final MultiValueMap<String, Object> localVarFormParams = new LinkedMultiValueMap<String, Object>();

        final String[] localVarAccepts = { 
            "application/json"
         };
        final List<MediaType> localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);
        final String[] localVarContentTypes = { 
            "application/json"
         };
        final MediaType localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

        String[] localVarAuthNames = new String[] {  };

        return apiClient.invokeAPI(localVarPath, method, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, returnType);
    }
}
