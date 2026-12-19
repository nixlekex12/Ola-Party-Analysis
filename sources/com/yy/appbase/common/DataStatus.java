package com.yy.appbase.common;

/* JADX INFO: loaded from: classes5.dex */
public final enum DataStatus extends Enum<DataStatus> {
    private static final /* synthetic */ DataStatus[] $VALUES = null;
    public static final DataStatus LOADING = null;
    public static final DataStatus NONE = null;
    public static final DataStatus READY = null;

    private static final /* synthetic */ DataStatus[] $values() {
        return new DataStatus[]{NONE, LOADING, READY};
    }

    static {
        NONE = new DataStatus("NONE", 0);
        LOADING = new DataStatus("LOADING", 1);
        READY = new DataStatus("READY", 2);
        $VALUES = $values();
    }

    private DataStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static DataStatus valueOf(String r1) {
        return (DataStatus) Enum.valueOf(DataStatus.class, r1);
    }

    public static DataStatus[] values() {
        return (DataStatus[]) $VALUES.clone();
    }
}
