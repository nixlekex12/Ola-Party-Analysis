package com.tradplus.ads.common.util;

import com.huawei.hms.android.HwBuildEx;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public final enum VersionCode extends Enum<VersionCode> {
    private static final /* synthetic */ VersionCode[] $VALUES = null;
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
    private int mApiLevel;

    private static /* synthetic */ VersionCode[] $values() {
        return new VersionCode[]{BASE, BASE_1_1, CUPCAKE, DONUT, ECLAIR, ECLAIR_0_1, ECLAIR_MR1, FROYO, GINGERBREAD, GINGERBREAD_MR1, HONEYCOMB, HONEYCOMB_MR1, HONEYCOMB_MR2, ICE_CREAM_SANDWICH, ICE_CREAM_SANDWICH_MR1, JELLY_BEAN, JELLY_BEAN_MR1, JELLY_BEAN_MR2, KITKAT, CUR_DEVELOPMENT};
    }

    static {
        BASE = new VersionCode("BASE", 0, 1);
        BASE_1_1 = new VersionCode("BASE_1_1", 1, 2);
        CUPCAKE = new VersionCode("CUPCAKE", 2, 3);
        DONUT = new VersionCode("DONUT", 3, 4);
        ECLAIR = new VersionCode("ECLAIR", 4, 5);
        ECLAIR_0_1 = new VersionCode("ECLAIR_0_1", 5, 6);
        ECLAIR_MR1 = new VersionCode("ECLAIR_MR1", 6, 7);
        FROYO = new VersionCode("FROYO", 7, 8);
        GINGERBREAD = new VersionCode("GINGERBREAD", 8, 9);
        GINGERBREAD_MR1 = new VersionCode("GINGERBREAD_MR1", 9, 10);
        HONEYCOMB = new VersionCode("HONEYCOMB", 10, 11);
        HONEYCOMB_MR1 = new VersionCode("HONEYCOMB_MR1", 11, 12);
        HONEYCOMB_MR2 = new VersionCode("HONEYCOMB_MR2", 12, 13);
        ICE_CREAM_SANDWICH = new VersionCode("ICE_CREAM_SANDWICH", 13, 14);
        ICE_CREAM_SANDWICH_MR1 = new VersionCode("ICE_CREAM_SANDWICH_MR1", 14, 15);
        JELLY_BEAN = new VersionCode("JELLY_BEAN", 15, 16);
        JELLY_BEAN_MR1 = new VersionCode("JELLY_BEAN_MR1", 16, 17);
        JELLY_BEAN_MR2 = new VersionCode("JELLY_BEAN_MR2", 17, 18);
        KITKAT = new VersionCode("KITKAT", 18, 19);
        CUR_DEVELOPMENT = new VersionCode("CUR_DEVELOPMENT", 19, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        $VALUES = $values();
    }

    private VersionCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.mApiLevel = r3;
    }

    public static VersionCode currentApiLevel() {
        return forApiLevel(PrivacyDataInfo.getInstance().getOSVersion());
    }

    private static VersionCode forApiLevel(int r5) {
        VersionCode[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        VersionCode r3 = r0[r2];
        if (r3.getApiLevel() == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L9:
        return CUR_DEVELOPMENT;
    }

    public static VersionCode valueOf(String r1) {
        return (VersionCode) Enum.valueOf(VersionCode.class, r1);
    }

    public static VersionCode[] values() {
        return (VersionCode[]) $VALUES.clone();
    }

    public int getApiLevel() {
        return this.mApiLevel;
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
