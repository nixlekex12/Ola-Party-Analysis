package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Wyp {
    private yiw Jd;
    private Mxy Mxy;
    private Ju NB;
    private JSONObject Wyp;
    private JSONObject icD;
    private boolean kj;
    private Context pvs;
    private boolean qh;
    private mnm sUS;
    private sUS so;
    private com.bytedance.adsdk.ugeno.component.icD<View> vG;
    private IP yiw;

    public Wyp(Context r2) {
        this.qh = true;
        this.pvs = r2;
    }

    private void pvs(com.bytedance.adsdk.ugeno.component.icD<View> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        JSONObject r0 = r7.qh();
        Iterator<String> r1 = r0.keys();
        com.bytedance.adsdk.ugeno.component.pvs r2 = r7.kj();
        com.bytedance.adsdk.ugeno.component.pvs.C0197pvs r3 = null;
        if (r2 == null) goto L8;
        r3 = r2.so();
    L8:
        if (r1.hasNext() == false) goto L13;
        String r4 = r1.next();
        String r5 = com.bytedance.adsdk.ugeno.pvs.vG.pvs(r0.optString(r4), this.icD);
        r7.pvs(r4, r5);
        r7.pvs(this.Jd);
        r7.pvs(this.NB);
        r7.pvs(this.yiw);
        if (r3 == null) goto L8;
        r3.pvs(this.pvs, r4, r5);
        goto L8
    L13:
        if ((r7 instanceof com.bytedance.adsdk.ugeno.component.pvs) == false) goto L22;
        List<com.bytedance.adsdk.ugeno.component.icD<View>> r6 = ((com.bytedance.adsdk.ugeno.component.pvs) r7).pvs();
        if (r6 == null) goto L22;
        if (r6.size() <= 0) goto L22;
        Iterator<com.bytedance.adsdk.ugeno.component.icD<View>> r8 = r6.iterator();
    L20:
        if (r8.hasNext() == false) goto L22;
        pvs(r8.next());
    L22:
        if (r3 == null) goto L24;
        r7.pvs(r3.pvs());
    L24:
        r7.icD();
    }

    public void icD(JSONObject r2) {
        mnm r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.vG();
    L5:
        this.icD = r2;
        pvs(this.vG, r2);
        pvs(this.vG);
        if (this.sUS == null) goto L9;
        bNS r3 = new bNS();
        r3.pvs(0);
        r3.pvs(this.vG);
        this.sUS.pvs(r3);
        return;
    }

    public com.bytedance.adsdk.ugeno.component.icD<View> pvs(sUS.pvs r6, com.bytedance.adsdk.ugeno.component.icD<View> r7) {
        com.bytedance.adsdk.ugeno.component.pvs.C0197pvs r1 = null;
        if (sUS.pvs(r6) == true) goto L5;
        return null;
    L5:
        String r0 = r6.vG();
        icD r2 = Jd.pvs(r0);
        if (r2 != null) goto L8;
        return null;
    L8:
        com.bytedance.adsdk.ugeno.component.icD r3 = r2.pvs(this.pvs);
        if (r3 != null) goto L11;
        return null;
    L11:
        r3.vG(com.bytedance.adsdk.ugeno.pvs.vG.pvs(r6.pvs(), this.icD));
        r3.Jd(r0);
        r3.icD(r6.Jd());
        r3.pvs(r6);
        r3.pvs(this.Mxy);
        if ((r7 instanceof com.bytedance.adsdk.ugeno.component.pvs) == false) goto L14;
        com.bytedance.adsdk.ugeno.component.pvs r8 = (com.bytedance.adsdk.ugeno.component.pvs) r7;
        r3.pvs(r8);
        r1 = r8.so();
    L14:
        Iterator<String> r9 = r6.Jd().keys();
    L16:
        if (r9.hasNext() == false) goto L21;
        String r4 = r9.next();
        String r5 = com.bytedance.adsdk.ugeno.pvs.vG.pvs(r6.Jd().optString(r4), this.icD);
        r3.pvs(r4, r5);
        if (r1 == null) goto L16;
        r1.pvs(this.pvs, r4, r5);
        goto L16
    L21:
        if ((r3 instanceof com.bytedance.adsdk.ugeno.component.pvs) == false) goto L55;
        List<sUS.pvs> r10 = r6.NB();
        if (r10 == null) goto L41;
        if (r10.size() <= 0) goto L41;
        if (TextUtils.equals(r3.IP(), "Swiper") == true) goto L30;
    L32:
        Iterator<sUS.pvs> r11 = r10.iterator();
    L34:
        if (r11.hasNext() == false) goto L55;
        com.bytedance.adsdk.ugeno.component.icD<View> r12 = pvs(r11.next(), r3);
        if (r12 == null) goto L34;
        if (r12.vA() == false) goto L34;
        ((com.bytedance.adsdk.ugeno.component.pvs) r3).pvs(r12);
        goto L34
    L30:
        if (r10.size() == 1) goto L32;
        Log.e("UGTemplateEngine", "Swiper must be only one widget");
    L41:
        if (TextUtils.equals(r3.IP(), "RecyclerLayout") == false) goto L54;
        List<sUS.pvs> r13 = this.so.vG();
        if (r13 == null) goto L54;
        if (r13.size() <= 0) goto L54;
        Iterator<sUS.pvs> r14 = r13.iterator();
    L48:
        if (r14.hasNext() == false) goto L54;
        com.bytedance.adsdk.ugeno.component.icD<View> r15 = pvs(r14.next(), r3);
        if (r15 == null) goto L48;
        if (r15.vA() == false) goto L48;
        ((com.bytedance.adsdk.ugeno.component.pvs) r3).pvs(r15);
    L54:
        return r3;
    L55:
        if (r1 == null) goto L57;
        r3.pvs(r1.pvs());
    L57:
        this.vG = r3;
        return r3;
    }

    public com.bytedance.adsdk.ugeno.component.icD<View> pvs(JSONObject r3) {
        mnm r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.pvs();
    L5:
        sUS r1 = new sUS(r3, this.icD);
        this.so = r1;
        Ju r4 = this.NB;
        if ((r4 instanceof com.bytedance.adsdk.ugeno.core.pvs.pvs) == false) goto L8;
        ((com.bytedance.adsdk.ugeno.core.pvs.pvs) r4).pvs(r1.icD());
    L8:
        this.vG = pvs(this.so.pvs(), null);
        mnm r5 = this.sUS;
        if (r5 == null) goto L12;
        r5.icD();
        this.vG.pvs(this.sUS);
    L12:
        return this.vG;
    }

    public void pvs(com.bytedance.adsdk.ugeno.component.icD r2, JSONObject r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        boolean r0 = r2 instanceof com.bytedance.adsdk.ugeno.component.pvs;
        r2.pvs(r3);
        if (r0 == false) goto L15;
        List<com.bytedance.adsdk.ugeno.component.icD<View>> r4 = ((com.bytedance.adsdk.ugeno.component.pvs) r2).pvs();
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.size() <= 0) goto L18;
        Iterator<com.bytedance.adsdk.ugeno.component.icD<View>> r5 = r4.iterator();
    L13:
        if (r5.hasNext() == false) goto L19;
        pvs(r5.next(), r3);
        goto L13
    L19:
        return;
    L18:
        return;
    }

    public void pvs(IP r1) {
        this.yiw = r1;
    }

    public void pvs(Ju r2) {
        com.bytedance.adsdk.ugeno.core.pvs.pvs r0 = new com.bytedance.adsdk.ugeno.core.pvs.pvs(r2);
        r0.pvs(this.Wyp);
        r0.pvs(this.qh);
        r0.icD(this.kj);
        sUS r3 = this.so;
        if (r3 == null) goto L5;
        r0.pvs(r3.icD());
    L5:
        this.NB = r0;
    }
}
