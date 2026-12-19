package org.apache.commons.lang3.time;

/* JADX INFO: loaded from: classes10.dex */
final enum StopWatch$SplitState extends Enum<StopWatch$SplitState> {
    private static final /* synthetic */ StopWatch$SplitState[] $VALUES = null;
    public static final StopWatch$SplitState SPLIT = null;
    public static final StopWatch$SplitState UNSPLIT = null;

    static {
        StopWatch$SplitState r0 = new StopWatch$SplitState("SPLIT", 0);
        SPLIT = r0;
        StopWatch$SplitState r1 = new StopWatch$SplitState("UNSPLIT", 1);
        UNSPLIT = r1;
        $VALUES = new StopWatch$SplitState[]{r0, r1};
    }

    private StopWatch$SplitState(String r1, int r2) {
        super(r1, r2);
    }

    public static StopWatch$SplitState valueOf(String r1) {
        return (StopWatch$SplitState) Enum.valueOf(StopWatch$SplitState.class, r1);
    }

    public static StopWatch$SplitState[] values() {
        return (StopWatch$SplitState[]) $VALUES.clone();
    }
}
