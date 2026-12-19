package com.bytedance.sdk.openadsdk.icD.pvs;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp implements com.bytedance.sdk.component.sUS.pvs.icD.vG {
    private final vG icD;
    public vA<com.bytedance.sdk.openadsdk.icD.pvs> pvs;

    public Wyp() {
        this.icD = vG.pvs();
    }

    private HashMap<String, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs>> Jd(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6) {
        HashMap<String, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs>> r0 = new HashMap();
        new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L12;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2 = r6.get(r1);
        JSONObject r3 = r2.yiw();
        if (r3 == null) goto L11;
        String r4 = r3.optString("app_log_url");
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r5 = r0.get(r4);
        if (r5 != null) goto L10;
        r5 = new ArrayList();
        r0.put(r4, r5);
    L10:
        r5.add(r2);
    L11:
        r1 = r1 + 1;
        goto L4
    L12:
        return r0;
    }

    static /* synthetic */ HashMap pvs(Wyp r0, List r1) {
        return r0.Jd(r1);
    }

    static /* synthetic */ boolean pvs(Wyp r0, List r1, com.bytedance.sdk.openadsdk.icD.NB r2) {
        return r0.pvs(r1, r2);
    }

    private boolean pvs(List<com.bytedance.sdk.openadsdk.icD.pvs> r2, com.bytedance.sdk.openadsdk.icD.NB r3) {
        if (vG(r2) == false) goto L5;
        return false;
    L5:
        int r4 = r3.icD;
        if (r4 >= 400) goto L8;
    L11:
        return false;
    L8:
        if (r4 >= 500) goto L11;
        return true;
    }

    private boolean vG(List<com.bytedance.sdk.openadsdk.icD.pvs> r3) {
        if (r3 != null) goto L5;
    L11:
        return true;
    L5:
        if (r3.size() == 0) goto L11;
        JSONObject r4 = r3.get(0).vG();
        if (r4 == null) goto L11;
        return TextUtils.isEmpty(r4.optString("app_log_url"));
    }

    public com.bytedance.sdk.openadsdk.icD.NB icD(List<com.bytedance.sdk.openadsdk.Wyp.vG.vG.pvs> r7) {
        if (this.pvs != null) goto L5;
        this.pvs = mnm.vG();
    L5:
        if (r7 != null) goto L7;
        return null;
    L7:
        if (r7.size() != 0) goto L9;
        return null;
    L9:
        if (com.bytedance.sdk.openadsdk.core.settings.kj.pvs() == false) goto L26;
        JSONObject r1 = new JSONObject();
        JSONArray r2 = new JSONArray();     // Catch: Exception -> L21
        Iterator<com.bytedance.sdk.openadsdk.Wyp.vG.vG.pvs> r8 = r7.iterator();     // Catch: Exception -> L21
    L14:
        if (r8.hasNext() == false) goto L16;
        r2.put(r8.next().icD);     // Catch: Exception -> L21
        goto L14
    L16:
        r1.put("stats_list", r2);     // Catch: Exception -> L21
        long r3 = System.currentTimeMillis() / 1000;     // Catch: Exception -> L21
        r1.put("ts", r3);     // Catch: Exception -> L21
        r1.put("req_sign", com.bytedance.sdk.component.utils.NB.pvs(String.valueOf(r3).concat("stats_list")));     // Catch: Exception -> L21
    L18:
        return this.pvs.pvs(r1);
    L26:
        return null;
    }

    public com.bytedance.sdk.openadsdk.icD.NB pvs(List<com.bytedance.sdk.openadsdk.icD.pvs> r12) {
        if (this.pvs != null) goto L6;
        this.pvs = mnm.vG();
    L6:
        if (this.pvs != null) goto L9;
        return null;
    L9:
        int r0 = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Ye();
        if (3 != r0) goto L14;
        List<com.bytedance.sdk.openadsdk.icD.pvs> r5 = this.icD.pvs(r12, false);
        long r6 = System.currentTimeMillis();
        JSONObject r8 = this.icD.icD();
        JSONObject r1 = this.icD.pvs(r5, r6, r8, true);
        return this.pvs.pvs(r1, this.icD.pvs(r12), true);
    L14:
        if (2 != r0) goto L17;
        long r2 = System.currentTimeMillis();
        JSONObject r10 = this.icD.icD();
        List<com.bytedance.sdk.openadsdk.icD.pvs> r7 = this.icD.pvs(r12, true);
        JSONObject r4 = this.icD.pvs(r7, r2, r10, true);
        this.pvs.pvs(r4, this.icD.pvs(r12), true);
        List<com.bytedance.sdk.openadsdk.icD.pvs> r9 = this.icD.icD(r12);
        JSONObject r3 = this.icD.pvs(r9, r2, r10, false);
        return this.pvs.pvs(r3, this.icD.pvs(r12), false);
    L17:
        long r11 = System.currentTimeMillis();
        JSONObject r13 = this.icD.icD();
        JSONObject r14 = this.icD.pvs(r12, r11, r13, false);
        return this.pvs.pvs(r14, this.icD.pvs(r12), false);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.icD.vG
    public void pvs(final List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r10, @Nullable final com.bytedance.sdk.component.sUS.pvs.icD.icD r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.isEmpty() == true) goto L27;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r0 = r10.get(0);
        if (r0 != null) goto L9;
        return;
    L9:
        byte r1 = r0.Jd();
        final ArrayList r7 = new ArrayList();
        if (r1 != 0) goto L14;
        final int r3 = 7;
        final String r4 = "upload_ad_event";
        ae.pvs(new AnonymousClass1(this, r3, r4, r10, r11, r7));
        return;
    L14:
        if (r1 != 1) goto L25;
        final ArrayList r5 = new ArrayList();
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r2 = r10.iterator();
    L17:
        if (r2.hasNext() == false) goto L19;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r6 = r2.next();
        JSONObject r8 = r6.yiw();
        r5.add(new com.bytedance.sdk.openadsdk.Wyp.vG.vG.pvs(r6.vG(), r8));
        goto L17
    L19:
        pvs.pvs(pvs.NB);
        if (r5.size() <= 0) goto L26;
        final int r9 = 6;
        final String r12 = "upload_stats_event";
        ae.pvs(new AnonymousClass2(this, r9, r12, r5, r11, r7, r10));
        return;
    L26:
        return;
    L25:
        return;
    }
}
