package com.google.firebase.remoteconfig.internal;

import androidx.annotation.AnyThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
@AnyThread
public class ConfigCacheClient {
    private static final Executor DIRECT_EXECUTOR = null;

    @GuardedBy
    private static final Map<String, ConfigCacheClient> clientInstances = null;

    @Nullable
    @GuardedBy
    private Task<ConfigContainer> cachedContainerTask;
    private final ExecutorService executorService;
    private final ConfigStorageClient storageClient;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.ConfigCacheClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class AwaitListener<TResult> implements OnSuccessListener<TResult>, OnFailureListener, OnCanceledListener {
        private final CountDownLatch latch;

        private AwaitListener() {
            this.latch = new CountDownLatch(1);
        }

        /* synthetic */ AwaitListener(AnonymousClass1 r1) {
            this();
        }

        public void await() throws InterruptedException {
            this.latch.await();
        }

        public boolean await(long r2, TimeUnit r4) throws InterruptedException {
            return this.latch.await(r2, r4);
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        public void onCanceled() {
            this.latch.countDown();
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(@NonNull Exception r1) {
            this.latch.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(TResult r1) {
            this.latch.countDown();
        }
    }

    static {
        clientInstances = new HashMap();
        DIRECT_EXECUTOR = new androidx.privacysandbox.ads.adservices.adid.c();
    }

    private ConfigCacheClient(ExecutorService r1, ConfigStorageClient r2) {
        this.executorService = r1;
        this.storageClient = r2;
    }

    public static /* synthetic */ Void a(ConfigCacheClient r0, ConfigContainer r1) {
        return r0.lambda$put$0(r1);
    }

    private static <TResult> TResult await(Task<TResult> r2, long r3, TimeUnit r5) throws ExecutionException, InterruptedException, TimeoutException {
        AwaitListener r0 = new AwaitListener(null);
        Executor r1 = DIRECT_EXECUTOR;
        r2.addOnSuccessListener(r1, r0);
        r2.addOnFailureListener(r1, r0);
        r2.addOnCanceledListener(r1, r0);
        if (r0.await(r3, r5) == false) goto L11;
        if (r2.isSuccessful() == false) goto L9;
        return r2.getResult();
    L9:
        throw new ExecutionException(r2.getException());
    L11:
        throw new TimeoutException("Task await timed out.");
    }

    public static /* synthetic */ Task b(ConfigCacheClient r0, boolean r1, ConfigContainer r2, Void r3) {
        return r0.lambda$put$1(r1, r2, r3);
    }

    @VisibleForTesting
    public static synchronized void clearInstancesForTest() {
        monitor-enter(ConfigCacheClient.class);
        clientInstances.clear();     // Catch: Throwable -> L7
        monitor-exit(ConfigCacheClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized ConfigCacheClient getInstance(ExecutorService r4, ConfigStorageClient r5) {
        monitor-enter(ConfigCacheClient.class);
        String r1 = r5.getFileName();     // Catch: Throwable -> L10
        Map<String, ConfigCacheClient> r2 = clientInstances;     // Catch: Throwable -> L10
        if (r2.containsKey(r1) == true) goto L7;
        r2.put(r1, new ConfigCacheClient(r4, r5));     // Catch: Throwable -> L10
    L7:
        ConfigCacheClient r6 = r2.get(r1);     // Catch: Throwable -> L10
        monitor-exit(ConfigCacheClient.class);
        return r6;
    L10:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ Void lambda$put$0(ConfigContainer r2) throws Exception {
        return this.storageClient.write(r2);
    }

    private /* synthetic */ Task lambda$put$1(boolean r1, ConfigContainer r2, Void r3) throws Exception {
        if (r1 == false) goto L5;
        updateInMemoryConfigContainer(r2);
    L5:
        return Tasks.forResult(r2);
    }

    private synchronized void updateInMemoryConfigContainer(ConfigContainer r1) {
        monitor-enter(this);
        this.cachedContainerTask = Tasks.forResult(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void clear() {
        monitor-enter(this);
        this.cachedContainerTask = Tasks.forResult(null);     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        this.storageClient.clear();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized Task<ConfigContainer> get() {
        monitor-enter(this);
        Task<ConfigContainer> r0 = this.cachedContainerTask;     // Catch: Throwable -> L13
        if (r0 != null) goto L6;
    L9:
        ExecutorService r1 = this.executorService;     // Catch: Throwable -> L13
        final ConfigStorageClient r2 = this.storageClient;     // Catch: Throwable -> L13
        Objects.requireNonNull(r2);     // Catch: Throwable -> L13
        this.cachedContainerTask = Tasks.call(r1, new a(r2));     // Catch: Throwable -> L13
    L10:
        Task<ConfigContainer> r3 = this.cachedContainerTask;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r3;
    L6:
        if (r0.isComplete() == false) goto L10;
        if (this.cachedContainerTask.isSuccessful() == true) goto L10;
    L13:
        th = move-exception;
        throw th;
    }

    @Nullable
    public ConfigContainer getBlocking() {
        return getBlocking(5);
    }

    @Nullable
    @VisibleForTesting
    ConfigContainer getBlocking(long r3) {
        monitor-enter(this);
        Task<ConfigContainer> r0 = this.cachedContainerTask;     // Catch: Throwable -> L15
        if (r0 != null) goto L6;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L15
        return (ConfigContainer) await(get(), r3, TimeUnit.SECONDS);
    L13:
        return null;
    L6:
        if (r0.isSuccessful() == false) goto L10;
        ConfigContainer r4 = this.cachedContainerTask.getResult();     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return r4;
    L15:
        th = move-exception;
        throw th;
    }

    @Nullable
    @VisibleForTesting
    synchronized Task<ConfigContainer> getCachedContainerTask() {
        monitor-enter(this);
        Task<ConfigContainer> r0 = this.cachedContainerTask;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public Task<ConfigContainer> put(ConfigContainer r2) {
        return put(r2, true);
    }

    public Task<ConfigContainer> put(final ConfigContainer r4, final boolean r5) {
        return Tasks.call(this.executorService, new b(this, r4)).onSuccessTask(this.executorService, new c(this, r5, r4));
    }
}
