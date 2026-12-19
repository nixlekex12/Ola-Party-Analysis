package org.apache.commons.lang3.time;

/* JADX INFO: loaded from: classes10.dex */
abstract enum StopWatch$State extends Enum<StopWatch$State> {
    private static final /* synthetic */ StopWatch$State[] $VALUES = null;
    public static final StopWatch$State RUNNING = null;
    public static final StopWatch$State STOPPED = null;
    public static final StopWatch$State SUSPENDED = null;
    public static final StopWatch$State UNSTARTED = null;

    static {
        final String r1 = "UNSTARTED";
        final int r2 = 0;
        StopWatch$State r0 = new AnonymousClass1(r1, r2);
        UNSTARTED = r0;
        final String r3 = "RUNNING";
        final int r4 = 1;
        StopWatch$State r5 = new AnonymousClass2(r3, r4);
        RUNNING = r5;
        final String r6 = "STOPPED";
        final int r7 = 2;
        StopWatch$State r8 = new AnonymousClass3(r6, r7);
        STOPPED = r8;
        final String r9 = "SUSPENDED";
        final int r10 = 3;
        StopWatch$State r11 = new AnonymousClass4(r9, r10);
        SUSPENDED = r11;
        $VALUES = new StopWatch$State[]{r0, r5, r8, r11};
    }

    private StopWatch$State(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ StopWatch$State(String r1, int r2, b r3) {
        this(r1, r2);
    }

    public static StopWatch$State valueOf(String r1) {
        return (StopWatch$State) Enum.valueOf(StopWatch$State.class, r1);
    }

    public static StopWatch$State[] values() {
        return (StopWatch$State[]) $VALUES.clone();
    }

    abstract boolean isStarted();

    abstract boolean isStopped();

    abstract boolean isSuspended();
}
