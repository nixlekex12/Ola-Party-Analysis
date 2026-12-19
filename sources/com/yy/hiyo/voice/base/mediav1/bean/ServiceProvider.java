package com.yy.hiyo.voice.base.mediav1.bean;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes9.dex */
public final enum ServiceProvider extends Enum<ServiceProvider> {
    private static final /* synthetic */ ServiceProvider[] $VALUES = null;
    public static final ServiceProvider ALIYUN = null;
    public static final ServiceProvider TENCENT = null;
    public static final ServiceProvider UNKNOWN = null;
    public static final ServiceProvider WANGSU = null;

    private static final /* synthetic */ ServiceProvider[] $values() {
        return new ServiceProvider[]{TENCENT, ALIYUN, WANGSU, UNKNOWN};
    }

    static {
        TENCENT = new ServiceProvider("TENCENT", 0);
        ALIYUN = new ServiceProvider("ALIYUN", 1);
        WANGSU = new ServiceProvider("WANGSU", 2);
        UNKNOWN = new ServiceProvider(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3);
        $VALUES = $values();
    }

    private ServiceProvider(String r1, int r2) {
        super(r1, r2);
    }

    public static ServiceProvider valueOf(String r1) {
        return (ServiceProvider) Enum.valueOf(ServiceProvider.class, r1);
    }

    public static ServiceProvider[] values() {
        return (ServiceProvider[]) $VALUES.clone();
    }
}
