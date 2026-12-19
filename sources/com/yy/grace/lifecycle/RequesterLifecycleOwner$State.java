package com.yy.grace.lifecycle;

/* JADX INFO: loaded from: classes5.dex */
public final enum RequesterLifecycleOwner$State extends Enum<RequesterLifecycleOwner$State> {
    private static final /* synthetic */ RequesterLifecycleOwner$State[] $VALUES = null;
    public static final RequesterLifecycleOwner$State DESTROYED = null;
    public static final RequesterLifecycleOwner$State INIT = null;
    int state;

    static {
        RequesterLifecycleOwner$State r0 = new RequesterLifecycleOwner$State("INIT", 0, 0);
        INIT = r0;
        RequesterLifecycleOwner$State r1 = new RequesterLifecycleOwner$State("DESTROYED", 1, 1);
        DESTROYED = r1;
        $VALUES = new RequesterLifecycleOwner$State[]{r0, r1};
    }

    private RequesterLifecycleOwner$State(String r1, int r2, int r3) {
        super(r1, r2);
        this.state = r3;
    }

    public static RequesterLifecycleOwner$State valueOf(String r1) {
        return (RequesterLifecycleOwner$State) Enum.valueOf(RequesterLifecycleOwner$State.class, r1);
    }

    public static RequesterLifecycleOwner$State[] values() {
        return (RequesterLifecycleOwner$State[]) $VALUES.clone();
    }
}
