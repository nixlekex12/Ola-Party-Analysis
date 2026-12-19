package com.squareup.picasso;

/* JADX INFO: loaded from: classes4.dex */
public final enum NetworkPolicy extends Enum<NetworkPolicy> {
    private static final /* synthetic */ NetworkPolicy[] $VALUES = null;
    public static final NetworkPolicy NO_CACHE = null;
    public static final NetworkPolicy NO_STORE = null;
    public static final NetworkPolicy OFFLINE = null;
    final int index;

    static {
        NetworkPolicy r0 = new NetworkPolicy("NO_CACHE", 0, 1);
        NO_CACHE = r0;
        NetworkPolicy r1 = new NetworkPolicy("NO_STORE", 1, 2);
        NO_STORE = r1;
        NetworkPolicy r4 = new NetworkPolicy("OFFLINE", 2, 4);
        OFFLINE = r4;
        $VALUES = new NetworkPolicy[]{r0, r1, r4};
    }

    private NetworkPolicy(String r1, int r2, int r3) {
        super(r1, r2);
        this.index = r3;
    }

    public static boolean isOfflineOnly(int r1) {
        if ((r1 & OFFLINE.index) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean shouldReadFromDiskCache(int r1) {
        if ((r1 & NO_CACHE.index) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean shouldWriteToDiskCache(int r1) {
        if ((r1 & NO_STORE.index) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static NetworkPolicy valueOf(String r1) {
        return (NetworkPolicy) Enum.valueOf(NetworkPolicy.class, r1);
    }

    public static NetworkPolicy[] values() {
        return (NetworkPolicy[]) $VALUES.clone();
    }
}
