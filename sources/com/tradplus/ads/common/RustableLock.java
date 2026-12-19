package com.tradplus.ads.common;

/* JADX INFO: loaded from: classes4.dex */
public class RustableLock {
    private boolean mIsLocked;
    private long mLockExpireMillis;
    private long mLockTime;

    public RustableLock() {
        this.mIsLocked = false;
        this.mLockTime = 0;
        this.mLockExpireMillis = 0;
    }

    public boolean isLocked() {
        return this.mIsLocked;
    }

    public void setLockExpireTime(long r1) {
        monitor-enter(this);
        this.mLockExpireMillis = r1;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean tryLock() {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.mIsLocked == true) goto L9;
        this.mLockTime = System.currentTimeMillis();     // Catch: Throwable -> L18
        this.mIsLocked = true;     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return true;
    L9:
        if (this.mLockExpireMillis <= 0) goto L16;
        if (System.currentTimeMillis() <= (this.mLockTime + this.mLockExpireMillis)) goto L16;
        this.mLockTime = System.currentTimeMillis();     // Catch: Throwable -> L18
        this.mIsLocked = true;     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
        return true;
    L16:
        monitor-exit(this);     // Catch: Throwable -> L18
        return false;
    }

    public void unlock() {
        monitor-enter(this);
        this.mIsLocked = false;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
