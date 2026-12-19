package com.yy.base.remoteconfig;

/* JADX INFO: loaded from: classes5.dex */
public final enum GrowthRemoteConfig$GrowthRemoteConfigs extends Enum<GrowthRemoteConfig$GrowthRemoteConfigs> {
    private static final /* synthetic */ GrowthRemoteConfig$GrowthRemoteConfigs[] $VALUES = null;
    public static final GrowthRemoteConfig$GrowthRemoteConfigs oss_retry_times = null;
    public Object mDefaultValue;
    public String mKey;

    static {
        GrowthRemoteConfig$GrowthRemoteConfigs r0 = new GrowthRemoteConfig$GrowthRemoteConfigs("oss_retry_times", 0, "oss_retry_times", 2);
        oss_retry_times = r0;
        $VALUES = new GrowthRemoteConfig$GrowthRemoteConfigs[]{r0};
    }

    private GrowthRemoteConfig$GrowthRemoteConfigs(String r1, int r2, String r3, Object r4) {
        super(r1, r2);
        this.mKey = r3;
        this.mDefaultValue = r4;
    }

    public static GrowthRemoteConfig$GrowthRemoteConfigs valueOf(String r1) {
        return (GrowthRemoteConfig$GrowthRemoteConfigs) Enum.valueOf(GrowthRemoteConfig$GrowthRemoteConfigs.class, r1);
    }

    public static GrowthRemoteConfig$GrowthRemoteConfigs[] values() {
        return (GrowthRemoteConfig$GrowthRemoteConfigs[]) $VALUES.clone();
    }
}
