package com.yy.hiyo.virtualmetaboltbase;

/* JADX INFO: loaded from: classes9.dex */
public final enum TraceMode extends Enum<TraceMode> {
    private static final /* synthetic */ TraceMode[] $VALUES = null;
    public static final TraceMode TRACE_MODE_AUDIO = null;
    public static final TraceMode TRACE_MODE_VIDEO = null;

    private static final /* synthetic */ TraceMode[] $values() {
        return new TraceMode[]{TRACE_MODE_AUDIO, TRACE_MODE_VIDEO};
    }

    static {
        TRACE_MODE_AUDIO = new TraceMode("TRACE_MODE_AUDIO", 0);
        TRACE_MODE_VIDEO = new TraceMode("TRACE_MODE_VIDEO", 1);
        $VALUES = $values();
    }

    private TraceMode(String r1, int r2) {
        super(r1, r2);
    }

    public static TraceMode valueOf(String r1) {
        return (TraceMode) Enum.valueOf(TraceMode.class, r1);
    }

    public static TraceMode[] values() {
        return (TraceMode[]) $VALUES.clone();
    }
}
