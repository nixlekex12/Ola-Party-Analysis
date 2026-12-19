package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.firebase.messaging.threads.PoolableExecutors;
import com.google.firebase.messaging.threads.ThreadPriority;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class FcmExecutors {
    private FcmExecutors() {
    }

    @SuppressLint({"ThreadPoolCreation"})
    private static Executor newCachedSingleThreadExecutor(String r11) {
        return new com.yy.base.taskexecutor.hook.g(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory(r11), "\u200bcom.google.firebase.messaging.FcmExecutors", "com.google.firebase.messaging.FcmExecutors#newCachedSingleThreadExecutor");
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService newFileExecutor() {
        return com.yy.base.taskexecutor.hook.a.i(new NamedThreadFactory("Firebase-Messaging-File"), "\u200bcom.google.firebase.messaging.FcmExecutors", "com.google.firebase.messaging.FcmExecutors#newFileExecutor");
    }

    static Executor newFileIOExecutor() {
        return newCachedSingleThreadExecutor("Firebase-Messaging-File-Io");
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ScheduledExecutorService newInitExecutor() {
        return new com.yy.base.taskexecutor.hook.c(1, new NamedThreadFactory("Firebase-Messaging-Init"), "\u200bcom.google.firebase.messaging.FcmExecutors", "com.google.firebase.messaging.FcmExecutors#newInitExecutor");
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService newIntentHandleExecutor() {
        return PoolableExecutors.factory().newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-Intent-Handle"), ThreadPriority.HIGH_SPEED);
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService newNetworkIOExecutor() {
        return com.yy.base.taskexecutor.hook.a.i(new NamedThreadFactory("Firebase-Messaging-Network-Io"), "\u200bcom.google.firebase.messaging.FcmExecutors", "com.google.firebase.messaging.FcmExecutors#newNetworkIOExecutor");
    }

    static Executor newRpcTasksExecutor() {
        return newCachedSingleThreadExecutor("Firebase-Messaging-Rpc-Task");
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ExecutorService newTaskExecutor() {
        return com.yy.base.taskexecutor.hook.a.i(new NamedThreadFactory("Firebase-Messaging-Task"), "\u200bcom.google.firebase.messaging.FcmExecutors", "com.google.firebase.messaging.FcmExecutors#newTaskExecutor");
    }

    @SuppressLint({"ThreadPoolCreation"})
    static ScheduledExecutorService newTopicsSyncExecutor() {
        return new com.yy.base.taskexecutor.hook.c(1, new NamedThreadFactory("Firebase-Messaging-Topics-Io"), "\u200bcom.google.firebase.messaging.FcmExecutors", "com.google.firebase.messaging.FcmExecutors#newTopicsSyncExecutor");
    }
}
