package com.yy.grace.lifecycle;

/* JADX INFO: loaded from: classes5.dex */
public final enum LifecycleOwnerState extends Enum<LifecycleOwnerState> {
    private static final /* synthetic */ LifecycleOwnerState[] $VALUES = null;
    public static final LifecycleOwnerState DESTROYED = null;
    public static final LifecycleOwnerState INIT = null;
    public static final LifecycleOwnerState START = null;
    int state;

    static {
        LifecycleOwnerState r0 = new LifecycleOwnerState("INIT", 0, 0);
        INIT = r0;
        LifecycleOwnerState r1 = new LifecycleOwnerState("START", 1, 1);
        START = r1;
        LifecycleOwnerState r3 = new LifecycleOwnerState("DESTROYED", 2, 2);
        DESTROYED = r3;
        $VALUES = new LifecycleOwnerState[]{r0, r1, r3};
    }

    private LifecycleOwnerState(String r1, int r2, int r3) {
        super(r1, r2);
        this.state = r3;
    }

    public static LifecycleOwnerState valueOf(String r1) {
        return (LifecycleOwnerState) Enum.valueOf(LifecycleOwnerState.class, r1);
    }

    public static LifecycleOwnerState[] values() {
        return (LifecycleOwnerState[]) $VALUES.clone();
    }
}
