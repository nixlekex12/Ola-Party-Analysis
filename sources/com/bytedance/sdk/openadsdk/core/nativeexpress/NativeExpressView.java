package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.Gp;
import com.bytedance.sdk.openadsdk.core.ae;
import com.bytedance.sdk.openadsdk.core.bannerexpress.VastBannerBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.zM;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NativeExpressView extends PAGFrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.Jd, com.bytedance.sdk.component.adexpress.icD.bNS, com.bytedance.sdk.component.adexpress.icD.so, com.bytedance.sdk.openadsdk.core.icD.pvs.InterfaceC0238pvs, kj {
    public static int rCZ = 500;
    private List<com.bytedance.sdk.component.adexpress.icD.Wyp> BSi;
    private float Ca;
    private com.bytedance.sdk.component.adexpress.icD.Wyp.pvs CjQ;
    protected com.bytedance.sdk.component.adexpress.icD.icD CvL;
    private final SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> Cwg;
    public com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> Gp;
    private long HWd;
    protected boolean IP;
    private TTDislikeDialogAbstract Jd;
    protected boolean Ju;
    protected String Mxy;
    private PAGExpressAdWrapperListener NB;
    public boolean OT;
    private icD OhP;
    private com.bytedance.sdk.component.adexpress.icD.sUS OyE;
    private String Pj;
    private final Runnable SE;
    protected AdSlot Wyp;
    private VastBannerBackupView Ye;
    boolean ZhG;
    private float Zm;
    private vA ZsW;
    private String ae;
    protected com.bytedance.sdk.component.adexpress.icD.vG bNS;
    private float cGU;
    protected int cR;
    private String cRf;
    private com.bytedance.sdk.component.adexpress.icD.mnm cnN;
    long dX;
    private com.bytedance.sdk.openadsdk.icD.vG.NB dx;
    public com.bytedance.sdk.openadsdk.icD.yiw dyT;
    private ThemeStatusBroadcastReceiver ea;
    private float gA;
    private boolean gSd;
    private int icD;
    private final ViewTreeObserver.OnScrollChangedListener jhZ;
    private float jlb;
    private com.bytedance.sdk.openadsdk.core.ugen.component.Jd joF;
    public FrameLayout kj;
    protected boolean mnm;
    private float neB;
    int ny;
    private final AtomicBoolean od;
    private boolean pvs;
    private bNS qD;
    private com.bytedance.sdk.component.adexpress.icD.Ju qd;
    protected cR qh;
    private int rW;
    private com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs sP;
    private sUS sUS;
    protected final Context so;
    private final Runnable sq;
    private com.bytedance.sdk.component.adexpress.icD.Mxy thO;
    protected HashSet<String> uc;
    boolean vA;
    private com.bytedance.sdk.openadsdk.dislike.icD vG;
    private final Runnable yWX;
    private yiw yiw;
    protected String zM;

    static {
    }

    public NativeExpressView(@NonNull Context r5, cR r6, AdSlot r7, String r8) {
        super(r5);
        this.pvs = true;
        this.Mxy = "embeded_ad";
        this.vA = true;
        this.cR = -1;
        this.Pj = "";
        this.gSd = true;
        this.ny = -1;
        this.dyT = new com.bytedance.sdk.openadsdk.icD.yiw();
        this.dX = 0;
        this.od = new AtomicBoolean(false);
        this.jhZ = new AnonymousClass1(this);
        this.SE = new AnonymousClass2(this);
        this.yWX = new AnonymousClass3(this);
        this.sq = new AnonymousClass4(this);
        this.rW = 8;
        this.Cwg = new SparseArray();
        this.neB = -1.0f;
        this.cGU = -1.0f;
        this.Ca = -1.0f;
        this.Zm = -1.0f;
        this.HWd = 0;
        this.Mxy = r8;
        this.so = r5;
        this.qh = r6;
        this.Wyp = r7;
        this.OT = false;
        sUS();
    }

    public NativeExpressView(@NonNull Context r5, cR r6, AdSlot r7, String r8, boolean r9, boolean r10) {
        super(r5);
        this.pvs = true;
        this.Mxy = "embeded_ad";
        this.vA = true;
        this.cR = -1;
        this.Pj = "";
        this.gSd = true;
        this.ny = -1;
        this.dyT = new com.bytedance.sdk.openadsdk.icD.yiw();
        this.dX = 0;
        this.od = new AtomicBoolean(false);
        this.jhZ = new AnonymousClass1(this);
        this.SE = new AnonymousClass2(this);
        this.yWX = new AnonymousClass3(this);
        this.sq = new AnonymousClass4(this);
        this.rW = 8;
        this.Cwg = new SparseArray();
        this.neB = -1.0f;
        this.cGU = -1.0f;
        this.Ca = -1.0f;
        this.Zm = -1.0f;
        this.HWd = 0;
        this.Mxy = r8;
        this.so = r5;
        this.qh = r6;
        this.Wyp = r7;
        this.OT = r9;
        this.gSd = r10;
        sUS();
    }

    static /* synthetic */ float Jd(NativeExpressView r0) {
        return r0.gA;
    }

    static /* synthetic */ float NB(NativeExpressView r0) {
        return r0.jlb;
    }

    private boolean OT() {
        return cR.NB(this.qh);
    }

    private void ZhG() {
        List<com.bytedance.sdk.component.adexpress.icD.Wyp> r0 = this.BSi;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<com.bytedance.sdk.component.adexpress.icD.Wyp> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        r1.next();
        goto L7
    }

    private void cR() {
        this.icD = this.qh.dyT();
        zM();     // Catch: Exception -> L5
        uc();     // Catch: Exception -> L5
    L7:
        boolean r1 = true;
        if (this.qh.dX() == 1) goto L11;
        r1 = false;
    L11:
        this.pvs = r1;
        if (r1 == false) goto L14;
        IP r0 = new IP(this, this.ea, this.qd);
        com.bytedance.sdk.component.adexpress.icD.sUS r2 = new com.bytedance.sdk.component.adexpress.icD.sUS(this.so, this.qd, r0);
        this.OyE = r2;
        this.BSi.add(r2);
    L14:
        Objects.toString(this.BSi);
        this.CjQ = new com.bytedance.sdk.component.adexpress.icD.kj(this.BSi, this.thO);
        return;
    L5:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        goto L7
    }

    private boolean dyT() {
        if (TextUtils.equals(this.Mxy, "fullscreen_interstitial_ad") == false) goto L5;
        return true;
    L5:
        if (TextUtils.equals(this.Mxy, "rewarded_video") == false) goto L7;
        return true;
    L7:
        if (TextUtils.equals("open_ad", this.Mxy) == false) goto L9;
        return true;
    L9:
        if (vA.icD(this.Mxy) == false) goto L11;
        return true;
    L11:
        if (TextUtils.equals(this.Mxy, "embeded_ad") == true) goto L20;
        return false;
    L20:
        return true;
    }

    private int getAdSlotType() {
        String r0 = this.Mxy;
        r0.hashCode();
        byte r5 = -1;
        switch(r0.hashCode()) {
            case -1695837674: goto L22;
            case -1364000502: goto L18;
            case -1263194568: goto L14;
            case -764631662: goto L10;
            case 1844104722: goto L6;
            default: goto L25;
        };
    L25:
        switch(r5) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L28;
            default: goto L26;
        };
    L26:
        return 5;
    L28:
        return 2;
    L29:
        return 8;
    L31:
        return 3;
    L32:
        return 7;
    L34:
        return 1;
    L6:
        if (r0.equals("interaction") == false) goto L25;
        r5 = 4;
        goto L25
    L10:
        if (r0.equals("fullscreen_interstitial_ad") == false) goto L25;
        r5 = 3;
        goto L25
    L14:
        if (r0.equals("open_ad") == false) goto L25;
        r5 = 2;
        goto L25
    L18:
        if (r0.equals("rewarded_video") == false) goto L25;
        r5 = 1;
        goto L25
    L22:
        if (r0.equals("banner_ad") == false) goto L25;
        r5 = 0;
        goto L25
    }

    static /* synthetic */ Runnable icD(NativeExpressView r0) {
        return r0.SE;
    }

    private void mnm() {
        boolean r3 = true;
        com.bytedance.sdk.openadsdk.icD.vA r0 = new com.bytedance.sdk.openadsdk.icD.vA(1, this.Mxy, this.qh);
        this.dx = r0;
        this.thO = new qh(r0, this.Mxy, this.qh, this.ae);
        long r4 = new JSONObject(this.qh.gSd().Wyp()).optLong("render_delay_time");     // Catch: Exception -> L10
        if (cR.NB(this.qh) == true) goto L11;
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().Ju(this.ae) != 1) goto L11;
        boolean r6 = true;
    L12:
        long r1 = Math.min(Math.max(r4, 0), 10000);
        int r5 = getRenderTimeout();
        double r7 = 0.0d;
        if (this.qh.od() == null) goto L15;
        r7 = this.qh.od().sUS() * ((double) this.qh.od().OT());
    L15:
        int r8 = this.ny;
        if (r8 != (-1)) goto L18;
    L20:
        r3 = false;
    L21:
        this.ZhG = r3;
        if (com.bytedance.sdk.openadsdk.core.ugen.vG.pvs(this.qh) == false) goto L24;
        com.bytedance.sdk.openadsdk.core.ugen.vG.pvs.C0245pvs r2 = new com.bytedance.sdk.openadsdk.core.ugen.vG.pvs.C0245pvs();
        r2.pvs(com.bytedance.sdk.openadsdk.core.ugen.vG.pvs(this.qh, this.Mxy));
        r2.pvs((com.bytedance.adsdk.ugeno.core.mnm) this.thO);
        r2.pvs(this.gA);
        r2.icD(this.jlb);
        com.bytedance.sdk.component.adexpress.icD.Ju.pvs r9 = r2;
    L25:
        r9.pvs(this.Mxy).icD(this.qh.neB()).vG(this.qh.Sn()).Jd(this.qh.HWd()).pvs(this.thO).Jd(this.qh.Lxj()).pvs(r5).icD(this.qh.yhq()).vG(this.gSd).icD(this.qh.Gp()).pvs(r1).vG(this.qh.jhZ()).pvs(com.bytedance.sdk.openadsdk.core.nativeexpress.pvs.icD.pvs(this.qh)).Jd(r6).NB(this.ny).pvs(this.ZhG).pvs(r7).sUS(com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().FFl()).pvs(new AnonymousClass5(this));
        cR.pvs r10 = this.qh.gSd();
        if (r10 == null) goto L28;
        r9.NB(r10.Ju());
    L28:
        pvs(r9);
        this.qd = r9.pvs();
        return;
    L24:
        r9 = new com.bytedance.sdk.component.adexpress.icD.Ju.pvs();
        goto L25
    L18:
        if (r8 >= ((int) r7)) goto L20;
    L11:
        r6 = false;
    L10:
        r4 = 0;
        goto L11
    }

    private void ny() {
        List<com.bytedance.sdk.component.adexpress.icD.Wyp> r0 = this.BSi;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<com.bytedance.sdk.component.adexpress.icD.Wyp> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        r1.next();
        goto L7
    }

    static /* synthetic */ bNS pvs(NativeExpressView r0, bNS r1) {
        r0.qD = r1;
        return r1;
    }

    static /* synthetic */ String pvs(NativeExpressView r0, String r1) {
        r0.Pj = r1;
        return r1;
    }

    public static JSONObject pvs(View r4) {
        int[] r0 = new int[2];     // Catch: Exception -> L5
        r4.getLocationOnScreen(r0);     // Catch: Exception -> L5
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L5
        r1.put("width", r4.getWidth());     // Catch: Exception -> L5
        r1.put("height", r4.getHeight());     // Catch: Exception -> L5
        r1.put("left", r0[0]);     // Catch: Exception -> L5
        r1.put("top", r0[1]);     // Catch: Exception -> L5
        return r1;
    L5:
        return null;
    }

    static /* synthetic */ void pvs(NativeExpressView r0) {
        r0.rCZ();
    }

    private void rCZ() {
        if (this.od.get() == false) goto L6;
        this.dyT.pvs(System.currentTimeMillis(), Gp.pvs(this));
        return;
    }

    private void uc() {
        com.bytedance.sdk.openadsdk.core.vG.pvs.pvs r7 = new com.bytedance.sdk.openadsdk.core.vG.pvs.pvs();
        int r0 = this.icD;
        if (r0 != 3) goto L5;
        com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw r8 = new com.bytedance.sdk.component.adexpress.dynamic.Jd.yiw();
        Context r10 = this.so.getApplicationContext();
        com.bytedance.sdk.component.adexpress.icD.Ju r11 = this.qd;
        ThemeStatusBroadcastReceiver r12 = this.ea;
        boolean r13 = this.OT;
        com.bytedance.sdk.component.adexpress.icD.icD r9 = new com.bytedance.sdk.component.adexpress.icD.icD(r10, r11, r12, r13, r8, this, r7, new Jd(this.so, r12, r13, r8, r11, r7));
        this.CvL = r9;
        this.BSi.add(r9);
        return;
    L5:
        if (r0 == 7) goto L8;
        vA r1 = new vA(this.so, this.qd, this.ea, this.dx, this.qh);
        this.ZsW = r1;
        com.bytedance.sdk.component.adexpress.icD.mnm r2 = new com.bytedance.sdk.component.adexpress.icD.mnm(this.so, this.qd, r1, this);
        this.cnN = r2;
        this.BSi.add(r2);
        return;
    L8:
        com.bytedance.sdk.openadsdk.core.ugen.vG.vG r3 = new com.bytedance.sdk.openadsdk.core.ugen.vG.vG(this.so, this.qh, this.OT, (com.bytedance.sdk.openadsdk.core.ugen.vG.pvs) this.qd, this);
        com.bytedance.sdk.openadsdk.core.ugen.component.Jd r4 = new com.bytedance.sdk.openadsdk.core.ugen.component.Jd(this.so, r3, this, this.qd);
        this.joF = r4;
        this.BSi.add(r4);
    }

    private void vA() {
        if (this.qh.VLm() != 1) goto L10;
        if (this.qh.SJ() == false) goto L10;
        IP r0 = new IP(this, this.ea, this.qd);
        com.bytedance.sdk.component.adexpress.icD.sUS r1 = new com.bytedance.sdk.component.adexpress.icD.sUS(this.so, this.qd, r0);
        this.OyE = r1;
        this.BSi.add(r1);
        com.bytedance.sdk.component.adexpress.icD.kj r2 = new com.bytedance.sdk.component.adexpress.icD.kj(this.BSi, this.thO);
    L7:
        this.CjQ = r2;
        return;
    L10:
        if (dyT() == false) goto L18;
        cR();
        return;
    L18:
        zM();     // Catch: Exception -> L15
        vA r3 = new vA(this.so, this.qd, this.ea, this.dx, this.qh);     // Catch: Exception -> L15
        this.ZsW = r3;     // Catch: Exception -> L15
        com.bytedance.sdk.component.adexpress.icD.mnm r4 = new com.bytedance.sdk.component.adexpress.icD.mnm(this.so, this.qd, r3, this);     // Catch: Exception -> L15
        this.cnN = r4;     // Catch: Exception -> L15
        this.BSi.add(r4);     // Catch: Exception -> L15
    L17:
        IP r5 = new IP(this, this.ea, this.qd);
        com.bytedance.sdk.component.adexpress.icD.sUS r6 = new com.bytedance.sdk.component.adexpress.icD.sUS(this.so, this.qd, r5);
        this.OyE = r6;
        this.BSi.add(r6);
        r2 = new com.bytedance.sdk.component.adexpress.icD.kj(this.BSi, this.thO);
    L15:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        goto L17
    }

    static /* synthetic */ bNS vG(NativeExpressView r0) {
        return r0.qD;
    }

    private void yiw() {
        cR.pvs r0 = this.qh.gSd();
        if (TextUtils.equals(this.Mxy, "embeded_ad") == false) goto L15;
        if (r0 == null) goto L16;
        String r1 = r0.qh();
        if (TextUtils.isEmpty(r1) == true) goto L17;
        JSONObject r2 = new JSONObject(r1);     // Catch: Exception -> L12
        int r3 = r2.optInt("width");     // Catch: Exception -> L12
        int r4 = r2.optInt("height");     // Catch: Exception -> L12
        if (r3 == 0) goto L18;
        if (r4 == 0) goto L19;
        this.jlb = r4;     // Catch: Exception -> L12
        this.gA = r3;     // Catch: Exception -> L12
        return;
    L19:
        return;
    L18:
        return;
    L20:
        return;
    L17:
        return;
    L16:
        return;
    }

    private void zM() {
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == true) goto L6;
        Wyp.pvs();
        return;
    }

    public void IP() {
        cR r0 = this.qh;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.ig() != null) goto L7;
        return;
    L7:
        if (this.qh.ig().pvs() == null) goto L12;
        this.qh.ig().pvs().NB(getVideoProgress());
        return;
    }

    public int Jd() {
        return 0;
    }

    public boolean Ju() {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.vG() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public void Mxy() {
        if (this.qh != null) goto L5;
        return;
    L5:
        this.dX = SystemClock.elapsedRealtime();
        if (this.qh.Mnp() == false) goto L13;
        icD r0 = this.OhP;
        if (r0 != null) goto L11;
        a_(106);
        return;
    L11:
        r0.pvs(this);
        this.OhP.pvs();
        return;
    L13:
        this.dx.pvs();
        com.bytedance.sdk.component.adexpress.icD.Wyp.pvs r1 = this.CjQ;
        if (r1 == null) goto L19;
        r1.pvs(this);
    L19:
        this.CjQ.pvs();     // Catch: Throwable -> L18
        return;
    }

    public void NB() {
    }

    public void NB(int r3) {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof vA) == false) goto L9;
        ((vA) r0).icD(r3);
        this.rW = r3;
        return;
    }

    public void Wyp() {
        vA r0 = this.ZsW;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.icD() == null) goto L9;
        this.ZsW.sUS();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.bNS
    public void a_(int r3) {
        com.bytedance.sdk.component.adexpress.icD.Mxy r0 = this.thO;
        if (r0 != null) goto L5;
    L8:
        PAGExpressAdWrapperListener r1 = this.NB;
        if (r1 == null) goto L11;
        r1.onRenderFail(this, com.bytedance.sdk.openadsdk.core.yiw.pvs(r3), r3);
    L11:
        bNS r4 = this.qD;
        if (r4 == null) goto L15;
        r4.pvs(this.qh, this.Mxy);
        return;
    L15:
        return;
    L5:
        if (this.pvs == true) goto L7;
        r0.so();
    L7:
        this.thO.Mxy();
        ((qh) this.thO).qh();
        goto L8
    }

    public boolean bNS() {
        return this.od.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void d_() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r13) {
        sUS r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.icD(r13.getDeviceId());
        this.sUS.pvs(r13.getSource());
        this.sUS.vG(r13.getToolType(0));
    L5:
        yiw r1 = this.yiw;
        if (r1 == null) goto L8;
        r1.icD(r13.getDeviceId());
        this.yiw.pvs(r13.getSource());
        this.yiw.vG(r13.getToolType(0));
    L8:
        int r2 = r13.getActionMasked();
        if (r2 == 0) goto L24;
        if (r2 == 1) goto L23;
        if (r2 == 2) goto L15;
        if (r2 == 3) goto L14;
        int r5 = -1;
    L25:
        SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r3 = this.Cwg;
        if (r3 == null) goto L29;
        r3.put(r13.getActionMasked(), new com.bytedance.sdk.openadsdk.core.icD.vG.pvs(r5, r13.getSize(), r13.getPressure(), System.currentTimeMillis()));
    L29:
        return super.dispatchTouchEvent(r13);
    L14:
        r5 = 4;
        goto L25
    L15:
        this.Ca += Math.abs(r13.getX() - this.neB);
        this.Zm += Math.abs(r13.getY() - this.cGU);
        this.neB = r13.getX();
        this.cGU = r13.getY();
        if ((System.currentTimeMillis() - this.HWd) > 200) goto L18;
    L22:
        r5 = 2;
        goto L25
    L18:
        if (this.Ca <= 8.0f) goto L20;
    L21:
        r5 = 1;
        goto L25
    L20:
        if (this.Zm <= 8.0f) goto L22;
    L23:
        r5 = 3;
        goto L25
    L24:
        this.neB = r13.getRawX();
        this.cGU = r13.getRawY();
        this.HWd = System.currentTimeMillis();
        r5 = 0;
        goto L25
    }

    public com.bytedance.sdk.openadsdk.icD.yiw getAdShowTime() {
        return this.dyT;
    }

    public icD getBrandBannerController() {
        return this.OhP;
    }

    public sUS getClickCreativeListener() {
        return this.sUS;
    }

    public yiw getClickListener() {
        return this.yiw;
    }

    public String getClosedListenerKey() {
        return this.cRf;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.vG();
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.jlb).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.gA).intValue();
    }

    public CvL getJsObject() {
        vA r0 = this.ZsW;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.mnm();
    }

    public int getRenderEngineCacheType() {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if ((r0 instanceof vA) == false) goto L8;
        so r1 = ((vA) r0).bNS();
        if (r1 != null) goto L7;
        return 0;
    L7:
        return r1.pvs();
    L8:
        return 0;
    }

    protected int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp();
    }

    public String getUgenTemplateErrorReason() {
        return this.Pj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.pvs.InterfaceC0238pvs
    public long getVideoProgress() {
        VastBannerBackupView r0 = this.Ye;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getVideoProgress();
    }

    public SSWebView getWebView() {
        vA r0 = this.ZsW;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.pvs();
    }

    public void icD() {
    }

    public void icD(int r1) {
    }

    protected void icD(int r9, int r10) {
        if (TextUtils.equals(this.Mxy, "banner_ad") == false) goto L5;
        return;
    L5:
        int r0 = this.ny;
        if (r10 < r0) goto L13;
        if (r0 < 0) goto L13;
        if (this.ZhG == false) goto L11;
    L14:
        int r1 = 1;
    L17:
        if (r10 > this.ny) goto L24;
        cR r2 = this.qh;
        if (r2 != null) goto L21;
    L23:
        int r11 = this.ny - r10;
    L25:
        com.bytedance.sdk.component.adexpress.icD.icD r3 = this.CvL;
        if (r3 != null) goto L28;
    L30:
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r4 = this.Gp;
        if ((r4 instanceof com.bytedance.sdk.openadsdk.core.ugen.vG.vG) == false) goto L34;
        ((com.bytedance.sdk.openadsdk.core.ugen.vG.vG) r4).pvs(String.valueOf(r9), r1, r11, false);
        return;
    L34:
        return;
    L28:
        if (r3.icD() == null) goto L30;
        this.CvL.icD().pvs(String.valueOf(r9), r1, r11, false);
        goto L30
    L21:
        if (r2.od() == null) goto L23;
        r11 = (int) (Math.min(this.ny, this.qh.od().sUS() * ((double) this.qh.od().OT())) - ((double) r10));
        goto L25
    L24:
        r11 = 0;
        goto L25
    L11:
        if (TextUtils.equals(this.Mxy, "open_ad") == true) goto L14;
    L13:
        if (Jd() == 5) goto L14;
        r1 = 0;
        goto L17
    }

    public void icD(int r4, String r5) {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof vA) == false) goto L15;
        CvL r1 = ((vA) r0).mnm();
        if (r1 == null) goto L16;
        JSONObject r2 = new JSONObject();
        r2.put(CrashHianalyticsData.TIME, r4);     // Catch: JSONException -> L12
        r2.put("flag", r5);     // Catch: JSONException -> L12
        r1.pvs("onVideoPaused", r2);     // Catch: JSONException -> L12
        return;
    L17:
        return;
    L16:
        return;
    }

    public void kj() {
        FrameLayout r0 = this.kj;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getParent() == null) goto L12;
        removeView(this.kj);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        rCZ();
        ny();
        com.bytedance.sdk.component.utils.Ju.pvs("webviewpool", "onAttachedToWindow+++");
        getViewTreeObserver().addOnScrollChangedListener(this.jhZ);
        com.bytedance.sdk.openadsdk.core.so.icD().pvs(this.cRf, this.sP);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.jhZ);
        com.bytedance.sdk.openadsdk.core.so.icD().Jd(this.cRf);
        ZhG();
        com.bytedance.sdk.component.utils.Ju.pvs("webviewpool", "onDetachedFromWindow===");
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.bytedance.sdk.component.utils.Ju.pvs("webviewpool", "onFinishTemporaryDetach+++");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        rCZ();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.bytedance.sdk.component.utils.Ju.pvs("webviewpool", "onStartTemporaryDetach===");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r4) {
        super.onWindowFocusChanged(r4);
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        if (r4 == false) goto L6;
        int r0 = getVisibility();
    L7:
        onWindowVisibilityChanged(r0);
        goto L8
    L6:
        r0 = 8;
    L8:
        rCZ();
        if (r4 == false) goto L12;
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.qh, 4);
        return;
    L12:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.qh, 8);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        pvs(r2, true);
    }

    public JSONObject pvs(JSONObject r4, cR r5) {
        if ((this.Gp instanceof vA) == false) goto L21;
        if (r4 != null) goto L23;
        r4 = new JSONObject();
    L23:
        int r0 = getRenderEngineCacheType();     // Catch: Exception -> L18
        if (r5 != null) goto L10;
    L15:
        String r6 = "v1";
    L14:
        r4.put("engine_version", r6);     // Catch: Exception -> L18
        r4.put("engine_type", r0);     // Catch: Exception -> L18
    L20:
        return r4;
    L10:
        if (r5.gSd() == null) goto L15;
        if (r5.gSd().Ju() == false) goto L15;
        r6 = r5.gSd().kj();     // Catch: Exception -> L18
    L18:
        e = move-exception;
        e.getMessage();
        goto L20
    L21:
        return null;
    }

    public void pvs() {
    }

    public void pvs(int r1) {
    }

    public void pvs(int r1, String r2) {
    }

    public void pvs(int r3, boolean r4) {
        this.vA = r4;
        removeCallbacks(this.sq);
        removeCallbacks(this.yWX);
        if (r3 != 0) goto L7;
        Runnable r5 = this.yWX;
    L5:
        postDelayed(r5, 50);
        return;
    L7:
        r5 = this.sq;
        goto L5
    }

    public void pvs(View r25, int r26, com.bytedance.sdk.component.adexpress.vG r27) {
        zM.pvs("ClickCreativeListener", "trigger Class2 method1", new Object[]{Integer.valueOf(r26)});
        if (r26 == (-1)) goto L103;
        if (r27 == null) goto L107;
        HashMap r4 = new HashMap();
        if (rCZ.qh(this.qh) == false) goto L9;
        int r5 = 3;
    L10:
        r4.put("click_scence", r5);
        com.bytedance.sdk.openadsdk.core.model.IP r6 = (com.bytedance.sdk.openadsdk.core.model.IP) r27;
        sUS r7 = this.sUS;
        if (r7 == null) goto L13;
        r7.Jd(getDynamicShowType());
        this.sUS.pvs(r4);
    L13:
        yiw r8 = this.yiw;
        if (r8 == null) goto L16;
        r8.Jd(getDynamicShowType());
        this.yiw.pvs(r4);
    L16:
        float r10 = r6.pvs;
        float r11 = r6.icD;
        float r12 = r6.vG;
        float r13 = r6.Jd;
        boolean r15 = r6.bNS;
        SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r9 = r6.IP;
        if (r9 != null) goto L19;
    L20:
        r9 = this.Cwg;
    L21:
        SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r14 = r9;
        String r16 = r6.qh;
        JSONObject r17 = null;
        if (r25 != null) goto L24;
        View r18 = this;
    L27:
        r6.kj = r26;
        if (r17 != null) goto L30;
    L32:
        switch(r26) {
            case 1: goto L87;
            case 2: goto L77;
            case 3: goto L66;
            case 4: goto L39;
            case 5: goto L37;
            case 6: goto L35;
            case 7: goto L34;
            default: goto L108;
        };
    L34:
        TTWebsiteActivity.pvs(this.so, this.qh, this.Mxy);
        return;
    L35:
        pvs();
        return;
    L37:
        pvs(!this.OT);
        return;
    L39:
        FrameLayout r1 = this.kj;
        if (r1 == null) goto L42;
        r1.dispatchTouchEvent(MotionEvent.obtain(0, 0, 0, 0.0f, 0.0f, 0));
    L42:
        cR r2 = this.qh;
        if (r2 != null) goto L45;
    L48:
        jlb.icD(this.qh);
        if ("embeded_ad".equals(this.Mxy) == true) goto L51;
    L59:
        yiw r3 = this.yiw;
        if (r3 == null) goto L62;
        r3.pvs(r6);
        this.yiw.pvs(r16);
        this.yiw.pvs(r18, r10, r11, r12, r13, r14, r15);
    L62:
        PAGExpressAdWrapperListener r19 = this.NB;
        if (r19 == null) goto L105;
        r19.onAdClicked();
        return;
    L105:
        return;
    L51:
        if (OT() == false) goto L59;
        if (this.Ju == true) goto L59;
        if (jlb.icD(this.qh) == false) goto L59;
        sUS r20 = this.sUS;
        if (r20 == null) goto L62;
        r20.pvs(r6);
        this.sUS.pvs(r16);
        this.sUS.pvs(r18, r10, r11, r12, r13, r14, r15);
        goto L62
    L45:
        if (r2.cR() != 1) goto L48;
        if (r15 == true) goto L48;
        return;
    L66:
        TTDislikeDialogAbstract r21 = this.Jd;
        if (r21 == null) goto L70;
        r21.show();
        return;
    L70:
        com.bytedance.sdk.openadsdk.dislike.icD r22 = this.vG;
        if (r22 == null) goto L74;
        r22.pvs();
        return;
    L74:
        TTDelegateActivity.pvs(this.qh, this.cRf);
        return;
    L87:
        FrameLayout r23 = this.kj;
        if (r23 == null) goto L90;
        r23.dispatchTouchEvent(MotionEvent.obtain(0, 0, 0, 0.0f, 0.0f, 0));
    L90:
        cR r24 = this.qh;
        if (r24 != null) goto L93;
    L96:
        yiw r28 = this.yiw;
        if (r28 == null) goto L99;
        r28.pvs(r6);
        this.yiw.pvs(r16);
        this.yiw.pvs(r18, r10, r11, r12, r13, r14, r15);
    L99:
        PAGExpressAdWrapperListener r29 = this.NB;
        if (r29 == null) goto L106;
        r29.onAdClicked();
        return;
    L106:
        return;
    L93:
        if (r24.cR() != 1) goto L96;
        if (r15 == true) goto L96;
        return;
    L108:
        return;
    L77:
        if (r6.mnm <= 0) goto L79;
        ae.pvs(true);
    L79:
        sUS r30 = this.sUS;
        if (r30 == null) goto L82;
        r30.pvs(r6);
        this.sUS.pvs(r16);
        this.sUS.pvs(r18, r10, r11, r12, r13, r14, r15);
    L82:
        PAGExpressAdWrapperListener r31 = this.NB;
        if (r31 == null) goto L85;
        r31.onAdClicked();
    L85:
        ae.pvs(false);
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.qh, 9);
        return;
    L30:
        if (r6.Ju != null) goto L32;
        r6.Ju = r17;
        goto L32
    L24:
        if (r25 == this) goto L26;
        r17 = pvs(r25);
    L26:
        r18 = r25;
        goto L27
    L19:
        if (r9.size() != 0) goto L21;
    L9:
        r5 = 1;
        goto L10
    L107:
        return;
    }

    public void pvs(com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r8, com.bytedance.sdk.component.adexpress.icD.IP r9) {
        this.od.set(true);
        this.Gp = r8;
        if (this.rW == getWindowVisibility()) goto L5;
        NB(getWindowVisibility());
    L5:
        r8.vG();
        int r3 = 0;
        if (r8.vG() != 3) goto L13;
        cR r0 = this.qh;
        if (r0 == null) goto L13;
        if (r0.mnm() != 1) goto L13;
        this.qh.icD(0);
    L13:
        if (r8.vG() != 2) goto L15;
    L20:
        View r1 = r8.NB();
        if (r1.getParent() == null) goto L23;
        ((ViewGroup) r1.getParent()).removeView(r1);
    L23:
        ArrayList r2 = new ArrayList();
        int r4 = 0;
    L25:
        if (r4 >= getChildCount()) goto L28;
        r2.add(getChildAt(r4));
        r4 = r4 + 1;
    L28:
        if (r3 >= r2.size()) goto L33;
        if ((r2.get(r3) instanceof SSWebView) == false) goto L32;
        removeView((View) r2.get(r3));
    L32:
        r3 = r3 + 1;
        goto L28
    L33:
        addView(r8.NB());
    L34:
        cR r5 = this.qh;
        if (r5 == null) goto L37;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs(r5.icD(), this.dX, this.Mxy, r8.vG());
    L37:
        com.bytedance.sdk.component.adexpress.icD.Mxy r10 = this.thO;
        if (r10 == null) goto L40;
        ((qh) r10).qh();
    L40:
        PAGExpressAdWrapperListener r11 = this.NB;
        if (r11 == null) goto L44;
        r11.onRenderSuccess(this, (float) r9.Jd(), (float) r9.NB());
    L44:
        if (pvs(r9) == false) goto L46;
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this, this.qh, vG(getDynamicShowType()));
    L46:
        bNS r12 = this.qD;
        if (r12 == null) goto L54;
        r12.pvs(this.qh, this.Mxy);
        return;
    L54:
        return;
    L15:
        if (r8.vG() == 0) goto L20;
        if (r8.vG() == 3) goto L20;
        if (r8.vG() != 7) goto L34;
        goto L20
    }

    protected void pvs(com.bytedance.sdk.component.adexpress.icD.Ju.pvs r1) {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void pvs(CharSequence r1, int r2, int r3, boolean r4) {
        icD(Integer.parseInt(String.valueOf(r1)), r2);
    }

    protected void pvs(JSONObject r1) {
    }

    public void pvs(boolean r1) {
    }

    protected boolean pvs(com.bytedance.sdk.component.adexpress.icD.IP r1) {
        return true;
    }

    public void qh() {
        icD r0 = this.OhP;     // Catch: Throwable -> L16
        if (r0 == null) goto L5;
        r0.icD();     // Catch: Throwable -> L16
    L5:
        IP();     // Catch: Throwable -> L16
        removeAllViews();     // Catch: Throwable -> L16
        if (getParent() == null) goto L8;
        ((ViewGroup) getParent()).removeView(this);     // Catch: Throwable -> L16
    L8:
        List<com.bytedance.sdk.component.adexpress.icD.Wyp> r1 = this.BSi;     // Catch: Throwable -> L16
        if (r1 == null) goto L14;
        Iterator<com.bytedance.sdk.component.adexpress.icD.Wyp> r2 = r1.iterator();     // Catch: Throwable -> L16
    L12:
        if (r2.hasNext() == false) goto L14;
        r2.next().pvs();     // Catch: Throwable -> L16
    L14:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.qh);     // Catch: Throwable -> L16
        this.vG = null;     // Catch: Throwable -> L16
        this.Jd = null;     // Catch: Throwable -> L16
        this.Wyp = null;     // Catch: Throwable -> L16
        this.qh = null;     // Catch: Throwable -> L16
        this.NB = null;     // Catch: Throwable -> L16
        this.sUS = null;     // Catch: Throwable -> L16
        this.bNS = null;     // Catch: Throwable -> L16
        this.yiw = null;     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("NativeExpressView", "detach error", th);
    }

    protected void sUS() {
        this.uc = new HashSet();
        this.ea = new ThemeStatusBroadcastReceiver();
        AdSlot r0 = this.Wyp;
        if (r0 == null) goto L16;
        this.gA = r0.getExpressViewAcceptedWidth();
        this.jlb = this.Wyp.getExpressViewAcceptedHeight();
        yiw();
        this.ae = this.Wyp.getCodeId();
        if (TextUtils.equals(this.Mxy, "fullscreen_interstitial_ad") == false) goto L9;
        int r1 = com.bytedance.sdk.openadsdk.core.mnm.Jd().zM(this.ae);
    L7:
        this.ny = r1;
        goto L16
    L9:
        if (TextUtils.equals(this.Mxy, "rewarded_video") == false) goto L12;
        r1 = com.bytedance.sdk.openadsdk.core.mnm.Jd().Wyp(this.ae);
        goto L7
    L12:
        if (TextUtils.equals(this.Mxy, "open_ad") == false) goto L16;
        int r2 = com.bytedance.sdk.openadsdk.core.mnm.Jd().OT(this.ae);
        this.ny = r2;
        if (r2 >= 0) goto L16;
        r1 = 5;
    L16:
        setBackgroundColor(0);
        if (this.qh.Mnp() == false) goto L20;
        this.OhP = new icD(this.so, this, this.qh, this.Mxy);
        return;
    L20:
        mnm();
        this.BSi = new ArrayList();
        vA();
        com.bytedance.sdk.component.adexpress.icD.mnm r3 = this.cnN;
        if (r3 == null) goto L23;
        this.ZsW = (vA) r3.icD();
    L23:
        CvL r4 = getJsObject();
        if (r4 == null) goto L27;
        r4.sUS(this.Mxy);
        return;
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.icD.vG r2) {
        this.bNS = r2;
        com.bytedance.sdk.component.adexpress.icD.sUS r0 = this.OyE;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void setBannerClickClosedListener(com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs r1) {
        this.sP = r1;
    }

    public void setClickCreativeListener(sUS r1) {
        this.sUS = r1;
        if (r1 == null) goto L6;
        r1.pvs(this);
        return;
    }

    public void setClickListener(yiw r1) {
        this.yiw = r1;
    }

    public void setClosedListenerKey(String r2) {
        this.cRf = r2;
        icD r0 = this.OhP;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void setDislike(com.bytedance.sdk.openadsdk.dislike.icD r3) {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if (r0 != null) goto L5;
    L9:
        icD r1 = this.OhP;
        if (r1 == null) goto L12;
        r1.pvs(r3);
    L12:
        this.vG = r3;
        return;
    L5:
        if ((r0 instanceof IP) == false) goto L9;
        BackupView r2 = (BackupView) r0.NB();
        if (r2 == null) goto L9;
        r2.setDislikeInner(r3);
        goto L9
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener r2) {
        this.NB = r2;
        icD r0 = this.OhP;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.icD r2) {
        if (this.ZsW != null) goto L5;
        return;
    L5:
        if (getJsObject() == null) goto L9;
        getJsObject().pvs(r2);
        return;
    }

    public void setOuterDislike(TTDislikeDialogAbstract r3) {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if (r0 != null) goto L5;
    L9:
        icD r1 = this.OhP;
        if (r1 == null) goto L12;
        r1.pvs(r3);
    L12:
        this.Jd = r3;
        return;
    L5:
        if ((r0 instanceof IP) == false) goto L9;
        BackupView r2 = (BackupView) r0.NB();
        if (r2 == null) goto L9;
        r2.setDislikeOuter(r3);
        goto L9
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void setSoundMute(boolean r3) {
        this.OT = r3;
        com.bytedance.sdk.component.adexpress.icD.icD r0 = this.CvL;
        if (r0 != null) goto L5;
    L7:
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r1 = this.Gp;
        if ((r1 instanceof com.bytedance.sdk.openadsdk.core.ugen.vG.vG) == true) goto L10;
        return;
    L10:
        if (r1.vG() != 7) goto L14;
        ((com.bytedance.sdk.openadsdk.core.ugen.vG.vG) this.Gp).setSoundMute(r3);
        return;
    L14:
        return;
    L5:
        if (r0.icD() == null) goto L7;
        this.CvL.icD().setSoundMute(r3);
        goto L7
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void setTimeUpdate(int r1) {
    }

    public void setVastVideoHelper(VastBannerBackupView r1) {
        this.Ye = r1;
    }

    public void so() {
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if ((r0 instanceof vA) == false) goto L7;
        if (r0 != null) goto L6;
        return;
    L6:
        ((vA) r0).so();
    L7:
        cR r1 = this.qh;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.ig() != null) goto L12;
        return;
    L12:
        if (this.qh.ig().pvs() == null) goto L17;
        this.qh.ig().pvs().pvs(0);
        return;
    }

    public long vG() {
        return 0;
    }

    protected com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs vG(int r2) {
        return new com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(r2);
    }
}
