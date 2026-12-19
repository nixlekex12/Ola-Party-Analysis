package com.yy.hiidostatis.defs.obj;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes5.dex */
public final enum DoStage extends Enum<DoStage> {
    private static final /* synthetic */ DoStage[] $VALUES = null;
    public static final DoStage Appsflyer = null;
    public static final DoStage Heartbeat = null;
    public static final DoStage LAUNCH = null;
    public static final DoStage LOGIN = null;
    public static final DoStage UNKNOWN = null;
    final int value;

    static {
        DoStage r0 = new DoStage(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, -1);
        UNKNOWN = r0;
        DoStage r1 = new DoStage("LAUNCH", 1, 0);
        LAUNCH = r1;
        DoStage r3 = new DoStage("LOGIN", 2, 1);
        LOGIN = r3;
        DoStage r5 = new DoStage("Heartbeat", 3, 2);
        Heartbeat = r5;
        DoStage r7 = new DoStage("Appsflyer", 4, 3);
        Appsflyer = r7;
        $VALUES = new DoStage[]{r0, r1, r3, r5, r7};
    }

    private DoStage(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DoStage valueOf(String r1) {
        return (DoStage) Enum.valueOf(DoStage.class, r1);
    }

    public static DoStage[] values() {
        return (DoStage[]) $VALUES.clone();
    }

    public int getValue() {
        return this.value;
    }
}
