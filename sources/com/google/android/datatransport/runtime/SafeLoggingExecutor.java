package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.logging.Logging;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class SafeLoggingExecutor implements Executor {
    private final Executor delegate;

    static class SafeLoggingRunnable implements Runnable {
        private final Runnable delegate;

        SafeLoggingRunnable(Runnable r1) {
            this.delegate = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.delegate.run();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            Logging.e("Executor", "Background execution failure.", e);
        }
    }

    SafeLoggingExecutor(Executor r1) {
        this.delegate = r1;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        this.delegate.execute(new SafeLoggingRunnable(r3));
    }
}
