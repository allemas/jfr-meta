package com.allemas.examples;

import com.allemas.core.streaming.JFRStreamingBase;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServer;
import jdk.jfr.consumer.RecordingStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);


    public static void main(String[] args) throws InvocationTargetException, NoSuchMethodException, IllegalAccessException {

        JFRStreamingBase streamingBase = new JFRStreamingBase();
        streamingBase.stream(JFRStreamingBase.getConsumerEventBase());

        Vertx vertx = Vertx.vertx();

        HttpServer server = vertx.createHttpServer();

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.schedule(() -> {
            logger.warn("Triggering GC...");
            System.gc();
            scheduler.shutdown();
        }, 5, TimeUnit.SECONDS);

        server.requestHandler(req -> {
            if ("/".equals(req.path())) {
                req.response()
                        .putHeader("content-type", "text/plain")
                        .end("hello");
            } else {
                req.response().setStatusCode(404).end();
            }
        });

        server.listen(8080, res -> {
            if (res.succeeded()) {
                System.out.println("HTTP server started on port 8080");
            } else {
                System.out.println("Failed to start HTTP server: " + res.cause());
            }
        });
    }
}