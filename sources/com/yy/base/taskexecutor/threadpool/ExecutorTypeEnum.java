package com.yy.base.taskexecutor.threadpool;

/* JADX INFO: loaded from: classes5.dex */
public final enum ExecutorTypeEnum extends Enum<ExecutorTypeEnum> {
    private static final /* synthetic */ ExecutorTypeEnum[] $VALUES = null;
    public static final ExecutorTypeEnum CACHED_EXECUTOR = null;
    public static final ExecutorTypeEnum HIGH_EXECUTOR = null;
    public static final ExecutorTypeEnum LOW_EXECUTOR = null;
    public static final ExecutorTypeEnum LOW_SCHEDULE = null;
    public static final ExecutorTypeEnum NORMAL_EXECUTOR = null;
    public static final ExecutorTypeEnum NORMAL_SCHEDULE = null;
    public static final ExecutorTypeEnum SINGLE_EXECUTOR = null;
    private String type;

    static {
        ExecutorTypeEnum r0 = new ExecutorTypeEnum("SINGLE_EXECUTOR", 0, "SingleTask");
        SINGLE_EXECUTOR = r0;
        ExecutorTypeEnum r1 = new ExecutorTypeEnum("CACHED_EXECUTOR", 1, "CachedTask");
        CACHED_EXECUTOR = r1;
        ExecutorTypeEnum r3 = new ExecutorTypeEnum("LOW_EXECUTOR", 2, "YYLPTask");
        LOW_EXECUTOR = r3;
        ExecutorTypeEnum r5 = new ExecutorTypeEnum("NORMAL_EXECUTOR", 3, "YYBGTask");
        NORMAL_EXECUTOR = r5;
        ExecutorTypeEnum r7 = new ExecutorTypeEnum("HIGH_EXECUTOR", 4, "YYHPTask");
        HIGH_EXECUTOR = r7;
        ExecutorTypeEnum r9 = new ExecutorTypeEnum("NORMAL_SCHEDULE", 5, "YYNorScheduled");
        NORMAL_SCHEDULE = r9;
        ExecutorTypeEnum r11 = new ExecutorTypeEnum("LOW_SCHEDULE", 6, "YYLowScheduled");
        LOW_SCHEDULE = r11;
        $VALUES = new ExecutorTypeEnum[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private ExecutorTypeEnum(String r1, int r2, String r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static boolean exists(String r5) {
        ExecutorTypeEnum[] r0 = values();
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

    public static ExecutorTypeEnum valueOf(String r1) {
        return (ExecutorTypeEnum) Enum.valueOf(ExecutorTypeEnum.class, r1);
    }

    public static ExecutorTypeEnum[] values() {
        return (ExecutorTypeEnum[]) $VALUES.clone();
    }

    public String getType() {
        return this.type;
    }
}
