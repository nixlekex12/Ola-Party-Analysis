package com.bytedance.sdk.component.yiw.Jd;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static boolean pvs(Map<String, String> r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        String r1 = "content-type";
        if (TextUtils.isEmpty(r3.get("content-type")) == false) goto L10;
        r1 = "Content-Type";
        if (TextUtils.isEmpty(r3.get("Content-Type")) == false) goto L10;
        String r4 = "";
    L12:
        if (r4.contains("application/octet-stream") == false) goto L15;
        return true;
    L15:
        return false;
    L10:
        r4 = r3.get(r1);
        goto L12
    }
}
