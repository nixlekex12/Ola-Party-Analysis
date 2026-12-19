package com.yy.architecture;

/* JADX INFO: loaded from: classes5.dex */
public final enum Status extends Enum<Status> {
    private static final /* synthetic */ Status[] $VALUES = null;
    public static final Status ERROR = null;
    public static final Status LOADING = null;
    public static final Status SUCCESS = null;

    static {
        Status r0 = new Status("SUCCESS", 0);
        SUCCESS = r0;
        Status r1 = new Status("ERROR", 1);
        ERROR = r1;
        Status r3 = new Status("LOADING", 2);
        LOADING = r3;
        $VALUES = new Status[]{r0, r1, r3};
    }

    private Status(String r1, int r2) {
        super(r1, r2);
    }

    public static Status valueOf(String r1) {
        return (Status) Enum.valueOf(Status.class, r1);
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }
}
