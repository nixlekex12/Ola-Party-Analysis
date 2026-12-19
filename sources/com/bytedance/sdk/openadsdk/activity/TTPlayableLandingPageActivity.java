package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.Mxy.yiw;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.gA;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.ny;
import com.bytedance.sdk.openadsdk.core.widget.DefaultEndCardBackupLayout;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.icD.qh;
import com.bytedance.sdk.openadsdk.icD.vA;
import com.bytedance.sdk.openadsdk.kj.so;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.bNS;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTPlayableLandingPageActivity extends TTBaseActivity implements dyT.pvs, yiw, com.bytedance.sdk.openadsdk.core.icD.Jd {
    private static final com.bytedance.sdk.openadsdk.kj.yiw.pvs sq = null;
    private final dyT CvL;
    private boolean Gp;
    private int IP;
    protected com.bytedance.sdk.openadsdk.Mxy.Jd Jd;
    private Context Ju;
    private boolean Mxy;
    private SSWebView NB;
    private int OT;
    private ILoader OhP;
    private final AtomicInteger Pj;
    private com.bytedance.sdk.openadsdk.icD.vG.NB SE;
    private RelativeLayout Wyp;
    private String ZhG;
    private boolean ae;
    private PAGProgressBar bNS;
    private String cR;
    private final AtomicInteger cRf;
    private cR dX;
    private String dx;
    private final String dyT;
    private com.com.bytedance.overseas.sdk.pvs.vG gA;
    private int gSd;
    TTAdDislikeToast icD;
    private boolean jhZ;
    private final AtomicBoolean jlb;
    private ShadowImageView kj;
    private PlayableLoadingView mnm;
    private String ny;
    private so od;
    ny pvs;
    private int qD;
    private ShadowTextView qh;
    private CvL rCZ;
    private final AtomicInteger sP;
    private boolean sUS;
    private boolean so;
    private CvL uc;
    private DefaultEndCardBackupLayout vA;
    final AtomicBoolean vG;
    private qh yWX;
    private String zM;

    static {
        sq = new AnonymousClass1();
    }

    public TTPlayableLandingPageActivity() {
        this.sUS = true;
        this.Mxy = true;
        this.vG = new AtomicBoolean(false);
        this.dyT = "embeded_ad";
        this.CvL = new dyT(Looper.getMainLooper(), this);
        this.jlb = new AtomicBoolean(false);
        this.Pj = new AtomicInteger(0);
        this.cRf = new AtomicInteger(0);
        this.sP = new AtomicInteger(0);
        this.jhZ = false;
        this.Jd = new AnonymousClass7(this);
    }

    static /* synthetic */ String IP(TTPlayableLandingPageActivity r0) {
        return r0.dx;
    }

    private View Jd() {
        PAGFrameLayout r0 = new PAGFrameLayout(this);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.NB = new SSWebView(this);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1);
        this.NB.setLayoutParams(r1);
        this.NB.setVisibility(4);
        this.bNS = new PAGProgressBar(this, null, R.style.Widget.ProgressBar.Horizontal);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, Pj.icD(this, 3.0f));
        r2.gravity = 49;
        this.bNS.setLayoutParams(r2);
        this.bNS.setProgress(1);
        this.bNS.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.so.pvs(this, "tt_browser_progress_style"));
        this.mnm = new PlayableLoadingView(this);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        this.mnm.setLayoutParams(r3);
        this.mnm.setClickable(true);
        this.mnm.setFocusable(true);
        this.vA = new DefaultEndCardBackupLayout(this);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -1);
        this.vA.setLayoutParams(r4);
        this.kj = new ShadowImageView(this);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(Pj.icD(this, 28.0f), Pj.icD(this, 28.0f));
        r5.leftMargin = Pj.icD(this, 12.0f);
        r5.topMargin = Pj.icD(this, 20.0f);
        this.kj.setLayoutParams(r5);
        this.kj.setScaleType(ImageView.ScaleType.CENTER);
        this.kj.setImageDrawable(com.bytedance.sdk.openadsdk.utils.so.pvs(this, "tt_unmute_wrapper"));
        this.qh = new ShadowTextView(this);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-2, Pj.icD(this, 28.0f));
        r6.gravity = 8388661;
        r6.leftMargin = Pj.icD(this, 16.0f);
        r6.rightMargin = Pj.icD(this, 80.0f);
        r6.topMargin = Pj.icD(this, 20.0f);
        this.qh.setLayoutParams(r6);
        this.qh.setGravity(17);
        this.qh.setText(uc.pvs(this, "tt_reward_feedback"));
        this.qh.setTextColor(Color.parseColor("#ffffff"));
        this.qh.setTextSize(14.0f);
        this.Wyp = new PAGRelativeLayout(this);
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(Pj.icD(this, 28.0f), Pj.icD(this, 28.0f));
        r7.gravity = 8388661;
        r7.topMargin = Pj.icD(this, 20.0f);
        r7.rightMargin = Pj.icD(this, 24.0f);
        this.Wyp.setLayoutParams(r7);
        this.Wyp.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(this, "tt_mute_btn_bg"));
        this.Wyp.setGravity(17);
        this.Wyp.setVisibility(8);
        PAGImageView r8 = new PAGImageView(this);
        r8.setLayoutParams(new RelativeLayout.LayoutParams(Pj.icD(this, 12.0f), Pj.icD(this, 12.0f)));
        r8.setImageDrawable(uc.vG(this, "tt_video_close_drawable"));
        r8.setVisibility(0);
        this.Wyp.addView(r8);
        r0.addView(this.NB);
        r0.addView(this.bNS);
        r0.addView(this.vA);
        r0.addView(this.mnm);
        r0.addView(this.kj);
        r0.addView(this.qh);
        r0.addView(this.Wyp);
        return r0;
    }

    static /* synthetic */ void Jd(TTPlayableLandingPageActivity r0) {
        r0.Wyp();
    }

    static /* synthetic */ boolean Jd(TTPlayableLandingPageActivity r0, boolean r1) {
        r0.Gp = r1;
        return r1;
    }

    static /* synthetic */ String Ju(TTPlayableLandingPageActivity r0) {
        return r0.ny;
    }

    private void Ju() {
        TTAdDislikeToast r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs(TTAdDislikeToast.getDislikeSendTip());
        return;
    }

    static /* synthetic */ AtomicInteger Mxy(TTPlayableLandingPageActivity r0) {
        return r0.Pj;
    }

    private void Mxy() {
        RelativeLayout r0 = this.Wyp;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new AnonymousClass2(this));
    L5:
        ShadowTextView r1 = this.qh;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new AnonymousClass3(this));
    L8:
        ShadowImageView r2 = this.kj;
        if (r2 == null) goto L11;
        r2.setOnClickListener(new AnonymousClass4(this));
    L11:
        this.NB.setBackgroundColor(-16777216);
        Pj.pvs(this.NB, 4);
        this.mnm.icD();
    }

    static /* synthetic */ CvL NB(TTPlayableLandingPageActivity r0) {
        return r0.uc;
    }

    private void NB() {
        if (this.od == null) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.openadsdk.core.so.icD().vA() == false) goto L8;
        com.bytedance.sdk.openadsdk.kj.yiw.pvs(sq);
    L8:
        com.bytedance.sdk.openadsdk.kj.pvs r0 = new AnonymousClass8(this);
        com.bytedance.sdk.openadsdk.kj.vG r1 = new AnonymousClass9(this);
        JSONObject r2 = new JSONObject();
        r2.put("cid", this.cR);     // Catch: Throwable -> L11
        r2.put("log_extra", this.zM);     // Catch: Throwable -> L11
        this.od = so.pvs(getApplicationContext(), this.NB.getWebView(), r1, r0).sUS(this.ny).NB(com.bytedance.sdk.openadsdk.common.pvs.pvs(mnm.pvs())).pvs(com.bytedance.sdk.openadsdk.common.pvs.pvs()).vG(r2).icD(com.bytedance.sdk.openadsdk.common.pvs.NB()).pvs("sdkEdition", com.bytedance.sdk.openadsdk.common.pvs.vG()).Jd(com.bytedance.sdk.openadsdk.common.pvs.Jd()).vG(false).pvs(this.jhZ).pvs(rCZ.Ju(this.dX)).icD(rCZ.Ju(this.dX)).Jd(true);     // Catch: Throwable -> L11
    L13:
        if (this.od != null) goto L17;
        Ju.pvs("Pangle", "new PlayablePlugin Object failed, mPlayablePlugin is null");
        return;
    L17:
        if (TextUtils.isEmpty(rCZ.Jd(this.dX)) == true) goto L19;
        this.od.vG(rCZ.Jd(this.dX));
    L19:
        Set<String> r3 = this.od.qh();
        final WeakReference r4 = new WeakReference(this.od);
        Iterator<String> r5 = r3.iterator();
    L21:
        if (r5.hasNext() == false) goto L31;
        String r6 = r5.next();
        if ("subscribe_app_ad".equals(r6) == true) goto L21;
        if ("adInfo".equals(r6) == true) goto L21;
        if ("webview_time_track".equals(r6) == true) goto L21;
        if ("download_app_ad".equals(r6) == true) goto L21;
        this.uc.pvs().pvs(r6, new AnonymousClass10(this, r4));
        goto L21
    }

    static /* synthetic */ boolean NB(TTPlayableLandingPageActivity r0, boolean r1) {
        r0.ae = r1;
        return r1;
    }

    static /* synthetic */ so Wyp(TTPlayableLandingPageActivity r0) {
        return r0.od;
    }

    private void Wyp() {
        if (this.jlb.getAndSet(true) == false) goto L6;
        return;
    L6:
        if (rCZ.mnm(this.dX) == true) goto L8;
    L17:
        SSWebView r0 = this.NB;
        if (r0 != null) goto L20;
        return;
    L20:
        if (this.mnm == null) goto L26;
        Pj.pvs(r0, 0);
        Pj.pvs(this.mnm, 8);
        return;
    L26:
        return;
    L8:
        if (this.so == false) goto L12;
        if (this.sUS == true) goto L17;
    L12:
        if (this.vA != null) goto L14;
        return;
    L14:
        if (this.mnm == null) goto L24;
        com.bytedance.sdk.openadsdk.core.icD.pvs r1 = new com.bytedance.sdk.openadsdk.core.icD.pvs(this, this.dX, "embeded_ad", this.OT);
        r1.pvs(this.gA);
        this.vA.pvs(this.dX, "embeded_ad", r1);
        Pj.pvs(this.vA, 0);
        Pj.pvs(this.mnm, 8);
        Pj.pvs(this.kj, 8);
        return;
    }

    static /* synthetic */ ILoader bNS(TTPlayableLandingPageActivity r0) {
        return r0.OhP;
    }

    static /* synthetic */ boolean cR(TTPlayableLandingPageActivity r0) {
        return r0.jhZ;
    }

    static /* synthetic */ dyT icD(TTPlayableLandingPageActivity r0) {
        return r0.CvL;
    }

    static /* synthetic */ boolean icD(TTPlayableLandingPageActivity r0, boolean r1) {
        r0.sUS = r1;
        return r1;
    }

    private void kj() {
        TTAdDislikeToast r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs(TTAdDislikeToast.getDislikeTip());
        return;
    }

    static /* synthetic */ boolean kj(TTPlayableLandingPageActivity r0) {
        return r0.sUS;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.icD.vG.NB mnm(TTPlayableLandingPageActivity r0) {
        return r0.SE;
    }

    private Message pvs(int r3, int r4) {
        Message r0 = Message.obtain();
        r0.what = 2;
        r0.arg1 = r3;
        if (r3 != 3) goto L5;
        r0.arg2 = r4;
    L5:
        return r0;
    }

    static /* synthetic */ Message pvs(TTPlayableLandingPageActivity r0, int r1, int r2) {
        return r0.pvs(r1, r2);
    }

    static /* synthetic */ cR pvs(TTPlayableLandingPageActivity r0) {
        return r0.dX;
    }

    private void pvs(Bundle r14) {
        Intent r0 = getIntent();
        if (r0 == null) goto L13;
        this.IP = r0.getIntExtra(HianalyticsBaseData.SDK_VERSION, 1);
        this.cR = r0.getStringExtra("adid");
        this.zM = r0.getStringExtra("log_extra");
        this.OT = r0.getIntExtra("source", -1);
        this.Gp = r0.getBooleanExtra("ad_pending_download", false);
        this.ny = r0.getStringExtra(RemoteMessageConst.Notification.URL);
        this.dx = r0.getStringExtra("gecko_id");
        this.ZhG = r0.getStringExtra("web_title");
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L12;
        String r1 = r0.getStringExtra("multi_process_materialmeta");
        if (r1 == null) goto L13;
        this.dX = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r1));     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Ju.pvs("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e);
        goto L13
    L12:
        this.dX = OT.pvs().icD();
        OT.pvs().sUS();
    L13:
        if (r14 == null) goto L20;
        this.IP = r14.getInt(HianalyticsBaseData.SDK_VERSION, 1);     // Catch: Throwable -> L18
        this.cR = r14.getString("adid");     // Catch: Throwable -> L18
        this.zM = r14.getString("log_extra");     // Catch: Throwable -> L18
        this.OT = r14.getInt("source", -1);     // Catch: Throwable -> L18
        this.Gp = r14.getBoolean("ad_pending_download", false);     // Catch: Throwable -> L18
        this.ny = r14.getString(RemoteMessageConst.Notification.URL);     // Catch: Throwable -> L18
        this.ZhG = r14.getString("web_title");     // Catch: Throwable -> L18
        String r15 = r14.getString("material_meta", null);     // Catch: Throwable -> L18
        if (TextUtils.isEmpty(r15) == true) goto L20;
        this.dX = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r15));     // Catch: Throwable -> L18
    L20:
        if (this.dX != null) goto L30;
        Ju.pvs("TTPWPActivity", "material is null, no data to display");
        finish();
        return;
    L30:
        this.jhZ = mnm.Jd().vA(this.dX.jlb().getCodeId());     // Catch: Throwable -> L25
        return;
    L25:
        th = move-exception;
        Ju.pvs("TTPWPActivity", th.getMessage());
    }

    private void pvs(SSWebView r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.openadsdk.core.widget.pvs.vG.pvs(this.Ju).pvs(false).icD(false).pvs(r4.getWebView());
        r4.setUserAgentString(bNS.pvs(r4.getWebView(), this.IP));
        r4.setMixedContentMode(0);
    }

    static /* synthetic */ void pvs(TTPlayableLandingPageActivity r0, String r1) {
        r0.pvs(r1);
    }

    private void pvs(String r5) {
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), this.dX, "embeded_ad", r5);
    }

    static /* synthetic */ boolean pvs(TTPlayableLandingPageActivity r0, boolean r1) {
        r0.so = r1;
        return r1;
    }

    static /* synthetic */ PAGProgressBar qh(TTPlayableLandingPageActivity r0) {
        return r0.bNS;
    }

    private void qh() {
        ArrayList r0 = new ArrayList();
        r0.add(this.dX);
        this.SE = new vA(3, "embeded_ad", this.dX);
        this.uc = new CvL(this);
        String r1 = this.dX.Sn();
        this.uc.icD(this.NB).pvs(this.dX).pvs(r0).vG(this.cR).Jd(this.zM).icD("embeded_ad").icD(this.OT).pvs(this).pvs(this.SE).pvs(this.Jd).pvs(this.NB).NB(r1);
        NB();
    }

    static /* synthetic */ int sUS(TTPlayableLandingPageActivity r0) {
        return r0.gSd;
    }

    private void sUS() {
        if (this.dX.jhZ() != 4) goto L6;
        this.gA = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this.Ju, this.dX, "interaction");
        return;
    }

    static /* synthetic */ AtomicInteger so(TTPlayableLandingPageActivity r0) {
        return r0.cRf;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void so() {
        SSWebView r0 = this.NB;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setLandingPage(true);
        this.NB.setTag("landingpage");
        this.NB.setMaterialMeta(this.dX.xa());
        qh r1 = new qh(this.dX, this.NB.getWebView(), new AnonymousClass11(this), this.qD).pvs(true);
        this.yWX = r1;
        r1.pvs("embeded_ad");
        this.yWX.pvs(this.SE);
        SSWebView r2 = this.NB;
        final Context r3 = this.Ju;
        final CvL r4 = this.uc;
        final String r5 = this.cR;
        final qh r6 = this.yWX;
        final boolean r7 = true;
        r2.setWebViewClient(new AnonymousClass12(this, r3, r4, r5, r6, r7));
        pvs(this.NB);
        com.bytedance.sdk.openadsdk.utils.vA.pvs(this.NB, this.ny);
        so r8 = this.od;
        if (r8 == null) goto L8;
        r8.yiw(this.ny);
    L8:
        SSWebView r9 = this.NB;
        final CvL r10 = this.uc;
        final qh r11 = this.yWX;
        r9.setWebChromeClient(new AnonymousClass13(this, r10, r11));
        this.NB.setOnTouchListener(new AnonymousClass14(this));
    }

    static /* synthetic */ qh vA(TTPlayableLandingPageActivity r0) {
        return r0.yWX;
    }

    static /* synthetic */ PlayableLoadingView vG(TTPlayableLandingPageActivity r0) {
        return r0.mnm;
    }

    static /* synthetic */ boolean vG(TTPlayableLandingPageActivity r0, boolean r1) {
        r0.jhZ = r1;
        return r1;
    }

    static /* synthetic */ AtomicInteger yiw(TTPlayableLandingPageActivity r0) {
        return r0.sP;
    }

    private void yiw() {
        String r0 = String.valueOf(this.dX.yTz());
        int r1 = mnm.Jd().Gp(r0).vA;
        if (r1 < 0) goto L6;
        this.CvL.sendEmptyMessageDelayed(1, ((long) r1) * 1000);
        return;
    L6:
        Pj.pvs(this.Wyp, 0);
    }

    static /* synthetic */ void zM(TTPlayableLandingPageActivity r0) {
        r0.Ju();
    }

    protected void icD() {
        if (this.dX != null) goto L5;
        return;
    L5:
        if (isFinishing() == false) goto L8;
        return;
    L8:
        if (this.vG.get() == false) goto L12;
        kj();
        return;
    L12:
        if (this.pvs != null) goto L14;
        vG();
    L14:
        this.pvs.pvs(new AnonymousClass6(this));
        ny r0 = this.pvs;
        if (r0 == null) goto L19;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.Jd
    public void icD(boolean r3) {
        this.Gp = true;
        this.ae = r3;
        if (r3 == true) goto L8;
        Toast.makeText(this.Ju, uc.pvs(mnm.pvs(), "tt_toast_later_download"), 0).show();     // Catch: Throwable -> L6
    L8:
        if (this.ae == false) goto L15;
        com.com.bytedance.overseas.sdk.pvs.vG r4 = this.gA;
        if (r4 == null) goto L16;
        r4.Jd();
        return;
    L16:
        return;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.SE;
        if (r0 == null) goto L6;
        r0.so();
        return;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
    }

    @Override // android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    protected void onCreate(@Nullable Bundle r11) {
        super.onCreate(r11);
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == true) goto L6;
        finish();
        return;
    L6:
        long r0 = SystemClock.elapsedRealtime();
        requestWindowFeature(1);     // Catch: Throwable -> L9
        getWindow().addFlags(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L9
        getWindow().addFlags(16777216);     // Catch: Throwable -> L9
        mnm.pvs(this);     // Catch: Throwable -> L9
    L10:
        pvs(r11);
        cR r12 = this.dX;
        if (r12 != null) goto L13;
        return;
    L13:
        int r13 = rCZ.Wyp(r12);
        int r3 = 0;
        if (r13 == 0) goto L20;
        if (r13 == 1) goto L19;
        if (r13 != 2) goto L21;
        setRequestedOrientation(0);
    L21:
        this.Ju = this;
        setContentView(Jd());     // Catch: Throwable -> L34
        Mxy();
        sUS();
        pvs();
        qh();
        yiw();
        if (TextUtils.isEmpty(this.dx) == true) goto L29;
        this.OhP = com.bytedance.sdk.openadsdk.Jd.icD.pvs().icD();
        int r14 = com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.OhP, this.dx);
        this.gSd = r14;
        if (r14 <= 0) goto L28;
        r3 = 2;
    L28:
        this.qD = r3;
    L29:
        so();
        com.bytedance.sdk.openadsdk.icD.vG.NB r15 = this.SE;
        if (r15 == null) goto L32;
        r15.yiw();
    L32:
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(SystemClock.elapsedRealtime() - r0, this.dX, "embeded_ad", this.OhP, this.dx);
        return;
    L34:
        finish();
        return;
    L19:
        setRequestedOrientation(1);
        goto L21
    L20:
        setRequestedOrientation(14);
        goto L21
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.SE;
        if (r0 == null) goto L5;
        r0.pvs(true);
        this.SE.kj();
    L5:
        this.CvL.removeCallbacksAndMessages(null);
        if (getWindow() == null) goto L12;
        ((ViewGroup) getWindow().getDecorView()).removeAllViews();     // Catch: Throwable -> L10
    L12:
        if (TextUtils.isEmpty(this.dx) == true) goto L14;
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(this.cRf.get(), this.Pj.get(), this.dX);
    L14:
        com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.OhP);
        SSWebView r1 = this.NB;
        if (r1 == null) goto L17;
        gA.pvs(r1.getWebView());
        this.NB.kj();
    L17:
        this.NB = null;
        CvL r2 = this.uc;
        if (r2 == null) goto L20;
        r2.qh();
    L20:
        CvL r3 = this.rCZ;
        if (r3 == null) goto L23;
        r3.qh();
    L23:
        so r4 = this.od;
        if (r4 == null) goto L26;
        r4.cRf();
    L26:
        qh r5 = this.yWX;
        if (r5 == null) goto L32;
        r5.vG(true);
        return;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        CvL r0 = this.uc;
        if (r0 == null) goto L5;
        r0.icD(false);
    L5:
        so r1 = this.od;
        if (r1 == null) goto L8;
        r1.pvs(true);
        this.od.icD(false);
    L8:
        DeviceUtils.AudioInfoReceiver.icD(this);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        CvL r0 = this.uc;
        if (r0 == null) goto L11;
        r0.Wyp();
        SSWebView r1 = this.NB;
        if (r1 == null) goto L11;
        CvL r2 = this.uc;
        if (r1.getVisibility() != 0) goto L9;
        boolean r3 = true;
    L10:
        r2.icD(r3);
        goto L11
    L9:
        r3 = false;
    L11:
        CvL r4 = this.rCZ;
        if (r4 == null) goto L14;
        r4.Wyp();
    L14:
        so r5 = this.od;
        if (r5 == null) goto L17;
        r5.icD(true);
    L17:
        qh r6 = this.yWX;
        if (r6 == null) goto L20;
        r6.yiw();
    L20:
        DeviceUtils.AudioInfoReceiver.pvs(this);
        if (DeviceUtils.yiw() != 0) goto L23;
        this.jhZ = true;
    L23:
        vG(this.jhZ);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle r3) {
        if (r3 != null) goto L12;
        r3 = new Bundle();
    L12:
        cR r1 = this.dX;     // Catch: Throwable -> L11
        if (r1 == null) goto L7;
        String r2 = r1.wjr().toString();     // Catch: Throwable -> L11
    L8:
        r3.putString("material_meta", r2);     // Catch: Throwable -> L11
        r3.putInt(HianalyticsBaseData.SDK_VERSION, this.IP);     // Catch: Throwable -> L11
        r3.putString("adid", this.cR);     // Catch: Throwable -> L11
        r3.putString("log_extra", this.zM);     // Catch: Throwable -> L11
        r3.putInt("source", this.OT);     // Catch: Throwable -> L11
        r3.putBoolean("ad_pending_download", this.Gp);     // Catch: Throwable -> L11
        r3.putString(RemoteMessageConst.Notification.URL, this.ny);     // Catch: Throwable -> L11
        r3.putString("web_title", this.ZhG);     // Catch: Throwable -> L11
        r3.putString("event_tag", "embeded_ad");     // Catch: Throwable -> L11
        goto L9
    L7:
        r2 = null;
    L9:
        super.onSaveInstanceState(r3);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.SE;
        if (r0 == null) goto L6;
        r0.Wyp();
        return;
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.icD.vG.NB r0 = this.SE;
        if (r0 == null) goto L5;
        r0.Mxy();
    L5:
        qh r1 = this.yWX;
        if (r1 == null) goto L9;
        r1.so();
        return;
    }

    protected void pvs() {
        if (this.mnm != null) goto L5;
        return;
    L5:
        cR r0 = this.dX;
        if (r0 != null) goto L8;
    L11:
        this.mnm.icD();
        if (this.mnm.getPlayView() == null) goto L15;
        final cR r4 = this.dX;
        final int r6 = this.OT;
        final String r5 = "embeded_ad";
        com.bytedance.sdk.openadsdk.core.icD.pvs r1 = new AnonymousClass5(this, this, r4, r5, r6);
        r1.pvs(this.gA);
        this.mnm.getPlayView().setOnClickListener(r1);
    L15:
        if (rCZ.Mxy(this.dX) == false) goto L18;
        this.CvL.sendMessageDelayed(pvs(2, rCZ.pvs(2)), rCZ.IP(this.dX));
        return;
    L18:
        return;
    L8:
        if (rCZ.yiw(r0) == true) goto L11;
        this.mnm.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.Mxy.yiw
    public void pvs(int r1) {
        if (r1 > 0) goto L4;
        boolean r2 = true;
    L5:
        vG(r2);
        return;
    L4:
        r2 = false;
        goto L5
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r5) {
        int r0 = r5.what;
        if (r0 != 1) goto L5;
        Pj.pvs(this.Wyp, 0);
        return;
    L5:
        if (r0 != 2) goto L32;
        PlayableLoadingView r1 = this.mnm;
        if (r1 != null) goto L10;
    L12:
        JSONObject r2 = new JSONObject();
        r2.put("remove_loading_page_type", r5.arg1);     // Catch: JSONException -> L21
        int r6 = r5.arg2;     // Catch: JSONException -> L21
        if (r6 == 0) goto L16;
        r2.put("remove_loading_page_reason", r6);     // Catch: JSONException -> L21
    L16:
        r2.put("playable_url", this.ny);     // Catch: JSONException -> L21
        long r3 = 0;
        PlayableLoadingView r7 = this.mnm;     // Catch: JSONException -> L21
        if (r7 == null) goto L19;
        r3 = r7.getDisplayDuration();     // Catch: JSONException -> L21
    L19:
        r2.put("duration", r3);     // Catch: JSONException -> L21
    L23:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.dX, "embeded_ad", "remove_loading_page", r2);
        this.CvL.removeMessages(2);
        PlayableLoadingView r8 = this.mnm;
        if (r8 == null) goto L31;
        r8.pvs();
        return;
    L31:
        return;
    L21:
        e = move-exception;
        Ju.pvs("TTPWPActivity", "handleMsg json error", e);
        goto L23
    L10:
        if (r1.vG() == false) goto L12;
        return;
    }

    void vG() {
        cR r0 = this.dX;
        if (r0 == null) goto L6;
        this.pvs = new com.bytedance.sdk.openadsdk.dislike.icD(this, r0.HWd(), this.dX.Ayu(), this.dX.wjr().toString(), "playable");
    L6:
        if (this.icD != null) goto L9;
        this.icD = new TTAdDislikeToast(this);
        ((FrameLayout) findViewById(R.id.content)).addView(this.icD);
        return;
    }

    protected void vG(boolean r3) {
        this.jhZ = r3;     // Catch: Exception -> L11
        if (r3 == false) goto L6;
        Context r0 = this.Ju;     // Catch: Exception -> L11
        String r1 = "tt_mute_wrapper";
    L5:
        Drawable r2 = com.bytedance.sdk.openadsdk.utils.so.pvs(r0, r1);     // Catch: Exception -> L11
        this.kj.setImageDrawable(r2);     // Catch: Exception -> L11
        so r4 = this.od;     // Catch: Exception -> L11
        if (r4 == null) goto L16;
        r4.pvs(r3);     // Catch: Exception -> L11
        return;
    L16:
        return;
    L6:
        r0 = this.Ju;     // Catch: Exception -> L11
        r1 = "tt_unmute_wrapper";
    L11:
        e = move-exception;
        Ju.pvs("TTPWPActivity", e.getMessage());
    }
}
