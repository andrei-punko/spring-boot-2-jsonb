package by.andd3dfx.configs

class Configuration {
    private static final String host = "localhost"
    private static final String serviceUrl = "http://$host:9080"

    public static final JsonRestClient restClient = new JsonRestClient(serviceUrl)
}
