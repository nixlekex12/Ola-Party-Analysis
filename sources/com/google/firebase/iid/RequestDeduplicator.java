package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import androidx.collection.a;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
class RequestDeduplicator {
    private final Executor executor;

    @GuardedBy
    private final Map<Pair<String, String>, Task<InstanceIdResult>> getTokenRequests;

    interface GetTokenRequest {
        Task<InstanceIdResult> start();
    }

    RequestDeduplicator(Executor r2) {
        this.getTokenRequests = new a();
        this.executor = r2;
    }

    synchronized Task<InstanceIdResult> getOrStartGetTokenRequest(String r2, String r3, GetTokenRequest r4) {
        monitor-enter(this);
        final Pair<String, String> r0 = new Pair(r2, r3);     // Catch: Throwable -> L16
        Task<InstanceIdResult> r5 = this.getTokenRequests.get(r0);     // Catch: Throwable -> L16
        if (r5 == null) goto L11;
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L8;
        new StringBuilder(String.valueOf(r0).length() + 29);     // Catch: Throwable -> L16
    L8:
        monitor-exit(this);
        return r5;
    L11:
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L13;
        new StringBuilder(String.valueOf(r0).length() + 24);     // Catch: Throwable -> L16
    L13:
        Task r6 = r4.start().continueWithTask(this.executor, new RequestDeduplicator$$Lambda$0(this, r0));     // Catch: Throwable -> L16
        this.getTokenRequests.put(r0, (Task<InstanceIdResult>) r6);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r6;
    L16:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ Task lambda$getOrStartGetTokenRequest$0$RequestDeduplicator(Pair r2, Task r3) throws Exception {
        monitor-enter(this);
        this.getTokenRequests.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
