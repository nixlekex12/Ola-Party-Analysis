package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.a;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.gA;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class mnm implements Handler.Callback {
    private int BSi;
    private volatile int CjQ;
    private ImageView CvL;
    private View Gp;
    com.bytedance.sdk.openadsdk.core.icD.icD IP;
    FrameLayout Jd;
    com.bytedance.sdk.openadsdk.core.icD.pvs Ju;
    ObjectAnimator Mxy;
    View NB;
    private CvL OT;
    private final AtomicBoolean OhP;
    private com.bytedance.sdk.openadsdk.common.icD OyE;
    private final com.bytedance.sdk.openadsdk.core.video.vG.icD Pj;
    private com.bytedance.sdk.openadsdk.core.widget.pvs.NB SE;
    ObjectAnimator Wyp;
    private FrameLayout ZhG;
    private volatile int ZsW;
    private long ae;
    private Handler bNS;
    private TextView cR;
    private final View cRf;
    private int cnN;
    private View dX;
    private String dx;
    private LandingPageLoadingLayout dyT;
    private volatile int ea;
    private final AtomicBoolean gA;
    private com.com.bytedance.overseas.sdk.pvs.vG gSd;
    FrameLayout icD;
    private boolean jhZ;
    private final Activity jlb;
    com.bykv.vk.openvk.component.video.api.Jd.vG.pvs kj;
    private View mnm;
    private SSWebView ny;
    private boolean od;
    ImageView pvs;
    private com.bytedance.sdk.openadsdk.icD.qh qD;
    ObjectAnimator qh;
    private TextView rCZ;
    private int sP;
    RelativeLayout sUS;
    FrameLayout so;
    private ILoader sq;
    private TTRoundRectImageView uc;
    private View vA;
    TextView vG;
    private String yWX;
    final cR yiw;
    private TextView zM;

    public mnm(final Activity r17, final cR r18, String r19, FrameLayout r20, com.bytedance.sdk.openadsdk.core.video.vG.icD r21, View r22) {
        this.gA = new AtomicBoolean(false);
        this.OhP = new AtomicBoolean(false);
        this.ea = 0;
        this.ZsW = 0;
        this.CjQ = 0;
        this.jlb = r17;
        this.yiw = r18;
        this.dx = r19;
        this.Pj = r21;
        this.cRf = r22;
        this.sP = jlb.pvs(r19);
        if (r18 == null) goto L6;
        this.yWX = r18.tQ();
    L6:
        if (TextUtils.isEmpty(this.yWX) == true) goto L12;
        this.sq = com.bytedance.sdk.openadsdk.Jd.icD.pvs().icD();
        int r2 = com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.sq, this.yWX);
        this.BSi = r2;
        if (r2 <= 0) goto L10;
        int r3 = 2;
    L11:
        this.cnN = r3;
        goto L12
    L10:
        r3 = 0;
    L12:
        boolean r11 = vG(r18);
        boolean r12 = Jd(r18);
        if (icD(r18) == false) goto L16;
        String r4 = "landingpage_split_screen";
    L15:
        this.dx = r4;
    L20:
        this.Ju = new com.bytedance.sdk.openadsdk.core.icD.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), r18, this.dx, jlb.pvs(r19));
        HashMap r13 = new HashMap();
        r13.put("click_scence", 1);
        this.Ju.pvs(r13);
        View r14 = r17.findViewById(R.id.content);
        this.Ju.pvs(r14);
        final String r5 = this.dx;
        final int r6 = jlb.pvs(r19);
        final boolean r7 = true;
        com.bytedance.sdk.openadsdk.core.icD.icD r15 = new AnonymousClass1(this, r17, r18, r5, r6, r7, r18);
        this.IP = r15;
        r15.pvs(r13);
        this.IP.pvs(r14);
        this.so = r20;
        if (r11 == true) goto L28;
        if (r12 == true) goto L28;
        return;
    L28:
        Handler r0 = new Handler(Looper.getMainLooper(), this);     // Catch: Exception -> L25
        this.bNS = r0;     // Catch: Exception -> L25
        r0.sendMessage(r0.obtainMessage(100, 0, 0));     // Catch: Exception -> L25
        return;
    L25:
        e = move-exception;
        Log.e("LandingPageModel", "LandingPageModel: ", e);
        return;
    L16:
        if (r11 == false) goto L18;
        r4 = "landingpage_direct";
        goto L15
    L18:
        if (r12 == false) goto L20;
        r4 = "aggregate_page";
        goto L15
    }

    static /* synthetic */ int IP(mnm r2) {
        int r0 = r2.ea;
        r2.ea = r0 + 1;
        return r0;
    }

    private void IP() {
        if (vG() == false) goto L6;
        this.dX.setVisibility(0);
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.CvL, "translationY", new float[]{16.0f, 0.0f}).setDuration(500);
        this.Mxy = r0;
        r0.setRepeatMode(2);
        this.Mxy.setRepeatCount(-1);
        this.Mxy.start();
        this.dX.setClickable(true);
        this.dX.setOnTouchListener(new AnonymousClass4(this));
        this.dX.setOnClickListener(this.IP);
    L6:
        if (bNS() == true) goto L21;
        this.so.setVisibility(8);
        this.icD.setVisibility(0);
        this.pvs.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.pvs.setOnClickListener(new AnonymousClass5(this));
        cR r1 = this.yiw;
        if (r1 == null) goto L21;
        if (r1.BSi() == null) goto L21;
        if (this.yiw.BSi().size() <= 0) goto L21;
        if (this.yiw.BSi().get(0) == null) goto L21;
        if (TextUtils.isEmpty(this.yiw.BSi().get(0).pvs()) == true) goto L21;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.yiw.BSi().get(0), this.pvs, this.yiw);
    L21:
        String r2 = this.yiw.BSi().get(0).pvs();     // Catch: Exception -> L20
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs().pvs(r2).pvs(this.yiw.BSi().get(0).icD()).icD(this.yiw.BSi().get(0).vG()).NB(Pj.Jd(com.bytedance.sdk.openadsdk.core.mnm.pvs())).Jd(Pj.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs())).vG(2).pvs(new AnonymousClass7(this)).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(this.yiw, r2, new AnonymousClass6(this)));     // Catch: Exception -> L20
        return;
    }

    static /* synthetic */ String Jd(mnm r0) {
        return r0.dx;
    }

    public static boolean Jd(cR r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.mnm() != 33) goto L9;
        return true;
    L9:
        return false;
    }

    static /* synthetic */ String Ju(mnm r0) {
        return r0.yWX;
    }

    private void Ju() {
        if (vG(this.yiw) == true) goto L7;
        if (Jd(this.yiw) == true) goto L7;
        return;
    L7:
        if ((this.jlb instanceof com.bytedance.sdk.openadsdk.core.video.vG.icD) == false) goto L11;
        this.Pj.qh();
        this.Pj.kj();
        return;
    }

    static /* synthetic */ int Mxy(mnm r0) {
        return r0.ZsW;
    }

    private void Mxy() {
        CvL r0 = new CvL(this.jlb);
        this.OT = r0;
        CvL r1 = r0.icD(this.ny).vG(this.yiw.neB()).Jd(this.yiw.HWd()).pvs(this.yiw);
        if (Jd(this.yiw) == false) goto L5;
        int r2 = this.sP;
    L6:
        r1.icD(r2).pvs(this.yiw.sP()).icD(this.dx).NB(this.yiw.Sn()).pvs(this.ny).pvs(new AnonymousClass15(this));
        return;
    L5:
        r2 = -1;
        goto L6
    }

    public static boolean Mxy(cR r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().ny() == true) goto L8;
    L17:
        return false;
    L8:
        if (r2.cRf() == false) goto L17;
        if (icD(r2) == true) goto L17;
        if (vG(r2) == true) goto L17;
        if (Jd(r2) == true) goto L17;
        return true;
    }

    static /* synthetic */ long NB(mnm r2) {
        return r2.ae;
    }

    public static boolean NB(cR r1) {
        if (vG(r1) == true) goto L5;
        return false;
    L5:
        if (so(r1) == true) goto L10;
        return true;
    L10:
        return false;
    }

    static /* synthetic */ SSWebView OT(mnm r0) {
        return r0.ny;
    }

    static /* synthetic */ int Wyp(mnm r0) {
        return r0.ea;
    }

    private void Wyp() {
        if (this.gA.get() == false) goto L5;
        return;
    L5:
        if (this.OhP.get() == true) goto L10;
        this.gA.set(true);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.yiw, this.dx, System.currentTimeMillis() - this.ae, true);
        qh();
        return;
    }

    static /* synthetic */ View ZhG(mnm r0) {
        return r0.dX;
    }

    static /* synthetic */ ILoader bNS(mnm r0) {
        return r0.sq;
    }

    private boolean bNS() {
        return cR.NB(this.yiw);
    }

    static /* synthetic */ Activity cR(mnm r0) {
        return r0.jlb;
    }

    static /* synthetic */ boolean dyT(mnm r0) {
        return r0.bNS();
    }

    public static boolean icD(cR r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.jhZ() == 3) goto L8;
    L18:
        return false;
    L8:
        if (r4.mnm() != 6) goto L18;
        if (rCZ.icD(r4) == true) goto L18;
        if (r4.rcB() != 1) goto L18;
        if (r4.UYh() != 0.0f) goto L16;
    L17:
        return true;
    L16:
        if (r4.UYh() != 100.0f) goto L18;
        goto L17
    }

    static /* synthetic */ boolean icD(mnm r0) {
        return r0.jhZ;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.vG.icD kj(mnm r0) {
        return r0.Pj;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kj() {
        if (this.gA.get() == false) goto L5;
        return;
    L5:
        Ju();
        this.OhP.set(true);
        this.Pj.so();
        LandingPageLoadingLayout r0 = this.dyT;
        if (r0 == null) goto L9;
        r0.icD();
    L9:
        if (Jd(this.yiw) == false) goto L16;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), this.yiw, this.dx, "show_agg_backup");
        View r1 = this.vA;
        if (r1 == null) goto L26;
        r1.setVisibility(0);
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.vA.getLayoutParams();
        r2.addRule(13);
        r2.addRule(10, 0);
        this.vA.setLayoutParams(r2);
        RelativeLayout r3 = this.sUS;
        if (r3 == null) goto L25;
        r3.setOnClickListener(new AnonymousClass3(this));
        return;
    L25:
        return;
    L26:
        return;
    L16:
        this.mnm.setVisibility(0);
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) this.mnm.getLayoutParams();
        r4.addRule(13);
        r4.addRule(10, 0);
        this.mnm.setLayoutParams(r4);
        if (this.yiw.ea() != null) goto L19;
    L21:
        this.cR.setText(this.yiw.OhP());
        this.zM.setText(this.yiw.rW());
        if (this.rCZ == null) goto L27;
        icD();
        this.rCZ.setClickable(true);
        this.rCZ.setOnClickListener(this.Ju);
        this.rCZ.setOnTouchListener(this.Ju);
        return;
    L27:
        return;
    L19:
        if (TextUtils.isEmpty(this.yiw.ea().pvs()) == true) goto L21;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.yiw.ea().pvs(), this.yiw.ea().icD(), this.yiw.ea().vG(), this.uc, this.yiw);
        goto L21
    }

    static /* synthetic */ int mnm(mnm r2) {
        int r0 = r2.ZsW;
        r2.ZsW = r0 + 1;
        return r0;
    }

    static /* synthetic */ FrameLayout ny(mnm r0) {
        return r0.ZhG;
    }

    static /* synthetic */ long pvs(mnm r0, long r1) {
        r0.ae = r1;
        return r1;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.pvs.NB pvs(mnm r0) {
        return r0.SE;
    }

    public static boolean pvs(cR r2) {
        if (r2 != null) goto L5;
    L17:
        return false;
    L5:
        if (so(r2) == true) goto L17;
        if (vG(r2) == false) goto L10;
        return true;
    L10:
        if (icD(r2) == false) goto L12;
        return true;
    L12:
        if (Jd(r2) == true) goto L19;
        return false;
    L19:
        return true;
    }

    static /* synthetic */ boolean pvs(mnm r0, boolean r1) {
        r0.jhZ = r1;
        return r1;
    }

    private void qh() {
        this.sUS.setVisibility(8);
        if (vG(this.yiw) == false) goto L5;
        return;
    L5:
        if (Jd(this.yiw) == false) goto L7;
        return;
    L7:
        if (vG() == false) goto L13;
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this, "timeVisible", new float[]{0.0f, 1.0f});
        this.qh = r0;
        r0.setDuration(100);
        this.qh.addUpdateListener(new AnonymousClass2(this));
        this.qh.start();
        return;
    }

    static /* synthetic */ void qh(mnm r0) {
        r0.Wyp();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.icD.qh rCZ(mnm r0) {
        return r0.qD;
    }

    static /* synthetic */ void sUS(mnm r0) {
        r0.kj();
    }

    public static boolean sUS(cR r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.eOd() != 1) goto L6;
        return false;
    L6:
        if (yiw(r2) == false) goto L11;
        return true;
    L11:
        return false;
    }

    static /* synthetic */ int so(mnm r0) {
        return r0.CjQ;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void so() {
        SSWebView r0 = this.ny;
        if (r0 == null) goto L22;
        if (r0.getWebView() == null) goto L22;
        com.bytedance.sdk.openadsdk.core.widget.pvs.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()).pvs(false).icD(false).pvs(this.ny.getWebView());
        SSWebView r1 = this.ny;
        if (r1 != null) goto L9;
    L14:
        Mxy();
        this.ny.setLandingPage(true);
        this.ny.setTag(this.dx);
        this.ny.setMaterialMeta(this.yiw.xa());
        final Context r6 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        final CvL r7 = this.OT;
        final String r8 = this.yiw.neB();
        final com.bytedance.sdk.openadsdk.common.icD r9 = this.OyE;
        final com.bytedance.sdk.openadsdk.icD.qh r10 = this.qD;
        final boolean r11 = true;
        com.bytedance.sdk.openadsdk.core.widget.pvs.NB r2 = new AnonymousClass10(this, r6, r7, r8, r9, r10, r11);
        this.SE = r2;
        this.ny.setWebViewClient(r2);
        this.SE.pvs(this.yiw);
        this.SE.pvs(this.dx);
        SSWebView r3 = this.ny;
        final CvL r4 = this.OT;
        final com.bytedance.sdk.openadsdk.icD.qh r5 = this.qD;
        final com.bytedance.sdk.openadsdk.common.icD r12 = this.OyE;
        r3.setWebChromeClient(new AnonymousClass11(this, r4, r5, r12));
        if (this.gSd != null) goto L17;
        this.gSd = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), this.yiw, this.dx);
    L17:
        this.ny.setDownloadListener(new AnonymousClass12(this));
        SSWebView r13 = this.ny;
        r13.setUserAgentString(com.bytedance.sdk.openadsdk.utils.bNS.pvs(r13.getWebView(), BuildConfig.VERSION_CODE));
        int r14 = Build.VERSION.SDK_INT;
        this.ny.setMixedContentMode(0);
        if (r14 < 23) goto L20;
        a.a(this.ny.getWebView(), new AnonymousClass13(this));
    L20:
        this.ny.getWebView().setOnTouchListener(new AnonymousClass14(this));
        this.ny.getWebView().setOnClickListener(this.IP);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.yiw, this.dx, this.cnN);
        com.bytedance.sdk.openadsdk.utils.vA.pvs(this.ny, this.yiw.CjQ());
        this.od = true;
        goto L22
    L9:
        if (r1.getWebView() == null) goto L14;
        com.bytedance.sdk.openadsdk.icD.qh r15 = new com.bytedance.sdk.openadsdk.icD.qh(this.yiw, this.ny.getWebView(), new AnonymousClass9(this), this.cnN).pvs(true);
        this.qD = r15;
        r15.pvs(this.dx);
        com.bytedance.sdk.openadsdk.common.icD r16 = jlb.pvs(this.yiw, this.ny, this.jlb, this.dx);
        this.OyE = r16;
        if (r16 == null) goto L13;
        r16.pvs(this.dx);
    L13:
        jlb.pvs(this.yiw, this.ny);
    L22:
        if (this.ny == null) goto L27;
        LandingPageLoadingLayout r17 = this.dyT;
        if (r17 == null) goto L28;
        r17.pvs();
        return;
    L28:
        return;
    }

    public static boolean so(cR r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.mnm() != 19) goto L9;
        return true;
    L9:
        return false;
    }

    static /* synthetic */ com.com.bytedance.overseas.sdk.pvs.vG uc(mnm r0) {
        return r0.gSd;
    }

    static /* synthetic */ int vA(mnm r2) {
        int r0 = r2.CjQ;
        r2.CjQ = r0 + 1;
        return r0;
    }

    static /* synthetic */ AtomicBoolean vG(mnm r0) {
        return r0.gA;
    }

    public static boolean vG(cR r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (so(r4) == false) goto L9;
        return true;
    L9:
        if (r4.jhZ() == 3) goto L11;
    L19:
        return false;
    L11:
        if (r4.mnm() != 5) goto L19;
        if (rCZ.icD(r4) == true) goto L19;
        if (r4.UYh() != 0.0f) goto L17;
    L18:
        return true;
    L17:
        if (r4.UYh() != 100.0f) goto L19;
        goto L18
    }

    static /* synthetic */ int yiw(mnm r0) {
        return r0.BSi;
    }

    public static boolean yiw(cR r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.mnm() != 19) goto L6;
        return true;
    L6:
        if (r2.mnm() != 20) goto L12;
        return true;
    L12:
        return false;
    }

    static /* synthetic */ LandingPageLoadingLayout zM(mnm r0) {
        return r0.dyT;
    }

    public void Jd() {
        FrameLayout r0 = this.ZhG;
        if (r0 == null) goto L8;
        r0.setVisibility(8);
        View r1 = this.Gp;
        if (r1 == null) goto L9;
        r1.setVisibility(0);
        return;
    L9:
        return;
    }

    public void NB() {
        com.bytedance.sdk.openadsdk.icD.qh r0 = this.qD;
        if (r0 == null) goto L7;
        SSWebView r1 = this.ny;
        if (r1 == null) goto L7;
        r0.pvs(r1);
    L7:
        Handler r2 = this.bNS;
        if (r2 == null) goto L10;
        r2.removeCallbacksAndMessages(null);
    L10:
        ObjectAnimator r3 = this.Wyp;
        if (r3 == null) goto L13;
        r3.removeAllUpdateListeners();
        this.Wyp.cancel();
    L13:
        ObjectAnimator r4 = this.qh;
        if (r4 == null) goto L16;
        r4.removeAllUpdateListeners();
        this.qh.cancel();
    L16:
        LandingPageLoadingLayout r5 = this.dyT;
        if (r5 == null) goto L19;
        r5.icD();
    L19:
        ObjectAnimator r6 = this.Mxy;
        if (r6 == null) goto L22;
        r6.cancel();
    L22:
        SSWebView r7 = this.ny;
        if (r7 == null) goto L25;
        gA.pvs(r7.getWebView());
    L25:
        this.ny = null;
        CvL r8 = this.OT;
        if (r8 == null) goto L28;
        r8.qh();
    L28:
        com.bytedance.sdk.openadsdk.icD.qh r9 = this.qD;
        if (r9 == null) goto L32;
        r9.vG(true);
    L32:
        if (TextUtils.isEmpty(this.yWX) == false) goto L34;
    L36:
        com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.sq);
        return;
    L34:
        if (this.od == false) goto L36;
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(this.ZsW, this.ea, this.yiw);
        goto L36
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message r12) {
        if (r12.what != 100) goto L30;
        int r13 = r12.arg1;
        long r3 = 20;
        if (vG(this.yiw) == false) goto L12;
        cR r0 = this.yiw;
        if (r0 == null) goto L12;
        if (r0.Mxy() == null) goto L12;
        r3 = this.yiw.Mxy().icD();
    L18:
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r1 = this.kj;
        if (r1 == null) goto L21;
        r1.pvs(((long) r13) * 1000, r3 * 1000);
    L21:
        long r7 = r13;
        if (r7 < r3) goto L26;
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r14 = this.kj;
        if (r14 == null) goto L30;
        r14.pvs(r3 * 1000, 100);
        goto L30
    L26:
        if (r7 >= r3) goto L30;
        if (this.bNS == null) goto L30;
        Message r2 = Message.obtain();
        r2.what = 100;
        r2.arg1 = r13 + 1;
        this.bNS.sendMessageDelayed(r2, 1000);
    L12:
        if (Jd(this.yiw) == false) goto L18;
        cR r4 = this.yiw;
        if (r4 == null) goto L18;
        if (r4.Mxy() == null) goto L18;
        r3 = this.yiw.Mxy().Jd();
    L30:
        return true;
    }

    protected void icD() {
        cR r0 = this.yiw;
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r0.Cwg()) == true) goto L9;
        this.rCZ.setText(this.yiw.Cwg());
        return;
    }

    public void pvs() {
        Long r0 = Long.valueOf(SystemClock.elapsedRealtime());
        SSWebView r1 = (SSWebView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.rCZ);
        this.ny = r1;
        if (r1 != null) goto L5;
    L7:
        Pj.pvs(this.ny, 8);
    L8:
        this.ZhG = (FrameLayout) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.uc);
        this.dyT = (LandingPageLoadingLayout) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.dyT);
        this.dX = this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.OT);
        this.CvL = (ImageView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.ny);
        this.Gp = this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.Pj);
        this.icD = (FrameLayout) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.cR);
        this.pvs = (ImageView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.zM);
        this.sUS = (RelativeLayout) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.ZhG);
        this.vG = (TextView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.wS);
        this.Jd = (FrameLayout) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.Wyp);
        View r2 = this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.dX);
        this.mnm = r2;
        if (r2 != null) goto L11;
        this.mnm = this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.sP);
    L11:
        this.vA = this.jlb.findViewById(com.bytedance.sdk.openadsdk.utils.kj.CvL);
        this.cR = (TextView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.ae);
        this.zM = (TextView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.gA);
        this.uc = (TTRoundRectImageView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.Gp);
        this.rCZ = (TextView) this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.jlb);
        if (this.vG != null) goto L14;
    L16:
        this.NB = this.cRf.findViewById(com.bytedance.sdk.openadsdk.utils.kj.dx);
        if (vG(this.yiw) == true) goto L23;
        if (icD(this.yiw) == true) goto L23;
        if (Jd(this.yiw) == true) goto L23;
    L32:
        so();
        if (icD(this.yiw) == false) goto L38;
        IP();
        if (vG() == true) goto L38;
        LinearLayout.LayoutParams r3 = (LinearLayout.LayoutParams) this.ZhG.getLayoutParams();
        r3.weight = 2.33f;
        this.ZhG.setLayoutParams(r3);
    L38:
        if (vG(this.yiw) == false) goto L40;
    L41:
        View r4 = this.Gp;
        if (r4 == null) goto L44;
        r4.setVisibility(8);
    L44:
        LandingPageLoadingLayout r5 = this.dyT;
        if (r5 == null) goto L47;
        r5.pvs(this.yiw, this.dx);
    L47:
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(SystemClock.elapsedRealtime() - r0.longValue(), this.yiw, this.dx, this.sq, this.yWX);
        return;
    L40:
        if (Jd(this.yiw) == false) goto L44;
    L23:
        if (this.yiw.Mxy() == null) goto L32;
        View r6 = this.NB;
        if (r6 == null) goto L28;
        r6.setVisibility(8);
    L28:
        if (Jd(this.yiw) == false) goto L30;
        long r7 = this.yiw.Mxy().vG();
    L31:
        com.bytedance.sdk.openadsdk.core.Ju.vG().postDelayed(new AnonymousClass8(this), r7 * 1000);
        goto L32
    L30:
        r7 = this.yiw.Mxy().pvs();
        goto L31
    L14:
        if (this.yiw.Mxy() == null) goto L16;
        this.vG.setText(this.yiw.Mxy().NB());
        goto L16
    L5:
        if (cR.pvs(this.yiw) == true) goto L7;
        this.ny.g_();
        goto L8
    }

    public void pvs(float r1) {
        this.Pj.Mxy();     // Catch: Throwable -> L4
        return;
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r1) {
        this.kj = r1;
    }

    public void sUS() {
        CvL r0 = this.OT;
        if (r0 == null) goto L5;
        r0.Wyp();
    L5:
        com.bytedance.sdk.openadsdk.icD.qh r1 = this.qD;
        if (r1 == null) goto L9;
        r1.yiw();
        return;
    }

    public boolean vG() {
        if (this.yiw.Ye() != 15) goto L5;
        return true;
    L5:
        if (this.yiw.Ye() == 16) goto L11;
        return false;
    L11:
        return true;
    }

    public void yiw() {
        com.bytedance.sdk.openadsdk.icD.qh r0 = this.qD;
        if (r0 == null) goto L6;
        r0.so();
        return;
    }
}
