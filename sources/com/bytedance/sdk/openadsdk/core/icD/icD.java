package com.bytedance.sdk.openadsdk.core.icD;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.ae;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.IP;
import com.bytedance.sdk.openadsdk.core.model.Wyp;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.kj;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends vG {
    private static int cRf = Integer.MIN_VALUE;
    protected com.bykv.vk.openvk.component.video.api.Jd.vG IP;
    protected Context Jd;
    protected PAGNativeAd Ju;
    protected WeakReference<View> Mxy;
    public IP NB;
    protected WeakReference<View> Wyp;
    protected boolean bNS;
    protected PangleAd cR;
    private WeakReference<Activity> icD;
    protected pvs kj;
    protected com.com.bytedance.overseas.sdk.pvs.vG mnm;
    private String pvs;
    protected Wyp qh;
    protected final cR sUS;
    protected final int so;
    protected int uc;
    protected Map<String, Object> vA;
    private boolean vG;
    protected final String yiw;
    protected com.bytedance.sdk.openadsdk.core.nativeexpress.pvs zM;

    public interface pvs {
        void pvs(View r1, int r2);
    }

    static {
    }

    public icD(@NonNull Context r1, @NonNull cR r2, @NonNull String r3, int r4) {
        this.Jd = r1;
        this.sUS = r2;
        this.yiw = r3;
        this.so = r4;
    }

    public icD(@NonNull Context r1, @NonNull cR r2, @NonNull String r3, int r4, boolean r5) {
        this(r1, r2, r3, r4);
        this.vG = r5;
    }

    private static int pvs(Context r2) {
        if (cRf != Integer.MIN_VALUE) goto L6;
        cRf = uc.NB(r2, "btn_native_creative");
    L6:
        return cRf;
    }

    public static boolean pvs(View r3, cR r4, boolean r5) {
        if (r3 == null) goto L28;
        if (r4 == null) goto L28;
        int r1 = com.bytedance.sdk.component.adexpress.dynamic.pvs.uc;     // Catch: Exception -> L14
        String r2 = String.valueOf(r3.getTag(r1));     // Catch: Exception -> L14
        if (r3.getTag(r1) == null) goto L16;
        if (TextUtils.isEmpty(r2) == true) goto L16;
        if ("click".equals(r2) == false) goto L13;
        return r5;
    L13:
        return true;
    L16:
        if (vG(r3) == false) goto L24;
        if (r4.zM() != 1) goto L22;
        if (r5 == true) goto L22;
        return false;
    L22:
        return true;
    L24:
        if (r4.cR() != 1) goto L28;
        if (r5 == true) goto L28;
        return false;
    L28:
        return true;
    }

    public static boolean vG(View r2) {
        if (520093705 != r2.getId()) goto L5;
        return true;
    L5:
        if (520093707 != r2.getId()) goto L7;
        return true;
    L7:
        if (520093703 != r2.getId()) goto L9;
        return true;
    L9:
        if (pvs(r2.getContext()) != r2.getId()) goto L11;
        return true;
    L11:
        if (kj.sR != r2.getId()) goto L13;
        return true;
    L13:
        if (kj.sDK == r2.getId()) goto L23;
        return false;
    L23:
        return true;
    }

    public View Jd() {
        WeakReference<Activity> r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.get() != null) goto L8;
        return null;
    L8:
        return this.icD.get().findViewById(R.id.content);
    }

    public void Jd(int r1) {
        this.uc = r1;
    }

    public void Jd(boolean r1) {
        this.bNS = r1;
    }

    public View NB() {
        WeakReference<Activity> r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.get() == null) goto L13;
        View r1 = this.icD.get().findViewById(520093713);
        View r2 = this.icD.get().findViewById(520093713);
        if (r1 != null) goto L10;
        return r2;
    L10:
        return r1;
    L13:
        return null;
    }

    public void icD(int r1) {
        this.Gp = r1;
    }

    public void icD(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.Wyp = new WeakReference(r2);
    }

    protected Wyp pvs(float r5, float r6, float r7, float r8, SparseArray<vG.pvs> r9, long r10, long r12, View r14, View r15, String r16, float r17, int r18, float r19, int r20, JSONObject r21, JSONObject r22) {
        Wyp.pvs r1 = new Wyp.pvs().sUS(r5).NB(r6).Jd(r7).vG(r8).icD(r10).pvs(r12).icD(Pj.pvs(r14)).pvs(Pj.pvs(r15)).vG(Pj.vG(r14)).Jd(Pj.vG(r15)).Jd(this.CvL).NB(this.Gp).sUS(this.ae).pvs(r9);
        if (so.icD().pvs() == false) goto L5;
        int r2 = 1;
    L7:
        return r1.icD(r2).pvs(r16).pvs(r17).vG(r18).icD(r19).pvs(r20).pvs(r21).icD(r22).pvs();
    L5:
        r2 = 2;
        goto L7
    }

    public void pvs(int r1) {
        this.ae = r1;
    }

    public void pvs(Activity r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.icD = new WeakReference(r2);
    }

    public void pvs(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.Mxy = new WeakReference(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.vG
    public void pvs(View r25, float r26, float r27, float r28, float r29, SparseArray<vG.pvs> r30, boolean r31) {
        if (this.Jd != null) goto L6;
        this.Jd = mnm.pvs();
    L6:
        if (this.vG == true) goto L11;
        if (pvs(r25, 1, r26, r27, r28, r29, r30, r31) == false) goto L11;
        return;
    L11:
        if (this.Jd != null) goto L13;
        return;
    L13:
        IP r0 = this.NB;
        Activity r19 = null;
        if (r0 == null) goto L16;
        int r1 = r0.kj;
        JSONObject r2 = r0.Ju;
        JSONObject r18 = r0.vA;
        int r16 = r1;
        JSONObject r17 = r2;
    L17:
        long r6 = this.dyT;
        long r4 = this.dX;
        WeakReference<View> r3 = this.Mxy;
        if (r3 != null) goto L20;
        View r20 = null;
    L21:
        WeakReference<View> r5 = this.Wyp;
        if (r5 != null) goto L24;
        View r21 = null;
    L25:
        Wyp r7 = pvs(r26, r27, r28, r29, r30, r6, r4, r20, r21, sUS(), Pj.NB(this.Jd), Pj.yiw(this.Jd), Pj.sUS(this.Jd), r16, r17, r18);
        this.qh = r7;
        if (pvs(r7, this.vA) == false) goto L29;
        return;
    L29:
        if (this.IP != null) goto L31;
    L34:
        int r8 = 1;
        if (this.vG == false) goto L43;
        cR r9 = this.sUS;
        Wyp r10 = this.qh;
        String r11 = this.yiw;
        Map<String, Object> r12 = this.vA;
        if (r31 == true) goto L40;
        r8 = 2;
    L40:
        String r210 = "click";
        cR r211 = r9;
        Wyp r212 = r10;
        String r213 = r11;
        boolean r214 = true;
    L41:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r210, r211, r212, r213, r214, r12, r8);
        return;
    L43:
        pvs r13 = this.kj;
        if (r13 == null) goto L47;
        r13.pvs(r25, -1);
    L47:
        if (pvs(r25, r31) == true) goto L49;
        return;
    L49:
        boolean r110 = rCZ.icD(this.sUS);
        if (r110 == false) goto L52;
        String r14 = this.yiw;
    L53:
        String r15 = r14;
        if (r25 != null) goto L88;
    L61:
        if (r25 == null) goto L63;
        r19 = com.bytedance.sdk.component.utils.icD.pvs(r25);
    L63:
        if (r19 != null) goto L65;
        Context r22 = this.Jd;
    L66:
        boolean r23 = ae.pvs(r22, this.sUS, this.so, this.Ju, this.cR, r15, this.mnm, r110, 0);
        ae.pvs(false);
        if (r23 == true) goto L75;
        cR r24 = this.sUS;
        if (r24 == null) goto L75;
        if (r24.Zm() == null) goto L75;
        if (this.sUS.Zm().vG() != 2) goto L75;
        return;
    L75:
        cR r32 = this.sUS;
        if (r32 == null) goto L83;
        if (r23 == true) goto L83;
        if (TextUtils.isEmpty(r32.CjQ()) == false) goto L83;
        if (com.bytedance.sdk.openadsdk.icD.icD.pvs(this.yiw) == false) goto L83;
        com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this.Jd, this.sUS, this.yiw).Jd();
    L83:
        cR r33 = this.sUS;
        Wyp r34 = this.qh;
        String r35 = this.yiw;
        r12 = this.vA;
        if (r31 == true) goto L87;
        r8 = 2;
    L87:
        r210 = "click";
        r211 = r33;
        r212 = r34;
        r213 = r35;
        r214 = r23;
        goto L41
    L65:
        r22 = r19;
        goto L66
    L88:
        if (((Boolean) r25.getTag(520093762)).booleanValue() == false) goto L61;
        ae.pvs(true);     // Catch: Exception -> L60
        goto L61
    L52:
        r14 = jlb.pvs(this.so);
        goto L53
    L31:
        if (this.vA != null) goto L33;
        this.vA = new HashMap();
    L33:
        this.vA.put("duration", Long.valueOf(this.IP.NB()));
        goto L34
    L24:
        r21 = r5.get();
        goto L25
    L20:
        r20 = r3.get();
        goto L21
    L16:
        r17 = null;
        r18 = null;
        r16 = -1;
        goto L17
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG r1) {
        this.IP = r1;
    }

    public void pvs(PangleAd r1) {
        this.cR = r1;
    }

    public void pvs(PAGNativeAd r1) {
        this.Ju = r1;
    }

    public void pvs(pvs r1) {
        this.kj = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.nativeexpress.pvs r1) {
        this.zM = r1;
    }

    public void pvs(com.com.bytedance.overseas.sdk.pvs.vG r1) {
        this.mnm = r1;
    }

    public void pvs(String r1) {
        this.pvs = r1;
    }

    public void pvs(Map<String, Object> r2) {
        Map<String, Object> r0 = this.vA;
        if (r0 == null) goto L5;
        r0.putAll(r2);
        r2.putAll(this.vA);
    L5:
        this.vA = r2;
    }

    protected boolean pvs(View r5, int r6, float r7, float r8, float r9, float r10, SparseArray<vG.pvs> r11, boolean r12) {
        if (this.zM == null) goto L9;
        int[] r2 = new int[2];
        int[] r0 = new int[2];
        WeakReference<View> r3 = this.Wyp;
        if (r3 == null) goto L7;
        r2 = Pj.pvs(r3.get());
        r0 = Pj.vG(this.Wyp.get());
    L7:
        IP r13 = new IP.pvs().Jd(r7).vG(r8).icD(r9).pvs(r10).icD(this.dyT).pvs(this.dX).vG(r2[0]).Jd(r2[1]).NB(r0[0]).sUS(r0[1]).pvs(r11).pvs(r12).pvs();
        this.zM.pvs(r5, r6, r13);
        return true;
    L9:
        return false;
    }

    public boolean pvs(View r2, boolean r3) {
        return pvs(r2, this.sUS, r3);
    }

    public boolean pvs(Wyp r1, Map<String, Object> r2) {
        return false;
    }

    public String sUS() {
        return this.pvs;
    }

    public void vG(int r1) {
        this.CvL = r1;
    }
}
