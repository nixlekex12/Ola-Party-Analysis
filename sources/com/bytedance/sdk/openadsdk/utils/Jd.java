package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    public static String pvs(String r4) {
        if (com.bytedance.sdk.component.utils.Ju.Jd() == true) goto L6;
        return r4;
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return r4;
    L8:
        com.bytedance.sdk.openadsdk.core.model.yiw r0 = new com.bytedance.sdk.openadsdk.core.model.yiw(com.bytedance.sdk.openadsdk.core.so.icD().kj());
        StringBuilder r1 = new StringBuilder(r4);
        Iterator<String> r5 = r0.icD().iterator();
    L10:
        if (r5.hasNext() == false) goto L19;
        String r2 = r5.next();
        if (r1.toString().contains(r2) == false) goto L10;
        if (r1.toString().contains("?") == false) goto L17;
        r1.append(ContainerUtils.FIELD_DELIMITER);
    L16:
        r1.append(r0.pvs());
        goto L10
    L17:
        r1.append("?");
        goto L16
    L19:
        return r1.toString();
    }
}
