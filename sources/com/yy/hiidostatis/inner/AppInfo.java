package com.yy.hiidostatis.inner;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final enum AppInfo extends Enum<AppInfo> {
    private static final /* synthetic */ AppInfo[] $VALUES = null;
    public static final AppInfo INSTANCE = null;
    public int targetSdkVersion;

    static {
        AppInfo r0 = new AppInfo("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new AppInfo[]{r0};
    }

    private AppInfo(String r1, int r2) {
        super(r1, r2);
    }

    public static AppInfo valueOf(String r1) {
        return (AppInfo) Enum.valueOf(AppInfo.class, r1);
    }

    public static AppInfo[] values() {
        return (AppInfo[]) $VALUES.clone();
    }

    public void init(Context r1) {
        this.targetSdkVersion = r1.getApplicationInfo().targetSdkVersion;
    }
}
