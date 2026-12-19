package com.yy.base.utils.interval;

/* JADX INFO: loaded from: classes5.dex */
public final enum IntervalStatus extends Enum<IntervalStatus> {
    private static final /* synthetic */ IntervalStatus[] $VALUES = null;
    public static final IntervalStatus STATE_ACTIVE = null;
    public static final IntervalStatus STATE_IDLE = null;
    public static final IntervalStatus STATE_PAUSE = null;

    private static final /* synthetic */ IntervalStatus[] $values() {
        return new IntervalStatus[]{STATE_ACTIVE, STATE_IDLE, STATE_PAUSE};
    }

    static {
        STATE_ACTIVE = new IntervalStatus("STATE_ACTIVE", 0);
        STATE_IDLE = new IntervalStatus("STATE_IDLE", 1);
        STATE_PAUSE = new IntervalStatus("STATE_PAUSE", 2);
        $VALUES = $values();
    }

    private IntervalStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static IntervalStatus valueOf(String r1) {
        return (IntervalStatus) Enum.valueOf(IntervalStatus.class, r1);
    }

    public static IntervalStatus[] values() {
        return (IntervalStatus[]) $VALUES.clone();
    }
}
