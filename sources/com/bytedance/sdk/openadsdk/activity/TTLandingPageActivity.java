package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.common.Mxy;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.qh;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.gA;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.bNS;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.vA;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTLandingPageActivity extends TTBaseActivity implements com.bytedance.sdk.openadsdk.yiw.Jd {
    private int CvL;
    private int Gp;
    private String IP;
    final AtomicBoolean Jd;
    private PAGProgressBar Ju;
    private TextView Mxy;
    final AtomicBoolean NB;
    private final AtomicBoolean OT;
    private LandingPageLoadingLayout Pj;
    private Context Wyp;
    private ILoader ZhG;
    private final AtomicInteger ae;
    private String bNS;
    private String cR;
    private boolean cRf;
    private final AtomicInteger dX;
    private Mxy dx;
    private final AtomicInteger dyT;
    private boolean gA;
    private com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs gSd;
    TTAdDislikeDialog icD;
    private qh jlb;
    private Button kj;
    private CvL mnm;
    private String ny;
    private String od;
    com.bytedance.sdk.openadsdk.icD.qh pvs;
    private com.bytedance.sdk.openadsdk.common.icD qD;
    private PangleViewStub qh;
    private String rCZ;
    private com.bytedance.sdk.openadsdk.utils.qh sP;
    private SSWebView sUS;
    private ImageView so;
    private com.com.bytedance.overseas.sdk.pvs.vG uc;
    private int vA;
    TTAdDislikeToast vG;
    private cR zM;

    public TTLandingPageActivity() {
        this.OT = new AtomicBoolean(true);
        this.dyT = new AtomicInteger(0);
        this.dX = new AtomicInteger(0);
        this.ae = new AtomicInteger(0);
        this.Jd = new AtomicBoolean(false);
        this.NB = new AtomicBoolean(false);
        this.od = "ダウンロード";
    }

    static /* synthetic */ com.com.bytedance.overseas.sdk.pvs.vG IP(TTLandingPageActivity r0) {
        return r0.uc;
    }

    private String Jd() {
        cR r0 = this.zM;
        if (r0 == null) goto L8;
        if (TextUtils.isEmpty(r0.Cwg()) == true) goto L8;
        this.od = this.zM.Cwg();
    L8:
        return this.od;
    }

    static /* synthetic */ AtomicInteger Jd(TTLandingPageActivity r0) {
        return r0.dyT;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs Ju(TTLandingPageActivity r0) {
        return r0.gSd;
    }

    static /* synthetic */ ILoader Mxy(TTLandingPageActivity r0) {
        return r0.ZhG;
    }

    private void Mxy() {
    L9:
        th = move-exception;
        ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        return;
    L3:
        if (this.icD != null) goto L5;
        TTAdDislikeDialog r0 = new TTAdDislikeDialog(this.Wyp, this.zM);     // Catch: Throwable -> L9
        this.icD = r0;     // Catch: Throwable -> L9
        r0.setDislikeSource("landing_page");     // Catch: Throwable -> L9
        this.icD.setCallback(new AnonymousClass13(this));     // Catch: Throwable -> L9
    L5:
        FrameLayout r1 = (FrameLayout) findViewById(R.id.content);     // Catch: Throwable -> L9
        r1.addView(this.icD);     // Catch: Throwable -> L9
        if (this.vG != null) goto L14;
        TTAdDislikeToast r2 = new TTAdDislikeToast(this.Wyp);     // Catch: Throwable -> L9
        this.vG = r2;     // Catch: Throwable -> L9
        r1.addView(r2);     // Catch: Throwable -> L9
        return;
    }

    static /* synthetic */ cR NB(TTLandingPageActivity r0) {
        return r0.zM;
    }

    private void NB() {
        SSWebView r0 = (SSWebView) findViewById(kj.sq);
        this.sUS = r0;
        jlb.pvs(this.zM, r0);
        this.qh = (PangleViewStub) findViewById(kj.thO);
        PangleViewStub r1 = (PangleViewStub) findViewById(kj.rW);
        PangleViewStub r2 = (PangleViewStub) findViewById(kj.Cwg);
        LandingPageLoadingLayout r3 = (LandingPageLoadingLayout) findViewById(520093721);
        this.Pj = r3;
        if (r3 == null) goto L6;
        r3.pvs(this.zM, this.cR, true);
        this.Pj.pvs();
    L6:
        if (this.gA == false) goto L9;
        PangleViewStub r4 = (PangleViewStub) findViewById(kj.neB);
        PangleViewStub r5 = (PangleViewStub) findViewById(kj.qd);
        r4.setVisibility(0);
        r5.setVisibility(0);
        RelativeLayout r6 = (RelativeLayout) findViewById(kj.Ca);
        LinearLayout r7 = (LinearLayout) findViewById(kj.tQ);
        qh r8 = new qh(this, r6, this.zM);
        this.jlb = r8;
        ImageView r9 = r8.vG();
        this.so = r9;
        r9.setOnClickListener(new AnonymousClass7(this));
        this.dx = new Mxy(this, r7, this.sUS, this.zM, "landingpage");
        return;
    L9:
        int r10 = so.icD().Ju();
        if (r10 == 0) goto L15;
        if (r10 != 1) goto L17;
        if (r2 == null) goto L17;
        r2.setVisibility(0);
    L17:
        ImageView r11 = (ImageView) findViewById(520093720);
        if (r11 == null) goto L20;
        r11.setOnClickListener(new AnonymousClass8(this));
    L20:
        ImageView r12 = (ImageView) findViewById(520093716);
        this.so = r12;
        if (r12 == null) goto L23;
        r12.setOnClickListener(new AnonymousClass9(this));
    L23:
        this.Mxy = (TextView) findViewById(kj.FFl);
        PAGProgressBar r13 = (PAGProgressBar) findViewById(kj.cGU);
        this.Ju = r13;
        r13.setVisibility(0);
        TextView r14 = (TextView) findViewById(kj.UYh);
        if (r14 == null) goto L27;
        r14.setText(uc.pvs(mnm.pvs(), "tt_reward_feedback"));
        r14.setOnClickListener(new AnonymousClass10(this));
        return;
    L27:
        return;
    L15:
        if (r1 == null) goto L17;
        r1.setVisibility(0);
        goto L17
    }

    private void Wyp() {
        TTAdDislikeToast r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(TTAdDislikeToast.getDislikeTip());
    }

    static /* synthetic */ boolean Wyp(TTLandingPageActivity r0) {
        return r0.gA;
    }

    static /* synthetic */ ImageView bNS(TTLandingPageActivity r0) {
        return r0.so;
    }

    static /* synthetic */ boolean cR(TTLandingPageActivity r0) {
        return r0.yiw();
    }

    private View icD() {
        PAGFrameLayout r0 = new PAGFrameLayout(this);
        PAGLinearLayout r1 = new PAGLinearLayout(this);
        r1.setOrientation(1);
        r0.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        View r3 = new PangleViewStub(this, new AnonymousClass20(this));
        r3.setId(kj.rW);
        r1.addView(r3, new LinearLayout.LayoutParams(-1, Pj.icD(this, 44.0f)));
        View r4 = new PangleViewStub(this, new AnonymousClass2(this));
        r4.setId(kj.Cwg);
        r1.addView(r4, new LinearLayout.LayoutParams(-1, Pj.icD(this, 44.0f)));
        View r5 = new PangleViewStub(this, new AnonymousClass3(this));
        r5.setId(kj.neB);
        r1.addView(r5, new LinearLayout.LayoutParams(-1, Pj.icD(this, 44.0f)));
        PAGFrameLayout r6 = new PAGFrameLayout(this);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, 0);
        r7.weight = 1.0f;
        r1.addView(r6, r7);
        SSWebView r2 = new SSWebView(this);
        r2.setId(kj.sq);
        r6.addView(r2, new FrameLayout.LayoutParams(-1, -1));
        PangleViewStub r8 = new PangleViewStub(this, new AnonymousClass4(this));
        r8.setId(kj.thO);
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(-1, -2);
        r9.gravity = 81;
        r6.addView(r8, r9);
        PAGProgressBar r10 = new PAGProgressBar(this, null, R.style.Widget.ProgressBar.Horizontal);
        r10.setId(kj.cGU);
        r10.setProgress(1);
        r10.setVisibility(8);
        r10.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.so.pvs(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-1, Pj.icD(this, 3.0f));
        r11.gravity = 49;
        r6.addView(r10, r11);
        PangleViewStub r12 = new PangleViewStub(this, new AnonymousClass5(this));
        r12.setId(kj.qd);
        FrameLayout.LayoutParams r13 = new FrameLayout.LayoutParams(-1, Pj.icD(this, 44.0f));
        r13.gravity = 80;
        r6.addView(r12, r13);
        View r14 = new LandingPageLoadingLayout(this);
        r14.setId(520093721);
        r0.addView(r14, new FrameLayout.LayoutParams(-1, -1));
        return r0;
    }

    static /* synthetic */ AtomicInteger icD(TTLandingPageActivity r0) {
        return r0.dX;
    }

    private void icD(final int r2) {
        if (this.so != null) goto L5;
        return;
    L5:
        if (yiw() == false) goto L10;
        ae.pvs(new AnonymousClass11(this, r2));
        return;
    }

    static /* synthetic */ Mxy kj(TTLandingPageActivity r0) {
        return r0.dx;
    }

    static /* synthetic */ Button mnm(TTLandingPageActivity r0) {
        return r0.kj;
    }

    static /* synthetic */ int pvs(TTLandingPageActivity r0) {
        return r0.CvL;
    }

    private void pvs(int r3) {
        if (r3 != 1) goto L5;
        return;
    L5:
        int r0 = Build.VERSION.SDK_INT;
        if (r0 != 26) goto L8;
        return;
    L8:
        if (r0 == 27) goto L14;
        setRequestedOrientation(r3);
        return;
    L14:
        setRequestedOrientation(r3);     // Catch: Throwable -> L13
        return;
    }

    private void pvs(final String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        Button r0 = this.kj;
        if (r0 == null) goto L9;
        r0.post(new AnonymousClass6(this, r3));
        return;
    }

    static /* synthetic */ qh qh(TTLandingPageActivity r0) {
        return r0.jlb;
    }

    private void qh() {
        if (isFinishing() == true) goto L9;
        TTAdDislikeToast r0 = this.vG;
        if (r0 == null) goto L10;
        r0.pvs(TTAdDislikeToast.getDislikeSendTip());
        return;
    L10:
        return;
    }

    static /* synthetic */ PAGProgressBar sUS(TTLandingPageActivity r0) {
        return r0.Ju;
    }

    private void sUS() {
        CvL r0 = new CvL(this);
        this.mnm = r0;
        r0.icD(this.sUS).vG(this.IP).Jd(this.bNS).pvs(this.zM).icD(this.vA).pvs(this.zM.sP()).NB(this.zM.Sn()).pvs(this.sUS).icD("landingpage").pvs(this);
    }

    static /* synthetic */ String so(TTLandingPageActivity r0) {
        return r0.ny;
    }

    private void so() {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put("isBackIntercept", true);     // Catch: Exception -> L4
        this.mnm.pvs("temai_back_event", r0);     // Catch: Exception -> L4
        return;
    }

    static /* synthetic */ SSWebView vA(TTLandingPageActivity r0) {
        return r0.sUS;
    }

    static /* synthetic */ AtomicInteger vG(TTLandingPageActivity r0) {
        return r0.ae;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void vG() {
        cR r0 = this.zM;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.jhZ() != 4) goto L21;
        PangleViewStub r1 = this.qh;
        if (r1 == null) goto L9;
        r1.setVisibility(0);
    L9:
        Button r2 = (Button) findViewById(kj.rcB);
        this.kj = r2;
        if (r2 == null) goto L22;
        pvs(Jd());
        if (this.uc == null) goto L14;
    L18:
        com.bytedance.sdk.openadsdk.core.icD.pvs r3 = new com.bytedance.sdk.openadsdk.core.icD.pvs(this, this.zM, this.cR, this.vA);
        r3.pvs(false);
        this.kj.setOnClickListener(r3);
        this.kj.setOnTouchListener(r3);
        r3.vG(true);
        r3.pvs(this.uc);
        return;
    L14:
        if (TextUtils.isEmpty(this.cR) == false) goto L16;
        String r4 = jlb.icD(this.vA);
    L17:
        this.uc = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this, this.zM, r4);
        goto L18
    L16:
        r4 = this.cR;
        goto L17
    L22:
        return;
    }

    static /* synthetic */ LandingPageLoadingLayout yiw(TTLandingPageActivity r0) {
        return r0.Pj;
    }

    private boolean yiw() {
        if (TextUtils.isEmpty(this.rCZ) == false) goto L5;
        return false;
    L5:
        if (this.rCZ.contains("__luban_sdk") == false) goto L10;
        return true;
    L10:
        return false;
    }

    static /* synthetic */ void zM(TTLandingPageActivity r0) {
        r0.qh();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (yiw() == true) goto L5;
    L13:
        super.onBackPressed();     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        Ju.pvs("TTAD.LandingPageAct", new Object[]{"onBackPressed: ", th.getMessage()});
        return;
    L5:
        if (this.OT.getAndSet(true) == true) goto L13;
        so();
        icD(0);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
        vG();
    }

    @Override // android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    protected void onCreate(@Nullable Bundle r20) {
        pvs(3);
        super.onCreate(r20);
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == true) goto L66;
        finish();
        return;
    L66:
        mnm.pvs(this);     // Catch: Throwable -> L63
    L7:
        long r10 = SystemClock.elapsedRealtime();
        setContentView(icD());     // Catch: Throwable -> L61
        Intent r0 = getIntent();
        int r12 = r0.getIntExtra(HianalyticsBaseData.SDK_VERSION, 1);
        this.IP = r0.getStringExtra("adid");
        this.bNS = r0.getStringExtra("log_extra");
        this.vA = r0.getIntExtra("source", -1);
        String r13 = r0.getStringExtra(RemoteMessageConst.Notification.URL);
        this.rCZ = r13;
        icD(4);
        String r14 = r0.getStringExtra("web_title");
        this.cR = r0.getStringExtra("event_tag");
        this.ny = r0.getStringExtra("gecko_id");
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L17;
        String r1 = r0.getStringExtra("multi_process_materialmeta");
        if (r1 == null) goto L19;
        this.zM = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r1));     // Catch: Exception -> L15
    L15:
        e = move-exception;
        Ju.pvs("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e);
    L19:
        if (this.zM != null) goto L22;
        finish();
        return;
    L22:
        this.gA = mnm.Jd().ny();
        NB();
        if (TextUtils.isEmpty(this.ny) == true) goto L29;
        this.ZhG = com.bytedance.sdk.openadsdk.Jd.icD.pvs().icD();
        int r2 = com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.ZhG, this.ny);
        this.CvL = r2;
        if (r2 <= 0) goto L27;
        int r3 = 2;
    L28:
        this.Gp = r3;
        goto L29
    L27:
        r3 = 0;
    L29:
        this.Wyp = this;
        if (this.sUS == null) goto L32;
        com.bytedance.sdk.openadsdk.core.widget.pvs.vG.pvs(this).pvs(false).icD(false).pvs(this.sUS.getWebView());
    L32:
        SSWebView r4 = this.sUS;
        if (r4 != null) goto L35;
    L37:
        sUS();
        this.sUS.setLandingPage(true);
        this.sUS.setTag("landingpage");
        this.sUS.setMaterialMeta(this.zM.xa());
        SSWebView r5 = this.sUS;
        final Context r6 = this.Wyp;
        final CvL r7 = this.mnm;
        final String r8 = this.IP;
        final com.bytedance.sdk.openadsdk.common.icD r9 = this.qD;
        final com.bytedance.sdk.openadsdk.icD.qh r11 = this.pvs;
        final boolean r16 = true;
        r5.setWebViewClient(new AnonymousClass12(this, r6, r7, r8, r9, r11, r16));
        SSWebView r15 = this.sUS;
        if (r15 == null) goto L40;
        r15.setUserAgentString(bNS.pvs(r15.getWebView(), r12));
    L40:
        int r17 = Build.VERSION.SDK_INT;
        SSWebView r18 = this.sUS;
        if (r18 == null) goto L43;
        r18.setMixedContentMode(0);
    L43:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.zM, "landingpage", this.Gp);
        vA.pvs(this.sUS, r13);
        SSWebView r19 = this.sUS;
        final CvL r21 = this.mnm;
        final com.bytedance.sdk.openadsdk.icD.qh r22 = this.pvs;
        final com.bytedance.sdk.openadsdk.common.icD r23 = this.qD;
        r19.setWebChromeClient(new AnonymousClass14(this, r21, r22, r23));
        if (this.sUS.getWebView() != null) goto L46;
    L53:
        this.sUS.setDownloadListener(new AnonymousClass18(this));
        TextView r24 = this.Mxy;
        if (r24 != null) goto L56;
    L59:
        vG();
        com.bytedance.sdk.openadsdk.utils.qh r25 = com.bytedance.sdk.openadsdk.utils.sUS.pvs(this, new AnonymousClass19(this));
        this.sP = r25;
        r25.pvs(0);
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(SystemClock.elapsedRealtime() - r10, this.zM, "landingpage", this.ZhG, this.ny);
        return;
    L56:
        if (TextUtils.isEmpty(r14) == false) goto L58;
        r14 = uc.pvs(this, "tt_web_title_default");
    L58:
        r24.setText(r14);
        goto L59
    L46:
        if (r17 < 23) goto L49;
        a.a(this.sUS.getWebView(), new AnonymousClass15(this));
    L49:
        if (this.gA == false) goto L51;
        WebView r26 = this.sUS.getWebView();
        View.OnTouchListener r27 = new AnonymousClass16(this);
    L52:
        r26.setOnTouchListener(r27);
        goto L53
    L51:
        r26 = this.sUS.getWebView();
        r27 = new AnonymousClass17(this);
        goto L52
    L35:
        if (r4.getWebView() == null) goto L37;
        com.bytedance.sdk.openadsdk.icD.qh r28 = new com.bytedance.sdk.openadsdk.icD.qh(this.zM, this.sUS.getWebView(), new AnonymousClass1(this), this.Gp).pvs(true);
        this.pvs = r28;
        this.gSd = r28.pvs;
        this.qD = jlb.pvs(this.zM, this.sUS, this.Wyp, this.cR);
        goto L37
    L17:
        this.zM = OT.pvs().icD();
        OT.pvs().sUS();
    L61:
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.icD.qh r0 = this.pvs;
        if (r0 == null) goto L28;
        SSWebView r1 = this.sUS;
        if (r1 == null) goto L28;
        r0.pvs(r1);
    L28:
        if (getWindow() == null) goto L12;
        ((ViewGroup) getWindow().getDecorView()).removeAllViews();     // Catch: Throwable -> L11
    L12:
        SSWebView r2 = this.sUS;
        if (r2 == null) goto L15;
        gA.pvs(r2.getWebView());
    L15:
        this.sUS = null;
        CvL r3 = this.mnm;
        if (r3 == null) goto L18;
        r3.qh();
    L18:
        com.bytedance.sdk.openadsdk.icD.qh r4 = this.pvs;
        if (r4 == null) goto L22;
        r4.vG(true);
    L22:
        if (TextUtils.isEmpty(this.ny) == true) goto L24;
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(this.ae.get(), this.dyT.get(), this.zM);
    L24:
        com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.ZhG);
        com.bytedance.sdk.openadsdk.utils.qh r5 = this.sP;
        if (r5 == null) goto L30;
        r5.vG();
        return;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.utils.qh r0 = this.sP;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        CvL r0 = this.mnm;
        if (r0 == null) goto L5;
        r0.Wyp();
    L5:
        com.bytedance.sdk.openadsdk.icD.qh r1 = this.pvs;
        if (r1 == null) goto L9;
        r1.yiw();
    L9:
        if (this.cRf == true) goto L11;
        this.cRf = true;
        pvs(4);
    L11:
        com.bytedance.sdk.openadsdk.utils.qh r2 = this.sP;
        if (r2 == null) goto L15;
        r2.pvs();
        return;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.vG.pvs(this, this.zM);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.icD.qh r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.so();
        return;
    }

    protected void pvs() {
        if (isFinishing() == false) goto L6;
        return;
    L6:
        if (this.NB.get() == false) goto L10;
        Wyp();
        return;
    L10:
        if (this.icD != null) goto L12;
        Mxy();
    L12:
        TTAdDislikeDialog r0 = this.icD;
        if (r0 == null) goto L16;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.yiw.Jd
    public void pvs(boolean r1, JSONArray r2) {
    }
}
