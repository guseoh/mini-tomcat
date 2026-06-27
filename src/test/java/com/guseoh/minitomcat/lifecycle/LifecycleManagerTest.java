package com.guseoh.minitomcat.lifecycle;

import com.guseoh.minitomcat.support.LifecycleTestFixture;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LifecycleManagerTest {

    @Test
    void startsInNewState() {
        LifecycleManager lifecycleManager = new LifecycleManager();

        assertThat(lifecycleManager.state()).isEqualTo(LifecycleState.NEW);
    }

    @Test
    void startTransitionsToRunning() {
        LifecycleManager lifecycleManager = new LifecycleManager();

        lifecycleManager.start();

        assertThat(lifecycleManager.state()).isEqualTo(LifecycleState.RUNNING);
    }

    @Test
    void stopTransitionsToTerminated() {
        LifecycleManager lifecycleManager = LifecycleTestFixture.startedLifecycle();

        lifecycleManager.stop();

        assertThat(lifecycleManager.state()).isEqualTo(LifecycleState.TERMINATED);
    }

    @Test
    void stopBeforeStartIsRejected() {
        LifecycleManager lifecycleManager = new LifecycleManager();

        assertThatThrownBy(lifecycleManager::stop)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("RUNNING")
                .hasMessageContaining("NEW");
    }

    @Test
    void duplicateStartIsRejected() {
        LifecycleManager lifecycleManager = LifecycleTestFixture.startedLifecycle();

        assertThatThrownBy(lifecycleManager::start)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("NEW")
                .hasMessageContaining("RUNNING");
    }

    @Test
    void restartAfterTerminationIsRejected() {
        LifecycleManager lifecycleManager = LifecycleTestFixture.startedLifecycle();
        lifecycleManager.stop();

        assertThatThrownBy(lifecycleManager::start)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("NEW")
                .hasMessageContaining("TERMINATED");
    }

    @Test
    void stopAfterTerminationIsIdempotent() {
        LifecycleManager lifecycleManager = LifecycleTestFixture.startedLifecycle();
        lifecycleManager.stop();

        assertThatCode(lifecycleManager::stop).doesNotThrowAnyException();
        assertThat(lifecycleManager.state()).isEqualTo(LifecycleState.TERMINATED);
    }
}
