package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.rCZ;
import com.bytedance.sdk.openadsdk.core.settings.mnm;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.gA;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements dyT.pvs {
    private static com.bytedance.sdk.openadsdk.apiImpl.vG.icD so;
    private FrameLayout CvL;
    private boolean Gp;
    private gA IP;
    final AtomicBoolean Jd;
    private final AtomicBoolean Ju;
    private final com.bytedance.sdk.openadsdk.component.so.pvs Mxy;
    protected boolean NB;
    private IListenerManager OT;
    private com.bytedance.sdk.openadsdk.component.sUS.icD Wyp;
    private final AtomicBoolean ZhG;
    private com.bytedance.sdk.openadsdk.component.vG ae;
    private yiw bNS;
    private boolean cR;
    private int dX;
    private final Runnable dx;
    private int dyT;
    private AdSlot gA;
    protected final dyT icD;
    private final com.bytedance.sdk.openadsdk.component.pvs jlb;
    private TTAdDislikeToast kj;
    private float mnm;
    private com.bytedance.sdk.openadsdk.apiImpl.vG.icD ny;
    protected final AtomicBoolean pvs;
    private TTAdDislikeDialog qh;
    private cR rCZ;
    long sUS;
    private String uc;
    private float vA;
    final AtomicBoolean vG;
    private int zM;

    public TTAppOpenAdActivity() {
        this.pvs = new AtomicBoolean(false);
        this.icD = new dyT(Looper.getMainLooper(), this);
        this.vG = new AtomicBoolean(false);
        this.Jd = new AtomicBoolean(false);
        this.Mxy = new com.bytedance.sdk.openadsdk.component.so.pvs();
        this.NB = false;
        this.Ju = new AtomicBoolean(false);
        this.IP = gA.icD();
        this.ZhG = new AtomicBoolean(false);
        this.sUS = 0;
        this.jlb = new AnonymousClass1(this);
        this.dx = new AnonymousClass4(this);
    }

    static /* synthetic */ int CvL(TTAppOpenAdActivity r0) {
        return r0.bNS();
    }

    static /* synthetic */ String Gp(TTAppOpenAdActivity r0) {
        return r0.uc;
    }

    private void IP() {
        this.kj.pvs(TTAdDislikeToast.getDislikeSendTip());
    }

    static /* synthetic */ void IP(TTAppOpenAdActivity r0) {
        r0.yiw();
    }

    static /* synthetic */ void Jd(TTAppOpenAdActivity r0) {
        r0.kj();
    }

    static /* synthetic */ cR Ju(TTAppOpenAdActivity r0) {
        return r0.rCZ;
    }

    private void Ju() {
        this.kj.pvs(TTAdDislikeToast.getDislikeTip());
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void Mxy() {
        if (this.dX == 2) goto L5;
        int r0 = 1;
    L9:
        setRequestedOrientation(r0);
        if (this.dX != 2) goto L12;
    L13:
        getWindow().addFlags(Segment.SHARE_MINIMUM);
        return;
    L12:
        if (Pj.vG(this) == false) goto L13;
        return;
    L5:
        if (NB() == false) goto L7;
        r0 = 8;
        goto L9
    L7:
        r0 = 0;
        goto L9
    }

    static /* synthetic */ void Mxy(TTAppOpenAdActivity r0) {
        r0.mnm();
    }

    static /* synthetic */ void NB(TTAppOpenAdActivity r0) {
        r0.uc();
    }

    static /* synthetic */ AtomicBoolean OT(TTAppOpenAdActivity r0) {
        return r0.Ju;
    }

    private void Wyp() {
        if (this.qh != null) goto L5;
        TTAdDislikeDialog r0 = new TTAdDislikeDialog(this, this.rCZ);
        this.qh = r0;
        r0.setDislikeSource("video_player");
        this.qh.setCallback(new AnonymousClass3(this));
    L5:
        FrameLayout r1 = (FrameLayout) findViewById(R.id.content);
        r1.addView(this.qh);
        if (this.kj != null) goto L9;
        TTAdDislikeToast r2 = new TTAdDislikeToast(this);
        this.kj = r2;
        r1.addView(r2);
        return;
    }

    static /* synthetic */ boolean Wyp(TTAppOpenAdActivity r0) {
        return r0.cR;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.sUS.icD ZhG(TTAppOpenAdActivity r0) {
        return r0.Wyp;
    }

    private int bNS() {
        if (this.rCZ.Mnp() == false) goto L7;
        return 5;
    L7:
        if (this.Gp == true) goto L9;
        return -1;
    L9:
        return this.ae.Jd();
    }

    static /* synthetic */ boolean bNS(TTAppOpenAdActivity r0) {
        return r0.Gp;
    }

    static /* synthetic */ int cR(TTAppOpenAdActivity r0) {
        return r0.dX;
    }

    private void cR() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L5;
        pvs("onAdClicked");
    L9:
        if (mnm.Lxj().dyT(String.valueOf(this.zM)) == false) goto L12;
        this.ZhG.set(true);
        return;
    L12:
        return;
    L5:
        com.bytedance.sdk.openadsdk.apiImpl.vG.icD r0 = this.ny;
        if (r0 == null) goto L9;
        r0.onAdClicked();
        goto L9
    }

    static /* synthetic */ int dX(TTAppOpenAdActivity r0) {
        return r0.dyT;
    }

    static /* synthetic */ void dyT(TTAppOpenAdActivity r0) {
        r0.vA();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.so.pvs icD(TTAppOpenAdActivity r0) {
        return r0.Mxy;
    }

    private boolean icD(Bundle r6) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L13;
        Intent r0 = getIntent();
        if (r0 == null) goto L14;
        String r1 = r0.getStringExtra("multi_process_materialmeta");
        if (r1 != null) goto L20;
    L12:
        this.uc = r0.getStringExtra("multi_process_meta_md5");
        goto L14
    L20:
        this.rCZ = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r1));     // Catch: Exception -> L10
    L10:
        e = move-exception;
        Ju.pvs("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e);
    L14:
        pvs(getIntent());
        pvs(r6);
        cR r7 = this.rCZ;
        if (r7 != null) goto L18;
        finish();
        return false;
    L18:
        this.gA = r7.jlb();
        this.rCZ.pvs(this.sUS);
        this.zM = this.rCZ.yTz();
        com.bytedance.sdk.openadsdk.utils.icD.pvs(this.rCZ);
        return true;
    L13:
        this.rCZ = OT.pvs().icD();
        this.ny = OT.pvs().NB();
        OT.pvs().sUS();
        goto L14
    }

    private void kj() {
        if (this.cR == true) goto L5;
        return;
    L5:
        if (this.rCZ.OUT() == true) goto L9;
        this.icD.removeMessages(100);
        return;
    }

    static /* synthetic */ void kj(TTAppOpenAdActivity r0) {
        r0.cR();
    }

    static /* synthetic */ FrameLayout mnm(TTAppOpenAdActivity r0) {
        return r0.CvL;
    }

    private void mnm() {
        if (this.Ju.get() == false) goto L9;
        return;
    L9:
        getWindow().getDecorView().post(this.dx);     // Catch: Throwable -> L7
        return;
    L7:
        finish();
    }

    static /* synthetic */ yiw ny(TTAppOpenAdActivity r0) {
        return r0.bNS;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.vG pvs(TTAppOpenAdActivity r0, com.bytedance.sdk.openadsdk.component.vG r1) {
        r0.ae = r1;
        return r1;
    }

    static /* synthetic */ yiw pvs(TTAppOpenAdActivity r0, yiw r1) {
        r0.bNS = r1;
        return r1;
    }

    static /* synthetic */ JSONObject pvs(TTAppOpenAdActivity r0, JSONObject r1) {
        return r0.pvs(r1);
    }

    private JSONObject pvs(JSONObject r2) {
        if (bNS() == 0) goto L5;
        return null;
    L5:
        return this.ae.pvs(r2);
    }

    static /* synthetic */ void pvs(TTAppOpenAdActivity r0) {
        r0.zM();
    }

    static /* synthetic */ void pvs(TTAppOpenAdActivity r0, String r1) {
        r0.pvs(r1);
    }

    private void pvs(final String r3) {
        final String r1 = "AppOpenAd_executeMultiProcessCallback";
        ae.vG(new AnonymousClass5(this, r1, r3), 5);
    }

    static /* synthetic */ boolean pvs(TTAppOpenAdActivity r0, boolean r1) {
        r0.Gp = r1;
        return r1;
    }

    private void qh() {
        if (this.cR == true) goto L5;
        return;
    L5:
        if (this.rCZ.OUT() == true) goto L9;
        this.icD.sendEmptyMessageDelayed(100, 5000);
        return;
    }

    static /* synthetic */ void qh(TTAppOpenAdActivity r0) {
        r0.qh();
    }

    static /* synthetic */ void rCZ(TTAppOpenAdActivity r0) {
        r0.IP();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.vG.icD sUS(TTAppOpenAdActivity r0) {
        return r0.ny;
    }

    private void sUS() {
        int r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().OT(String.valueOf(this.zM));
        this.Wyp.icD(r0);
        this.Wyp.pvs(this.Mxy.pvs());
    }

    static /* synthetic */ gA so(TTAppOpenAdActivity r0) {
        return r0.IP;
    }

    private void so() {
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.dX);
        int r0 = Build.VERSION.SDK_INT;
        if (r0 != 26) goto L5;
    L12:
        Pair<Integer, Integer> r1 = Pj.so(getApplicationContext());
        if (this.dX != 2) goto L15;
        int r2 = Math.max(((Integer) r1.first).intValue(), ((Integer) r1.second).intValue());
        int r3 = Math.min(((Integer) r1.first).intValue(), ((Integer) r1.second).intValue());
    L16:
        this.mnm = r3;
        this.vA = r2;
        float r4 = Pj.pvs();
        if (Pj.vG(this) == false) goto L23;
        int r5 = this.dX;
        if (r5 != 1) goto L21;
        this.mnm -= r4;
        goto L23
    L21:
        if (r5 != 2) goto L23;
        this.vA -= r4;
    L23:
        com.bytedance.sdk.openadsdk.component.vG r6 = this.ae;
        if (r6 == null) goto L29;
        r6.pvs(this.vA, this.mnm);
        return;
    L29:
        return;
    L15:
        r2 = Math.min(((Integer) r1.first).intValue(), ((Integer) r1.second).intValue());
        r3 = Math.max(((Integer) r1.first).intValue(), ((Integer) r1.second).intValue());
        goto L16
    L5:
        if (r0 == 27) goto L27;
        Mxy();
        goto L12
    L27:
        Mxy();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        Ju.pvs("TTAppOpenAdActivity", th.getMessage());
    }

    static /* synthetic */ float uc(TTAppOpenAdActivity r0) {
        return r0.mnm;
    }

    private void uc() {
        rCZ.vG(this.zM);
        zM();
        if (this.cR == false) goto L9;
        com.bytedance.sdk.openadsdk.component.vG r0 = this.ae;
        if (r0 == null) goto L9;
        if (r0.NB() == null) goto L9;
        this.ae.NB().pvs(4);
    L9:
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(this.rCZ, (int) this.Mxy.icD(), this.Wyp.pvs(), this.Mxy.pvs());
        cR r1 = this.rCZ;
        if (r1 != null) goto L12;
    L23:
        finish();
        return;
    L12:
        if (r1.SJ() == false) goto L23;
        if (this.rCZ.ig() == null) goto L23;
        if (this.rCZ.ig().pvs() == null) goto L23;
        com.bytedance.sdk.openadsdk.core.yiw.Jd r2 = this.rCZ.ig().pvs();
        long r3 = 0;
        com.bytedance.sdk.openadsdk.component.vG r4 = this.ae;
        if (r4 != null) goto L20;
    L22:
        r2.sUS(r3);
        r2.NB(r3);
        goto L23
    L20:
        if (r4.NB() == null) goto L22;
        r3 = this.ae.NB().yiw();
        goto L22
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.pvs vA(TTAppOpenAdActivity r0) {
        return r0.jlb;
    }

    private void vA() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        pvs("onAdShow");
        return;
    L6:
        com.bytedance.sdk.openadsdk.apiImpl.vG.icD r0 = this.ny;
        if (r0 == null) goto L10;
        r0.pvs();
        return;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.vG vG(TTAppOpenAdActivity r0) {
        return r0.ae;
    }

    private void yiw() {
        if (26 == Build.VERSION.SDK_INT) goto L5;
        int r0 = this.rCZ.rcB();
    L9:
        this.dX = r0;
    L10:
        so();
        return;
    L5:
        if (getResources().getConfiguration().orientation != 1) goto L7;
        this.dX = 1;
        goto L10
    L7:
        r0 = 2;
        goto L9
    }

    static /* synthetic */ void yiw(TTAppOpenAdActivity r0) {
        r0.sUS();
    }

    static /* synthetic */ float zM(TTAppOpenAdActivity r0) {
        return r0.vA;
    }

    private void zM() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        pvs("onAdSkip");
        return;
    L6:
        com.bytedance.sdk.openadsdk.apiImpl.vG.icD r0 = this.ny;
        if (r0 == null) goto L10;
        r0.icD();
        return;
    }

    protected IListenerManager Jd() {
        if (this.OT != null) goto L6;
        this.OT = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs().pvs(7));
    L6:
        return this.OT;
    }

    protected boolean NB() {
        if (getIntent().getIntExtra("orientation_angle", 0) != 3) goto L13;
        return true;
    L13:
        return false;
    L8:
        e = move-exception;
        Ju.pvs("TTAppOpenAdActivity", e.getMessage());
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    void icD() {
        if (this.vG.get() == false) goto L5;
        return;
    L5:
        if (this.cR == false) goto L14;
        com.bytedance.sdk.openadsdk.component.vG r0 = this.ae;
        if (r0 != null) goto L9;
    L13:
        qh();
        goto L14
    L9:
        if (r0.NB() == null) goto L13;
        if (this.ae.NB().vG() == false) goto L13;
        this.ae.NB().NB();
    L14:
        com.bytedance.sdk.openadsdk.component.sUS.icD r1 = this.Wyp;
        if (r1 == null) goto L19;
        r1.vG();
        return;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Pj.pvs(this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new AnonymousClass6(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().rCZ(String.valueOf(this.zM)) != 1) goto L8;
        int r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().OT(String.valueOf(this.zM));
        if (this.Mxy.icD() < (((long) r0) * 1000)) goto L9;
        uc();
        return;
    L9:
        return;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        com.bytedance.sdk.openadsdk.core.mnm.pvs(getApplicationContext());
        if (icD(r3) == true) goto L7;
        finish();
        return;
    L7:
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == true) goto L10;
        finish();
        return;
    L10:
        if (r3 == null) goto L12;
        com.bytedance.sdk.openadsdk.icD.vG.vG(this.rCZ, "open_ad", null);
    L12:
        this.cR = cR.NB(this.rCZ);
        new StringBuilder("onCreate: isVideo is ").append(this.cR);
        if (this.cR == false) goto L15;
        com.bytedance.sdk.openadsdk.component.so.pvs r4 = this.Mxy;
        float r0 = (float) this.rCZ.od().sUS();
    L16:
        r4.pvs(r0);
        com.bytedance.sdk.openadsdk.component.sUS.icD r5 = new com.bytedance.sdk.openadsdk.component.sUS.icD(this.Mxy);
        this.Wyp = r5;
        r5.pvs(this.jlb);
        yiw();
        FrameLayout r6 = new FrameLayout(this);
        this.CvL = r6;
        r6.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(this.CvL);     // Catch: Throwable -> L20
        this.CvL.post(new AnonymousClass2(this));
        return;
    L20:
        com.bytedance.sdk.openadsdk.Wyp.vG.icD();
        finish();
        return;
    L15:
        r4 = this.Mxy;
        r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().ny(String.valueOf(this.zM));
        goto L16
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.icD.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.sUS.icD r0 = this.Wyp;
        if (r0 == null) goto L5;
        r0.NB();
    L5:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.rCZ);
        if (this.cR == false) goto L8;
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(this.rCZ, this.Mxy.icD(), this.Mxy.pvs(), true);
    L10:
        if (this.IP.NB() == true) goto L12;
    L14:
        com.bytedance.sdk.openadsdk.component.vG r1 = this.ae;
        if (r1 == null) goto L18;
        r1.vG();
    L18:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L20;
        pvs("recycleRes");
    L20:
        so = null;
        this.ny = null;
        TTAdDislikeDialog r2 = this.qh;
        if (r2 == null) goto L24;
        r2.setCallback(null);
    L24:
        if (mnm.Lxj().dX(String.valueOf(this.zM)) != 1) goto L27;
        com.bytedance.sdk.openadsdk.component.sUS.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()).pvs(this.gA);
        return;
    L27:
        return;
    L12:
        if (this.Ju.get() == false) goto L14;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(String.valueOf(this.IP.vG()), this.rCZ, "open_ad", this.bNS);
        this.IP = gA.icD();
        goto L14
    L8:
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(this.rCZ, -1, this.Mxy.pvs(), false);
        goto L10
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.NB = false;
        vG();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.NB = true;
        if (this.pvs.getAndSet(true) == true) goto L5;
        return;
    L5:
        if (this.ZhG.get() == false) goto L15;
        zM();
        if (this.cR == false) goto L13;
        com.bytedance.sdk.openadsdk.component.vG r0 = this.ae;
        if (r0 == null) goto L13;
        if (r0.NB() == null) goto L13;
        this.ae.NB().pvs(3);
    L13:
        finish();
        return;
    L15:
        icD();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle r4) {
        if (r4 != null) goto L14;
        r4 = new Bundle();
    L14:
        cR r1 = this.rCZ;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        String r2 = r1.wjr().toString();     // Catch: Throwable -> L10
    L8:
        r4.putString("material_meta", r2);     // Catch: Throwable -> L10
        r4.putString("multi_process_meta_md5", this.uc);     // Catch: Throwable -> L10
        r4.putInt("ad_source", this.dyT);     // Catch: Throwable -> L10
        r4.putLong("start_show_time", this.sUS);     // Catch: Throwable -> L10
    L12:
        so = this.ny;
        super.onSaveInstanceState(r4);
        return;
    L7:
        r2 = null;
    L10:
        th = move-exception;
        Ju.pvs("TTAppOpenAdActivity", th.getMessage());
        goto L12
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.vG.pvs(this, this.rCZ);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean r5) {
        super.onWindowFocusChanged(r5);
        if (r5 == false) goto L15;
        if (this.Gp == true) goto L7;
        this.IP.Jd();
    L7:
        cR r1 = this.rCZ;
        if (r1 != null) goto L10;
    L20:
        cR r0 = this.rCZ;
        if (r5 == false) goto L23;
        int r6 = 4;
    L24:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(r0, r6);
        return;
    L23:
        r6 = 8;
        goto L24
    L10:
        if (r1.fl() == false) goto L20;
        if (this.rCZ.wS() == true) goto L20;
        this.rCZ.yiw(true);
        cR r2 = this.rCZ;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r2, "open_ad", r2.AMP());
        goto L20
    L15:
        if (this.Ju.get() == false) goto L20;
        if (this.IP.NB() == false) goto L19;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(String.valueOf(this.IP.vG()), this.rCZ, "open_ad", this.bNS);
    L19:
        this.IP = gA.icD();
        goto L20
    }

    protected void pvs() {
        if (isFinishing() == false) goto L6;
        return;
    L6:
        if (this.Jd.get() == false) goto L10;
        Ju();
        return;
    L10:
        if (this.qh == null) goto L19;
    L15:
        TTAdDislikeDialog r0 = this.qh;
        if (r0 == null) goto L21;
        r0.pvs();
        return;
    L21:
        return;
    L19:
        Wyp();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
        goto L15
    }

    protected void pvs(Intent r4) {
        if (r4 == null) goto L5;
        this.dyT = r4.getIntExtra("ad_source", 0);
        this.sUS = r4.getLongExtra("start_show_time", 0);
        return;
    }

    protected void pvs(Bundle r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (this.ny != null) goto L11;
        this.ny = so;
        so = null;
    L11:
        String r0 = r5.getString("material_meta");     // Catch: Throwable -> L8
        this.uc = r5.getString("multi_process_meta_md5");     // Catch: Throwable -> L8
        this.dyT = r5.getInt("ad_source", 0);     // Catch: Throwable -> L8
        this.sUS = r5.getLong("start_show_time", 0);     // Catch: Throwable -> L8
        this.rCZ = com.bytedance.sdk.openadsdk.core.icD.pvs(new JSONObject(r0));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        Ju.pvs("TTAppOpenAdActivity", th.getMessage());
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r2) {
        if (r2.what == 100) goto L5;
        return;
    L5:
        if (this.cR == false) goto L11;
        com.bytedance.sdk.openadsdk.component.vG r3 = this.ae;
        if (r3 == null) goto L11;
        if (r3.NB() == null) goto L11;
        this.ae.NB().pvs(1);
    L11:
        zM();
        finish();
    }

    void vG() {
        if (this.cR == false) goto L12;
        com.bytedance.sdk.openadsdk.component.vG r0 = this.ae;
        if (r0 != null) goto L7;
    L11:
        kj();
        goto L12
    L7:
        if (r0.NB() == null) goto L11;
        if (this.ae.NB().icD() == false) goto L11;
        this.ae.NB().Jd();
    L12:
        com.bytedance.sdk.openadsdk.component.sUS.icD r1 = this.Wyp;
        if (r1 == null) goto L16;
        r1.Jd();
        return;
    }
}
