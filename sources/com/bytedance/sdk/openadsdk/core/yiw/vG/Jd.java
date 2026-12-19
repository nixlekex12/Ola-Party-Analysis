package com.bytedance.sdk.openadsdk.core.yiw.vG;

import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public static final List<String> pvs = null;

    static {
        pvs = Arrays.asList(new String[]{"video/mp4", "video/3gpp"});
    }

    private static double pvs(int r5) {
        int r6 = Math.max(r5, 0);
        if (700 > r6) goto L8;
        if (r6 > 1500) goto L8;
        return 0.0d;
    L8:
        return Math.min(Math.abs(700 - r6) / 700.0f, Math.abs(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED - r6) / 1500.0f);
    }

    private static double pvs(int r6, double r7, int r9, int r10) {
        double r0 = 0.0d;
        if (r10 <= 0) goto L5;
        double r2 = ((double) r9) / ((double) r10);
    L7:
        if (r7 <= 0.0d) goto L9;
        double r8 = Math.abs(r7 - r2);
    L10:
        if (r6 <= 0) goto L13;
        r0 = Math.abs((r6 - r9) / r6);
    L13:
        return r8 + r0;
    L9:
        r8 = 0.0d;
        goto L10
    L5:
        r2 = 0.0d;
        goto L7
    }

    public static double pvs(int r2, double r3, int r5, int r6, int r7, @Nullable String r8) {
        double r4 = pvs(r2, r3, r5, r6);
        double r9 = pvs(r7);
        return pvs(r8) * (1.0d / ((r4 + 1.0d) + r9));
    }

    private static double pvs(String r3) {
        if (r3 != null) goto L4;
        r3 = "";
    L4:
        byte r0 = -1;
        int r1 = r3.hashCode();
        if (r1 == (-1664118616)) goto L13;
        if (r1 == 1331848029) goto L10;
    L15:
        if (r0 == 0) goto L18;
        return 1.0d;
    L18:
        return 1.5d;
    L10:
        if (r3.equals("video/mp4") == false) goto L15;
        r0 = 0;
        goto L15
    L13:
        if (r3.equals("video/3gpp") == false) goto L15;
        r0 = 1;
        goto L15
    }
}
