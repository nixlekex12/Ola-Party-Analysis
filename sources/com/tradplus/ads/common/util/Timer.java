package com.tradplus.ads.common.util;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class Timer {
    private long mStartTimeNanos;
    private State mState;
    private long mStopTimeNanos;

    private static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State STARTED = null;
        public static final State STOPPED = null;

        private static /* synthetic */ State[] $values() {
            return new State[]{STARTED, STOPPED};
        }

        static {
            STARTED = new State("STARTED", 0);
            STOPPED = new State("STOPPED", 1);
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

    public Timer() {
        this.mState = State.STOPPED;
    }

    public long getTime() {
        if (this.mState != State.STARTED) goto L5;
        long r0 = System.nanoTime();
    L7:
        return TimeUnit.MILLISECONDS.convert(r0 - this.mStartTimeNanos, TimeUnit.NANOSECONDS);
    L5:
        r0 = this.mStopTimeNanos;
        goto L7
    }

    public void start() {
        this.mStartTimeNanos = System.nanoTime();
        this.mState = State.STARTED;
    }

    public void stop() {
        if (this.mState != State.STARTED) goto L7;
        this.mState = State.STOPPED;
        this.mStopTimeNanos = System.nanoTime();
        return;
    L7:
        throw new IllegalStateException("EventTimer was not started.");
    }
}
