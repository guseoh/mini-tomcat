package com.guseoh.minitomcat.bootstrap;

import com.guseoh.minitomcat.config.ServerConfiguration;
import com.guseoh.minitomcat.lifecycle.LifecycleManager;

public final class MiniTomcatApplication {

    private MiniTomcatApplication() {
    }

    public static void main(String[] args) {
        ServerConfiguration configuration = ServerConfiguration.defaults();
        LifecycleManager lifecycleManager = new LifecycleManager();

        lifecycleManager.start();
        System.out.printf(
                "Mini Tomcat Stage 0 initialized with configured port %d. HTTP server is not started yet.%n",
                configuration.port()
        );
        lifecycleManager.stop();
    }
}
