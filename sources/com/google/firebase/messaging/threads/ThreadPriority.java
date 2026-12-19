package com.google.firebase.messaging.threads;

/* JADX INFO: loaded from: classes2.dex */
public final enum ThreadPriority extends Enum<ThreadPriority> {
    private static final /* synthetic */ ThreadPriority[] $VALUES = null;
    public static final ThreadPriority HIGH_SPEED = null;
    public static final ThreadPriority LOW_POWER = null;

    static {
        ThreadPriority r0 = new ThreadPriority("LOW_POWER", 0);
        LOW_POWER = r0;
        ThreadPriority r1 = new ThreadPriority("HIGH_SPEED", 1);
        HIGH_SPEED = r1;
        $VALUES = new ThreadPriority[]{r0, r1};
    }

    private ThreadPriority(String r1, int r2) {
        super(r1, r2);
    }

    public static ThreadPriority valueOf(String r1) {
        return (ThreadPriority) Enum.valueOf(ThreadPriority.class, r1);
    }

    public static ThreadPriority[] values() {
        return (ThreadPriority[]) $VALUES.clone();
    }
}
