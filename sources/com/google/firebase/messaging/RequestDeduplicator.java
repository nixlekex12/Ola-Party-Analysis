package com.google.firebase.messaging;

import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class RequestDeduplicator {
    private final Executor executor;

    @GuardedBy
    private final Map<String, Task<String>> getTokenRequests;

    interface GetTokenRequest {
        Task<String> start();
    }

    RequestDeduplicator(Executor r2) {
        this.getTokenRequests = new androidx.collection.a();
        this.executor = r2;
    }

    public static /* synthetic */ Task a(RequestDeduplicator r0, String r1, Task r2) {
        return r0.lambda$getOrStartGetTokenRequest$0(r1, r2);
    }

    private /* synthetic */ Task lambda$getOrStartGetTokenRequest$0(String r2, Task r3) throws Exception {
        monitor-enter(this);
        this.getTokenRequests.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized Task<String> getOrStartGetTokenRequest(final String r3, GetTokenRequest r4) {
        monitor-enter(this);
        Task<String> r0 = this.getTokenRequests.get(r3);     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L8:
        Log.isLoggable("FirebaseMessaging", 3);     // Catch: Throwable -> L11
        Task r5 = r4.start().continueWithTask(this.executor, new z(this, r3));     // Catch: Throwable -> L11
        this.getTokenRequests.put(r3, (Task<String>) r5);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L11:
        th = move-exception;
        throw th;
    }
}
