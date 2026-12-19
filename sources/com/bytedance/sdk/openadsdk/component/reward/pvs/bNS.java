package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.a;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.gA;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.icD.vA;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class bNS implements com.bytedance.sdk.openadsdk.Mxy.yiw {
    private ILoader BSi;
    private int Ca;
    private String CjQ;
    private long CvL;
    private boolean Cwg;
    private SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> Gp;
    private int IP;
    protected String Jd;
    private final boolean Ju;
    boolean Mxy;
    com.bytedance.sdk.openadsdk.icD.qh NB;
    private boolean OT;
    private boolean OhP;
    private volatile int OyE;
    private boolean Pj;
    private long SE;

    @NonNull
    private final cR Wyp;
    private View ZhG;
    private int ZsW;
    private boolean ae;
    private int bNS;
    private boolean cGU;
    private boolean cR;
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs cRf;
    private volatile int cnN;
    private float dX;
    private com.bytedance.sdk.openadsdk.common.so dx;
    private float dyT;
    private int ea;
    private float gA;
    private com.bytedance.sdk.openadsdk.core.widget.pvs.NB gSd;
    CvL icD;
    private boolean jhZ;
    private float jlb;
    private long joF;
    private int kj;
    private SSWebView mnm;
    private String neB;
    private View ny;
    private boolean od;
    CvL pvs;
    private boolean qD;
    private com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs qd;
    private final String qh;
    private boolean rCZ;
    private com.bytedance.sdk.openadsdk.common.icD rW;
    private boolean sP;
    int sUS;
    protected com.bytedance.sdk.openadsdk.icD.vG.NB so;
    private volatile int sq;
    private boolean thO;
    private boolean uc;
    private SSWebView vA;
    protected boolean vG;
    private long yWX;
    String yiw;
    private final AtomicBoolean zM;

    public interface Jd {
        void pvs(WebView r1, int r2);

        void pvs(WebView r1, String r2);

        void pvs(WebView r1, String r2, Bitmap r3);
    }

    private static class icD implements com.bytedance.sdk.openadsdk.Mxy.pvs {
        private final View pvs;

        public icD(View r1) {
            this.pvs = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.Mxy.pvs
        public int icD() {
            View r0 = this.pvs;
            if (r0 == null) goto L5;
            int r1 = r0.getMeasuredWidth();
        L6:
            if (r1 <= 0) goto L8;
            return r1;
        L8:
            return Pj.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        L5:
            r1 = -1;
            goto L6
        }

        @Override // com.bytedance.sdk.openadsdk.Mxy.pvs
        public int pvs() {
            View r0 = this.pvs;
            if (r0 == null) goto L5;
            int r1 = r0.getMeasuredHeight();
        L6:
            if (r1 <= 0) goto L8;
            return r1;
        L8:
            return Pj.Jd(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        L5:
            r1 = -1;
            goto L6
        }
    }

    private static class pvs extends com.bytedance.sdk.openadsdk.core.icD.pvs implements com.bytedance.sdk.openadsdk.core.icD.icD.pvs {
        private final View icD;
        private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs pvs;
        private final View.OnClickListener vG;

        public pvs(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r5, View r6, View.OnClickListener r7) {
            Activity r0 = r5.od;
            cR r1 = r5.icD;
            String r2 = r5.NB;
            if (r5.Jd == false) goto L5;
            int r3 = 7;
        L6:
            super(r0, r1, r2, r3);
            this.pvs = r5;
            this.icD = r6;
            this.vG = r7;
            HashMap r8 = new HashMap();
            r8.put("close_auto_click", Boolean.TRUE);
            r8.put("click_scence", 2);
            pvs(r8);
            pvs(r5.ZhG.vG());
            pvs(this);
            return;
        L5:
            r3 = 5;
            goto L6
        }

        @Override // com.bytedance.sdk.openadsdk.core.icD.pvs, com.bytedance.sdk.openadsdk.core.icD.icD, com.bytedance.sdk.openadsdk.core.icD.vG
        public void pvs(View r2, float r3, float r4, float r5, float r6, SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r7, boolean r8) {
            if (this.sUS.fl() == false) goto L6;
            this.vG.onClick(r2);
            this.icD.setOnTouchListener(null);
            this.icD.setOnClickListener(this.vG);
            return;
        L6:
            super.pvs(r2, r3, r4, r5, r6, r7, r8);
            this.pvs.OhP.c_();
        }

        @Override // com.bytedance.sdk.openadsdk.core.icD.icD.pvs
        public void pvs(View r1, int r2) {
            this.icD.setOnTouchListener(null);
            this.icD.setOnClickListener(this.vG);
        }
    }

    private static class vG implements com.bytedance.sdk.openadsdk.Mxy.Mxy {
        private final SSWebView pvs;

        private vG(SSWebView r1) {
            this.pvs = r1;
        }

        /* synthetic */ vG(SSWebView r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // com.bytedance.sdk.openadsdk.Mxy.Mxy
        public void icD() {
            SSWebView r0 = this.pvs;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.IP();
        }

        @Override // com.bytedance.sdk.openadsdk.Mxy.Mxy
        public void pvs() {
            SSWebView r0 = this.pvs;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.qh();
        }
    }

    public bNS(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r5) {
        this.vG = true;
        this.zM = new AtomicBoolean(true);
        this.sUS = 0;
        this.yiw = "";
        this.Mxy = false;
        this.Gp = new SparseArray();
        this.ae = true;
        this.gA = -1.0f;
        this.jlb = -1.0f;
        this.sP = false;
        this.SE = -1;
        this.sq = 0;
        this.ZsW = -1;
        this.cnN = 0;
        this.OyE = 0;
        this.joF = 0;
        this.Ca = -1;
        this.cRf = r5;
        this.Wyp = r5.icD;
        this.qh = r5.NB;
        this.Ju = r5.Jd;
    }

    static /* synthetic */ boolean CvL(bNS r0) {
        return r0.cR;
    }

    static /* synthetic */ boolean Gp(bNS r0) {
        return r0.ae;
    }

    static /* synthetic */ int IP(bNS r2) {
        int r0 = r2.cnN;
        r2.cnN = r0 + 1;
        return r0;
    }

    static /* synthetic */ float Jd(bNS r0, float r1) {
        r0.jlb = r1;
        return r1;
    }

    static /* synthetic */ cR Jd(bNS r0) {
        return r0.Wyp;
    }

    static /* synthetic */ boolean Jd(bNS r0, boolean r1) {
        r0.rCZ = r1;
        return r1;
    }

    static /* synthetic */ int Ju(bNS r0) {
        return r0.cnN;
    }

    static /* synthetic */ String Mxy(bNS r0) {
        return r0.CjQ;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs NB(bNS r0) {
        return r0.qd;
    }

    static /* synthetic */ boolean NB(bNS r0, boolean r1) {
        r0.Cwg = r1;
        return r1;
    }

    static /* synthetic */ float OT(bNS r0) {
        return r0.gA;
    }

    private void OhP() {
        this.icD.pvs("showPlayableEndCardOverlay", null);
        this.cRf.SE.sendEmptyMessageDelayed(600, 1000);
        this.cRf.SE.postDelayed(new AnonymousClass4(this), 1000);
        com.bytedance.sdk.openadsdk.utils.qh r0 = this.cRf.Ye;
        if (r0 == null) goto L6;
        r0.pvs(0);
        return;
    }

    static /* synthetic */ int Wyp(bNS r0) {
        return r0.ea;
    }

    static /* synthetic */ boolean ZhG(bNS r0) {
        return r0.Pj;
    }

    static /* synthetic */ View ae(bNS r0) {
        return r0.ZhG;
    }

    static /* synthetic */ ILoader bNS(bNS r0) {
        return r0.BSi;
    }

    static /* synthetic */ AtomicBoolean cR(bNS r0) {
        return r0.zM;
    }

    static /* synthetic */ SparseArray dX(bNS r0) {
        return r0.Gp;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.common.so dyT(bNS r0) {
        return r0.dx;
    }

    static /* synthetic */ View gA(bNS r0) {
        return r0.ny;
    }

    static /* synthetic */ float icD(bNS r0, float r1) {
        r0.dX = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.reward.pvs.pvs icD(bNS r0) {
        return r0.cRf;
    }

    static /* synthetic */ boolean icD(bNS r0, boolean r1) {
        r0.thO = r1;
        return r1;
    }

    private com.bytedance.sdk.openadsdk.icD.vG.NB jhZ() {
        if (rCZ.icD(this.Wyp) == false) goto L5;
        int r0 = 3;
    L7:
        if (this.Ju == false) goto L9;
        String r2 = "rewarded_video";
    L11:
        return new vA(r0, r2, this.Wyp);
    L9:
        r2 = "fullscreen_interstitial_ad";
        goto L11
    L5:
        r0 = 2;
        goto L7
    }

    static /* synthetic */ boolean jlb(bNS r0) {
        return r0.Ju;
    }

    static /* synthetic */ int kj(bNS r0) {
        return r0.OyE;
    }

    static /* synthetic */ int mnm(bNS r2) {
        int r0 = r2.OyE;
        r2.OyE = r0 + 1;
        return r0;
    }

    static /* synthetic */ float ny(bNS r0) {
        return r0.jlb;
    }

    private void od() {
        this.qD = true;
        this.cGU = false;
        this.cRf.SE.removeMessages(600);
        this.cRf.SE.removeMessages(700);
        this.cRf.SE.removeMessages(900);
        this.cRf.cRf.Jd(false);
        this.cRf.zM.set(true);
        this.cRf.Zm.mnm();
        this.Wyp.fl();
        if (this.Wyp.fl() == false) goto L5;
        return;
    L5:
        if (jlb.so(rCZ.pvs(this.Wyp)) == false) goto L11;
        View r0 = this.cRf.gSd.Wyp();
        View.OnClickListener r1 = (View.OnClickListener) r0.getTag(r0.getId());
        if (r1 == null) goto L12;
        pvs r2 = new pvs(this.cRf, r0, r1);
        r0.setOnClickListener(r2);
        r0.setOnTouchListener(r2);
        return;
    L12:
        return;
    }

    static /* synthetic */ float pvs(bNS r0, float r1) {
        r0.dyT = r1;
        return r1;
    }

    static /* synthetic */ int pvs(bNS r0, int r1) {
        r0.Ca = r1;
        return r1;
    }

    static /* synthetic */ long pvs(bNS r0, long r1) {
        r0.CvL = r1;
        return r1;
    }

    static /* synthetic */ SparseArray pvs(bNS r0, SparseArray r1) {
        r0.Gp = r1;
        return r1;
    }

    static /* synthetic */ View pvs(bNS r0, View r1) {
        r0.ZhG = r1;
        return r1;
    }

    static /* synthetic */ SSWebView pvs(bNS r0) {
        return r0.mnm;
    }

    private static String pvs(String r4, cR r5, int r6, int r7, int r8) {
        float r0 = r5.UYh();
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (r6 != 1) goto L12;
        if (r4.contains("?") == false) goto L9;
        StringBuilder r9 = new StringBuilder();
        r9.append(r4);
        r9.append(ContainerUtils.FIELD_DELIMITER);
    L10:
        r4 = r9.toString() + "orientation=portrait";
        goto L12
    L9:
        r9 = new StringBuilder();
        r9.append(r4);
        r9.append("?");
    L12:
        if (r4.contains("?") == false) goto L14;
        StringBuilder r10 = new StringBuilder();
        r10.append(r4);
        r10.append(ContainerUtils.FIELD_DELIMITER);
    L15:
        r4 = r10.toString() + "height=" + r7 + "&width=" + r8 + "&aspect_ratio=" + r0;
        goto L17
    L14:
        r10 = new StringBuilder();
        r10.append(r4);
        r10.append("?");
    L17:
        if (rCZ.icD(r5) == false) goto L19;
        return r4;
    L19:
        return com.bytedance.sdk.openadsdk.utils.Jd.pvs(r4);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void pvs(String r14, final Jd r15) {
        SSWebView r0 = this.mnm;
        if (r0 != null) goto L5;
    L47:
        NB();
        return;
    L5:
        if (r0.getWebView() == null) goto L47;
        com.bytedance.sdk.openadsdk.icD.qh r1 = new com.bytedance.sdk.openadsdk.icD.qh(this.Wyp, this.mnm.getWebView(), new AnonymousClass5(this), this.ZsW).pvs(true);
        this.NB = r1;
        this.qd = r1.pvs;
        if (bNS() == false) goto L9;
        String r2 = "landingpage_endcard";
    L10:
        r1.pvs(r2);
        this.NB.icD(this.qh);
        this.NB.icD(true);
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 23) goto L13;
        a.a(this.mnm.getWebView(), new AnonymousClass6(this));
    L13:
        com.bytedance.sdk.openadsdk.common.icD r4 = jlb.pvs(this.Wyp, this.mnm, this.cRf.od, this.qh);
        this.rW = r4;
        if (r4 == null) goto L20;
        if (bNS() == false) goto L18;
        r14 = "landingpage_endcard";
    L18:
        r4.pvs(r14);
    L20:
        if (bNS() == false) goto L22;
        jlb.pvs(this.Wyp, this.mnm);
    L22:
        final Context r5 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        final CvL r6 = this.pvs;
        final String r7 = this.Wyp.neB();
        final com.bytedance.sdk.openadsdk.common.icD r8 = this.rW;
        final com.bytedance.sdk.openadsdk.icD.qh r9 = this.NB;
        if (this.Wyp.cRf() == false) goto L25;
    L28:
        final boolean r10 = true;
    L29:
        com.bytedance.sdk.openadsdk.core.widget.pvs.NB r16 = new AnonymousClass7(this, r5, r6, r7, r8, r9, r10, r15);
        this.gSd = r16;
        this.mnm.setWebViewClient(r16);
        this.gSd.pvs(this.Wyp);
        com.bytedance.sdk.openadsdk.core.widget.pvs.NB r17 = this.gSd;
        if (this.Ju == false) goto L32;
        String r11 = "rewarded_video";
    L33:
        r17.pvs(r11);
        if (this.Wyp.cRf() == false) goto L40;
        SSWebView r18 = this.mnm;
        if (r18 == null) goto L40;
        if (r18.getWebView() == null) goto L40;
        this.mnm.getWebView().setOnTouchListener(new AnonymousClass8(this));
    L40:
        SSWebView r19 = this.mnm;
        if (r19 == null) goto L43;
        final CvL r12 = this.pvs;
        final com.bytedance.sdk.openadsdk.icD.qh r13 = this.NB;
        final com.bytedance.sdk.openadsdk.common.icD r20 = this.rW;
        r19.setWebChromeClient(new AnonymousClass9(this, r12, r13, r20, r15));
    L43:
        pvs(this.mnm);
        if (r3 < 24) goto L46;
        this.mnm.setLayerType(1, null);
    L46:
        this.mnm.setBackgroundColor(-1);
        this.mnm.setDisplayZoomControls(false);
        goto L47
    L32:
        r11 = "fullscreen_interstitial_ad";
        goto L33
    L25:
        if (rCZ.icD(this.Wyp) == true) goto L28;
        r10 = false;
        goto L29
    L9:
        r2 = r14;
        goto L10
    }

    static /* synthetic */ boolean pvs(bNS r0, String r1) {
        return r0.pvs(r1);
    }

    static /* synthetic */ boolean pvs(bNS r0, boolean r1) {
        r0.sP = r1;
        return r1;
    }

    private boolean pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return true;
    L6:
        if (this.Wyp.cRf() == true) goto L8;
        return false;
    L8:
        if (r3.endsWith(".mp4") == false) goto L12;
        return true;
    L12:
        return false;
    }

    static /* synthetic */ int qh(bNS r0) {
        return r0.sq;
    }

    static /* synthetic */ float rCZ(bNS r0) {
        return r0.dX;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.pvs.NB sUS(bNS r0) {
        return r0.gSd;
    }

    static /* synthetic */ boolean sUS(bNS r0, boolean r1) {
        r0.uc = r1;
        return r1;
    }

    static /* synthetic */ boolean so(bNS r0) {
        return r0.thO;
    }

    static /* synthetic */ boolean so(bNS r0, boolean r1) {
        r0.cR = r1;
        return r1;
    }

    static /* synthetic */ float uc(bNS r0) {
        return r0.dyT;
    }

    static /* synthetic */ int vA(bNS r2) {
        int r0 = r2.sq;
        r2.sq = r0 + 1;
        return r0;
    }

    static /* synthetic */ float vG(bNS r0, float r1) {
        r0.gA = r1;
        return r1;
    }

    static /* synthetic */ boolean vG(bNS r0) {
        return r0.sP;
    }

    static /* synthetic */ boolean vG(bNS r0, boolean r1) {
        r0.jhZ = r1;
        return r1;
    }

    static /* synthetic */ void yiw(bNS r0) {
        r0.od();
    }

    static /* synthetic */ boolean yiw(bNS r0, boolean r1) {
        r0.ae = r1;
        return r1;
    }

    static /* synthetic */ long zM(bNS r2) {
        return r2.CvL;
    }

    public boolean CvL() {
        return this.Mxy;
    }

    public void Gp() {
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.so;
        if (r0 == null) goto L6;
        r0.vG();
        this.so.Jd();
        return;
    }

    public void IP() {
        SSWebView r0 = this.mnm;
        if (r0 == null) goto L5;
        gA.pvs(r0.getWebView());
    L5:
        SSWebView r1 = this.vA;
        if (r1 == null) goto L8;
        gA.pvs(r1.getWebView());
    L8:
        long r2 = this.yWX;
        boolean r3 = false;
        if (r2 > 0) goto L11;
    L20:
        this.mnm = null;
        if (this.so != null) goto L23;
    L29:
        CvL r4 = this.pvs;
        if (r4 == null) goto L32;
        r4.qh();
    L32:
        CvL r5 = this.icD;
        if (r5 == null) goto L35;
        r5.qh();
    L35:
        com.bytedance.sdk.openadsdk.icD.qh r6 = this.NB;
        if (r6 != null) goto L38;
    L43:
        DeviceUtils.AudioInfoReceiver.icD(this);
        return;
    L38:
        if (this.Wyp.cRf() == false) goto L40;
    L41:
        r3 = true;
    L42:
        r6.vG(r3);
        goto L43
    L40:
        if (rCZ.icD(this.Wyp) == false) goto L42;
    L23:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.Wyp) == true) goto L29;
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.Wyp) == true) goto L29;
        if (cR.vG(this.Wyp) == true) goto L29;
        this.so.pvs(true);
        this.so.kj();
        goto L29
    L11:
        if (this.SE <= 0) goto L13;
        this.yWX = r2 + (SystemClock.elapsedRealtime() - this.SE);
    L13:
        JSONObject r7 = new JSONObject();
        if (cR.vG(this.Wyp) == false) goto L17;
        int r8 = 7;
    L18:
        r7.put("endcard_overlay_render_type", r8);     // Catch: Throwable -> L45
        goto L19
    L17:
        r8 = 0;
    L19:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.cRf.icD, this.qh, "second_endcard_duration", r7, this.yWX);
        goto L20
    }

    public void Jd(boolean r3) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (this.cRf.od.isFinishing() == true) goto L14;
        this.cRf.dyT.NB(r3);
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L10
        r0.put("endcard_mute", r3);     // Catch: Exception -> L10
        this.pvs.pvs("volumeChange", r0);     // Catch: Exception -> L10
        return;
    L15:
        return;
    }

    public boolean Jd() {
        return this.OhP;
    }

    public void Ju() {
        String r0 = rCZ.sUS(this.Wyp);
        this.Jd = r0;
        String r1 = pvs(r0, this.Wyp, this.kj, this.bNS, this.IP);
        this.Jd = r1;
        if (TextUtils.isEmpty(r1) == true) goto L6;
        this.od = this.Jd.contains("use_second_endcard=1");
        return;
    }

    public SSWebView Mxy() {
        return this.vA;
    }

    public void NB() {
        if (TextUtils.isEmpty(cR.pvs(this.cRf.jhZ, this.Wyp)) == true) goto L5;
        return;
    L5:
        cR r0 = this.Wyp;
        if (r0 == null) goto L24;
        if (r0.XPz() == true) goto L24;
        if (this.BSi != null) goto L24;
        if (bNS() == false) goto L24;
        this.CjQ = this.Wyp.tQ();
        this.BSi = com.bytedance.sdk.openadsdk.Jd.icD.pvs().icD();
        int r1 = com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.BSi, this.CjQ);
        this.ea = r1;
        if (r1 <= 0) goto L16;
        int r2 = 2;
    L17:
        this.ZsW = r2;
        if (TextUtils.isEmpty(this.CjQ) == true) goto L24;
        com.bytedance.sdk.openadsdk.icD.qh r3 = this.NB;
        if (r3 == null) goto L22;
        r3.pvs(this.ZsW);
    L22:
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(this.joF, this.Wyp, "landingpage_endcard", this.BSi, this.CjQ);
        goto L24
    L16:
        r2 = 0;
    L24:
        if (TextUtils.isEmpty(this.Jd) == true) goto L28;
        if (this.Jd.contains("play.google.com/store") == false) goto L28;
    L52:
        this.Mxy = true;
        return;
    L28:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.NB(this.Wyp) == true) goto L52;
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.Wyp) == true) goto L52;
        if (this.vG == true) goto L35;
        return;
    L35:
        if (this.mnm == null) goto L49;
        if (TextUtils.isEmpty(this.Jd) == true) goto L49;
        if (cR.icD(this.Wyp) == false) goto L49;
        if (this.Cwg == false) goto L43;
        return;
    L43:
        String r4 = this.Jd + "&is_pre_render=1";
        Objects.toString(this.mnm.getWebView());
        com.bytedance.sdk.openadsdk.icD.qh r5 = this.NB;
        if (r5 == null) goto L46;
        r5.Jd();
    L46:
        com.bytedance.sdk.openadsdk.utils.vA.pvs(this.mnm, r4);
        this.cRf.dyT.vG(r4);
        this.Cwg = true;
        return;
    L49:
        if (cR.vG(this.Wyp) == false) goto L55;
        this.cRf.Pj.vG();
        return;
    }

    public void NB(boolean r5) {
        this.OhP = true;
        JSONObject r0 = new JSONObject();
        if (cR.vG(this.Wyp) == false) goto L6;
        int r2 = 7;
    L7:
        r0.put("endcard_overlay_render_type", r2);     // Catch: Throwable -> L16
        goto L8
    L6:
        r2 = 0;
    L8:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.Wyp, this.qh, "use_second_endcard", r0);
        this.SE = SystemClock.elapsedRealtime();
        if (cR.vG(this.Wyp) == false) goto L13;
        if (r5 == false) goto L18;
        this.cRf.Pj.so();     // Catch: Exception -> L17
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.Wyp, this.qh, "endcard_close_skip", r0);     // Catch: Exception -> L17
    L18:
        goto L14
    L13:
        this.pvs.pvs("click_endcard_close", null);     // Catch: Exception -> L17
    L14:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = this.cRf;
        r6.Ye.pvs(r6.so);
    }

    public String OT() {
        return this.Jd;
    }

    public boolean Pj() {
        if (this.uc == true) goto L5;
        return false;
    L5:
        if (this.zM.get() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public CvL Wyp() {
        return this.pvs;
    }

    public void ZhG() {
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.so;
        if (r0 == null) goto L6;
        r0.so();
        return;
    }

    public void ae() {
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.so;
        if (r0 == null) goto L6;
        r0.Wyp();
        return;
    }

    public boolean bNS() {
        String r0 = this.Jd;
        if (r0 != null) goto L8;
        return false;
    L8:
        return Uri.parse(r0).getQueryParameterNames().contains("show_landingpage");
    L7:
        return false;
    }

    public void cR() {
        SSWebView r0 = this.mnm;
        if (r0 == null) goto L5;
        r0.qh();
    L5:
        SSWebView r1 = this.vA;
        if (r1 == null) goto L9;
        r1.qh();
    L9:
        if (this.SE <= 0) goto L11;
        this.yWX += SystemClock.elapsedRealtime() - this.SE;
        this.SE = 0;
    L11:
        CvL r2 = this.pvs;
        if (r2 == null) goto L15;
        r2.icD(false);
        icD(this.pvs, false);
        pvs(this.pvs, true, false);
    L15:
        if (this.icD != null) goto L17;
        return;
    L17:
        if (rCZ.vG(this.Wyp) == false) goto L21;
        this.icD.icD(false);
        icD(this.icD, false);
        pvs(this.icD, true, false);
        return;
    }

    public boolean cRf() {
        return this.cGU;
    }

    public void dX() {
        com.bytedance.sdk.openadsdk.icD.qh r0 = this.NB;
        if (r0 == null) goto L6;
        r0.pvs(System.currentTimeMillis());
        return;
    }

    public void dx() {
        Pj.pvs(this.vA, 8);
    }

    public void dyT() {
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.so;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    public boolean gA() {
        CvL r0 = this.pvs;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.so();
    }

    public void gSd() {
        com.bytedance.sdk.openadsdk.icD.qh r0 = this.NB;
        if (r0 == null) goto L6;
        r0.NB();
        return;
    }

    void icD() {
        this.ny = this.cRf.od.findViewById(R.id.content);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.cRf;
        boolean r1 = r0.yiw;
        this.Pj = r1;
        if (r1 == false) goto L7;
        com.bytedance.sdk.openadsdk.common.so r2 = this.dx;
        if (r2 == null) goto L7;
        this.mnm = r2.Jd();
    L13:
        SSWebView r3 = (SSWebView) this.cRf.qD.findViewById(com.bytedance.sdk.openadsdk.utils.kj.mnm);
        this.vA = r3;
        if (r3 != null) goto L16;
    L18:
        Pj.pvs(this.vA, 8);
    L19:
        SSWebView r4 = this.mnm;
        if (r4 == null) goto L22;
        r4.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass1(this));
    L22:
        SSWebView r5 = this.vA;
        if (r5 == null) goto L30;
        r5.setLandingPage(true);
        SSWebView r6 = this.vA;
        if (rCZ.icD(this.Wyp) == false) goto L27;
        String r7 = this.qh;
    L28:
        r6.setTag(r7);
        this.vA.setWebViewClient(new SSWebView.pvs());
        this.vA.setMaterialMeta(this.Wyp.xa());
        return;
    L27:
        r7 = "landingpage_endcard";
        goto L28
    L30:
        return;
    L16:
        if (rCZ.icD(this.Wyp) == false) goto L18;
        this.vA.g_();
        this.vA.setDisplayZoomControls(false);
    L7:
        SSWebView r8 = (SSWebView) r0.qD.findViewById(com.bytedance.sdk.openadsdk.utils.kj.IP);
        this.mnm = r8;
        if (r8 != null) goto L10;
    L12:
        Pj.pvs(this.mnm, 8);
        goto L13
    L10:
        if (cR.icD(this.Wyp) == false) goto L12;
        this.mnm.g_();
        goto L13
    }

    public void icD(int r3) {
        Pj.pvs(this.mnm, r3);
        SSWebView r0 = this.mnm;
        if (r0 == null) goto L6;
        Pj.pvs(r0.getWebView(), r3);
    L6:
        if (this.mnm != null) goto L8;
    L16:
        if (r3 == 0) goto L18;
        return;
    L18:
        if (rCZ.vG(this.Wyp) == false) goto L22;
        sUS();
        return;
    L22:
        return;
    L8:
        if (this.Wyp.cRf() == false) goto L10;
    L11:
        this.mnm.setLandingPage(true);
        SSWebView r1 = this.mnm;
        if (rCZ.icD(this.Wyp) == false) goto L14;
        String r2 = this.qh;
    L15:
        r1.setTag(r2);
        this.mnm.setMaterialMeta(this.Wyp.xa());
        goto L16
    L14:
        r2 = "landingpage_endcard";
        goto L15
    L10:
        if (rCZ.icD(this.Wyp) == false) goto L16;
        goto L11
    }

    public void icD(CvL r3, boolean r4) {
        this.cRf.dyT.Jd(r4);     // Catch: Exception -> L8
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L8
        if (r4 == false) goto L5;
        int r5 = 1;
    L6:
        r0.put("viewStatus", r5);     // Catch: Exception -> L8
        r3.pvs("viewableChange", r0);     // Catch: Exception -> L8
        return;
    L5:
        r5 = 0;
    }

    public void icD(boolean r2) {
        pvs(this.pvs, r2);
    }

    public void jlb() {
        Pj.pvs(this.mnm, 0);
        Pj.pvs(this.vA, 8);
    }

    public com.bytedance.sdk.openadsdk.icD.qh kj() {
        return this.NB;
    }

    public boolean mnm() {
        return this.zM.get();
    }

    public boolean ny() {
        if (cR.vG(this.Wyp) == false) goto L13;
        if (this.od == true) goto L7;
    L11:
        return false;
    L7:
        if (this.OhP == true) goto L11;
        if (this.cRf.Pj.kj() == false) goto L11;
        return true;
    L13:
        if (this.od == true) goto L15;
    L21:
        return false;
    L15:
        if (this.OhP == true) goto L21;
        if (this.zM.get() == false) goto L21;
        if (this.uc == false) goto L21;
        return true;
    }

    public void pvs() {
        if (this.OT == false) goto L5;
        return;
    L5:
        this.OT = true;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.cRf;
        this.kj = r0.cnN;
        this.IP = r0.joF;
        this.bNS = r0.thO;
        long r1 = SystemClock.elapsedRealtime();
        icD();
        this.joF = SystemClock.elapsedRealtime() - r1;
    }

    public void pvs(float r2) {
        Pj.pvs(this.mnm, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.Mxy.yiw
    public void pvs(int r2) {
        int r0 = this.Ca;
        if (r0 > 0) goto L7;
        if (r2 <= 0) goto L7;
        boolean r1 = false;
    L6:
        Jd(r1);
    L10:
        this.Ca = r2;
        return;
    L7:
        if (r0 <= 0) goto L10;
        if (r2 != 0) goto L10;
        r1 = true;
        goto L6
    }

    public void pvs(int r3, int r4) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (this.cRf.od.isFinishing() == true) goto L15;
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L9
        r0.put("width", r3);     // Catch: Exception -> L9
        r0.put("height", r4);     // Catch: Exception -> L9
        this.pvs.pvs("resize", r0);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        Log.e("TTAD.RFWVM", "", e);
        return;
    }

    public void pvs(DownloadListener r2) {
        SSWebView r0 = this.mnm;
        if (r0 == null) goto L8;
        if (r2 == null) goto L9;
        r0.setDownloadListener(r2);
        return;
    L9:
        return;
    }

    public void pvs(SSWebView r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.openadsdk.core.widget.pvs.vG.pvs(this.cRf.od).pvs(false).icD(false).pvs(r4.getWebView());
        r4.setUserAgentString(com.bytedance.sdk.openadsdk.utils.bNS.pvs(r4.getWebView(), BuildConfig.VERSION_CODE));
        r4.setMixedContentMode(0);
    }

    public void pvs(com.bytedance.sdk.openadsdk.Mxy.NB r10, String r11, final com.bytedance.sdk.openadsdk.core.video.vG.icD r12) {
        if (this.mnm != null) goto L5;
        return;
    L5:
        HashMap r0 = new HashMap();
        if (rCZ.icD(this.Wyp) == false) goto L8;
        int r1 = 3;
    L9:
        r0.put("click_scence", r1);
        this.so = jhZ();
        CvL r2 = new CvL(this.cRf.od);
        this.pvs = r2;
        r2.pvs(this.cRf.OhP);
        String r3 = this.Wyp.Sn();
        CvL r4 = this.pvs.icD(this.mnm).pvs(this.Wyp).vG(this.Wyp.neB()).Jd(this.Wyp.HWd());
        int r6 = 7;
        if (this.Wyp.FJ() == false) goto L12;
        int r5 = 7;
    L13:
        CvL r7 = r4.icD(r5).pvs(new icD(this.mnm)).NB(r3).pvs(this.mnm);
        if (bNS() == false) goto L16;
        String r8 = "landingpage_endcard";
    L17:
        r7.icD(r8).pvs(r0).pvs(this.so).pvs(new AnonymousClass13(this, r12));
        HashMap r13 = new HashMap();
        if (rCZ.vG(this.Wyp) == false) goto L20;
        r13.put("click_scence", 2);
    L20:
        CvL r9 = new CvL(this.cRf.od);
        this.icD = r9;
        r9.pvs(this.cRf.OhP);
        CvL r14 = this.icD.icD(this.vA).pvs(this.Wyp).vG(this.Wyp.neB()).Jd(this.Wyp.HWd());
        if (this.Wyp.FJ() == true) goto L24;
        r6 = 5;
    L24:
        CvL r15 = r14.icD(r6).pvs(new icD(this.vA)).pvs(this.vA).NB(r3);
        if (bNS() == false) goto L27;
        r11 = "landingpage_endcard";
    L27:
        r15.icD(r11).pvs(r13).pvs(this.so).pvs(new AnonymousClass15(this)).pvs(new AnonymousClass14(this));
        AnonymousClass1 r16 = null;
        this.pvs.pvs(new vG(this.mnm, r16));
        this.icD.pvs(new vG(this.vA, r16));
        this.pvs.pvs(this.cRf.gSd.Wyp()).pvs(this.cRf.Cwg).pvs(r10).pvs(this.cRf.dyT.mnm()).pvs(new AnonymousClass16(this));
        this.pvs.NB(this.od);
        this.icD.pvs(this.cRf.gSd.Wyp()).pvs(new AnonymousClass17(this));
        return;
    L16:
        r8 = r11;
        goto L17
    L12:
        r5 = 5;
        goto L13
    L8:
        r1 = 2;
        goto L9
    }

    public void pvs(com.bytedance.sdk.openadsdk.common.so r1) {
        this.dx = r1;
    }

    public void pvs(CvL r2, boolean r3) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (this.cRf.od.isFinishing() == true) goto L10;
        r2.icD(r3);
        return;
    }

    public void pvs(CvL r3, boolean r4, boolean r5) {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L13
        r0.put("endcard_mute", r4);     // Catch: Exception -> L13
        r0.put("endcard_show", r5);     // Catch: Exception -> L13
        com.bytedance.sdk.openadsdk.activity.sUS r6 = this.cRf.elv;     // Catch: Exception -> L13
        if (r6 == null) goto L5;
        r0.put("multi_ads_show", r6.ny().sUS());     // Catch: Exception -> L13
    L5:
        r3.pvs("endcard_control_event", r0);     // Catch: Exception -> L13
        if (r5 == true) goto L8;
        this.thO = false;     // Catch: Exception -> L13
        return;
    L8:
        if (this.uc == true) goto L15;
        this.thO = true;     // Catch: Exception -> L13
        return;
    L15:
        return;
    }

    public void pvs(String r2, final com.bytedance.sdk.openadsdk.core.video.vG.icD r3) {
        pvs(r2, new AnonymousClass10(this));
        if (rCZ.qh(this.cRf.icD) == false) goto L5;
        pvs(this.vA);
        this.cRf.dyT.pvs(new AnonymousClass11(this, r3));
    L5:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.cRf;
        r4.dyT.pvs(r4.Cwg);
        pvs(new AnonymousClass12(this, r3));
    }

    public void pvs(boolean r1) {
        this.vG = r1;
    }

    public void pvs(boolean r2, int r3, String r4) {
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.so;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L8;
        r0.icD();
        return;
    L8:
        r0.pvs(r3, r4);
    }

    public void pvs(boolean r2, boolean r3) {
        pvs(this.pvs, r2, r3);
    }

    public boolean qD() {
        return this.qD;
    }

    public CvL qh() {
        return this.icD;
    }

    public String rCZ() {
        return this.yiw;
    }

    public boolean sP() {
        SSWebView r0 = this.mnm;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.getWebView() == null) goto L11;
        return false;
    L11:
        return true;
    }

    public void sUS() {
        com.bykv.vk.openvk.component.video.api.vG.icD r0 = this.Wyp.od();
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = r0.kj();
        this.neB = r1;
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return;
    L8:
        this.neB = pvs(this.neB, this.Wyp, this.kj, this.bNS, this.IP);
        final Context r3 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        final CvL r4 = this.icD;
        final String r5 = this.Wyp.neB();
        final com.bytedance.sdk.openadsdk.icD.qh r6 = this.NB;
        if (this.Wyp.cRf() == false) goto L11;
    L14:
        final boolean r7 = true;
    L15:
        com.bytedance.sdk.openadsdk.core.widget.pvs.NB r2 = new AnonymousClass2(this, r3, r4, r5, r6, r7);
        this.vA.setWebViewClient(r2);
        SSWebView r8 = this.vA;
        final CvL r9 = this.icD;
        final com.bytedance.sdk.openadsdk.icD.qh r10 = this.NB;
        r8.setWebChromeClient(new AnonymousClass3(this, r9, r10));
        com.bytedance.sdk.openadsdk.utils.vA.pvs(this.vA, this.neB);
        this.rCZ = true;
        return;
    L11:
        if (rCZ.icD(this.Wyp) == true) goto L14;
        r7 = false;
        goto L15
    }

    public SSWebView so() {
        return this.mnm;
    }

    public int uc() {
        return this.sUS;
    }

    public void vA() {
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.so;
        if (r0 == null) goto L5;
        r0.Mxy();
    L5:
        com.bytedance.sdk.openadsdk.icD.qh r1 = this.NB;
        if (r1 == null) goto L9;
        r1.so();
        return;
    }

    public void vG(boolean r2) {
        icD(this.pvs, r2);
    }

    public boolean vG() {
        return this.jhZ;
    }

    public void yiw() {
        if (this.mnm != null) goto L5;
        return;
    L5:
        this.zM.set(this.rCZ);
        if (this.vA.getVisibility() == 0) goto L8;
    L11:
        this.cRf.cRf.vG(false);
        this.cRf.dyT.NB();
        pvs(this.pvs, true, false);
        icD(this.pvs, false);
        pvs(this.pvs, false);
        this.mnm.kj();
        if (this.rCZ == false) goto L17;
        this.vA.setVisibility(0);
        pvs(this.icD, this.cRf.ea, true);
        icD(this.icD, true);
        pvs(this.icD, true);
        this.cRf.SE.removeMessages(600);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.cRf;
        if (r0.sP.icD(r0.Zm) == true) goto L20;
        this.cRf.Zm.dyT();
    L20:
        this.cGU = true;
        return;
    L17:
        if (this.cRf.dyT.zM() == false) goto L19;
        this.cRf.dyT.icD(5);
    L19:
        this.cRf.sP.Jd();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.cRf;
        r1.Ye.pvs(r1.so);
        goto L20
    L8:
        if (this.rCZ == false) goto L11;
        OhP();
    }

    public void zM() {
        SSWebView r0 = this.mnm;
        if (r0 == null) goto L5;
        r0.Mxy();
    L5:
        SSWebView r1 = this.vA;
        if (r1 == null) goto L9;
        r1.Mxy();
    L9:
        if (this.SE != 0) goto L11;
        this.SE = SystemClock.elapsedRealtime();
    L11:
        CvL r2 = this.pvs;
        if (r2 == null) goto L20;
        r2.Wyp();
        SSWebView r3 = this.mnm;
        if (r3 == null) goto L20;
        if (r3.getVisibility() != 0) goto L18;
        this.pvs.icD(true);
        icD(this.pvs, true);
        pvs(this.pvs, false, true);
        goto L20
    L18:
        this.pvs.icD(false);
        icD(this.pvs, false);
        pvs(this.pvs, true, false);
    L20:
        if (this.icD != null) goto L22;
    L33:
        com.bytedance.sdk.openadsdk.icD.qh r4 = this.NB;
        if (r4 == null) goto L37;
        r4.yiw();
        return;
    L37:
        return;
    L22:
        if (rCZ.vG(this.Wyp) == false) goto L33;
        this.icD.Wyp();
        SSWebView r5 = this.vA;
        if (r5 == null) goto L33;
        if (r5.getVisibility() != 0) goto L32;
        this.icD.icD(true);
        icD(this.icD, true);
        pvs(this.icD, false, true);
        if (this.qD == true) goto L33;
        if (this.cRf.icD.fl() == false) goto L33;
        OhP();
        goto L33
    L32:
        this.icD.icD(false);
        icD(this.icD, false);
        pvs(this.icD, true, false);
        goto L33
    }
}
