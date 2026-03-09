package edu.server;

public class HttpServerRunner {

    public static void main(String[] args) {
        HttpServer httpServer = new HttpServer(9000, 4);
        httpServer.run();
    }
}
