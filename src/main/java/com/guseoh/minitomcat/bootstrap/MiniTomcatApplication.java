package com.guseoh.minitomcat.bootstrap;

import com.guseoh.minitomcat.config.ServerConfiguration;
import com.guseoh.minitomcat.lifecycle.LifecycleManager;

public final class MiniTomcatApplication {

    // private 생성자: 이 클래스가 객체로 생성되는 클래스가 아니라 실행 진입점 클래스라는 의도
    private MiniTomcatApplication() {
    }

    public static void main(String[] args) {
        ServerConfiguration configuration = ServerConfiguration.defaults();
        LifecycleManager lifecycleManager = new LifecycleManager();

        lifecycleManager.start();
        System.out.printf(
                "Mini Tomcat Stage 0 initialized with configured port %d. HTTP server is not started yet.%n",
                configuration.port()    // record가 자동으로 제공하는 접근자.
        );
        lifecycleManager.stop();
    }


}
