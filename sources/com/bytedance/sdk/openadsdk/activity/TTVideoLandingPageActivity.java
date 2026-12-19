package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.ny;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.gA;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.icD.qh;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.bNS;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.vA;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseActivity implements com.bytedance.sdk.openadsdk.yiw.Jd {
    private final AtomicInteger BSi;
    private final AtomicInteger CjQ;
    protected PangleViewStub CvL;
    protected Button Gp;
    protected NativeVideoTsView IP;
    protected TextView Jd;
    protected int Ju;
    protected String Mxy;
    protected Context NB;
    protected RelativeLayout OT;
    protected AtomicBoolean OhP;
    private int OyE;
    protected boolean Pj;
    protected String SE;
    protected CvL Wyp;
    protected CornerIV ZhG;
    private final AtomicInteger ZsW;
    protected com.com.bytedance.overseas.sdk.pvs.vG ae;
    protected long bNS;
    protected int cR;
    protected boolean cRf;
    private int cnN;
    protected TextView dX;
    protected boolean dx;
    protected TextView dyT;
    private ILoader ea;
    protected boolean gA;
    protected int gSd;
    protected ImageView icD;
    protected JSONArray jhZ;
    protected String jlb;
    private final com.bykv.vk.openvk.component.video.api.Jd.vG.icD joF;
    protected FrameLayout kj;
    protected cR mnm;
    protected TextView ny;
    protected qh od;
    protected SSWebView pvs;
    protected com.bytedance.sdk.openadsdk.multipro.icD.pvs qD;
    protected int qh;
    protected String rCZ;
    protected String sP;
    protected int sUS;
    protected String so;
    protected com.bytedance.sdk.openadsdk.core.icD.pvs sq;
    private final ny.pvs thO;
    protected int uc;
    protected int vA;
    protected ImageView vG;
    protected com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs yWX;
    protected int zM;

    @SuppressLint({"StaticFieldLeak"})
    private static class pvs extends AsyncTask<Void, Void, Drawable> {
        private final WeakReference<com.bykv.vk.openvk.component.video.api.Jd.icD> icD;
        private final Bitmap pvs;

        private pvs(Bitmap r1, com.bykv.vk.openvk.component.video.api.Jd.icD r2) {
            this.pvs = r1;
            this.icD = new WeakReference(r2);
        }

        /* synthetic */ pvs(Bitmap r1, com.bykv.vk.openvk.component.video.api.Jd.icD r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        @Override // android.os.AsyncTask
        protected /* synthetic */ Drawable doInBackground(Void[] r1) {
            return pvs(r1);
        }

        @Override // android.os.AsyncTask
        protected /* synthetic */ void onPostExecute(Drawable r1) {
            pvs(r1);
        }

        protected Drawable pvs(Void... r4) {
            Bitmap r0 = com.bytedance.sdk.component.adexpress.Jd.pvs.pvs(mnm.pvs(), this.pvs, 25);     // Catch: Throwable -> L8
            if (r0 != null) goto L6;
            return null;
        L6:
            return new BitmapDrawable(mnm.pvs().getResources(), r0);
        L8:
            th = move-exception;
            Ju.pvs("TTVideoLandingPage", th.getMessage());
            return null;
        }

        protected void pvs(Drawable r2) {
            if (r2 == null) goto L9;
            WeakReference<com.bykv.vk.openvk.component.video.api.Jd.icD> r0 = this.icD;
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.get() == null) goto L11;
            this.icD.get().pvs(r2);
            return;
        L11:
            return;
        }
    }

    public TTVideoLandingPageActivity() {
        this.Ju = -1;
        this.rCZ = "ダウンロード";
        this.Pj = true;
        this.OhP = new AtomicBoolean(true);
        this.jhZ = null;
        this.ZsW = new AtomicInteger(0);
        this.CjQ = new AtomicInteger(0);
        this.BSi = new AtomicInteger(0);
        this.sq = null;
        this.joF = new AnonymousClass11(this);
        this.thO = new AnonymousClass2(this);
    }

    private void IP() {
        NativeVideoTsView r0 = this.IP;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getNativeVideoController() != null) goto L7;
        return;
    L7:
        if (mnm() == true) goto L12;
        this.IP.Ju();
        return;
    }

    static /* synthetic */ AtomicInteger Jd(TTVideoLandingPageActivity r0) {
        return r0.ZsW;
    }

    private void Ju() {
        CvL r0 = new CvL(this);
        this.Wyp = r0;
        r0.icD(this.pvs).vG(this.so).Jd(this.Mxy).icD(this.qh).pvs(this.mnm).pvs(this.mnm.sP()).pvs(this.pvs).icD("landingpage_split_screen").NB(this.mnm.Sn());
    }

    static /* synthetic */ ILoader NB(TTVideoLandingPageActivity r0) {
        return r0.ea;
    }

    private void bNS() {
        if (this.IP != null) goto L5;
        return;
    L5:
        if (mnm() == true) goto L9;
        this.IP.Ju();
        return;
    }

    private void cR() {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put("isBackIntercept", true);     // Catch: Exception -> L4
        this.Wyp.pvs("temai_back_event", r0);     // Catch: Exception -> L4
        return;
    }

    static /* synthetic */ AtomicInteger icD(TTVideoLandingPageActivity r0) {
        return r0.BSi;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kj() {
        cR r0 = this.mnm;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.jhZ() != 4) goto L11;
        this.CvL.setVisibility(0);
        Button r1 = (Button) findViewById(kj.rcB);
        this.Gp = r1;
        if (r1 == null) goto L12;
        pvs(icD());
        this.Gp.setOnClickListener(this.sq);
        this.Gp.setOnTouchListener(this.sq);
        return;
    L12:
        return;
    }

    private boolean mnm() {
        NativeVideoTsView r0 = this.IP;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.getNativeVideoController() != null) goto L8;
        return true;
    L8:
        return this.IP.getNativeVideoController().bNS();
    }

    static /* synthetic */ int pvs(TTVideoLandingPageActivity r0) {
        return r0.cnN;
    }

    private void pvs(final int r2) {
        if (this.vG != null) goto L5;
        return;
    L5:
        if (vA() == false) goto L10;
        ae.pvs(new AnonymousClass3(this, r2));
        return;
    }

    private void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG r7) {
        if (this.dx == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        this.dx = r0;
        Boolean r1 = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_is_update_flag", r1);
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_isfromvideodetailpage", r1);
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.dx));
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(r7.NB()));
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(r7.so() + r7.sUS()));
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_duration", Long.valueOf(r7.so()));
        return;
    L5:
        if (r7.bNS() == true) goto L8;
        r0 = false;
        goto L9
    }

    private void pvs(final String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        Button r0 = this.Gp;
        if (r0 == null) goto L9;
        r0.post(new AnonymousClass7(this, r3));
        return;
    }

    static /* synthetic */ boolean sUS(TTVideoLandingPageActivity r0) {
        return r0.vA();
    }

    private boolean vA() {
        if (TextUtils.isEmpty(this.sP) == false) goto L5;
        return false;
    L5:
        if (this.sP.contains("__luban_sdk") == false) goto L10;
        return true;
    L10:
        return false;
    }

    static /* synthetic */ AtomicInteger vG(TTVideoLandingPageActivity r0) {
        return r0.CjQ;
    }

    protected void Jd() {
        if (NB() == true) goto L38;
        return;
    L38:
        NativeVideoTsView r1 = new NativeVideoTsView(this.NB, this.mnm, true, null);     // Catch: Exception -> L27
        this.IP = r1;     // Catch: Exception -> L27
        if (r1.getNativeVideoController() == null) goto L9;
        this.IP.getNativeVideoController().pvs(false);     // Catch: Exception -> L27
    L9:
        if (this.dx == false) goto L12;
        this.kj.setVisibility(0);     // Catch: Exception -> L27
        this.kj.removeAllViews();     // Catch: Exception -> L27
        this.kj.addView(this.IP);     // Catch: Exception -> L27
        this.IP.icD(true);     // Catch: Exception -> L27
    L25:
        String r2 = this.mnm.BSi().get(0).pvs();     // Catch: Exception -> L27
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs().pvs(r2).pvs(this.mnm.BSi().get(0).icD()).icD(this.mnm.BSi().get(0).vG()).NB(Pj.Jd(mnm.pvs())).Jd(Pj.vG(mnm.pvs())).vG(2).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(this.mnm, r2, new AnonymousClass10(this)), 4);     // Catch: Exception -> L27
        this.IP.findViewById(520093726).setOnTouchListener(null);     // Catch: Exception -> L27
        this.IP.findViewById(520093726).setOnClickListener(null);     // Catch: Exception -> L27
    L32:
        if (this.gSd != 0) goto L41;
        Toast.makeText(this, uc.icD(this, "tt_no_network"), 0).show();     // Catch: Throwable -> L35
        return;
    L42:
        return;
    L41:
        return;
    L12:
        if (this.cRf == true) goto L15;
        this.bNS = 0;     // Catch: Exception -> L27
    L15:
        if (this.qD == null) goto L20;
        if (this.IP.getNativeVideoController() == null) goto L20;
        this.IP.getNativeVideoController().icD(this.qD.yiw);     // Catch: Exception -> L27
        this.IP.getNativeVideoController().vG(this.qD.NB);     // Catch: Exception -> L27
        int r3 = this.mnm.yTz();     // Catch: Exception -> L27
        this.IP.setIsQuiet(mnm.Jd().vG(String.valueOf(r3)));     // Catch: Exception -> L27
    L20:
        if (this.IP.pvs(this.bNS, this.Pj, this.dx) == false) goto L23;
        this.kj.setVisibility(0);     // Catch: Exception -> L27
        this.kj.removeAllViews();     // Catch: Exception -> L27
        this.kj.addView(this.IP);     // Catch: Exception -> L27
    L23:
        if (this.IP.getNativeVideoController() == null) goto L25;
        this.IP.getNativeVideoController().pvs(false);     // Catch: Exception -> L27
        this.IP.getNativeVideoController().pvs(this.joF);     // Catch: Exception -> L27
    L27:
        e = move-exception;
        Ju.pvs("TTVideoLandingPage", e.getMessage());
        if (this.IP != null) goto L32;
        ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
        goto L32
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void Mxy() {
        cR r0 = this.mnm;
        if (r0 != null) goto L5;
        return;
    L5:
        this.ae = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this, r0, this.jlb);
        com.bytedance.sdk.openadsdk.core.icD.pvs r1 = new com.bytedance.sdk.openadsdk.core.icD.pvs(this, this.mnm, this.jlb, this.qh);
        this.sq = r1;
        r1.pvs(false);
        this.sq.vG(true);
        this.dX.setOnClickListener(this.sq);
        this.dX.setOnTouchListener(this.sq);
        this.sq.pvs(this.ae);
    }

    protected abstract boolean NB();

    protected void Wyp() {
        ny.pvs(this.thO, this.NB);
    }

    protected String icD() {
        cR r0 = this.mnm;
        if (r0 == null) goto L8;
        if (TextUtils.isEmpty(r0.Cwg()) == true) goto L8;
        this.rCZ = this.mnm.Cwg();
    L8:
        return this.rCZ;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.gA == false) goto L11;
        NativeVideoTsView r0 = this.IP;
        if (r0 == null) goto L11;
        if (r0.getNativeVideoController() == null) goto L11;
        ((com.bykv.vk.openvk.component.video.api.Jd.pvs) this.IP.getNativeVideoController()).NB(null, null);
        this.gA = false;
        return;
    L11:
        if (vA() == true) goto L13;
    L16:
        super.onBackPressed();
        return;
    L13:
        if (this.OhP.getAndSet(true) == true) goto L16;
        cR();
        pvs(0);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
        kj();
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r17) {
        super.onCreate(r17);
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == true) goto L6;
        finish();
        return;
    L6:
        long r8 = SystemClock.elapsedRealtime();
        getWindow().addFlags(16777216);     // Catch: Throwable -> L76
    L78:
        mnm.pvs(this);     // Catch: Throwable -> L77
    L9:
        this.gSd = com.bytedance.sdk.component.utils.mnm.vG(getApplicationContext());
        setContentView(pvs());     // Catch: Throwable -> L74
        this.NB = this;
        Intent r1 = getIntent();
        this.sUS = r1.getIntExtra(HianalyticsBaseData.SDK_VERSION, 1);
        this.so = r1.getStringExtra("adid");
        this.Mxy = r1.getStringExtra("log_extra");
        this.qh = r1.getIntExtra("source", -1);
        this.sP = r1.getStringExtra(RemoteMessageConst.Notification.URL);
        String r10 = r1.getStringExtra("web_title");
        this.jlb = r1.getStringExtra("event_tag");
        this.SE = r1.getStringExtra("gecko_id");
        this.cRf = r1.getBooleanExtra("video_is_auto_play", true);
        if (r17 != null) goto L14;
    L16:
        String r6 = r1.getStringExtra("multi_process_data");
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L26;
        String r2 = r1.getStringExtra("multi_process_materialmeta");
        if (r2 != null) goto L86;
    L23:
        cR r3 = this.mnm;
        if (r3 == null) goto L31;
        this.Ju = r3.Ye();
    L31:
        if (this.mnm != null) goto L35;
        finish();
        return;
    L35:
        if (TextUtils.isEmpty(this.SE) == true) goto L41;
        this.ea = com.bytedance.sdk.openadsdk.Jd.icD.pvs().icD();
        int r4 = com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.ea, this.SE);
        this.cnN = r4;
        if (r4 <= 0) goto L39;
        int r5 = 2;
    L40:
        this.OyE = r5;
        goto L41
    L39:
        r5 = 0;
    L41:
        if (r6 != null) goto L84;
    L48:
        if (r17 == null) goto L57;
        String r7 = r17.getString("material_meta");
        if (this.mnm == null) goto L82;
    L54:
        long r0 = r17.getLong("video_play_position");
        if (r0 <= 0) goto L57;
        this.bNS = r0;
        goto L57
    L82:
        this.mnm = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r7));     // Catch: Throwable -> L53
    L57:
        vG();
        Mxy();
        Ju();
        pvs(4);
        if (this.pvs == null) goto L60;
        com.bytedance.sdk.openadsdk.core.widget.pvs.vG.pvs(this.NB).pvs(true).icD(false).pvs(this.pvs.getWebView());
        qh r9 = new qh(this.mnm, this.pvs.getWebView(), new AnonymousClass1(this), this.OyE).pvs(true);
        this.od = r9;
        this.yWX = r9.pvs;
        r9.pvs("landingpage_split_screen");
    L60:
        SSWebView r11 = this.pvs;
        if (r11 == null) goto L63;
        r11.setLandingPage(true);
        this.pvs.setTag("landingpage_split_screen");
        this.pvs.setMaterialMeta(this.mnm.xa());
        SSWebView r13 = this.pvs;
        final Context r12 = this.NB;
        final CvL r14 = this.Wyp;
        final String r15 = this.so;
        final qh r16 = this.od;
        final boolean r18 = true;
        r13.setWebViewClient(new AnonymousClass4(this, r12, r14, r15, r16, r18));
        SSWebView r19 = this.pvs;
        r19.setUserAgentString(bNS.pvs(r19.getWebView(), this.sUS));
    L63:
        SSWebView r20 = this.pvs;
        if (r20 == null) goto L66;
        r20.setMixedContentMode(0);
    L66:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.mnm, "landingpage_split_screen", this.OyE);
        vA.pvs(this.pvs, this.sP);
        SSWebView r21 = this.pvs;
        final CvL r22 = this.Wyp;
        final qh r23 = this.od;
        r21.setWebChromeClient(new AnonymousClass5(this, r22, r23));
        this.pvs.setDownloadListener(new AnonymousClass6(this));
        TextView r24 = this.Jd;
        if (r24 != null) goto L69;
    L72:
        Wyp();
        Jd();
        kj();
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(SystemClock.elapsedRealtime() - r8, this.mnm, "landingpage_split_screen", this.ea, this.SE);
        return;
    L69:
        if (TextUtils.isEmpty(r10) == false) goto L71;
        r10 = uc.pvs(this, "tt_web_title_default");
    L71:
        r24.setText(r10);
        goto L72
    L84:
        this.qD = com.bytedance.sdk.openadsdk.multipro.icD.pvs.pvs(new JSONObject(r6));     // Catch: Exception -> L44
    L45:
        com.bytedance.sdk.openadsdk.multipro.icD.pvs r25 = this.qD;
        if (r25 == null) goto L48;
        this.bNS = r25.yiw;
        goto L48
    L86:
        this.mnm = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r2));     // Catch: Exception -> L22
        goto L23
    L26:
        cR r26 = OT.pvs().icD();
        this.mnm = r26;
        if (r26 == null) goto L29;
        this.Ju = r26.Ye();
    L29:
        OT.pvs().sUS();
        goto L31
    L14:
        if (r17.getLong("video_play_position") <= 0) goto L16;
        this.bNS = r17.getLong("video_play_position", 0);
    L74:
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        qh();
        if (getWindow() == null) goto L6;
        ((ViewGroup) getWindow().getDecorView()).removeAllViews();     // Catch: Throwable -> L8
    L6:
        this.mnm.sUS(false);     // Catch: Throwable -> L8
    L9:
        SSWebView r0 = this.pvs;
        if (r0 == null) goto L12;
        gA.pvs(r0.getWebView());
    L12:
        this.pvs = null;
        CvL r1 = this.Wyp;
        if (r1 == null) goto L15;
        r1.qh();
    L15:
        NativeVideoTsView r2 = this.IP;
        if (r2 != null) goto L18;
    L20:
        this.IP = null;
        this.mnm = null;
        qh r3 = this.od;
        if (r3 == null) goto L24;
        r3.vG(true);
    L24:
        if (TextUtils.isEmpty(this.SE) == true) goto L26;
        com.bytedance.sdk.openadsdk.icD.vG.pvs.pvs(this.CjQ.get(), this.ZsW.get(), this.mnm);
    L26:
        com.bytedance.sdk.openadsdk.Jd.icD.pvs().pvs(this.ea);
        return;
    L18:
        if (r2.getNativeVideoController() == null) goto L20;
        this.IP.getNativeVideoController().Jd();
        goto L20
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        bNS();
        NativeVideoTsView r0 = this.IP;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getNativeVideoController() == null) goto L9;
        pvs(this.IP.getNativeVideoController());
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.Pj == true) goto L5;
        IP();
    L5:
        this.Pj = false;
        CvL r0 = this.Wyp;
        if (r0 == null) goto L8;
        r0.Wyp();
    L8:
        qh r1 = this.od;
        if (r1 == null) goto L12;
        r1.yiw();
        return;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle r5) {
        if (r5 != null) goto L4;
        r5 = new Bundle();
    L4:
        cR r0 = this.mnm;
        if (r0 == null) goto L7;
        String r1 = r0.wjr().toString();
    L8:
        r5.putString("material_meta", r1);
        r5.putLong("video_play_position", this.bNS);
        r5.putBoolean("is_complete", this.dx);
        long r2 = this.bNS;
        NativeVideoTsView r3 = this.IP;
        if (r3 != null) goto L11;
    L13:
        r5.putLong("video_play_position", r2);
        super.onSaveInstanceState(r5);
        return;
    L11:
        if (r3.getNativeVideoController() == null) goto L13;
        r2 = this.IP.getNativeVideoController().NB();
        goto L13
    L7:
        r1 = null;
        goto L8
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.vG.pvs(this, this.mnm);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        qh r0 = this.od;
        if (r0 == null) goto L6;
        r0.so();
        return;
    }

    protected abstract View pvs();

    @Override // com.bytedance.sdk.openadsdk.yiw.Jd
    public void pvs(boolean r1, JSONArray r2) {
        if (r1 == false) goto L8;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.length() <= 0) goto L10;
        this.jhZ = r2;
        return;
    L10:
        return;
    }

    protected void qh() {
        ny.pvs(this.thO);     // Catch: Exception -> L4
        return;
    }

    protected long sUS() {
        NativeVideoTsView r0 = this.IP;
        if (r0 != null) goto L5;
    L7:
        return 0;
    L5:
        if (r0.getNativeVideoController() == null) goto L7;
        return this.IP.getNativeVideoController().so();
    }

    protected void so() {
        cR r0 = this.mnm;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.jhZ() != 4) goto L34;
        Pj.pvs(this.OT, 0);
        if (TextUtils.isEmpty(this.mnm.qd()) == true) goto L11;
        String r1 = this.mnm.qd();
    L18:
        if (this.mnm.ea() == null) goto L23;
        if (this.mnm.ea().pvs() == null) goto L23;
        Pj.pvs(this.ZhG, 0);
        Pj.pvs(this.ny, 4);
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.mnm.ea(), this.ZhG, this.mnm);
    L26:
        if (TextUtils.isEmpty(this.mnm.Cwg()) == true) goto L29;
        this.dX.setText(this.mnm.Cwg());
    L29:
        if (TextUtils.isEmpty(r1) == true) goto L31;
        this.dyT.setText(r1);
    L31:
        Pj.pvs(this.dyT, 0);
        Pj.pvs(this.dX, 0);
        return;
    L23:
        if (TextUtils.isEmpty(r1) == true) goto L26;
        Pj.pvs(this.ZhG, 4);
        Pj.pvs(this.ny, 0);
        this.ny.setText(r1.substring(0, 1));
        goto L26
    L11:
        if (TextUtils.isEmpty(this.mnm.rW()) == true) goto L14;
        r1 = this.mnm.rW();
        goto L18
    L14:
        if (TextUtils.isEmpty(this.mnm.OhP()) == true) goto L16;
        r1 = this.mnm.OhP();
        goto L18
    L16:
        r1 = "";
        goto L18
    }

    protected void vG() {
        this.CvL = (PangleViewStub) findViewById(kj.thO);
        this.pvs = (SSWebView) findViewById(kj.sq);
        ImageView r0 = (ImageView) findViewById(520093720);
        this.icD = r0;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new AnonymousClass8(this));
    L5:
        NativeVideoTsView r1 = this.IP;
        if (r1 == null) goto L8;
        r1.setIsAutoPlay(this.cRf);
    L8:
        ImageView r2 = (ImageView) findViewById(kj.qD);
        this.vG = r2;
        if (r2 == null) goto L11;
        r2.setOnClickListener(new AnonymousClass9(this));
    L11:
        this.Jd = (TextView) findViewById(kj.FFl);
        this.kj = (FrameLayout) findViewById(kj.gSd);
        this.OT = (RelativeLayout) findViewById(kj.od);
        this.ny = (TextView) findViewById(kj.jhZ);
        this.dyT = (TextView) findViewById(kj.SE);
        this.dX = (TextView) findViewById(kj.yWX);
        this.ZhG = (CornerIV) findViewById(kj.OhP);
        so();
    }

    protected int yiw() {
        NativeVideoTsView r0 = this.IP;
        if (r0 != null) goto L5;
    L7:
        return 0;
    L5:
        if (r0.getNativeVideoController() == null) goto L7;
        return this.IP.getNativeVideoController().Wyp();
    }
}
