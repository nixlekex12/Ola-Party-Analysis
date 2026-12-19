package com.duowan.sword.plugin.monitor.base.oom;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum TraceStatus extends Enum<TraceStatus> {
    private static final /* synthetic */ TraceStatus[] $VALUES = null;
    public static final TraceStatus HIT = null;
    public static final TraceStatus NONE = null;
    public static final TraceStatus RECOVER = null;

    private static final /* synthetic */ TraceStatus[] $values() {
        return new TraceStatus[]{NONE, HIT, RECOVER};
    }

    static {
        NONE = new TraceStatus("NONE", 0);
        HIT = new TraceStatus("HIT", 1);
        RECOVER = new TraceStatus("RECOVER", 2);
        $VALUES = $values();
    }

    private TraceStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static TraceStatus valueOf(String r1) {
        return (TraceStatus) Enum.valueOf(TraceStatus.class, r1);
    }

    public static TraceStatus[] values() {
        return (TraceStatus[]) $VALUES.clone();
    }
}
