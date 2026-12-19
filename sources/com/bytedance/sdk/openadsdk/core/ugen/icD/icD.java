package com.bytedance.sdk.openadsdk.core.ugen.icD;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.IP;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.ae;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.vG;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.com.bytedance.overseas.sdk.pvs.Jd;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements IP, pvs.InterfaceC0244pvs {
    protected static int pvs = 8;
    private float IP;
    private final cR Jd;
    private View Ju;
    private JSONObject Mxy;
    private final com.bytedance.sdk.openadsdk.core.ugen.NB.pvs NB;
    private final com.bytedance.sdk.openadsdk.core.ugen.Jd.icD Wyp;
    private float bNS;
    private long cR;
    private pvs icD;
    private String kj;
    private float mnm;
    private com.bytedance.sdk.openadsdk.core.ugen.Jd.pvs qh;
    private String sUS;
    private String so;
    private boolean uc;
    private float vA;
    private final Activity vG;
    private String yiw;
    private long zM;

    static {
    }

    public icD(Activity r2, cR r3, com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r4, String r5, com.bytedance.sdk.openadsdk.core.ugen.Jd.icD r6) {
        this.uc = true;
        this.vG = r2;
        this.kj = r5;
        this.Jd = r3;
        this.Wyp = r6;
        this.NB = r4;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.ugen.Jd.icD icD(icD r0) {
        return r0.Wyp;
    }

    private void icD() {
        int r0 = this.Jd.jhZ();
        if (r0 == 2) goto L13;
        if (r0 == 3) goto L13;
        if (r0 != 4) goto L7;
        Jd.pvs(this.vG, this.Jd, this.kj).Jd();
        return;
    L7:
        if (r0 != 5) goto L23;
        jlb.vG(this.vG, this.Jd.cnN());
        return;
    L23:
        return;
    L13:
        if (r0 != 3) goto L20;
        String r1 = this.Jd.CjQ();
        if (TextUtils.isEmpty(r1) == true) goto L20;
        if (r1.contains("play.google.com/store") == false) goto L20;
        String r2 = r1.substring(r1.indexOf("?id=") + 4);
        if (com.com.bytedance.overseas.sdk.pvs.icD.pvs(this.vG, r1, r2, this.kj, this.Jd) == false) goto L20;
        return;
    L20:
        Activity r3 = this.vG;
        cR r4 = this.Jd;
        int r5 = jlb.pvs(this.kj);
        String r6 = this.kj;
        ae.pvs(r3, r4, r5, null, null, r6, Jd.pvs(this.vG, this.Jd, r6), true, 0);
    }

    static /* synthetic */ JSONObject pvs(icD r0) {
        return r0.Mxy;
    }

    private void pvs(qh r14, cR r15) {
        JSONObject r0 = new JSONObject();
        r0.put("down_x", this.IP);     // Catch: JSONException -> L22
        r0.put("down_y", this.bNS);     // Catch: JSONException -> L22
        r0.put("down_time", this.cR);     // Catch: JSONException -> L22
        r0.put("up_x", this.mnm);     // Catch: JSONException -> L22
        r0.put("up_y", this.vA);     // Catch: JSONException -> L22
        r0.put("up_time", this.zM);     // Catch: JSONException -> L22
        View r1 = r14.pvs().Mxy();     // Catch: JSONException -> L22
        int r5 = 1;
        if (r1 == null) goto L7;
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L22
        int[] r8 = new int[2];     // Catch: JSONException -> L22
        float r9 = r1.getWidth();     // Catch: JSONException -> L22
        float r10 = r1.getHeight();     // Catch: JSONException -> L22
        r1.getLocationOnScreen(r8);     // Catch: JSONException -> L22
        float r2 = r8[0];     // Catch: JSONException -> L22
        float r11 = r8[1];     // Catch: JSONException -> L22
        r7.put("width", r9);     // Catch: JSONException -> L22
        r7.put("height", r10);     // Catch: JSONException -> L22
        r7.put("left", r2);     // Catch: JSONException -> L22
        r7.put("top", r11);     // Catch: JSONException -> L22
        r0.put("rectInfo", r7);     // Catch: JSONException -> L22
    L7:
        View r3 = this.Ju;     // Catch: JSONException -> L22
        if (r3 == null) goto L10;
        int[] r12 = new int[2];     // Catch: JSONException -> L22
        r3.getLocationOnScreen(r12);     // Catch: JSONException -> L22
        r0.put("button_x", r12[0]);     // Catch: JSONException -> L22
        r0.put("button_y", r12[1]);     // Catch: JSONException -> L22
        r0.put("button_width", this.Ju.getWidth());     // Catch: JSONException -> L22
        r0.put("button_height", this.Ju.getHeight());     // Catch: JSONException -> L22
    L10:
        View r4 = this.vG.findViewById(R.id.content);     // Catch: JSONException -> L22
        if (r4 == null) goto L13;
        int[] r13 = new int[2];     // Catch: JSONException -> L22
        r4.getLocationOnScreen(r13);     // Catch: JSONException -> L22
        r0.put("ad_x", r13[0]);     // Catch: JSONException -> L22
        r0.put("ad_y", r13[1]);     // Catch: JSONException -> L22
        r0.put("width", r4.getWidth());     // Catch: JSONException -> L22
        r0.put("height", r4.getHeight());     // Catch: JSONException -> L22
    L13:
        r0.put("click_area_type", r14.pvs().IP());     // Catch: JSONException -> L22
        r0.put("brick_id", r14.pvs().Ju());     // Catch: JSONException -> L22
        r0.put("endcard_id", this.sUS);     // Catch: JSONException -> L22
        r0.put("click_scence", 2);     // Catch: JSONException -> L22
        if (this.uc == true) goto L17;
        r5 = 2;
    L17:
        r0.put("user_behavior_type", r5);     // Catch: JSONException -> L22
        com.bytedance.sdk.openadsdk.core.ugen.Jd.pvs r16 = this.qh;     // Catch: JSONException -> L22
        if (r16 == null) goto L20;
        r0.put("endcard_type", r16.pvs());     // Catch: JSONException -> L22
    L20:
        vG.pvs(r15, this.kj, "click", r0);     // Catch: JSONException -> L22
        return;
    }

    static /* synthetic */ void pvs(icD r0, JSONObject r1, JSONObject r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(JSONObject r3, JSONObject r4) {
        this.icD.pvs(this);
        this.icD.pvs(this);
        this.Wyp.icD();
        this.icD.pvs(r3, r4, new AnonymousClass2(this));
    }

    public void pvs() {
        if (this.Jd != null) goto L7;
        this.Wyp.pvs(1, "material is null", "net");
        return;
    L7:
        if (this.NB != null) goto L10;
        this.Wyp.pvs(1, "material ugen template is null", "net");
        return;
    L10:
        this.icD = new pvs(this.vG);
        this.so = this.NB.vG();
        this.sUS = this.NB.pvs();
        this.yiw = this.NB.icD();
        this.Mxy = this.Jd.wjr();
        this.Wyp.pvs();
        com.bytedance.sdk.openadsdk.core.ugen.pvs.icD.pvs().pvs("endcard", this.so, this.sUS, this.yiw, "", new AnonymousClass1(this));
    }

    public void pvs(View r1) {
        this.Ju = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IP
    public void pvs(com.bytedance.adsdk.ugeno.component.icD r4, MotionEvent r5) {
        int r6 = r5.getAction();
        if (r6 != 0) goto L5;
        this.cR = System.currentTimeMillis();
        this.IP = r5.getRawX();
        this.bNS = r5.getRawY();
        this.uc = true;
        return;
    L5:
        if (r6 != 1) goto L7;
        this.mnm = r5.getRawX();
        this.vA = r5.getRawY();
        if (Math.abs(this.mnm - this.IP) < pvs) goto L18;
    L19:
        this.uc = false;
    L20:
        this.zM = System.currentTimeMillis();
        return;
    L18:
        if (Math.abs(this.vA - this.bNS) < pvs) goto L20;
    L7:
        if (r6 == 2) goto L10;
        return;
    L10:
        if (Math.abs(r5.getRawX() - this.IP) < pvs) goto L12;
    L13:
        this.uc = false;
        return;
    L12:
        if (Math.abs(r5.getRawY() - this.bNS) >= pvs) goto L13;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugen.icD.pvs.InterfaceC0244pvs
    public void pvs(qh r4) {
        String r0 = r4.vG().optString("type");
        r0.hashCode();
        byte r2 = -1;
        switch(r0.hashCode()) {
            case -314498168: goto L14;
            case 94756344: goto L10;
            case 1820422063: goto L6;
            default: goto L17;
        };
    L17:
        switch(r2) {
            case 0: goto L33;
            case 1: goto L29;
            case 2: goto L20;
            default: goto L44;
        };
    L29:
        com.bytedance.sdk.openadsdk.core.ugen.Jd.pvs r5 = this.qh;
        if (r5 == null) goto L41;
        r5.icD();
        return;
    L41:
        return;
    L44:
        return;
    L20:
        if (this.vG != null) goto L22;
        return;
    L22:
        if (this.Jd == null) goto L40;
        icD();
        ComponentCallbacks2 r1 = this.vG;
        if ((r1 instanceof com.bytedance.sdk.openadsdk.core.video.vG.icD) == false) goto L27;
        ((com.bytedance.sdk.openadsdk.core.video.vG.icD) r1).Jd();
    L27:
        pvs(r4, this.Jd);
        return;
    L40:
        return;
    L33:
        if (this.vG != null) goto L35;
        return;
    L35:
        if (TextUtils.isEmpty(mnm.Jd().gSd()) == false) goto L37;
        return;
    L37:
        TTWebsiteActivity.pvs(this.vG, this.Jd, this.kj);
        return;
    L6:
        if (r0.equals("creative") == false) goto L17;
        r2 = 2;
        goto L17
    L10:
        if (r0.equals("close") == false) goto L17;
        r2 = 1;
        goto L17
    L14:
        if (r0.equals("privacy") == false) goto L17;
        r2 = 0;
        goto L17
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.ugen.Jd.pvs r1) {
        this.qh = r1;
    }
}
