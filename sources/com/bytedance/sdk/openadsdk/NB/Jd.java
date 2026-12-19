package com.bytedance.sdk.openadsdk.NB;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.Gp;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class Jd extends pvs {
    public static vG pvs;

    static {
    }

    public static String pvs(com.bytedance.sdk.component.yiw.icD.vG r4, String r5) {
        if (Gp.vG() == true) goto L5;
        return r5;
    L5:
        vG r0 = icD.pvs("net");
        if (r0 != null) goto L8;
        return r5;
    L8:
        Map r1 = (Map) r0.pvs(1, new Object[]{r5});
        if (r1 != null) goto L11;
        return r5;
    L11:
        String r2 = (String) r1.get(RemoteMessageConst.Notification.URL);
        if (TextUtils.isEmpty(r2) == true) goto L14;
        r5 = r2;
    L14:
        Map r3 = (Map) r1.get("header");
        if (r3 == null) goto L20;
        Iterator r6 = r3.keySet().iterator();
    L18:
        if (r6.hasNext() == false) goto L20;
        String r7 = (String) r6.next();
        r4.icD(r7, (String) r3.get(r7));
    L20:
        return r5;
    }
}
