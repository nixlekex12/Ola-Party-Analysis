package com.bytedance.sdk.openadsdk.core.NB;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.NB;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static boolean pvs;

    static {
    }

    public static String Jd() {
        if (mnm.Jd().ZsW() == true) goto L5;
        return "";
    L5:
        return icD.icD().NB();
    }

    public static int NB() {
        if (mnm.Jd().ZsW() == true) goto L5;
        return 6;
    L5:
        return icD.icD().sUS();
    }

    public static void icD() {
        if (mnm.Jd().ZsW() == false) goto L6;
        icD.icD().pvs();
        return;
    }

    public static void icD(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (mnm.Jd().ZsW() == false) goto L9;
        icD.icD().icD(r1);
        return;
    }

    public static Map<String, String> pvs(String r1, String r2) {
        if (mnm.Jd().ZsW() == false) goto L11;
        icD r0 = icD.icD();
        if (r2 == null) goto L7;
        byte[] r3 = r2.getBytes();
    L9:
        return r0.pvs(r1, r3);
    L7:
        r3 = new byte[0];
        goto L9
    L11:
        return new HashMap();
    }

    public static void pvs() {
        if (pvs == false) goto L6;
        return;
    L6:
        if (mnm.Jd().ZsW() == false) goto L9;
        icD.icD();
        pvs = icD.icD().vG();
        return;
    }

    public static void pvs(MotionEvent r1) {
        if (mnm.Jd().ZsW() == false) goto L6;
        icD.icD().pvs(r1);
        return;
    }

    public static void pvs(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L5;
        return;
    L5:
        if (mnm.Jd().ZsW() == false) goto L9;
        icD.icD().pvs(r1);
        return;
    }

    public static void pvs(JSONObject r7) {
        if (r7 != null) goto L36;
        return;
    L36:
    L29:
        th = move-exception;
        Ju.pvs("SecSdkHelperUtil", th.getMessage());
        r7.put("pglx", "7");     // Catch: JSONException -> L33
        return;
    L38:
        return;
    L6:
        if (mnm.Jd().ZsW() == false) goto L27;
        pvs();     // Catch: Throwable -> L29
        if (NB() != 0) goto L25;
        r7.put("sec_did", icD.icD().Jd());     // Catch: Throwable -> L29
        String r2 = NB.pvs(r7.toString());     // Catch: Throwable -> L29
        icD r3 = icD.icD();     // Catch: Throwable -> L29
        if (r2 == null) goto L12;
        byte[] r4 = r2.getBytes();     // Catch: Throwable -> L29
    L13:
        Map<String, String> r5 = r3.pvs("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", r4);     // Catch: Throwable -> L29
        if (r5 != null) goto L16;
    L23:
        r7.put("pglx", "8");     // Catch: Throwable -> L29
        return;
    L16:
        if (r5.size() <= 0) goto L23;
        Iterator<String> r6 = r5.keySet().iterator();     // Catch: Throwable -> L29
    L19:
        if (r6.hasNext() == false) goto L21;
        String r8 = r6.next();     // Catch: Throwable -> L29
        r7.put(r8, r5.get(r8));     // Catch: Throwable -> L29
        goto L19
    L21:
        r7.put(RemoteMessageConst.Notification.URL, "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");     // Catch: Throwable -> L29
        r7.put("pangle_m", r2);     // Catch: Throwable -> L29
        return;
    L12:
        r4 = new byte[0];     // Catch: Throwable -> L29
        goto L13
    L25:
        r7.put("pglx", String.valueOf(NB()));     // Catch: Throwable -> L29
        return;
    L27:
        r7.put("pglx", "6");     // Catch: Throwable -> L29
    }

    public static String sUS() {
        if (mnm.Jd().ZsW() == true) goto L5;
        return null;
    L5:
        return icD.icD().Jd();
    }

    public static void vG() {
        if (mnm.Jd().ZsW() == false) goto L6;
        icD.icD().vG("AdShow");
        return;
    }
}
