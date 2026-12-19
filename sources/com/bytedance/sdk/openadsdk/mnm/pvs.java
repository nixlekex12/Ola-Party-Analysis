package com.bytedance.sdk.openadsdk.mnm;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.qh;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static int pvs(int r2) {
        int r0 = 2;
        if (r2 == 2) goto L14;
        r0 = 3;
        if (r2 == 3) goto L14;
        r0 = 4;
        if (r2 == 4) goto L14;
        r0 = 5;
        if (r2 == 5) goto L14;
        if (r2 == 15) goto L14;
        return -1;
    L14:
        return r0;
    }

    private static String pvs(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L11;
        return r4.replace("[ss_random]", String.valueOf(new SecureRandom().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
    L6:
        e = move-exception;
        Ju.pvs("TrackAdUrlUtils", e.getMessage());
        return r4;
    L11:
        return r4;
    }

    public static List<String> pvs(List<String> r8, boolean r9) {
        String r0 = qh.pvs(mnm.pvs());
        if (r8 == null) goto L5;
        ArrayList r1 = new ArrayList();
        Iterator<String> r10 = r8.iterator();
    L8:
        if (r10.hasNext() == false) goto L24;
        String r2 = r10.next();
        if (r2.contains("{TS}") == false) goto L12;
    L13:
        long r6 = System.currentTimeMillis();
        r2 = r2.replace("{TS}", String.valueOf(r6)).replace("__TS__", String.valueOf(r6));
    L15:
        if (r2.contains("{UID}") == true) goto L19;
        if (r2.contains("__UID__") == true) goto L19;
    L21:
        if (r9 == false) goto L23;
        r2 = pvs(r2);
    L23:
        r1.add(r2);
    L19:
        if (TextUtils.isEmpty(r0) == true) goto L21;
        r2 = r2.replace("{UID}", r0).replace("__UID__", r0);
        goto L21
    L12:
        if (r2.contains("__TS__") == false) goto L15;
    L24:
        return r1;
    L5:
        return new ArrayList();
    }

    public static List<String> pvs(List<String> r8, boolean r9, cR r10) {
        String r0 = qh.pvs(mnm.pvs());
        if (r8 == null) goto L5;
        ArrayList r1 = new ArrayList();
        Iterator<String> r11 = r8.iterator();
    L8:
        if (r11.hasNext() == false) goto L43;
        String r2 = r11.next();
        if (r2.contains("{TS}") == false) goto L12;
    L13:
        long r6 = System.currentTimeMillis();
        r2 = r2.replace("{TS}", String.valueOf(r6)).replace("__TS__", String.valueOf(r6));
    L15:
        if (r2.contains("{UID}") == true) goto L19;
        if (r2.contains("__UID__") == true) goto L19;
    L22:
        if (r2.contains("__CID__") == false) goto L28;
        if (r10 == null) goto L28;
        if (TextUtils.isEmpty(r10.neB()) == true) goto L28;
        r2 = r2.replace("__CID__", r10.neB());
    L28:
        if (r2.contains("__CTYPE__") == false) goto L32;
        if (r10 == null) goto L32;
        r2 = r2.replace("__CTYPE__", String.valueOf(pvs(r10.Ye())));
    L32:
        if (r2.contains("__GAID__") == false) goto L35;
        r2 = r2.replace("__GAID__", com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD());
    L35:
        if (r2.contains("__OS__") == false) goto L38;
        r2 = r2.replace("__OS__", "0");
    L38:
        if (r2.contains("__UA1__") == false) goto L40;
        r2 = r2.replace("__UA1__", URLEncoder.encode(jlb.vG()));
    L40:
        if (r9 == false) goto L42;
        r2 = pvs(r2);
    L42:
        r1.add(r2);
    L19:
        if (TextUtils.isEmpty(r0) == true) goto L22;
        r2 = r2.replace("{UID}", r0).replace("__UID__", r0);
        goto L22
    L12:
        if (r2.contains("__TS__") == false) goto L15;
    L43:
        return r1;
    L5:
        return new ArrayList();
    }
}
