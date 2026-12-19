package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
class TopicsSubscriber {
    private static final long MAX_DELAY_SEC = 0;
    private final Context context;
    private final FirebaseMessaging firebaseMessaging;
    private final Metadata metadata;

    @GuardedBy
    private final Map<String, ArrayDeque<TaskCompletionSource<Void>>> pendingOperations;
    private final GmsRpc rpc;
    private final TopicsStore store;
    private final ScheduledExecutorService syncExecutor;

    @GuardedBy
    private boolean syncScheduledOrRunning;

    static {
        MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    }

    private TopicsSubscriber(FirebaseMessaging r2, Metadata r3, TopicsStore r4, GmsRpc r5, Context r6, @NonNull ScheduledExecutorService r7) {
        this.pendingOperations = new androidx.collection.a();
        this.syncScheduledOrRunning = false;
        this.firebaseMessaging = r2;
        this.metadata = r3;
        this.store = r4;
        this.rpc = r5;
        this.context = r6;
        this.syncExecutor = r7;
    }

    public static /* synthetic */ TopicsSubscriber a(Context r0, ScheduledExecutorService r1, FirebaseMessaging r2, Metadata r3, GmsRpc r4) {
        return lambda$createInstance$0(r0, r1, r2, r3, r4);
    }

    private void addToPendingOperations(TopicOperation r4, TaskCompletionSource<Void> r5) {
        Map<String, ArrayDeque<TaskCompletionSource<Void>>> r0 = this.pendingOperations;
        monitor-enter(r0);
        String r6 = r4.serialize();     // Catch: Throwable -> L11
        if (this.pendingOperations.containsKey(r6) == false) goto L7;
        ArrayDeque<TaskCompletionSource<Void>> r7 = this.pendingOperations.get(r6);     // Catch: Throwable -> L11
    L8:
        r7.add(r5);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        ArrayDeque<TaskCompletionSource<Void>> r1 = new ArrayDeque();     // Catch: Throwable -> L11
        this.pendingOperations.put(r6, r1);     // Catch: Throwable -> L11
        r7 = r1;
    L11:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    private static <T> void awaitTask(Task<T> r3) throws IOException {
        Tasks.await(r3, 30, TimeUnit.SECONDS);     // Catch: TimeoutException -> L5 InterruptedException -> L7 ExecutionException -> L10
        return;
    L7:
        e = e;
    L9:
        throw new IOException("SERVICE_NOT_AVAILABLE", e);
    L10:
        e = move-exception;
        Throwable r0 = e.getCause();
        if ((r0 instanceof IOException) == true) goto L20;
        if ((r0 instanceof RuntimeException) == false) goto L18;
        throw ((RuntimeException) r0);
    L18:
        throw new IOException(e);
    L20:
        throw ((IOException) r0);
    L5:
        e = e;
        goto L9
    }

    @WorkerThread
    private void blockingSubscribeToTopic(String r3) throws IOException {
        awaitTask(this.rpc.subscribeToTopic(this.firebaseMessaging.blockingGetToken(), r3));
    }

    @WorkerThread
    private void blockingUnsubscribeFromTopic(String r3) throws IOException {
        awaitTask(this.rpc.unsubscribeFromTopic(this.firebaseMessaging.blockingGetToken(), r3));
    }

    @VisibleForTesting
    static Task<TopicsSubscriber> createInstance(final FirebaseMessaging r7, final Metadata r8, final GmsRpc r9, final Context r10, @NonNull final ScheduledExecutorService r11) {
        return Tasks.call(r11, new b0(r10, r11, r7, r8, r9));
    }

    static boolean isDebugLogEnabled() {
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L5;
    L10:
        return true;
    L5:
        if (Build.VERSION.SDK_INT == 23) goto L7;
    L9:
        return false;
    L7:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L9;
        goto L9
    }

    private static /* synthetic */ TopicsSubscriber lambda$createInstance$0(Context r8, ScheduledExecutorService r9, FirebaseMessaging r10, Metadata r11, GmsRpc r12) throws Exception {
        return new TopicsSubscriber(r10, r11, TopicsStore.getInstance(r8, r9), r12, r8, r9);
    }

    private void markCompletePendingOperation(TopicOperation r5) {
        Map<String, ArrayDeque<TaskCompletionSource<Void>>> r0 = this.pendingOperations;
        monitor-enter(r0);
        String r6 = r5.serialize();     // Catch: Throwable -> L16
        if (this.pendingOperations.containsKey(r6) == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L8:
        ArrayDeque<TaskCompletionSource<Void>> r1 = this.pendingOperations.get(r6);     // Catch: Throwable -> L16
        TaskCompletionSource<Void> r2 = r1.poll();     // Catch: Throwable -> L16
        if (r2 == null) goto L12;
        r2.setResult(null);     // Catch: Throwable -> L16
    L12:
        if (r1.isEmpty() == false) goto L14;
        this.pendingOperations.remove(r6);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private void startSync() {
        if (isSyncScheduledOrRunning() == true) goto L6;
        syncWithDelaySecondsInternal(0);
        return;
    }

    @VisibleForTesting
    TopicsStore getStore() {
        return this.store;
    }

    boolean hasPendingOperation() {
        if (this.store.getNextTopicOperation() == null) goto L5;
        return true;
    L5:
        return false;
    }

    synchronized boolean isSyncScheduledOrRunning() {
        monitor-enter(this);
        boolean r0 = this.syncScheduledOrRunning;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    boolean performTopicOperation(TopicOperation r7) throws IOException {
        String r1 = r7.getOperation();     // Catch: IOException -> L21
        byte r2 = -1;
        int r3 = r1.hashCode();     // Catch: IOException -> L21
        if (r3 == 83) goto L12;
        if (r3 == 85) goto L9;
    L14:
        if (r2 == 0) goto L18;
        if (r2 == 1) goto L17;
    L16:
        isDebugLogEnabled();     // Catch: IOException -> L21
        return true;
    L17:
        blockingUnsubscribeFromTopic(r7.getTopic());     // Catch: IOException -> L21
        goto L16
    L18:
        blockingSubscribeToTopic(r7.getTopic());     // Catch: IOException -> L21
        goto L16
    L9:
        if (r1.equals("U") == false) goto L14;
        r2 = 1;
        goto L14
    L12:
        if (r1.equals("S") == false) goto L14;
        r2 = 0;
    L21:
        e = move-exception;
        if ("SERVICE_NOT_AVAILABLE".equals(e.getMessage()) == false) goto L25;
    L33:
        String r8 = "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.";
    L30:
        Log.e("FirebaseMessaging", r8);
        return false;
    L25:
        if ("INTERNAL_SERVER_ERROR".equals(e.getMessage()) == true) goto L33;
        if (e.getMessage() != null) goto L32;
        r8 = "Topic operation failed without exception message. Will retry Topic operation.";
        goto L30
    L32:
        throw e;
    }

    void scheduleSyncTaskWithDelaySeconds(Runnable r3, long r4) {
        this.syncExecutor.schedule(r3, r4, TimeUnit.SECONDS);
    }

    @VisibleForTesting
    Task<Void> scheduleTopicOperation(TopicOperation r2) {
        this.store.addTopicOperation(r2);
        TaskCompletionSource<Void> r0 = new TaskCompletionSource();
        addToPendingOperations(r2, r0);
        return r0.getTask();
    }

    synchronized void setSyncScheduledOrRunning(boolean r1) {
        monitor-enter(this);
        this.syncScheduledOrRunning = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    void startTopicsSyncIfNecessary() {
        if (hasPendingOperation() == false) goto L6;
        startSync();
        return;
    }

    Task<Void> subscribeToTopic(String r1) {
        Task<Void> r2 = scheduleTopicOperation(TopicOperation.subscribe(r1));
        startTopicsSyncIfNecessary();
        return r2;
    }

    @WorkerThread
    boolean syncTopics() throws IOException {
    L2:
        monitor-enter(this);
        TopicOperation r0 = this.store.getNextTopicOperation();     // Catch: Throwable -> L14
        if (r0 == null) goto L5;
        monitor-exit(this);     // Catch: Throwable -> L14
        if (performTopicOperation(r0) == false) goto L11;
        this.store.removeTopicOperation(r0);
        markCompletePendingOperation(r0);
        goto L2
    L11:
        return false;
    L5:
        isDebugLogEnabled();     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return true;
    L14:
        th = move-exception;
        throw th;
    }

    void syncWithDelaySecondsInternal(long r11) {
        long r8 = Math.min(Math.max(30, 2 * r11), MAX_DELAY_SEC);
        scheduleSyncTaskWithDelaySeconds(new TopicsSyncTask(this, this.context, this.metadata, r8), r11);
        setSyncScheduledOrRunning(true);
    }

    Task<Void> unsubscribeFromTopic(String r1) {
        Task<Void> r2 = scheduleTopicOperation(TopicOperation.unsubscribe(r1));
        startTopicsSyncIfNecessary();
        return r2;
    }
}
