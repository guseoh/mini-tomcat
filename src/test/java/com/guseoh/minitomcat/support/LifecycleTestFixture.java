package com.guseoh.minitomcat.support;

import com.guseoh.minitomcat.lifecycle.LifecycleManager;

public final class LifecycleTestFixture {

    private LifecycleTestFixture() {
    }

    public static LifecycleManager startedLifecycle() {
        LifecycleManager lifecycleManager = new LifecycleManager();
        lifecycleManager.start();
        return lifecycleManager;
    }
}
