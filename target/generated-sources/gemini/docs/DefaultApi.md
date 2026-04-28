# DefaultApi

All URIs are relative to *https://generativelanguage.googleapis.com/v1beta*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**generateContent**](DefaultApi.md#generateContent) | **POST** /models/gemini-2.5-flash:generateContent | Generate content with Gemini 2.5 Flash |



## generateContent

> GenerateContent200Response generateContent(generateContentRequest)

Generate content with Gemini 2.5 Flash

Sends a prompt to Gemini 2.5 Flash and returns generated content.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.DefaultApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://generativelanguage.googleapis.com/v1beta");
        
        // Configure API key authorization: apiKey
        ApiKeyAuth apiKey = (ApiKeyAuth) defaultClient.getAuthentication("apiKey");
        apiKey.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //apiKey.setApiKeyPrefix("Token");

        DefaultApi apiInstance = new DefaultApi(defaultClient);
        GenerateContentRequest generateContentRequest = new GenerateContentRequest(); // GenerateContentRequest | 
        try {
            GenerateContent200Response result = apiInstance.generateContent(generateContentRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DefaultApi#generateContent");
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
| **generateContentRequest** | [**GenerateContentRequest**](GenerateContentRequest.md)|  | |

### Return type

[**GenerateContent200Response**](GenerateContent200Response.md)

### Authorization

[apiKey](../README.md#apiKey)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful content generation |  -  |
| **400** | Invalid request |  -  |
| **401** | Unauthorized / Invalid API key |  -  |
| **500** | Server error |  -  |

