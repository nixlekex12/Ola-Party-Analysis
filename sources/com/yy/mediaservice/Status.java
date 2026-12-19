package com.yy.mediaservice;

/* JADX INFO: loaded from: classes10.dex */
public final enum Status extends Enum<Status> {
    private static final /* synthetic */ Status[] $VALUES = null;
    public static final Status STATUS_AVAILABLE = null;
    public static final Status STATUS_END = null;
    public static final Status STATUS_NONE = null;
    public static final Status STATUS_REFRESHING = null;
    public static final Status STATUS_STOP = null;

    private static final /* synthetic */ Status[] $values() {
        return new Status[]{STATUS_NONE, STATUS_REFRESHING, STATUS_AVAILABLE, STATUS_END, STATUS_STOP};
    }

    static {
        STATUS_NONE = new Status("STATUS_NONE", 0);
        STATUS_REFRESHING = new Status("STATUS_REFRESHING", 1);
        STATUS_AVAILABLE = new Status("STATUS_AVAILABLE", 2);
        STATUS_END = new Status("STATUS_END", 3);
        STATUS_STOP = new Status("STATUS_STOP", 4);
        $VALUES = $values();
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
