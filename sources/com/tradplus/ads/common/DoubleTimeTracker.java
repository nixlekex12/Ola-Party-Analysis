package com.tradplus.ads.common;

import android.os.SystemClock;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.util.LogUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class DoubleTimeTracker {
    private long interval;
    private final Clock mClock;
    private long startedTimestamp;
    private volatile State state;

    /* JADX INFO: renamed from: com.tradplus.ads.common.DoubleTimeTracker$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public interface Clock {
        long elapsedRealTime();
    }

    private static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State PAUSED = null;
        public static final State STARTED = null;

        private static /* synthetic */ State[] $values() {
            return new State[]{STARTED, PAUSED};
        }

        static {
            STARTED = new State("STARTED", 0);
            PAUSED = new State("PAUSED", 1);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    private static class SystemClockClock implements Clock {
        private SystemClockClock() {
        }

        /* synthetic */ SystemClockClock(AnonymousClass1 r1) {
            this();
        }

        @Override // com.tradplus.ads.common.DoubleTimeTracker.Clock
        public long elapsedRealTime() {
            return SystemClock.elapsedRealtime();
        }
    }

    public DoubleTimeTracker() {
        this(new SystemClockClock(null));
    }

    public DoubleTimeTracker(Clock r1) {
        this.mClock = r1;
        this.state = State.PAUSED;
    }

    private synchronized long computeIntervalDiff() {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.state != State.PAUSED) goto L8;
        monitor-exit(this);
        return 0;
    L8:
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();     // Catch: Throwable -> L18
        if (r0 != null) goto L11;
    L14:
        long r1 = this.mClock.elapsedRealTime() - this.startedTimestamp;
        monitor-exit(this);
        return r1;
    L11:
        if (r0.containsKey("elapsedreal_time") == false) goto L14;
        monitor-exit(this);
        return 0;
    }

    public synchronized double getInterval() {
        monitor-enter(this);
        double r0 = this.interval + computeIntervalDiff();
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void pause() {
        monitor-enter(this);
        State r0 = this.state;     // Catch: Throwable -> L11
        State r1 = State.PAUSED;     // Catch: Throwable -> L11
        if (r0 != r1) goto L8;
        LogUtil.show("DoubleTimeTracker already paused.");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.interval += computeIntervalDiff();     // Catch: Throwable -> L11
        this.startedTimestamp = 0;     // Catch: Throwable -> L11
        this.state = r1;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized void start() {
        monitor-enter(this);
        State r0 = this.state;     // Catch: Throwable -> L16
        State r1 = State.STARTED;     // Catch: Throwable -> L16
        if (r0 != r1) goto L8;
        LogUtil.show("DoubleTimeTracker already started.");     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L8:
        this.state = r1;     // Catch: Throwable -> L16
        HashMap<String, Boolean> r2 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();     // Catch: Throwable -> L16
        if (r2 != null) goto L11;
    L13:
        this.startedTimestamp = this.mClock.elapsedRealTime();     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L11:
        if (r2.containsKey("elapsedreal_time") == false) goto L13;
        this.startedTimestamp = 0;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
