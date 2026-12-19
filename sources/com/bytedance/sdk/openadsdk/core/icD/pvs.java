package com.bytedance.sdk.openadsdk.core.icD;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.ae;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.IP;
import com.bytedance.sdk.openadsdk.core.model.Wyp;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.kj;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends icD {
    private WeakReference<InterfaceC0238pvs> cRf;
    private boolean icD;
    private boolean pvs;
    private int sP;
    private boolean vG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.icD.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0238pvs {
        long getVideoProgress();
    }

    public pvs(@NonNull Context r1, @NonNull cR r2, @NonNull String r3, int r4) {
        super(r1, r2, r3, r4);
        this.pvs = true;
    }

    private boolean Jd(View r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if ((r6 instanceof NativeVideoTsView) == false) goto L9;
        return true;
    L9:
        if (r6.getId() != kj.RGX) goto L11;
    L34:
        return true;
    L11:
        if (r6.getId() == kj.OhP) goto L34;
        if (r6.getId() == kj.jhZ) goto L34;
        if (r6.getId() == kj.SE) goto L34;
        if (r6.getId() == kj.yWX) goto L34;
        if (r6.getId() == 520093726) goto L34;
        if (r6.getId() == kj.BiC) goto L34;
        if ((r6 instanceof ViewGroup) == false) goto L33;
        int r1 = 0;
    L27:
        ViewGroup r3 = (ViewGroup) r6;
        if (r1 >= r3.getChildCount()) goto L38;
        if (Jd(r3.getChildAt(r1)) == true) goto L31;
        r1 = r1 + 1;
        goto L27
    L31:
        return true;
    L38:
        return false;
    L33:
        return false;
    }

    private boolean Mxy() {
        return this instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.sUS;
    }

    private boolean Wyp() {
        if (this.sUS != null) goto L6;
        return false;
    L6:
        if (Mxy() == false) goto L9;
        return false;
    L9:
        if (this.sUS.Ye() == 5) goto L14;
        if (this.sUS.Ye() == 15) goto L14;
        return false;
    L14:
        if (this.sP != 0) goto L16;
        this.sP = this.sUS.VLm();
    L16:
        icD();
        pvs();
        vG();
        if (this.sP == 5) goto L19;
    L27:
        int r0 = this.sP;
        if (r0 != 1) goto L30;
    L34:
        return true;
    L30:
        if (r0 == 2) goto L34;
        if (r0 == 5) goto L34;
        return false;
    L19:
        if (so() == false) goto L27;
        if (pvs() == false) goto L27;
        if (icD() == true) goto L27;
        if (vG() == true) goto L27;
        return false;
    }

    private String icD(String r4) {
        r4.hashCode();
        byte r2 = -1;
        switch(r4.hashCode()) {
            case -1695837674: goto L22;
            case -1263194568: goto L18;
            case -712491894: goto L14;
            case 1844104722: goto L10;
            case 2091589896: goto L6;
            default: goto L26;
        };
    L6:
        if (r4.equals("slide_banner_ad") == false) goto L26;
        r2 = 4;
        goto L26
    L10:
        if (r4.equals("interaction") == false) goto L26;
        r2 = 3;
        goto L26
    L14:
        if (r4.equals("embeded_ad") == false) goto L26;
        r2 = 2;
        goto L26
    L18:
        if (r4.equals("open_ad") == false) goto L26;
        r2 = 1;
        goto L26
    L22:
        if (r4.equals("banner_ad") == false) goto L26;
        r2 = 0;
    L26:
        switch(r2) {
            case 0: goto L34;
            case 1: goto L33;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L35;
            default: goto L27;
        };
    L27:
        return "";
    L29:
        return "interaction_call";
    L31:
        return "feed_call";
    L33:
        return "open_ad";
    L34:
        return "banner_call";
    L35:
        return "banner_call";
    }

    private boolean so() {
        if (cR.NB(this.sUS) == true) goto L5;
        return false;
    L5:
        if (this.sUS.ZhG() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public void icD(boolean r1) {
        this.icD = r1;
    }

    public boolean icD() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.icD, com.bytedance.sdk.openadsdk.core.icD.vG
    public void pvs(View r30, float r31, float r32, float r33, float r34, SparseArray<vG.pvs> r35, boolean r36) {
        if (pvs(r30, 2, r31, r32, r33, r34, r35, r36) == false) goto L5;
        return;
    L5:
        this.sUS.NB(true);
        this.sUS.udE();
        if (this.sUS.NB() == true) goto L9;
        this.sUS.pvs(true);
    L9:
        if (cR.NB(this.sUS) == false) goto L12;
        cR r0 = this.sUS;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r0, this.yiw, r0.QnQ());
    L12:
        if (this.IP != null) goto L14;
    L17:
        int r6 = this.sUS.LEC();
        this.sUS.cRf(0);
        com.com.bytedance.overseas.sdk.pvs.vG r1 = this.mnm;
        if (r1 == null) goto L23;
        if (r6 <= 0) goto L21;
        int r2 = r6;
    L22:
        r1.pvs(r2);
        goto L23
    L21:
        r2 = 0;
    L23:
        Map<String, Object> r3 = this.vA;
        if (r3 == null) goto L26;
        r3.remove("dsp_click_type");
        this.vA.remove("click_probability_jump");
        this.vA.remove("auto_click");
    L26:
        if (r6 <= 0) goto L39;
        if (this.vA != null) goto L31;
        this.vA = new HashMap();
    L31:
        if (this.sUS.SJ() == false) goto L34;
        if (r6 >= 11) goto L34;
        this.vA.put("dsp_click_type", Integer.valueOf(r6));
    L34:
        if (r6 < 11) goto L39;
        if (this.sUS.xyK() != 0) goto L39;
        this.vA.put("click_probability_jump", Integer.valueOf(com.bytedance.sdk.openadsdk.core.model.sUS.pvs(r6)));
    L39:
        if (this.sUS.SJ() == false) goto L66;
        if (r30 == null) goto L44;
        Object r4 = r30.getTag(570425345);
        if ((r4 instanceof String) == false) goto L44;
        String r5 = (String) r4;
    L45:
        this.sUS.ig().NB(r5);
        if (TextUtils.isEmpty(r5) == true) goto L48;
        pvs(r5);
    L48:
        long r7 = 0;
        WeakReference<InterfaceC0238pvs> r8 = this.cRf;
        if (r8 == null) goto L54;
        if (r8.get() == null) goto L54;
        r7 = this.cRf.get().getVideoProgress();
    L54:
        if ("VAST_ICON".equals(r5) == false) goto L60;
        if (this.sUS.ig().icD() == null) goto L66;
        com.bytedance.sdk.openadsdk.core.yiw.vG r9 = this.sUS.ig().icD();
    L58:
        r9.pvs(r7);
        goto L66
    L60:
        if ("VAST_END_CARD".equals(r5) == true) goto L62;
        this.sUS.ig().pvs().yiw(r7);
        goto L66
    L62:
        if (this.sUS.ig().vG() == null) goto L66;
        r9 = this.sUS.ig().vG();
    L44:
        r5 = "VAST_ACTION_BUTTON";
    L66:
        if (Wyp() == false) goto L74;
        if (Jd(r30) == false) goto L74;
        if (this.vG == true) goto L74;
        super.pvs(r30, r31, r32, r33, r34, r35, r36);
        return;
    L74:
        if (this.Jd != null) goto L77;
        this.Jd = mnm.pvs();
    L77:
        if (this.Jd != null) goto L80;
        return;
    L80:
        if (pvs(r30, r36) == true) goto L82;
        return;
    L82:
        JSONObject r10 = NativeExpressView.pvs(r30);
        IP r11 = this.NB;
        Activity r20 = null;
        if (r11 == null) goto L85;
        int r12 = r11.kj;
        JSONObject r13 = r11.Ju;
        int r16 = r12;
        JSONObject r18 = r11.vA;
        JSONObject r17 = r13;
    L86:
        long r14 = this.dyT;
        long r15 = this.dX;
        WeakReference<View> r19 = this.Mxy;
        if (r19 != null) goto L89;
        View r21 = Jd();
    L90:
        View r22 = r21;
        WeakReference<View> r23 = this.Wyp;
        if (r23 != null) goto L93;
        View r24 = NB();
    L94:
        this.qh = pvs(r31, r32, r33, r34, r35, r14, r15, r22, r24, sUS(), Pj.NB(this.Jd), Pj.yiw(this.Jd), Pj.sUS(this.Jd), r16, r17, r18);
        int r25 = this.sUS.jhZ();
        if (r25 == 2) goto L103;
        if (r25 == 3) goto L103;
        if (r25 == 4) goto L117;
        if (r25 != 5) goto L101;
        String r110 = icD(this.yiw);
        if (TextUtils.isEmpty(r110) == true) goto L111;
        cR r111 = this.sUS;
        Wyp r112 = this.qh;
        Map<String, Object> r113 = this.vA;
        if (r36 == false) goto L109;
        int r114 = 1;
    L110:
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click_call", r111, r112, r110, true, r113, r114);
        goto L111
    L109:
        r114 = 2;
    L111:
        boolean r115 = jlb.vG(r30.getContext(), this.sUS.cnN());
        cR r116 = this.sUS;
        Wyp r117 = this.qh;
        String r118 = this.yiw;
        Map<String, Object> r119 = this.vA;
        if (r36 == false) goto L114;
        int r120 = 1;
    L115:
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click", r116, r117, r118, r115, r119, r120);
        View r26 = r30;
    L190:
        icD.pvs r27 = this.kj;
        if (r27 == null) goto L196;
        r27.pvs(r26, r25);
        return;
    L196:
        return;
    L114:
        r120 = 2;
        goto L115
    L101:
        if (r25 == 8) goto L103;
        r26 = r30;
        r25 = -1;
        goto L190
    L117:
        if (rCZ.icD(this.sUS) == true) goto L119;
    L135:
        r26 = r30;
        com.com.bytedance.overseas.sdk.pvs.vG r28 = this.mnm;
        if (r28 == null) goto L190;
        r28.Jd();
        Map<String, Object> r121 = this.vA;
        if (this.sUS.NB() == false) goto L143;
        if (this.sUS.Jd() == true) goto L143;
        r121.put("auto_click", Boolean.TRUE);
        this.sUS.icD(false);
    L143:
        if (this.pvs == false) goto L190;
        cR r122 = this.sUS;
        Wyp r123 = this.qh;
        String r124 = this.yiw;
        boolean r125 = true;
        if (r36 == false) goto L147;
    L146:
        int r126 = 1;
    L148:
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click", r122, r123, r124, r125, r121, r126);
    L147:
        r126 = 2;
        goto L148
    L119:
        if (this.Ju == null) goto L121;
    L122:
        r26 = r30;
        if (r26 == null) goto L125;
        r20 = com.bytedance.sdk.component.utils.icD.pvs(r30);
    L125:
        if (r20 != null) goto L127;
        Context r29 = this.Jd;
    L128:
        boolean r210 = ae.pvs(r29, this.sUS, this.so, this.Ju, this.cR, this.yiw, this.mnm, true, r6);
        if (this.pvs == false) goto L190;
        cR r37 = this.sUS;
        Wyp r38 = this.qh;
        String r39 = this.yiw;
        Map<String, Object> r40 = this.vA;
        if (r36 == false) goto L133;
    L132:
        int r211 = 1;
    L134:
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click", r37, r38, r39, r210, r40, r211);
    L133:
        r211 = 2;
        goto L134
    L127:
        r29 = r20;
        goto L128
    L121:
        if (this.cR == null) goto L135;
    L103:
        r26 = r30;
        if (r25 != 3) goto L162;
        String r41 = this.sUS.CjQ();
        if (TextUtils.isEmpty(r41) == true) goto L162;
        if (r41.contains("play.google.com/store") == false) goto L162;
        if (com.com.bytedance.overseas.sdk.pvs.icD.pvs(this.Jd, r41, r41.substring(r41.indexOf("?id=") + 4), this.yiw, this.sUS) == false) goto L162;
        if (this.pvs == false) goto L190;
        r122 = this.sUS;
        r123 = this.qh;
        r124 = this.yiw;
        r125 = true;
        r121 = this.vA;
        if (r36 == false) goto L147;
    L162:
        if (this.Ju == null) goto L164;
    L165:
        cR r127 = this.sUS;
        Wyp r128 = this.qh;
        String r129 = this.yiw;
        Map<String, Object> r130 = this.vA;
        if (r36 == false) goto L168;
        int r131 = 1;
    L169:
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click_button", r127, r128, r129, true, r130, r131);
    L170:
        if (r26 == null) goto L176;
    L180:
        if (r26 == null) goto L182;
        r20 = com.bytedance.sdk.component.utils.icD.pvs(r30);
    L182:
        if (r20 != null) goto L184;
        Context r42 = this.Jd;
    L185:
        r210 = ae.pvs(r42, this.sUS, this.so, this.Ju, this.cR, this.yiw, this.mnm, true, r6);
        ae.pvs(false);
        if (this.pvs == false) goto L190;
        r37 = this.sUS;
        r38 = this.qh;
        r39 = this.yiw;
        r40 = this.vA;
        if (r36 == false) goto L133;
    L184:
        r42 = r20;
        goto L185
    L172:
        if (r30.getId() != 520093726) goto L174;
    L177:
        ae.pvs(true);     // Catch: Exception -> L179
        goto L180
    L174:
        if ((r26 instanceof NativeVideoTsView) == true) goto L177;
    L176:
        if (((Boolean) r26.getTag(520093762)).booleanValue() == false) goto L180;
    L168:
        r131 = 2;
        goto L169
    L164:
        if (this.icD == false) goto L170;
    L93:
        r24 = r23.get();
        goto L94
    L89:
        r21 = r19.get();
        goto L90
    L85:
        r17 = r10;
        r18 = null;
        r16 = -1;
        goto L86
    L14:
        if (this.vA != null) goto L16;
        this.vA = new HashMap();
    L16:
        this.vA.put("duration", Long.valueOf(this.IP.NB()));
        goto L17
    }

    public void pvs(InterfaceC0238pvs r2) {
        this.cRf = new WeakReference(r2);
    }

    public void pvs(boolean r1) {
        this.pvs = r1;
    }

    protected boolean pvs() {
        cR r0 = this.sUS;
        if (r0 != null) goto L5;
        return true;
    L5:
        int r1 = r0.yTz();
        int r2 = mnm.Jd().icD(r1);
        int r3 = com.bytedance.sdk.component.utils.mnm.vG(mnm.pvs());
        if (r2 == 1) goto L32;
        if (r2 == 2) goto L23;
        if (r2 != 3) goto L12;
        return false;
    L12:
        if (r2 == 5) goto L15;
        return true;
    L15:
        if (jlb.Jd(r3) == false) goto L17;
    L20:
        return true;
    L17:
        if (jlb.sUS(r3) == true) goto L20;
        return false;
    L23:
        if (jlb.NB(r3) == false) goto L25;
    L30:
        return true;
    L25:
        if (jlb.Jd(r3) == true) goto L30;
        if (jlb.sUS(r3) == true) goto L30;
        return false;
    L32:
        return jlb.Jd(r3);
    }

    public void vG(boolean r1) {
        this.vG = r1;
    }

    public boolean vG() {
        return false;
    }
}
