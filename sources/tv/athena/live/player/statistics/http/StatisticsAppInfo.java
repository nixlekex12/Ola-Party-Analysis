package tv.athena.live.player.statistics.http;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public final enum StatisticsAppInfo extends Enum<StatisticsAppInfo> {
    private static final /* synthetic */ StatisticsAppInfo[] $VALUES = null;
    public static final StatisticsAppInfo INSTANCE = null;
    public int targetSdkVersion;

    static {
        StatisticsAppInfo r0 = new StatisticsAppInfo("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new StatisticsAppInfo[]{r0};
    }

    private StatisticsAppInfo(String r1, int r2) {
        super(r1, r2);
    }

    public static StatisticsAppInfo valueOf(String r1) {
        return (StatisticsAppInfo) Enum.valueOf(StatisticsAppInfo.class, r1);
    }

    public static StatisticsAppInfo[] values() {
        return (StatisticsAppInfo[]) $VALUES.clone();
    }

    public void init(Context r1) {
        this.targetSdkVersion = r1.getApplicationInfo().targetSdkVersion;
    }
}
