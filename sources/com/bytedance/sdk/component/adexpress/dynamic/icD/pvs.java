package com.bytedance.sdk.component.adexpress.dynamic.icD;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.vG.yiw;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static int pvs(yiw r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        String r1 = r3.gSd();
        String r4 = r3.ZhG();
        if (TextUtils.isEmpty(r4) == false) goto L8;
    L25:
        return 0;
    L8:
        if (TextUtils.isEmpty(r1) == true) goto L25;
        if (r4.equals("creative") == true) goto L14;
        return 0;
    L14:
        if (r1.equals("shake") == false) goto L18;
        return 2;
    L18:
        if (r1.equals("twist") == false) goto L22;
        return 3;
    L22:
        if (r1.equals("slide") == false) goto L25;
        return 1;
    }
}
