package com.inmobi.media;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final enum cf extends Enum<cf> {
    public static final cf a = null;
    public static final cf b = null;
    public static final cf c = null;
    public static final /* synthetic */ cf[] d = null;

    static {
        cf r0 = new cf(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        a = r0;
        cf r1 = new cf("HIDDEN", 1);
        b = r1;
        cf r3 = new cf("VISIBLE", 2);
        c = r3;
        d = new cf[]{r0, r1, r3};
    }

    public cf(String r1, int r2) {
        super(r1, r2);
    }

    public static cf valueOf(String r1) {
        return (cf) Enum.valueOf(cf.class, r1);
    }

    public static cf[] values() {
        return (cf[]) d.clone();
    }
}
