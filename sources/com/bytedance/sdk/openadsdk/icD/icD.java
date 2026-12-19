package com.bytedance.sdk.openadsdk.icD;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public static final Set<String> pvs = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.icD.icD$icD, reason: collision with other inner class name */
    public static class C0254icD {
        public static int icD = 2;
        public static int pvs = 1;
        public static int vG = 100;

        static {
        }
    }

    public static class pvs {
        public static String icD = "openAdLandPageLinks";
        public static String pvs = "openDetailPage";
        public static String vG = "direct";

        static {
        }
    }

    static {
        pvs = new HashSet(Arrays.asList(new String[]{"click", "show", "insight_log"}));
    }

    public static boolean pvs(String r1) {
        if ("embeded_ad".equals(r1) == false) goto L5;
        return true;
    L5:
        if ("banner_ad".equals(r1) == false) goto L7;
        return true;
    L7:
        if ("interaction".equals(r1) == false) goto L9;
        return true;
    L9:
        if ("slide_banner_ad".equals(r1) == true) goto L17;
        return false;
    L17:
        return true;
    }
}
