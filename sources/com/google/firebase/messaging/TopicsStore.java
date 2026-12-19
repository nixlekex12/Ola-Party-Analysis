package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class TopicsStore {

    @GuardedBy
    private static WeakReference<TopicsStore> topicsStoreWeakReference;
    private final SharedPreferences sharedPreferences;
    private final Executor syncExecutor;
    private SharedPreferencesQueue topicOperationsQueue;

    private TopicsStore(SharedPreferences r1, Executor r2) {
        this.syncExecutor = r2;
        this.sharedPreferences = r1;
    }

    @VisibleForTesting
    static synchronized void clearCaches() {
        monitor-enter(TopicsStore.class);
        WeakReference<TopicsStore> r1 = topicsStoreWeakReference;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.clear();     // Catch: Throwable -> L9
    L7:
        monitor-exit(TopicsStore.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    public static synchronized TopicsStore getInstance(Context r3, Executor r4) {
        monitor-enter(TopicsStore.class);
        TopicsStore r1 = null;
        WeakReference<TopicsStore> r2 = topicsStoreWeakReference;     // Catch: Throwable -> L12
        if (r2 == null) goto L8;
        r1 = r2.get();     // Catch: Throwable -> L12
    L8:
        if (r1 != null) goto L10;
        r1 = new TopicsStore(r3.getSharedPreferences("com.google.android.gms.appid", 0), r4);     // Catch: Throwable -> L12
        r1.initStore();     // Catch: Throwable -> L12
        topicsStoreWeakReference = new WeakReference(r1);     // Catch: Throwable -> L12
    L10:
        monitor-exit(TopicsStore.class);
        return r1;
    L12:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    private synchronized void initStore() {
        monitor-enter(this);
        this.topicOperationsQueue = SharedPreferencesQueue.createInstance(this.sharedPreferences, "topic_operation_queue", ",", this.syncExecutor);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean addTopicOperation(TopicOperation r2) {
        monitor-enter(this);
        boolean r3 = this.topicOperationsQueue.add(r2.serialize());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void clearTopicOperations() {
        monitor-enter(this);
        this.topicOperationsQueue.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    synchronized TopicOperation getNextTopicOperation() {
        monitor-enter(this);
        TopicOperation r0 = TopicOperation.from(this.topicOperationsQueue.peek());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    synchronized List<TopicOperation> getOperations() {
        monitor-enter(this);
        List<String> r0 = this.topicOperationsQueue.toList();     // Catch: Throwable -> L10
        ArrayList r1 = new ArrayList(r0.size());     // Catch: Throwable -> L10
        Iterator<String> r2 = r0.iterator();     // Catch: Throwable -> L10
    L5:
        if (r2.hasNext() == false) goto L8;
        r1.add(TopicOperation.from(r2.next()));     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    @Nullable
    synchronized TopicOperation pollTopicOperation() {
        monitor-enter(this);
        TopicOperation r0 = TopicOperation.from(this.topicOperationsQueue.remove());     // Catch: Throwable -> L6 NoSuchElementException -> L8
        monitor-exit(this);
        return r0;
    L8:
        Log.e("FirebaseMessaging", "Polling operation queue failed");     // Catch: Throwable -> L6
        return null;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean removeTopicOperation(TopicOperation r2) {
        monitor-enter(this);
        boolean r3 = this.topicOperationsQueue.remove(r2.serialize());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
