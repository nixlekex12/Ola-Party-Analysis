package com.tp.adx.sdk.util;

import com.huawei.hms.android.HwBuildEx;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public final enum VersionCode extends Enum<VersionCode> {
    public static final VersionCode BASE = null;
    public static final VersionCode BASE_1_1 = null;
    public static final VersionCode CUPCAKE = null;
    public static final VersionCode CUR_DEVELOPMENT = null;
    public static final VersionCode DONUT = null;
    public static final VersionCode ECLAIR = null;
    public static final VersionCode ECLAIR_0_1 = null;
    public static final VersionCode ECLAIR_MR1 = null;
    public static final VersionCode FROYO = null;
    public static final VersionCode GINGERBREAD = null;
    public static final VersionCode GINGERBREAD_MR1 = null;
    public static final VersionCode HONEYCOMB = null;
    public static final VersionCode HONEYCOMB_MR1 = null;
    public static final VersionCode HONEYCOMB_MR2 = null;
    public static final VersionCode ICE_CREAM_SANDWICH = null;
    public static final VersionCode ICE_CREAM_SANDWICH_MR1 = null;
    public static final VersionCode JELLY_BEAN = null;
    public static final VersionCode JELLY_BEAN_MR1 = null;
    public static final VersionCode JELLY_BEAN_MR2 = null;
    public static final VersionCode KITKAT = null;
    public static final /* synthetic */ VersionCode[] b = null;
    public int a;

    static {
        VersionCode r0 = new VersionCode("BASE", 0, 1);
        BASE = r0;
        VersionCode r1 = new VersionCode("BASE_1_1", 1, 2);
        BASE_1_1 = r1;
        VersionCode r4 = new VersionCode("CUPCAKE", 2, 3);
        CUPCAKE = r4;
        VersionCode r6 = new VersionCode("DONUT", 3, 4);
        DONUT = r6;
        VersionCode r8 = new VersionCode("ECLAIR", 4, 5);
        ECLAIR = r8;
        VersionCode r10 = new VersionCode("ECLAIR_0_1", 5, 6);
        ECLAIR_0_1 = r10;
        VersionCode r12 = new VersionCode("ECLAIR_MR1", 6, 7);
        ECLAIR_MR1 = r12;
        VersionCode r14 = new VersionCode("FROYO", 7, 8);
        FROYO = r14;
        VersionCode r13 = new VersionCode("GINGERBREAD", 8, 9);
        GINGERBREAD = r13;
        VersionCode r15 = new VersionCode("GINGERBREAD_MR1", 9, 10);
        GINGERBREAD_MR1 = r15;
        VersionCode r11 = new VersionCode("HONEYCOMB", 10, 11);
        HONEYCOMB = r11;
        VersionCode r9 = new VersionCode("HONEYCOMB_MR1", 11, 12);
        HONEYCOMB_MR1 = r9;
        VersionCode r7 = new VersionCode("HONEYCOMB_MR2", 12, 13);
        HONEYCOMB_MR2 = r7;
        VersionCode r5 = new VersionCode("ICE_CREAM_SANDWICH", 13, 14);
        ICE_CREAM_SANDWICH = r5;
        VersionCode r3 = new VersionCode("ICE_CREAM_SANDWICH_MR1", 14, 15);
        ICE_CREAM_SANDWICH_MR1 = r3;
        VersionCode r2 = new VersionCode("JELLY_BEAN", 15, 16);
        JELLY_BEAN = r2;
        VersionCode r16 = new VersionCode("JELLY_BEAN_MR1", 16, 17);
        JELLY_BEAN_MR1 = r16;
        VersionCode r17 = new VersionCode("JELLY_BEAN_MR2", 17, 18);
        JELLY_BEAN_MR2 = r17;
        VersionCode r18 = new VersionCode("KITKAT", 18, 19);
        KITKAT = r18;
        VersionCode r19 = new VersionCode("CUR_DEVELOPMENT", 19, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        CUR_DEVELOPMENT = r19;
        b = new VersionCode[]{r0, r1, r4, r6, r8, r10, r12, r14, r13, r15, r11, r9, r7, r5, r3, r2, r16, r17, r18, r19};
    }

    public VersionCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.a = r3;
    }

    public static VersionCode currentApiLevel() {
        int r0 = PrivacyDataInfo.getInstance().getOSVersion();
        VersionCode[] r1 = values();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L9;
        VersionCode r4 = r1[r3];
        if (r4.getApiLevel() == r0) goto L12;
        r3 = r3 + 1;
        goto L3
    L12:
        return r4;
    L9:
        return CUR_DEVELOPMENT;
    }

    public static VersionCode valueOf(String r1) {
        return (VersionCode) Enum.valueOf(VersionCode.class, r1);
    }

    public static VersionCode[] values() {
        return (VersionCode[]) b.clone();
    }

    public int getApiLevel() {
        return this.a;
    }

    public boolean isAtLeast(VersionCode r2) {
        if (getApiLevel() < r2.getApiLevel()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isAtMost(VersionCode r2) {
        if (getApiLevel() > r2.getApiLevel()) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isBelow(VersionCode r2) {
        if (getApiLevel() >= r2.getApiLevel()) goto L5;
        return true;
    L5:
        return false;
    }
}
