package com.bytedance.sdk.openadsdk.core.ugen.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private static volatile icD pvs;

    public interface pvs {
        void pvs(int r1, String r2, String r3);

        void pvs(JSONObject r1, String r2);
    }

    public icD() {
    }

    private void icD() {
        int r0 = mnm.Jd().Jd();
        if (r0 > 0) goto L5;
        r0 = 100;
    L5:
        List<com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs> r1 = vG.pvs().icD();
        if (r1 != null) goto L8;
    L30:
        if (r1 == null) goto L44;
        r1.size();
        return;
    L44:
        return;
    L8:
        if (r1.isEmpty() == true) goto L30;
        if (r0 >= r1.size()) goto L30;
        int r2 = (int) (r1.size() - (r0 * 0.75f));
        if (r2 > 0) goto L15;
        return;
    L15:
        TreeMap r3 = new TreeMap();
        Iterator<com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs> r4 = r1.iterator();
    L17:
        if (r4.hasNext() == false) goto L19;
        com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs r5 = r4.next();
        r3.put(r5.Jd(), r5);
        goto L17
    L19:
        HashSet r6 = new HashSet();
        int r7 = 0;
        Iterator r8 = r3.entrySet().iterator();
    L21:
        if (r8.hasNext() == false) goto L28;
        Map.Entry r9 = (Map.Entry) r8.next();
        if (r9 == null) goto L21;
        if (r7 >= r2) goto L21;
        r7 = r7 + 1;
        com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs r10 = (com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs) r9.getValue();
        if (r10 == null) goto L21;
        r6.add(r10.pvs());
        goto L21
    L28:
        pvs(r6);
    }

    private void icD(String r2, String r3, String r4, String r5, String r6) {
        com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs r0 = new com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs();
        r0.vG(r2).NB(r4).Jd(r5).icD(r3).pvs(r6).pvs(Long.valueOf(System.currentTimeMillis()));
        vG.pvs().pvs(r0);
        icD();
    }

    public static icD pvs() {
        if (pvs != null) goto L15;
        monitor-enter(icD.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new icD();     // Catch: Throwable -> L11
    L9:
        monitor-exit(icD.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    private com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs pvs(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return null;
    L8:
        return vG.pvs().pvs(r2, r3);
    }

    static /* synthetic */ void pvs(icD r0) {
        r0.icD();
    }

    static /* synthetic */ void pvs(icD r0, String r1, String r2, String r3, String r4, String r5) {
        r0.pvs(r1, r2, r3, r4, r5);
    }

    private void pvs(final com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs r3) {
        r3.pvs(Long.valueOf(System.currentTimeMillis()));
        final String r1 = "updateTmplTime";
        ae.pvs(new AnonymousClass4(this, r1, r3), 10);
    }

    private void pvs(final String r10, final String r11, final String r12, final String r13, final pvs r14) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
    L11:
        if (r14 == null) goto L14;
        r14.pvs(1, "template url or id  or md5 is empty", "net");
        return;
    L14:
        return;
    L5:
        if (TextUtils.isEmpty(r11) == true) goto L11;
        if (TextUtils.isEmpty(r12) == true) goto L11;
        com.bytedance.sdk.component.yiw.icD.icD r0 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().vG();
        r0.icD(r10);
        r0.pvs(7);
        r0.pvs("load_ug_t");
        r0.pvs(new AnonymousClass3(this, r14, r11, r12, r10, r13));
    }

    private void pvs(String r8, String r9, String r10, String r11, String r12) {
        if (pvs(r8, r10) == null) goto L12;
        if (TextUtils.isEmpty(r11) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r10) == true) goto L18;
        icD(r9, r10, r12, r11, r8);
        return;
    L18:
        return;
    L12:
        if (TextUtils.isEmpty(r11) == false) goto L15;
        pvs(r9, r8, r10, r12, null);
        return;
    L15:
        icD(r9, r10, r12, r11, r8);
    }

    public String pvs(String r2, String r3, String r4) {
        com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs r5 = pvs(r2 + "_" + r3, r4);
        if (r5 != null) goto L6;
        return null;
    L6:
        pvs(r5);
        return r5.NB();
    }

    public Set<com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs> pvs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return vG.pvs().pvs(r2);
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r11, String r12) {
        if (r11 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r11.pvs()) == false) goto L8;
        Ju.pvs("UGTemplateManager", "save ugen template error : tmpId is empty");
        return;
    L8:
        final String r5 = r12 + "_" + r11.pvs();
        final String r6 = r11.vG();
        final String r7 = r11.icD();
        final String r8 = r11.Jd();
        String r13 = r11.NB();
        if (TextUtils.isEmpty(r13) == true) goto L11;
    L13:
        final String r9 = r13;
        final String r4 = "saveUGenTemplate";
        ae.pvs(new AnonymousClass1(this, r4, r5, r6, r7, r8, r9), 10);
        return;
    L11:
        if (r12.equals("ad") == false) goto L13;
        r13 = so.icD().Jd();
        goto L13
    }

    public void pvs(String r9, String r10, String r11, String r12, String r13, final pvs r14) {
        if (TextUtils.isEmpty(r11) == false) goto L5;
    L20:
        if (r14 == null) goto L26;
        r14.pvs(1, "id  or md5 is empty", "net");
        return;
    L26:
        return;
    L5:
        if (TextUtils.isEmpty(r12) == true) goto L20;
        String r4 = r9 + "_" + r11;
        com.bytedance.sdk.openadsdk.core.ugen.pvs.pvs r15 = pvs(r4, r12);
        if (r15 != null) goto L10;
    L18:
        pvs(r10, r4, r12, r13, new AnonymousClass2(this, r14));
        return;
    L10:
        if (TextUtils.isEmpty(r15.NB()) == true) goto L18;
        pvs(r15);
        if (r14 == null) goto L25;
        r14.pvs(new JSONObject(r15.NB()), "local");     // Catch: JSONException -> L16
        return;
    L16:
        r14.pvs(2, "parse json exception data is " + r15.NB(), "local");
        return;
    }

    public void pvs(Set<String> r2) {
        vG.pvs().pvs(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.getMessage();
    }
}
