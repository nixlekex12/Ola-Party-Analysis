package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.model.zM;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    private final com.bytedance.sdk.openadsdk.core.icD.icD icD;
    private final pvs pvs;
    private final com.bytedance.sdk.openadsdk.core.icD.NB vG;

    @DungeonFlag
    public so(pvs r8) {
        this.pvs = r8;
        this.vG = pvs(r8, r8.icD);
        final Activity r3 = r8.od;
        final cR r4 = r8.icD;
        final String r5 = r8.NB;
        if (r8.Jd == false) goto L5;
        final int r6 = 7;
    L6:
        this.icD = new AnonymousClass1(this, r3, r4, r5, r6);
        return;
    L5:
        r6 = 5;
        goto L6
    }

    private JSONObject Mxy() {
        long r0 = this.pvs.ny.mnm();     // Catch: Throwable -> L5
        int r2 = this.pvs.ny.vA();     // Catch: Throwable -> L5
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L5
        r3.put("duration", r0);     // Catch: Throwable -> L7
        r3.put("percent", r2);     // Catch: Throwable -> L7
        return r3;
    L12:
        return r3;
    L5:
        return null;
    }

    private void icD(View r4, float r5, float r6, float r7, float r8, SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r9, int r10, int r11, int r12) {
        if (so() == true) goto L5;
        return;
    L5:
        if (this.pvs.icD == null) goto L37;
        if (r4 == null) goto L39;
        int r13 = r4.getId();
        if (r13 != com.bytedance.sdk.openadsdk.utils.kj.NB) goto L11;
    L30:
        int r14 = Pj.yiw(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        float r0 = Pj.NB(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        float r1 = Pj.sUS(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        com.bytedance.sdk.openadsdk.core.model.Wyp.pvs r15 = new com.bytedance.sdk.openadsdk.core.model.Wyp.pvs().sUS(r5).NB(r6).Jd(r7).vG(r8).icD(System.currentTimeMillis()).pvs(0).icD(Pj.pvs(this.pvs.gSd.qh())).pvs(Pj.pvs(null)).vG(Pj.vG(this.pvs.gSd.qh())).Jd(Pj.vG(null)).Jd(r11).NB(r12).sUS(r10).pvs(r9);
        if (com.bytedance.sdk.openadsdk.core.so.icD().pvs() == false) goto L33;
        int r16 = 1;
    L34:
        com.bytedance.sdk.openadsdk.core.model.Wyp r17 = r15.icD(r16).vG(r14).pvs(r0).icD(r1).pvs();
        HashMap r18 = new HashMap();
        r18.put("duration", Long.valueOf(this.pvs.ny.yiw()));
        pvs r19 = this.pvs;
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click_other", r19.icD, r17, r19.NB, true, r18, -1);
        return;
    L33:
        r16 = 2;
        goto L34
    L11:
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.Jd) goto L30;
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.vG) goto L30;
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.icD) goto L30;
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.kj) goto L30;
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.wjr) goto L30;
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.vA) goto L30;
        if (r13 == 520093705) goto L30;
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.qh) goto L30;
        if (r13 == 520093707) goto L30;
        if (r13 == com.bytedance.sdk.openadsdk.utils.kj.yiw) goto L30;
        return;
    L39:
        return;
    }

    static /* synthetic */ pvs pvs(so r0) {
        return r0.pvs;
    }

    @DungeonFlag
    private void pvs(View r4, float r5, float r6, float r7, float r8, SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r9, int r10, int r11, int r12) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getId() != com.bytedance.sdk.openadsdk.utils.kj.NB) goto L9;
        String r0 = "click_play_star_level";
    L7:
        pvs(r0, null);
    L40:
        icD(r4, r5, r6, r7, r8, r9, r10, r11, r12);
        return;
    L9:
        if (r4.getId() != com.bytedance.sdk.openadsdk.utils.kj.Jd) goto L11;
    L39:
        r0 = "click_play_star_nums";
        goto L7
    L11:
        if (r4.getId() == com.bytedance.sdk.openadsdk.utils.kj.yiw) goto L39;
        if (r4.getId() != com.bytedance.sdk.openadsdk.utils.kj.vG) goto L17;
        r0 = "click_play_source";
        goto L7
    L17:
        if (r4.getId() != com.bytedance.sdk.openadsdk.utils.kj.icD) goto L20;
        r0 = "click_play_logo";
        goto L7
    L20:
        if (r4.getId() != com.bytedance.sdk.openadsdk.utils.kj.kj) goto L22;
    L37:
        JSONObject r1 = Mxy();
        String r2 = "click_start_play_bar";
    L38:
        pvs(r2, r1);
        goto L40
    L22:
        if (r4.getId() == com.bytedance.sdk.openadsdk.utils.kj.wjr) goto L37;
        if (r4.getId() == com.bytedance.sdk.openadsdk.utils.kj.vA) goto L37;
        if (r4.getId() != 520093705) goto L30;
        r1 = Mxy();
        r2 = "click_start_play";
        goto L38
    L30:
        if (r4.getId() != com.bytedance.sdk.openadsdk.utils.kj.qh) goto L33;
        r1 = Mxy();
        r2 = "click_video";
        goto L38
    L33:
        if (r4.getId() != 520093707) goto L35;
    L36:
        r1 = Mxy();
        r2 = "fallback_endcard_click";
        goto L38
    L35:
        if (r4.getId() != com.bytedance.sdk.openadsdk.utils.kj.so) goto L40;
        goto L36
    }

    static /* synthetic */ void pvs(so r0, View r1, float r2, float r3, float r4, float r5, SparseArray r6, int r7, int r8, int r9) {
        r0.pvs(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ void pvs(so r0, String r1, JSONObject r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ void pvs(so r0, JSONObject r1) {
        r0.pvs(r1);
    }

    private void pvs(String r4, JSONObject r5) {
        pvs r0 = this.pvs;
        cR r1 = r0.icD;
        String r2 = r0.NB;
        if (r0.Jd == true) goto L6;
        r5 = null;
    L6:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r1, r2, r4, r5);
    }

    private void pvs(JSONObject r5) {
        cR r0 = this.pvs.icD;
        if ((r0 instanceof zM) == true) goto L5;
    L10:
        pvs r1 = this.pvs;
        if (r1.Ayu == false) goto L21;
        com.bytedance.sdk.openadsdk.activity.sUS r2 = r1.elv;
        if (r2 == null) goto L22;
        r5.put("ad_show_order", r2.Mxy + 1);     // Catch: JSONException -> L16
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L5:
        if (((zM) r0).YQ() == false) goto L10;
        r5.put("choose_one_ad_real_show", true);     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFReportManager", "reportShow json error", e);
        goto L10
    }

    private boolean so() {
        cR r0 = this.pvs.icD;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.qD() != 1) goto L8;
        return true;
    L8:
        return false;
    }

    public com.bytedance.sdk.openadsdk.core.icD.icD Jd() {
        return this.icD;
    }

    public com.bytedance.sdk.openadsdk.core.icD.NB NB() {
        return this.vG;
    }

    @DungeonFlag
    public void icD() {
        if (this.pvs.Ju.get() == false) goto L31;
        return;
    L31:
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L27
        if (this.pvs.icD.pvs() == false) goto L10;
        com.bytedance.sdk.openadsdk.component.reward.view.vG r1 = this.pvs.dX;     // Catch: JSONException -> L27
        if (r1 == null) goto L10;
        r0.put("dynamic_show_type", r1.Mxy());     // Catch: JSONException -> L27
        this.pvs.dX.pvs(r0);     // Catch: JSONException -> L27
        boolean r2 = true;
    L11:
        cR r4 = this.pvs.icD;     // Catch: JSONException -> L27
        pvs(r0);     // Catch: JSONException -> L27
        View r5 = this.pvs.od.findViewById(R.id.content);     // Catch: JSONException -> L27
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L27
        r7.put("width", r5.getWidth());     // Catch: Throwable -> L30
        r7.put("height", r5.getHeight());     // Catch: Throwable -> L30
        r7.put("alpha", r5.getAlpha());     // Catch: Throwable -> L30
    L13:
        r0.put("root_view", r7.toString());     // Catch: JSONException -> L27
        if (this.pvs.Ju.compareAndSet(false, true) == true) goto L16;
        return;
    L16:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r4, this.pvs.NB, r0);     // Catch: JSONException -> L27
        this.pvs.OhP.sUS();     // Catch: JSONException -> L27
        if (r2 == false) goto L19;
        int r3 = this.pvs.dX.Mxy();     // Catch: JSONException -> L27
    L20:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs r6 = new com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(r3);     // Catch: JSONException -> L27
        pvs r8 = this.pvs;     // Catch: JSONException -> L27
        if (r8.Ayu == false) goto L25;
        com.bytedance.sdk.openadsdk.activity.sUS r9 = r8.elv;     // Catch: JSONException -> L27
        if (r9 == null) goto L25;
        r6.icD = r9.Mxy;     // Catch: JSONException -> L27
    L25:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(r8.od.findViewById(R.id.content), r4, r6);     // Catch: JSONException -> L27
        return;
    L19:
        r3 = -1;
    L10:
        r2 = false;
    L27:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e);
    }

    @DungeonFlag
    public void icD(boolean r7) {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r7 == false) goto L7;
    L11:
        pvs r1 = this.pvs;
        r1.neB = SystemClock.elapsedRealtime();
    L12:
        cR r2 = this.pvs.icD;
        if (r7 == false) goto L15;
        int r8 = 4;
    L16:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(r2, r8);
        return;
    L15:
        r8 = 8;
        goto L16
    L7:
        if (r0.Ju.get() == false) goto L11;
        if (this.pvs.neB <= 0) goto L11;
        String r3 = String.valueOf(SystemClock.elapsedRealtime() - this.pvs.neB);
        pvs r4 = this.pvs;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r3, r4.icD, r4.NB, r4.ny.pvs());
        this.pvs.neB = 0;
        goto L12
    }

    public com.bytedance.sdk.openadsdk.core.icD.NB pvs(final pvs r10, final cR r11) {
        final Activity r2 = r10.od;
        final String r4 = r10.NB;
        if (r10.Jd == false) goto L5;
        final int r5 = 7;
    L7:
        return new AnonymousClass4(this, r2, r11, r4, r5, r11, r10);
    L5:
        r5 = 5;
        goto L7
    }

    @DungeonFlag
    public void pvs() {
        if (this.pvs.Ju.get() == false) goto L5;
        return;
    L5:
        JSONObject r0 = new JSONObject();
        cR r1 = this.pvs.icD;
        pvs(r0);
        if (this.pvs.Ju.compareAndSet(false, true) == true) goto L8;
        return;
    L8:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r1, this.pvs.NB, r0);
        this.pvs.OhP.sUS();
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs r2 = new com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(-1);
        pvs r3 = this.pvs;
        if (r3.Ayu == false) goto L13;
        com.bytedance.sdk.openadsdk.activity.sUS r4 = r3.elv;
        if (r4 == null) goto L13;
        r2.icD = r4.Mxy;
    L13:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(r3.od.findViewById(R.id.content), r1, r2);
    }

    @DungeonFlag
    public void pvs(final Map<String, Object> r3) {
        if (this.pvs.Ju.get() == false) goto L5;
        return;
    L5:
        this.pvs.Ju.set(true);
        final View r0 = this.pvs.od.findViewById(R.id.content);
        if (r0 != null) goto L8;
        r0 = this.pvs.od.getWindow().getDecorView();
    L8:
        r0.post(new AnonymousClass2(this, r3, r0));
    }

    public void pvs(boolean r4) {
        cR r0 = this.pvs.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.yTz();
        String r2 = this.pvs.icD.Yjw();
        com.bytedance.sdk.openadsdk.Wyp.pvs.Jd<com.bytedance.sdk.openadsdk.Wyp.pvs.Jd> r3 = com.bytedance.sdk.openadsdk.Wyp.pvs.Jd.icD();
        if (r4 == false) goto L8;
        int r5 = 7;
    L9:
        com.bytedance.sdk.openadsdk.Wyp.pvs.Jd r6 = r3.pvs(r5).vG(String.valueOf(r1)).NB(r2);
        r6.icD(this.pvs.dx.uc()).sUS(this.pvs.dx.rCZ());
        r6.yiw(this.pvs.icD.HWd()).Jd(this.pvs.icD.neB());
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().icD(r6);
        return;
    L8:
        r5 = 8;
        goto L9
    }

    public void sUS() {
        JSONObject r0 = new JSONObject();
        if (rCZ.qh(this.pvs.icD) == false) goto L5;
        this.pvs.dyT.pvs(r0);
    L5:
        int r2 = 1;
        if (this.pvs.Wyp.get() == true) goto L8;
        String r1 = "endCardNotShow";
    L24:
        r0.put(r1, r2);     // Catch: JSONException -> L23
    L21:
        pvs r3 = this.pvs;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r3.icD, r3.NB, "click_close", r0);
        return;
    L8:
        if (this.pvs.dx.vG() == false) goto L11;
    L17:
        r1 = "endcard_content";
        goto L24
    L11:
        if (this.pvs.Pj.Jd() == false) goto L14;
        r2 = 3;
        goto L17
    L14:
        if (this.pvs.dx.Jd() == false) goto L16;
        r2 = 2;
        goto L17
    L16:
        r2 = 0;
        goto L17
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public com.bytedance.sdk.openadsdk.core.icD.NB vG() {
        this.vG.pvs(this.pvs.od.findViewById(R.id.content));
        this.vG.icD(this.pvs.qD.findViewById(520093713));
        if (this.pvs.ZhG.vG() == null) goto L5;
        this.vG.pvs(this.pvs.ZhG.vG());
    L5:
        this.pvs.dyT.pvs(this.vG);
        this.vG.pvs(new AnonymousClass3(this));
        com.bytedance.sdk.openadsdk.component.reward.view.NB r0 = this.pvs.gSd;
        com.bytedance.sdk.openadsdk.core.icD.NB r1 = this.vG;
        r0.pvs(r1, r1, this.icD);
        this.pvs.sP.pvs(this.vG);
        return this.vG;
    }

    public void vG(boolean r3) {
        pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == true) goto L7;
        return;
    L7:
        if (r0.icD.fl() == true) goto L9;
        return;
    L9:
        if (this.pvs.icD.wS() == true) goto L14;
        this.pvs.icD.yiw(true);
        pvs r4 = this.pvs;
        cR r1 = r4.icD;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r1, r4.NB, r1.AMP());
        return;
    }

    public void yiw() {
        JSONObject r0 = new JSONObject();
        pvs(r0);
        pvs r1 = this.pvs;
        com.bytedance.sdk.openadsdk.icD.vG.vG(r1.icD, r1.NB, r0);
    }
}
