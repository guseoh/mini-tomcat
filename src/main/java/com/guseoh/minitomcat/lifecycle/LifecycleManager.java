package com.guseoh.minitomcat.lifecycle;

/**
 * Lifecycle 상태와 상태 전이 규칙 관리
 */
public final class LifecycleManager {

    private LifecycleState state = LifecycleState.NEW;

    public LifecycleState state() {
        return state;
    }

    public void start() {
        if (state != LifecycleState.NEW) {
            throw new IllegalStateException("Lifecycle can only start from NEW state: " + state);
        }

        state = LifecycleState.STARTING;
        state = LifecycleState.RUNNING;
    }

    public void stop() {
        if (state == LifecycleState.TERMINATED) {
            return;
        }

        if (state != LifecycleState.RUNNING) {
            throw new IllegalStateException("Lifecycle can only stop from RUNNING state: " + state);
        }

        state = LifecycleState.STOPPING;
        state = LifecycleState.TERMINATED;
    }
}
