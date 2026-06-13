package com.lbg.episp.payment.manager.config;

import com.google.cloud.spanner.connection.SpannerPool;
import com.google.cloud.spanner.pgadapter.ProxyServer;
import com.google.cloud.spanner.pgadapter.metadata.OptionsMetadata;

public class PGAdapter {

    private final ProxyServer proxyServer;

    public PGAdapter() {
        this.proxyServer = startPGAdapter();
    }

    static ProxyServer startPGAdapter() {

        OptionsMetadata optionsMetadata = OptionsMetadata.newBuilder().setPort().build();
        ProxyServer proxyServer = new ProxyServer(optionsMetadata);
        proxyServer.startServer();
        proxyServer.awaitRunning();
        System.setProperty("pgadapter.port", String.valueOf(proxyServer.getLocalPort()));
        return proxyServer;
    }

    public void stopPGAdapter() {
        if (this.proxyServer != null) {
            this.proxyServer.stopServer();
            SpannerPool.closeSpannerPool();
        }
    }
}