package com.bytedance.sdk.openadsdk.core.yiw.pvs;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum pvs extends Enum<pvs> {
    public static final pvs Jd = null;
    private static final /* synthetic */ pvs[] Mxy = null;
    public static final pvs NB = null;
    public static final pvs icD = null;
    public static final pvs pvs = null;
    public static final pvs sUS = null;
    public static final pvs vG = null;
    public static final pvs yiw = null;
    private final int so;

    static {
        pvs r0 = new pvs("XML_PARSING_ERROR", 0, 100);
        pvs = r0;
        pvs r1 = new pvs("SCHEMA_VALIDATION_ERROR", 1, 101);
        icD = r1;
        pvs r3 = new pvs("WRAPPER_TIMEOUT", 2, 301);
        vG = r3;
        pvs r5 = new pvs("NO_ADS_VAST_RESPONSE", 3, 303);
        Jd = r5;
        pvs r7 = new pvs("GENERAL_LINEAR_AD_ERROR", 4, 400);
        NB = r7;
        pvs r9 = new pvs("GENERAL_COMPANION_AD_ERROR", 5, 600);
        sUS = r9;
        pvs r11 = new pvs("UNDEFINED_ERROR", 6, 900);
        yiw = r11;
        Mxy = new pvs[]{r0, r1, r3, r5, r7, r9, r11};
    }

    private pvs(String r1, int r2, int r3) {
        super(r1, r2);
        this.so = r3;
    }

    public static pvs valueOf(String r1) {
        return (pvs) Enum.valueOf(pvs.class, r1);
    }

    public static pvs[] values() {
        return (pvs[]) Mxy.clone();
    }

    @NonNull
    public String pvs() {
        return String.valueOf(this.so);
    }
}
