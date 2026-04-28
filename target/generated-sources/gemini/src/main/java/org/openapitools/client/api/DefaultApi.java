package org.openapitools.client.api;

import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;

import org.openapitools.client.model.GenerateContent200Response;
import org.openapitools.client.model.GenerateContentRequest;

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

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2026-04-28T00:13:28.452324802Z[GMT]", comments = "Generator version: 7.15.0")
public class DefaultApi extends BaseApi {

    public DefaultApi() {
        super(new ApiClient());
    }

    public DefaultApi(ApiClient apiClient) {
        super(apiClient);
    }

    /**
     * Generate content with Gemini 2.5 Flash
     * Sends a prompt to Gemini 2.5 Flash and returns generated content.
     * <p><b>200</b> - Successful content generation
     * <p><b>400</b> - Invalid request
     * <p><b>401</b> - Unauthorized / Invalid API key
     * <p><b>500</b> - Server error
     * @param generateContentRequest  (required)
     * @return GenerateContent200Response
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public GenerateContent200Response generateContent(GenerateContentRequest generateContentRequest) throws RestClientException {
        return generateContentWithHttpInfo(generateContentRequest).getBody();
    }

    /**
     * Generate content with Gemini 2.5 Flash
     * Sends a prompt to Gemini 2.5 Flash and returns generated content.
     * <p><b>200</b> - Successful content generation
     * <p><b>400</b> - Invalid request
     * <p><b>401</b> - Unauthorized / Invalid API key
     * <p><b>500</b> - Server error
     * @param generateContentRequest  (required)
     * @return ResponseEntity&lt;GenerateContent200Response&gt;
     * @throws RestClientException if an error occurs while attempting to invoke the API
     */
    public ResponseEntity<GenerateContent200Response> generateContentWithHttpInfo(GenerateContentRequest generateContentRequest) throws RestClientException {
        Object localVarPostBody = generateContentRequest;
        
        // verify the required parameter 'generateContentRequest' is set
        if (generateContentRequest == null) {
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Missing the required parameter 'generateContentRequest' when calling generateContent");
        }
        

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

        String[] localVarAuthNames = new String[] { "apiKey" };

        ParameterizedTypeReference<GenerateContent200Response> localReturnType = new ParameterizedTypeReference<GenerateContent200Response>() {};
        return apiClient.invokeAPI("/models/gemini-2.5-flash:generateContent", HttpMethod.POST, Collections.<String, Object>emptyMap(), localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, localReturnType);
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

        String[] localVarAuthNames = new String[] { "apiKey" };

        return apiClient.invokeAPI(localVarPath, method, uriVariables, localVarQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType, localVarAuthNames, returnType);
    }
}
