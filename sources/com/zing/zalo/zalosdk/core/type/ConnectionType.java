package com.zing.zalo.zalosdk.core.type;

/* JADX INFO: loaded from: classes10.dex */
public final enum ConnectionType extends Enum<ConnectionType> {
    private static final /* synthetic */ ConnectionType[] $VALUES = null;
    public static final ConnectionType MOBILE = null;
    public static final ConnectionType WIFI = null;
    int code;

    static {
        ConnectionType r0 = new ConnectionType("MOBILE", 0, 1);
        MOBILE = r0;
        ConnectionType r1 = new ConnectionType("WIFI", 1, 2);
        WIFI = r1;
        $VALUES = new ConnectionType[]{r0, r1};
    }

    private ConnectionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static ConnectionType valueOf(String r1) {
        return (ConnectionType) Enum.valueOf(ConnectionType.class, r1);
    }

    public static ConnectionType[] values() {
        return (ConnectionType[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }
}
