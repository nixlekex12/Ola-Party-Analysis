package com.huawei.hms.framework.common;

import com.huawei.android.os.BuildEx;

/* JADX INFO: loaded from: classes4.dex */
public class EmuiUtil {
    private static final String BUILDEX_NAME = "com.huawei.android.os.BuildEx";
    public static final String BUILDEX_VERSION = "com.huawei.android.os.BuildEx$VERSION";
    private static final int EMUI_3_0 = 7;
    private static final int EMUI_3_1 = 8;
    private static final int EMUI_4_0 = 9;
    private static final int EMUI_4_1 = 10;
    private static final int EMUI_5_0 = 11;
    private static final int EMUI_6_0 = 14;
    private static final int EMUI_8_0_1 = 15;
    private static final int EMUI_9_0 = 17;
    public static final String EMUI_SDK_INT = "EMUI_SDK_INT";
    private static final int EMUI_TYPE_UNKOWN = -1;
    public static final String GET_PRIMARY_COLOR = "getPrimaryColor";
    public static final String GET_SUGGESTION_FOR_GROUND_COLOR_STYLE = "getSuggestionForgroundColorStyle";
    public static final String IMMERSION_STYLE = "com.huawei.android.immersion.ImmersionStyle";
    private static final String TAG = "KPMS_Util_Emui";
    private static final int TYPE_EMUI_30 = 30;
    private static final int TYPE_EMUI_31 = 31;
    private static final int TYPE_EMUI_40 = 40;
    private static final int TYPE_EMUI_41 = 41;
    private static final int TYPE_EMUI_50 = 50;
    private static final int TYPE_EMUI_60 = 60;
    private static final int TYPE_EMUI_801 = 81;
    private static final int TYPE_EMUI_90 = 90;
    private static int emuiType = -1;

    static {
        initEmuiType();
    }

    public EmuiUtil() {
    }

    public static int getEMUIVersionCode() {
        Object r0 = ReflectionUtils.getStaticFieldObj(BUILDEX_VERSION, EMUI_SDK_INT);
        if (r0 != null) goto L11;
    L8:
        int r1 = 0;
    L9:
        Logger.d(TAG, "the emui version code is::" + r1);
        return r1;
    L11:
        r1 = ((Integer) r0).intValue();     // Catch: ClassCastException -> L6
    L6:
        e = move-exception;
        Logger.e(TAG, "getEMUIVersionCode ClassCastException:", e);
        goto L8
    }

    private static void initEmuiType() {
        int r0 = getEMUIVersionCode();
        Logger.d(TAG, "getEmuiType emuiVersionCode=" + r0);
        if (r0 < 17) goto L7;
        int r1 = TYPE_EMUI_90;
    L5:
        emuiType = r1;
    L28:
        if (emuiType != (-1)) goto L31;
        Logger.i(TAG, "emuiType is unkown");
        return;
    L31:
        return;
    L7:
        if (r0 < 15) goto L10;
        r1 = TYPE_EMUI_801;
        goto L5
    L10:
        if (r0 < 14) goto L13;
        r1 = 60;
        goto L5
    L13:
        if (r0 < 11) goto L16;
        r1 = 50;
        goto L5
    L16:
        if (r0 < 10) goto L19;
        r1 = TYPE_EMUI_41;
        goto L5
    L19:
        if (r0 < 9) goto L22;
        r1 = 40;
        goto L5
    L22:
        if (r0 < 8) goto L25;
        r1 = 31;
        goto L5
    L25:
        if (r0 < 7) goto L28;
        r1 = 30;
        goto L5
    }

    public static boolean isEMUI() {
        if ((-1) == emuiType) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isUpPVersion() {
        if (ReflectionUtils.checkCompatible(BUILDEX_NAME) == false) goto L8;
        Logger.d(TAG, "com.huawei.android.os.BuildEx.VERSION.EMUI_SDK_INT: " + BuildEx.VERSION.EMUI_SDK_INT);
        if (BuildEx.VERSION.EMUI_SDK_INT < 17) goto L10;
        return true;
    L10:
        return false;
    L8:
        Logger.w(TAG, "com.huawei.android.os.BuildEx : false");
        return false;
    }
}
