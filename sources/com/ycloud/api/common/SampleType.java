package com.ycloud.api.common;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final enum SampleType extends Enum<SampleType> {
    private static final /* synthetic */ SampleType[] $VALUES = null;
    public static final SampleType AUDIO = null;
    public static final SampleType UNKNOWN = null;
    public static final SampleType VIDEO = null;

    static {
        SampleType r0 = new SampleType("VIDEO", 0);
        VIDEO = r0;
        SampleType r1 = new SampleType("AUDIO", 1);
        AUDIO = r1;
        SampleType r3 = new SampleType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        UNKNOWN = r3;
        $VALUES = new SampleType[]{r0, r1, r3};
    }

    private SampleType(String r1, int r2) {
        super(r1, r2);
    }

    public static SampleType valueOf(String r1) {
        return (SampleType) Enum.valueOf(SampleType.class, r1);
    }

    public static SampleType[] values() {
        return (SampleType[]) $VALUES.clone();
    }
}
