package com.yy.hiyo.login.bean;

/* JADX INFO: loaded from: classes8.dex */
public final enum BindStatus extends Enum<BindStatus> {
    private static final /* synthetic */ BindStatus[] $VALUES = null;
    public static final BindStatus PROCESSING = null;
    public static final BindStatus REJECTED = null;
    public static final BindStatus SUCCESS = null;

    private static final /* synthetic */ BindStatus[] $values() {
        return new BindStatus[]{SUCCESS, PROCESSING, REJECTED};
    }

    static {
        SUCCESS = new BindStatus("SUCCESS", 0);
        PROCESSING = new BindStatus("PROCESSING", 1);
        REJECTED = new BindStatus("REJECTED", 2);
        $VALUES = $values();
    }

    private BindStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static BindStatus valueOf(String r1) {
        return (BindStatus) Enum.valueOf(BindStatus.class, r1);
    }

    public static BindStatus[] values() {
        return (BindStatus[]) $VALUES.clone();
    }
}
