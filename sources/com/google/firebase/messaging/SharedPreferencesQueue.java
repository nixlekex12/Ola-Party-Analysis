package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class SharedPreferencesQueue {

    @GuardedBy
    private boolean bulkOperation;

    @GuardedBy
    @VisibleForTesting
    final ArrayDeque<String> internalQueue;
    private final String itemSeparator;
    private final String queueName;
    private final SharedPreferences sharedPreferences;
    private final Executor syncExecutor;

    private SharedPreferencesQueue(SharedPreferences r2, String r3, String r4, Executor r5) {
        this.internalQueue = new ArrayDeque();
        this.bulkOperation = false;
        this.sharedPreferences = r2;
        this.queueName = r3;
        this.itemSeparator = r4;
        this.syncExecutor = r5;
    }

    public static /* synthetic */ void a(SharedPreferencesQueue r0) {
        r0.syncState();
    }

    @GuardedBy
    private String checkAndSyncState(String r2) {
        if (r2 == null) goto L4;
        boolean r0 = true;
    L5:
        checkAndSyncState(r0);
        return r2;
    L4:
        r0 = false;
        goto L5
    }

    @GuardedBy
    private boolean checkAndSyncState(boolean r2) {
        if (r2 == true) goto L4;
    L6:
        return r2;
    L4:
        if (this.bulkOperation == true) goto L6;
        syncStateAsync();
        goto L6
    }

    @WorkerThread
    static SharedPreferencesQueue createInstance(SharedPreferences r1, String r2, String r3, Executor r4) {
        SharedPreferencesQueue r0 = new SharedPreferencesQueue(r1, r2, r3, r4);
        r0.initQueue();
        return r0;
    }

    @WorkerThread
    private void initQueue() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        this.internalQueue.clear();     // Catch: Throwable -> L22
        String r1 = this.sharedPreferences.getString(this.queueName, "");     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r1) == false) goto L7;
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L7:
        if (r1.contains(this.itemSeparator) == false) goto L20;
        String[] r2 = r1.split(this.itemSeparator, -1);     // Catch: Throwable -> L22
        if (r2.length != 0) goto L12;
        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");     // Catch: Throwable -> L22
    L12:
        int r3 = r2.length;     // Catch: Throwable -> L22
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L18;
        String r5 = r2[r4];     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r5) == true) goto L17;
        this.internalQueue.add(r5);     // Catch: Throwable -> L22
    L17:
        r4 = r4 + 1;     // Catch: Throwable -> L22
        goto L13
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    private void syncState() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        this.sharedPreferences.edit().putString(this.queueName, serialize()).commit();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void syncStateAsync() {
        this.syncExecutor.execute(new a0(this));
    }

    public boolean add(@NonNull String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (r3.contains(this.itemSeparator) == true) goto L19;
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        boolean r4 = checkAndSyncState(this.internalQueue.add(r3));     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r4;
    L12:
        th = move-exception;
        throw th;
    L19:
        return false;
    }

    @GuardedBy
    public void beginTransaction() {
        this.bulkOperation = true;
    }

    @VisibleForTesting
    void beginTransactionSync() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        beginTransaction();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void clear() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        this.internalQueue.clear();     // Catch: Throwable -> L7
        checkAndSyncState(true);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @GuardedBy
    public void commitTransaction() {
        this.bulkOperation = false;
        syncStateAsync();
    }

    @VisibleForTesting
    void commitTransactionSync() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        commitTransaction();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public String peek() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        String r1 = this.internalQueue.peek();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public String remove() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        String r1 = checkAndSyncState(this.internalQueue.remove());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean remove(@Nullable Object r3) {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        boolean r4 = checkAndSyncState(this.internalQueue.remove(r3));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @GuardedBy
    public String serialize() {
        StringBuilder r0 = new StringBuilder();
        Iterator<String> r1 = this.internalQueue.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0.append(r1.next());
        r0.append(this.itemSeparator);
        goto L4
    L7:
        return r0.toString();
    }

    @VisibleForTesting
    public String serializeSync() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        String r1 = serialize();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public int size() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        int r1 = this.internalQueue.size();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    public List<String> toList() {
        ArrayDeque<String> r0 = this.internalQueue;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.internalQueue);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
