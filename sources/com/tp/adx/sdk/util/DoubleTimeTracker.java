package com.tp.adx.sdk.util;

import android.os.SystemClock;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class DoubleTimeTracker {
    public volatile int a;
    public long b;
    public long c;
    public final Clock d;

    public interface Clock {
        long elapsedRealTime();
    }

    public static /* synthetic */ class a {
    }

    public static class b implements Clock {
        public b() {
        }

        public /* synthetic */ b(a r1) {
            this();
        }

        @Override // com.tp.adx.sdk.util.DoubleTimeTracker.Clock
        public long elapsedRealTime() {
            return SystemClock.elapsedRealtime();
        }
    }

    public DoubleTimeTracker() {
        this(new b(null));
    }

    public DoubleTimeTracker(Clock r1) {
        this.d = r1;
        this.a = 2;
    }

    public final synchronized long a() {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.a != 2) goto L8;
        monitor-exit(this);
        return 0;
    L8:
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();     // Catch: Throwable -> L18
        if (r0 != null) goto L11;
    L14:
        long r1 = this.d.elapsedRealTime() - this.b;
        monitor-exit(this);
        return r1;
    L11:
        if (r0.containsKey("elapsedreal_time") == false) goto L14;
        monitor-exit(this);
        return 0;
    }

    public synchronized double getInterval() {
        monitor-enter(this);
        double r0 = a() + this.c;
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void pause() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.a != 2) goto L8;
        InnerLog.d("DoubleTimeTracker already paused.");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        long r2 = this.c;     // Catch: Throwable -> L11
        this.c = a() + r2;     // Catch: Throwable -> L11
        this.b = 0;     // Catch: Throwable -> L11
        this.a = 2;     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public synchronized void start() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.a != 1) goto L8;
        InnerLog.d("DoubleTimeTracker already started.");     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L8:
        this.a = 1;     // Catch: Throwable -> L16
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();     // Catch: Throwable -> L16
        if (r0 != null) goto L11;
    L13:
        this.b = this.d.elapsedRealTime();     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L11:
        if (r0.containsKey("elapsedreal_time") == false) goto L13;
        this.b = 0;     // Catch: Throwable -> L16
        goto L14
    }
}
