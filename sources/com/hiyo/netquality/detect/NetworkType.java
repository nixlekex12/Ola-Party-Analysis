package com.hiyo.netquality.detect;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final enum NetworkType extends Enum<NetworkType> {
    private static final /* synthetic */ NetworkType[] $VALUES = null;
    public static final NetworkType NET_TYPE_GOOD = null;
    public static final NetworkType NET_TYPE_OFFLINE = null;
    public static final NetworkType NET_TYPE_POOR = null;
    public static final NetworkType NET_TYPE_UNKNOWN = null;

    private static final /* synthetic */ NetworkType[] $values() {
        return new NetworkType[]{NET_TYPE_OFFLINE, NET_TYPE_POOR, NET_TYPE_GOOD, NET_TYPE_UNKNOWN};
    }

    static {
        NET_TYPE_OFFLINE = new NetworkType("NET_TYPE_OFFLINE", 0);
        NET_TYPE_POOR = new NetworkType("NET_TYPE_POOR", 1);
        NET_TYPE_GOOD = new NetworkType("NET_TYPE_GOOD", 2);
        NET_TYPE_UNKNOWN = new NetworkType("NET_TYPE_UNKNOWN", 3);
        $VALUES = $values();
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
