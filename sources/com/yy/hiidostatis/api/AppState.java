package com.yy.hiidostatis.api;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes5.dex */
public final enum AppState extends Enum<AppState> {
    private static final /* synthetic */ AppState[] $VALUES = null;
    public static final AppState BACKGROUND = null;
    public static final AppState FOREGROUND = null;
    public static final AppState UNKNOWN = null;

    static {
        AppState r0 = new AppState("FOREGROUND", 0);
        FOREGROUND = r0;
        AppState r1 = new AppState("BACKGROUND", 1);
        BACKGROUND = r1;
        AppState r3 = new AppState(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        UNKNOWN = r3;
        $VALUES = new AppState[]{r0, r1, r3};
    }

    private AppState(String r1, int r2) {
        super(r1, r2);
    }

    public static AppState valueOf(String r1) {
        return (AppState) Enum.valueOf(AppState.class, r1);
    }

    public static AppState[] values() {
        return (AppState[]) $VALUES.clone();
    }
}
