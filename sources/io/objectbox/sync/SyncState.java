package io.objectbox.sync;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum SyncState extends Enum<SyncState> {
    private static final /* synthetic */ SyncState[] $VALUES = null;
    public static final SyncState CONNECTED = null;
    public static final SyncState CREATED = null;
    public static final SyncState DEAD = null;
    public static final SyncState DISCONNECTED = null;
    public static final SyncState LOGGED_IN = null;
    public static final SyncState STARTED = null;
    public static final SyncState STOPPED = null;
    public static final SyncState UNKNOWN = null;
    public final int id;

    static {
        SyncState r0 = new SyncState(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        UNKNOWN = r0;
        SyncState r1 = new SyncState("CREATED", 1, 1);
        CREATED = r1;
        SyncState r3 = new SyncState("STARTED", 2, 2);
        STARTED = r3;
        SyncState r5 = new SyncState("CONNECTED", 3, 3);
        CONNECTED = r5;
        SyncState r7 = new SyncState("LOGGED_IN", 4, 4);
        LOGGED_IN = r7;
        SyncState r9 = new SyncState("DISCONNECTED", 5, 5);
        DISCONNECTED = r9;
        SyncState r11 = new SyncState("STOPPED", 6, 6);
        STOPPED = r11;
        SyncState r13 = new SyncState("DEAD", 7, 7);
        DEAD = r13;
        $VALUES = new SyncState[]{r0, r1, r3, r5, r7, r9, r11, r13};
    }

    private SyncState(String r1, int r2, int r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static SyncState fromId(int r5) {
        SyncState[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        SyncState r3 = r0[r2];
        if (r3.id == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        return UNKNOWN;
    }

    public static SyncState valueOf(String r1) {
        return (SyncState) Enum.valueOf(SyncState.class, r1);
    }

    public static SyncState[] values() {
        return (SyncState[]) $VALUES.clone();
    }
}
