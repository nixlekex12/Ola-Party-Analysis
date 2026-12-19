package com.bytedance.sdk.component.yiw.icD;

import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.qh;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class vG {
    protected String Jd;
    protected boolean Mxy;
    String NB;
    int sUS;
    protected String so;
    protected qh vG;
    protected final Map<String, String> yiw;

    public vG(qh r2) {
        this.yiw = new HashMap();
        this.so = null;
        this.Mxy = false;
        this.vG = r2;
        vG(UUID.randomUUID().toString());
    }

    public void Jd(Map<String, String> r4) {
        if (r4 == null) goto L7;
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L5:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<String, String> r0 = r5.next();
        this.yiw.put(r0.getKey(), r0.getValue());
        goto L5
    L9:
        return;
    }

    public String icD() {
        return this.Jd;
    }

    public void icD(String r1) {
        this.so = r1;
    }

    public void icD(String r2, String r3) {
        this.yiw.put(r2, r3);
    }

    public void pvs(int r1) {
        this.sUS = r1;
    }

    protected void pvs(Ju.pvs r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.yiw.size() <= 0) goto L15;
        Iterator<Map.Entry<String, String>> r0 = this.yiw.entrySet().iterator();
    L8:
        if (r0.hasNext() == false) goto L21;
        Map.Entry<String, String> r1 = r0.next();
        String r2 = r1.getKey();
        if (TextUtils.isEmpty(r2) == true) goto L8;
        String r3 = r1.getValue();
        if (r3 != null) goto L14;
        r3 = "";
    L14:
        r5.icD(r2, r3);
        goto L8
    L21:
        return;
    }

    public void pvs(String r1) {
        this.NB = r1;
    }

    public void vG(String r1) {
        this.Jd = r1;
    }
}
