package com.yy.appbase.http.netquality;

/* JADX INFO: loaded from: classes5.dex */
public final enum NetworkSettingType extends Enum<NetworkSettingType> {
    private static final /* synthetic */ NetworkSettingType[] $VALUES = null;
    public static final NetworkSettingType POOR_WIFI = null;

    private static final /* synthetic */ NetworkSettingType[] $values() {
        return new NetworkSettingType[]{POOR_WIFI};
    }

    static {
        POOR_WIFI = new NetworkSettingType("POOR_WIFI", 0);
        $VALUES = $values();
    }

    private NetworkSettingType(String r1, int r2) {
        super(r1, r2);
    }

    public static NetworkSettingType valueOf(String r1) {
        return (NetworkSettingType) Enum.valueOf(NetworkSettingType.class, r1);
    }

    public static NetworkSettingType[] values() {
        return (NetworkSettingType[]) $VALUES.clone();
    }
}
