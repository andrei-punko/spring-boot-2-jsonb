package by.andd3dfx.configs

import groovy.json.JsonOutput
import groovy.json.JsonSlurper

import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

/**
 * Minimal JSON-only replacement for http-builder's RESTClient, which is not
 * compatible with Groovy 4 (GPathResult moved out of groovy.util.slurpersupport).
 */
class JsonRestClient {

    private final String baseUrl
    private final HttpClient httpClient = HttpClient.newHttpClient()

    JsonRestClient(String baseUrl) {
        this.baseUrl = baseUrl
    }

    Map get(Map args) {
        return send(HttpRequest.newBuilder(URI.create(baseUrl + args.path + queryString(args.query)))
                .GET()
                .build())
    }

    Map post(Map args) {
        return send(jsonRequest(args.path)
                .POST(HttpRequest.BodyPublishers.ofString(JsonOutput.toJson(args.body)))
                .build())
    }

    Map patch(Map args) {
        return send(jsonRequest(args.path)
                .method('PATCH', HttpRequest.BodyPublishers.ofString(JsonOutput.toJson(args.body)))
                .build())
    }

    Map delete(Map args) {
        return send(HttpRequest.newBuilder(URI.create(baseUrl + args.path)).DELETE().build())
    }

    private static String queryString(Map query) {
        if (!query) {
            return ''
        }
        return '?' + query.collect { key, value -> "$key=${URLEncoder.encode(value.toString(), 'UTF-8')}" }.join('&')
    }

    private HttpRequest.Builder jsonRequest(String path) {
        return HttpRequest.newBuilder(URI.create(baseUrl + path))
                .header('Content-Type', 'application/json')
    }

    private Map send(HttpRequest request) {
        def response = httpClient.send(request, HttpResponse.BodyHandlers.ofString())
        def responseData = response.body() ? new JsonSlurper().parseText(response.body()) : null
        return [status: response.statusCode(), responseData: responseData]
    }
}
