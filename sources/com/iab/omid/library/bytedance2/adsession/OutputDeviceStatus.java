package com.iab.omid.library.bytedance2.adsession;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final enum OutputDeviceStatus extends Enum<OutputDeviceStatus> {
    private static final /* synthetic */ OutputDeviceStatus[] $VALUES = null;
    public static final OutputDeviceStatus NOT_DETECTED = null;
    public static final OutputDeviceStatus UNKNOWN = null;

    static {
        OutputDeviceStatus r0 = new OutputDeviceStatus("NOT_DETECTED", 0);
        NOT_DETECTED = r0;
        OutputDeviceStatus r1 = new OutputDeviceStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 1);
        UNKNOWN = r1;
        $VALUES = new OutputDeviceStatus[]{r0, r1};
    }

    private OutputDeviceStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static OutputDeviceStatus valueOf(String r1) {
        return (OutputDeviceStatus) Enum.valueOf(OutputDeviceStatus.class, r1);
    }

    public static OutputDeviceStatus[] values() {
        return (OutputDeviceStatus[]) $VALUES.clone();
    }
}
