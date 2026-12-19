package androidx.work;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final enum NetworkType extends Enum<NetworkType> {
    private static final /* synthetic */ NetworkType[] $VALUES = null;
    public static final NetworkType CONNECTED = null;
    public static final NetworkType METERED = null;
    public static final NetworkType NOT_REQUIRED = null;
    public static final NetworkType NOT_ROAMING = null;

    @RequiresApi
    public static final NetworkType TEMPORARILY_UNMETERED = null;
    public static final NetworkType UNMETERED = null;

    static {
        NetworkType r0 = new NetworkType("NOT_REQUIRED", 0);
        NOT_REQUIRED = r0;
        NetworkType r1 = new NetworkType("CONNECTED", 1);
        CONNECTED = r1;
        NetworkType r3 = new NetworkType("UNMETERED", 2);
        UNMETERED = r3;
        NetworkType r5 = new NetworkType("NOT_ROAMING", 3);
        NOT_ROAMING = r5;
        NetworkType r7 = new NetworkType("METERED", 4);
        METERED = r7;
        NetworkType r9 = new NetworkType("TEMPORARILY_UNMETERED", 5);
        TEMPORARILY_UNMETERED = r9;
        $VALUES = new NetworkType[]{r0, r1, r3, r5, r7, r9};
    }

    private NetworkType(String r1, int r2) {
        super(r1, r2);
    }

    public static NetworkType valueOf(String r1) {
        return (NetworkType) Enum.valueOf(NetworkType.class, r1);
    }

    public static NetworkType[] values() {
        return (NetworkType[]) $VALUES.clone();
    }
}
