package com.google.firebase.installations.remote;

import androidx.annotation.GuardedBy;
import com.google.firebase.installations.Utils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class RequestLimiter {
    private static final long MAXIMUM_BACKOFF_DURATION_FOR_CONFIGURATION_ERRORS = 0;
    private static final long MAXIMUM_BACKOFF_DURATION_FOR_SERVER_ERRORS = 0;

    @GuardedBy
    private int attemptCount;

    @GuardedBy
    private long nextRequestTime;
    private final Utils utils;

    static {
        MAXIMUM_BACKOFF_DURATION_FOR_CONFIGURATION_ERRORS = TimeUnit.HOURS.toMillis(24);
        MAXIMUM_BACKOFF_DURATION_FOR_SERVER_ERRORS = TimeUnit.MINUTES.toMillis(30);
    }

    RequestLimiter() {
        this.utils = Utils.getInstance();
    }

    RequestLimiter(Utils r1) {
        this.utils = r1;
    }

    private synchronized long getBackoffDuration(int r5) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (isRetryableError(r5) == true) goto L10;
        long r0 = MAXIMUM_BACKOFF_DURATION_FOR_CONFIGURATION_ERRORS;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r0;
    L10:
        long r1 = (long) Math.min(Math.pow(2.0d, this.attemptCount) + this.utils.getRandomDelayForSyncPrevention(), MAXIMUM_BACKOFF_DURATION_FOR_SERVER_ERRORS);
        monitor-exit(this);
        return r1;
    }

    private static boolean isRetryableError(int r1) {
        if (r1 != 429) goto L5;
    L10:
        return true;
    L5:
        if (r1 >= 500) goto L7;
    L9:
        return false;
    L7:
        if (r1 >= 600) goto L9;
        goto L9
    }

    private static boolean isSuccessfulOrRequiresNewFidCreation(int r1) {
        if (r1 < 200) goto L7;
        if (r1 >= 300) goto L7;
    L12:
        return true;
    L7:
        if (r1 == 401) goto L12;
        if (r1 == 404) goto L12;
        return false;
    }

    private synchronized void resetBackoffStrategy() {
        monitor-enter(this);
        this.attemptCount = 0;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isRequestAllowed() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.attemptCount == 0) goto L10;
        if (this.utils.currentTimeInMillis() > this.nextRequestTime) goto L10;
        boolean r0 = false;
    L11:
        monitor-exit(this);
        return r0;
    L10:
        r0 = true;
        goto L11
    }

    public synchronized void setNextRequestTime(int r5) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (isSuccessfulOrRequiresNewFidCreation(r5) == false) goto L8;
        resetBackoffStrategy();     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.attemptCount++;     // Catch: Throwable -> L11
        this.nextRequestTime = this.utils.currentTimeInMillis() + getBackoffDuration(r5);     // Catch: Throwable -> L11
        monitor-exit(this);
    }
}
