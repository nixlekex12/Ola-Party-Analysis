package com.google.firebase.iid;

import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class FirebaseIidExecutors {
    private static final Executor DIRECT_EXECUTOR = null;

    static {
        DIRECT_EXECUTOR = FirebaseIidExecutors$$Lambda$0.$instance;
    }

    static Executor directExecutor() {
        return DIRECT_EXECUTOR;
    }

    static ExecutorService newCachedSingleThreadExecutor() {
        return new g(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("firebase-iid-executor"), "\u200bcom.google.firebase.iid.FirebaseIidExecutors", "com.google.firebase.iid.FirebaseIidExecutors#newCachedSingleThreadExecutor");
    }
}
