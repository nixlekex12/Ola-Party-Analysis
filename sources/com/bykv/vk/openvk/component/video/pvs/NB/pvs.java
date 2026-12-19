package com.bykv.vk.openvk.component.video.pvs.NB;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static final int pvs = 0;

    static {
        pvs = Build.VERSION.SDK_INT;
    }

    public static int pvs(long r4, long r6) {
        if (r6 <= 0) goto L5;
        int r5 = (int) (((r4 * 1.0d) / r6) * 100.0d);
    L7:
        return Math.min(Math.max(0, r5), 100);
    L5:
        r5 = 0;
        goto L7
    }

    public static String pvs(long r9) {
        StringBuilder r0 = new StringBuilder();
        long r3 = r9 / 60000;
        long r10 = ((r9 % 3600000) % 60000) / 1000;
        if (r3 < 10) goto L5;
    L4:
        r0.append(r3);
    L9:
        r0.append(":");
        if (r10 < 10) goto L12;
    L11:
        r0.append(r10);
    L17:
        return r0.toString();
    L12:
        r0.append(0);
        if (r10 > 0) goto L11;
        r0.append(0);
        goto L17
    L5:
        r0.append(0);
        if (r3 > 0) goto L4;
        r0.append(0);
        goto L9
    }

    public static void pvs(View r1, boolean r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r2 == false) goto L8;
        int r3 = 0;
    L6:
        r1.setSystemUiVisibility(r3);
        return;
    L8:
        int r4 = pvs;
        if (r4 < 19) goto L12;
        r3 = 3846;
        goto L6
    L12:
        if (r4 < 16) goto L14;
        r3 = 5;
        goto L6
    L14:
        r3 = 1;
        goto L6
    }
}
