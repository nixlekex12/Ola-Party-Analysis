package com.google.firebase.messaging.threads;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.CompileTimeConstant;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class PoolableExecutors {
    private static final ExecutorFactory DEFAULT_INSTANCE = null;
    private static volatile ExecutorFactory instance;

    /* JADX INFO: renamed from: com.google.firebase.messaging.threads.PoolableExecutors$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DefaultExecutorFactory implements ExecutorFactory {
        private DefaultExecutorFactory() {
        }

        /* synthetic */ DefaultExecutorFactory(AnonymousClass1 r1) {
            this();
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        public void executeOneOff(@CompileTimeConstant String r2, @CompileTimeConstant String r3, ThreadPriority r4, Runnable r5) {
            f.h(new f(r5, r3, "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory", "com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory#executeOneOff"), "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory").start();
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        public ScheduledExecutorService newScheduledThreadPool(int r2, ThreadPriority r3) {
            return Executors.unconfigurableScheduledExecutorService(a.f(r2, "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory", "com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory#newScheduledThreadPool"));
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        public ScheduledExecutorService newScheduledThreadPool(int r2, ThreadFactory r3, ThreadPriority r4) {
            return Executors.unconfigurableScheduledExecutorService(a.g(r2, r3, "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory", "com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory#newScheduledThreadPool"));
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        public ExecutorService newSingleThreadExecutor(ThreadPriority r2) {
            return newThreadPool(1, r2);
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        public ExecutorService newSingleThreadExecutor(ThreadFactory r2, ThreadPriority r3) {
            return newThreadPool(1, r2, r3);
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        public ExecutorService newThreadPool(int r2, ThreadPriority r3) {
            return newThreadPool(r2, a.a("\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory"), r3);
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService newThreadPool(int r11, ThreadFactory r12, ThreadPriority r13) {
            g r14 = new g(r11, r11, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r12, "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory", "com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory#newThreadPool");
            r14.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(r14);
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService newThreadPool(ThreadPriority r2) {
            return Executors.unconfigurableExecutorService(a.b("\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory", "com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory#newThreadPool"));
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService newThreadPool(ThreadFactory r2, ThreadPriority r3) {
            return Executors.unconfigurableExecutorService(a.c(r2, "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory", "com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory#newThreadPool"));
        }

        @Override // com.google.firebase.messaging.threads.ExecutorFactory
        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        public Future<?> submitOneOff(@CompileTimeConstant String r2, @CompileTimeConstant String r3, ThreadPriority r4, Runnable r5) {
            FutureTask r6 = new FutureTask(r5, null);
            f.h(new f(r6, r3, "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory", "com.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory#submitOneOff"), "\u200bcom.google.firebase.messaging.threads.PoolableExecutors$DefaultExecutorFactory").start();
            return r6;
        }
    }

    static {
        DefaultExecutorFactory r0 = new DefaultExecutorFactory(null);
        DEFAULT_INSTANCE = r0;
        instance = r0;
    }

    private PoolableExecutors() {
    }

    public static ExecutorFactory factory() {
        return instance;
    }

    static void installExecutorFactory(ExecutorFactory r2) {
        if (instance != DEFAULT_INSTANCE) goto L7;
        instance = r2;
        return;
    L7:
        throw new IllegalStateException("Trying to install an ExecutorFactory twice!");
    }
}
