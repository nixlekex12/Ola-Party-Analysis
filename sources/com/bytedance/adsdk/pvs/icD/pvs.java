package com.bytedance.adsdk.pvs.icD;

import com.bytedance.adsdk.pvs.icD.vG.pvs.Jd;
import com.bytedance.adsdk.pvs.icD.vG.pvs.Mxy;
import com.bytedance.adsdk.pvs.icD.vG.pvs.NB;
import com.bytedance.adsdk.pvs.icD.vG.pvs.Wyp;
import com.bytedance.adsdk.pvs.icD.vG.pvs.icD;
import com.bytedance.adsdk.pvs.icD.vG.pvs.sUS;
import com.bytedance.adsdk.pvs.icD.vG.pvs.so;
import com.bytedance.adsdk.pvs.icD.vG.pvs.vG;
import com.bytedance.adsdk.pvs.icD.vG.pvs.yiw;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static final com.bytedance.adsdk.pvs.icD.vG.pvs pvs = null;
    private Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> Jd;
    private String NB;
    private final com.bytedance.adsdk.pvs.icD.vG.pvs icD;
    private com.bytedance.adsdk.pvs.icD.icD.pvs vG;

    static {
        int r2 = 8;
        sUS[] r0 = {new Wyp(), new Jd(), new Mxy(), new icD(), new NB(), new com.bytedance.adsdk.pvs.icD.vG.pvs.pvs(), new yiw(), new vG(), new so()};
        final com.bytedance.adsdk.pvs.icD.vG.pvs r1 = new AnonymousClass1();
    L3:
        if (r2 < 0) goto L5;
        final sUS r3 = r0[r2];
        r2 = r2 - 1;
        r1 = new AnonymousClass2(r3, r1);
        goto L3
    L5:
        pvs = r1;
    }

    private pvs(String r2, com.bytedance.adsdk.pvs.icD.vG.pvs r3) {
        this.Jd = new LinkedList();
        this.icD = r3;
        this.NB = r2;
        pvs();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new com.bytedance.adsdk.pvs.pvs.icD(r2, e);
    }

    public static pvs pvs(String r2) {
        return new pvs(r2, pvs);
    }

    private void pvs() {
        int r0 = this.NB.length();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        int r3 = this.icD.pvs(this.NB, r2, this.Jd);
        if (r3 == r2) goto L8;
        r2 = r3;
        goto L3
    L8:
        throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.NB.substring(0, r2));
    L9:
        ArrayList r1 = new ArrayList();
    L10:
        com.bytedance.adsdk.pvs.icD.icD.pvs r4 = this.Jd.pollFirst();
        if (r4 == null) goto L13;
        r1.add(0, r4);
        goto L10
    L13:
        this.vG = com.bytedance.adsdk.pvs.icD.NB.icD.pvs(r1, this.NB, r2);
        this.Jd = null;
    }

    public <T> T pvs(Map<String, JSONObject> r2) {
        return (T) this.vG.pvs(r2);
    }

    public <T> T pvs(JSONObject r3) {
        HashMap r0 = new HashMap();
        r0.put("default_key", r3);
        return (T) pvs(r0);
    }
}
