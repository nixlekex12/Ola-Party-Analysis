package com.tencent.tcr.sdk.plugin.constant;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final enum a extends Enum<a> {
    public static final a a = null;
    public static final a b = null;
    public static final /* synthetic */ a[] c = null;

    static {
        a r0 = new a("PC", 0);
        a = r0;
        a r1 = new a("ANDROID", 1);
        b = r1;
        c = new a[]{r0, r1, new a(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2)};
    }

    public a(String r1, int r2) {
        super(r1, r2);
    }

    public static a valueOf(String r1) {
        return (a) Enum.valueOf(a.class, r1);
    }

    public static a[] values() {
        return (a[]) c.clone();
    }
}
