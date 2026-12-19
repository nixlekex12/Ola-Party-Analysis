package com.bytedance.sdk.component.NB.vG.vG;

import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static boolean icD(byte[] r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if (r4.length < 3) goto L13;
        if (r4[0] != 71) goto L13;
        if (r4[1] != 73) goto L13;
        if (r4[2] != 70) goto L13;
        return true;
    }

    public static boolean pvs(byte[] r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        BitmapFactory.Options r1 = new BitmapFactory.Options();
        r1.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(r4, 0, r4.length, r1);
        if (r1.outWidth <= 0) goto L8;
        return true;
    L8:
        return false;
    }
}
