package com.bytedance.sdk.component.adexpress.pvs.icD;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class yiw {
    private static volatile yiw pvs;
    private AtomicBoolean icD;

    private yiw() {
        this.icD = new AtomicBoolean(false);
    }

    private void icD() {
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG() != null) goto L5;
        return;
    L5:
        int r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().pvs();
        if (r0 > 0) goto L8;
        r0 = 100;
    L8:
        List<com.bytedance.sdk.component.adexpress.pvs.vG.icD> r1 = sUS.pvs().icD();
        if (r1 != null) goto L11;
    L30:
        if (r1 == null) goto L44;
        r1.size();
        return;
    L44:
        return;
    L11:
        if (r1.isEmpty() == true) goto L30;
        if (r0 >= r1.size()) goto L30;
        TreeMap r2 = new TreeMap();
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.icD> r3 = r1.iterator();
    L17:
        if (r3.hasNext() == false) goto L19;
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r4 = r3.next();
        r2.put(r4.yiw(), r4);
        goto L17
    L19:
        HashSet r5 = new HashSet();
        int r6 = (int) (r1.size() - (r0 * 0.75f));
        Iterator r7 = r2.entrySet().iterator();
        int r8 = 0;
    L21:
        if (r7.hasNext() == false) goto L28;
        Map.Entry r9 = (Map.Entry) r7.next();
        if (r9 == null) goto L21;
        if (r8 >= r6) goto L21;
        r8 = r8 + 1;
        ((Long) r9.getKey()).longValue();
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r10 = (com.bytedance.sdk.component.adexpress.pvs.vG.icD) r9.getValue();
        if (r10 == null) goto L21;
        r5.add(r10.icD());
        goto L21
    L28:
        pvs(r5);
        this.icD.set(false);
    }

    private void icD(String r2, String r3, String r4, String r5, String r6, String r7) {
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r8 = new com.bytedance.sdk.component.adexpress.pvs.vG.icD().pvs(r2).icD(r3).vG(r4).Jd(r5).NB(r6).sUS(r7).pvs(Long.valueOf(System.currentTimeMillis()));
        sUS.pvs().pvs(r8, false);
        icD();
    }

    public static yiw pvs() {
        if (pvs != null) goto L15;
        monitor-enter(yiw.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new yiw();     // Catch: Throwable -> L11
    L9:
        monitor-exit(yiw.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    static /* synthetic */ void pvs(yiw r0, String r1, String r2, String r3, String r4, String r5, String r6) {
        r0.pvs(r1, r2, r3, r4, r5, r6);
    }

    private void pvs(String r5, String r6, String r7) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        JSONObject r0 = vG(r5);
        if (r0 == null) goto L18;
        String r1 = r0.optString("md5");
        String r2 = r0.optString("version");
        String r3 = r0.optString(RemoteMessageConst.DATA);
        if (TextUtils.isEmpty(r1) == false) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(r2) == false) goto L12;
        return;
    L12:
        if (TextUtils.isEmpty(r3) == true) goto L22;
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r8 = new com.bytedance.sdk.component.adexpress.pvs.vG.icD().pvs(r6).icD(r7).vG(r1).Jd(r5).NB(r3).sUS(r2).pvs(Long.valueOf(System.currentTimeMillis()));
        sUS.pvs().pvs(r8, false);
        icD();
        if (so.pvs(r2) == false) goto L21;
        r8.sUS(r2);
        NB.icD().pvs(true);
        return;
    L21:
        return;
    L22:
        return;
    }

    private synchronized void pvs(String r8, String r9, String r10, String r11, String r12, String r13) {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (pvs(r8) == null) goto L15;
        if (TextUtils.isEmpty(r11) == false) goto L8;
    L12:
        monitor-exit(this);
        return;
    L8:
        if (TextUtils.isEmpty(r10) == true) goto L12;
    L10:
        icD(r13, r8, r10, r9, r11, r12);     // Catch: Throwable -> L26
    L20:
        boolean r14 = so.pvs(r12);     // Catch: Throwable -> L26
        if (icD.NB() == false) goto L23;
        if (r14 == true) goto L23;
    L24:
        monitor-exit(this);
        return;
    L23:
        NB.icD().pvs(true);     // Catch: Throwable -> L26
        goto L24
    L15:
        if (TextUtils.isEmpty(r11) == false) goto L18;
    L16:
        pvs(r9, r13, r8);     // Catch: Throwable -> L26
        goto L20
    L18:
        if (TextUtils.isEmpty(r10) == false) goto L10;
        goto L10
    }

    private JSONObject vG(String r3) {
        com.bytedance.sdk.component.adexpress.pvs.pvs.vG r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG();
        if (r0 != null) goto L5;
        return null;
    L5:
        com.bytedance.sdk.component.yiw.icD.icD r1 = r0.yiw();
        r1.icD(r3);
        com.bytedance.sdk.component.yiw.icD r4 = r1.pvs();
        if (r4 != null) goto L15;
    L13:
        return null;
    L15:
        if (r4.sUS() == false) goto L13;
        if (r4.Jd() == null) goto L13;
        return new JSONObject(r4.Jd());
    }

    public Set<String> icD(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return sUS.pvs().icD(r2);
    }

    public com.bytedance.sdk.component.adexpress.pvs.vG.icD pvs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return sUS.pvs().pvs(r2);
    }

    public void pvs(com.bytedance.sdk.component.adexpress.pvs.vG.Jd r11, String r12) {
        if (r11 != null) goto L6;
        Ju.pvs("TmplDiffManager", "saveTemplate error: tplInfo == null");
        return;
    L6:
        final String r4 = r11.pvs;
        final String r5 = r11.vG;
        final String r6 = r11.icD;
        final String r7 = r11.Jd;
        final String r8 = r11.NB;
        if (com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG() == null) goto L9;
        String r13 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG().so();
    L11:
        if (TextUtils.isEmpty(r12) == false) goto L13;
        final String r9 = r13;
    L15:
        if (TextUtils.isEmpty(r4) == false) goto L18;
        Ju.pvs("TmplDiffManager", "saveTemplate error:tmpId is empty");
        return;
    L18:
        final String r3 = "saveTemplate";
        com.bytedance.sdk.component.adexpress.Jd.vG.pvs(new AnonymousClass1(this, r3, r4, r5, r6, r7, r8, r9), 10);
        return;
    L13:
        r9 = r12;
        goto L15
    L9:
        r13 = "";
        goto L11
    }

    public void pvs(Set<String> r2) {
        sUS.pvs().pvs(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.getMessage();
    }
}
