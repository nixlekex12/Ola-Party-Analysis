package com.yy.base.taskexecutor.threadpool;

/* JADX INFO: loaded from: classes5.dex */
public final enum RejectedExecutionHandlerEnum extends Enum<RejectedExecutionHandlerEnum> {
    private static final /* synthetic */ RejectedExecutionHandlerEnum[] $VALUES = null;
    public static final RejectedExecutionHandlerEnum ABORT_POLICY = null;
    public static final RejectedExecutionHandlerEnum CALLER_RUNS_POLICY = null;
    public static final RejectedExecutionHandlerEnum DISCARD_OLDEST_POLICY = null;
    public static final RejectedExecutionHandlerEnum DISCARD_POLICY = null;
    private String type;

    static {
        RejectedExecutionHandlerEnum r0 = new RejectedExecutionHandlerEnum("CALLER_RUNS_POLICY", 0, "CallerRunsPolicy");
        CALLER_RUNS_POLICY = r0;
        RejectedExecutionHandlerEnum r1 = new RejectedExecutionHandlerEnum("ABORT_POLICY", 1, "AbortPolicy");
        ABORT_POLICY = r1;
        RejectedExecutionHandlerEnum r3 = new RejectedExecutionHandlerEnum("DISCARD_POLICY", 2, "DiscardPolicy");
        DISCARD_POLICY = r3;
        RejectedExecutionHandlerEnum r5 = new RejectedExecutionHandlerEnum("DISCARD_OLDEST_POLICY", 3, "DiscardOldestPolicy");
        DISCARD_OLDEST_POLICY = r5;
        $VALUES = new RejectedExecutionHandlerEnum[]{r0, r1, r3, r5};
    }

    private RejectedExecutionHandlerEnum(String r1, int r2, String r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static boolean exists(String r5) {
        RejectedExecutionHandlerEnum[] r0 = values();
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].getType().equals(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static RejectedExecutionHandlerEnum valueOf(String r1) {
        return (RejectedExecutionHandlerEnum) Enum.valueOf(RejectedExecutionHandlerEnum.class, r1);
    }

    public static RejectedExecutionHandlerEnum[] values() {
        return (RejectedExecutionHandlerEnum[]) $VALUES.clone();
    }

    public String getType() {
        return this.type;
    }
}
