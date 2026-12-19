package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class yiw implements Handler.Callback, com.bytedance.sdk.openadsdk.Mxy.yiw {
    private static final com.bytedance.sdk.openadsdk.kj.yiw.pvs Mxy = null;
    private final pvs IP;
    long Jd;
    private final String Ju;
    int NB;
    private boolean OT;
    private volatile boolean Wyp;
    private boolean ZhG;
    private final Handler bNS;
    private PlayableLoadingView cR;
    private final com.bytedance.sdk.openadsdk.Mxy.Jd dX;
    private boolean dyT;
    boolean icD;

    @NonNull
    private final cR kj;
    private bNS mnm;
    private volatile boolean ny;
    protected final AtomicBoolean pvs;
    private final Activity qh;
    private com.bytedance.sdk.openadsdk.kj.so rCZ;
    int sUS;
    private boolean so;
    private HomeWatcherReceiver uc;
    private int vA;
    boolean vG;
    int yiw;
    private boolean zM;

    static {
        Mxy = new AnonymousClass1();
    }

    public yiw(pvs r5) {
        this.pvs = new AtomicBoolean(false);
        this.bNS = new Handler(this);
        this.icD = false;
        this.vG = false;
        this.Jd = 0;
        this.NB = 0;
        this.sUS = 0;
        this.yiw = 0;
        this.vA = 1;
        this.zM = true;
        this.dX = new AnonymousClass8(this);
        this.IP = r5;
        this.qh = r5.od;
        this.Ju = r5.NB;
        this.kj = r5.icD;
    }

    static /* synthetic */ cR Jd(yiw r0) {
        return r0.kj;
    }

    static /* synthetic */ String NB(yiw r0) {
        return r0.Ju;
    }

    private void OT() {
        this.cR = (PlayableLoadingView) this.IP.qD.findViewById(com.bytedance.sdk.openadsdk.utils.kj.OBt);
    }

    private String ZhG() {
        String r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().CvL();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return r0;
    L5:
        if (this.kj.Ca() == null) goto L20;
        String r1 = this.kj.Ca().icD();
        double r2 = this.kj.Ca().Jd();
        int r4 = this.kj.Ca().NB();
        if (this.kj.ea() != null) goto L10;
    L12:
        String r5 = "";
    L13:
        String r6 = this.kj.neB();
        String r7 = this.kj.Ca().vG();
        String r8 = this.kj.Ca().pvs();
        String r9 = this.kj.Ca().icD();
        String r10 = this.kj.qd();
        StringBuilder r11 = new StringBuilder();
        r11.append("appname=");
        r11.append(URLEncoder.encode(r1));
        r11.append("&stars=");
        r11.append(r2);
        r11.append("&comments=");
        r11.append(r4);
        r11.append("&icon=");
        r11.append(URLEncoder.encode(r5));
        r11.append("&downloading=true&id=");
        r11.append(URLEncoder.encode(r6));
        r11.append("&packageName=");
        r11.append(URLEncoder.encode(r7));
        r11.append("&downloadUrl=");
        r11.append(URLEncoder.encode(r8));
        r11.append("&name=");
        r11.append(URLEncoder.encode(r9));
        r11.append("&orientation=");
        if (this.vA != 1) goto L16;
        String r3 = "portrait";
    L17:
        r11.append(r3);
        r11.append("&apptitle=");
        r11.append(URLEncoder.encode(r10));
        return r0 + "?" + r11;
    L16:
        r3 = "landscape";
        goto L17
    L10:
        if (TextUtils.isEmpty(this.kj.ea().pvs()) == true) goto L12;
        r5 = this.kj.ea().pvs();
        goto L13
    L20:
        return r0;
    }

    static /* synthetic */ Handler icD(yiw r0) {
        return r0.bNS;
    }

    private boolean ny() {
        if (this.cR != null) goto L6;
        return false;
    L6:
        if (this.kj.SLG() == true) goto L8;
    L11:
        this.cR.pvs();
        return false;
    L8:
        if (rCZ.qh(this.kj) == false) goto L11;
        this.cR.icD();
        return true;
    }

    public static Message pvs(int r2, int r3) {
        Message r0 = Message.obtain();
        r0.what = 800;
        r0.arg1 = r2;
        if (r2 != 3) goto L5;
        r0.arg2 = r3;
    L5:
        return r0;
    }

    static /* synthetic */ PlayableLoadingView pvs(yiw r0) {
        return r0.cR;
    }

    private void pvs(Context r3) {
        this.uc.pvs(null);     // Catch: Throwable -> L4
        r3.getApplicationContext().unregisterReceiver(this.uc);     // Catch: Throwable -> L4
        return;
    }

    static /* synthetic */ boolean pvs(yiw r0, boolean r1) {
        r0.zM = r1;
        return r1;
    }

    @NonNull
    private static com.bytedance.sdk.openadsdk.kj.Jd rCZ() {
        String r0 = com.bytedance.sdk.openadsdk.common.pvs.sUS();
        r0.hashCode();
        byte r2 = -1;
        switch(r0.hashCode()) {
            case 1653: goto L22;
            case 1684: goto L18;
            case 1715: goto L14;
            case 1746: goto L10;
            case 3649301: goto L6;
            default: goto L25;
        };
    L25:
        switch(r2) {
            case 0: goto L37;
            case 1: goto L35;
            case 2: goto L33;
            case 3: goto L31;
            case 4: goto L29;
            default: goto L27;
        };
    L27:
        return com.bytedance.sdk.openadsdk.kj.Jd.yiw;
    L29:
        return com.bytedance.sdk.openadsdk.kj.Jd.NB;
    L31:
        return com.bytedance.sdk.openadsdk.kj.Jd.Jd;
    L33:
        return com.bytedance.sdk.openadsdk.kj.Jd.vG;
    L35:
        return com.bytedance.sdk.openadsdk.kj.Jd.icD;
    L37:
        return com.bytedance.sdk.openadsdk.kj.Jd.pvs;
    L6:
        if (r0.equals("wifi") == false) goto L25;
        r2 = 4;
        goto L25
    L10:
        if (r0.equals("5g") == false) goto L25;
        r2 = 3;
        goto L25
    L14:
        if (r0.equals("4g") == false) goto L25;
        r2 = 2;
        goto L25
    L18:
        if (r0.equals("3g") == false) goto L25;
        r2 = 1;
        goto L25
    L22:
        if (r0.equals("2g") == false) goto L25;
        r2 = 0;
        goto L25
    }

    static /* synthetic */ boolean sUS(yiw r0) {
        return r0.zM;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.kj.Jd uc() {
        return rCZ();
    }

    static /* synthetic */ pvs vG(yiw r0) {
        return r0.IP;
    }

    public void IP() {
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;
        if (r0 == null) goto L5;
        r0.icD(false);
    L5:
        this.bNS.removeMessages(900);
    }

    public int Jd(int r3) {
        return this.yiw - (this.sUS - r3);
    }

    public void Jd(boolean r2) {
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;
        if (r0 == null) goto L6;
        r0.icD(r2);
        return;
    }

    public boolean Jd() {
        return this.icD;
    }

    public void Ju() {
        if (this.rCZ != null) goto L5;
        return;
    L5:
        if (Pj.Jd(this.IP.dx.so()) == false) goto L9;
        this.rCZ.icD(true);
        return;
    }

    public void Mxy() {
        if (this.cR.isShown() == false) goto L5;
        return;
    L5:
        PlayableLoadingView r0 = this.cR;
        if (r0 == null) goto L11;
        r0.icD();
        int r1 = 0;
        if (this.IP.dx.so() == null) goto L10;
        r1 = this.IP.dx.so().getProgress();
    L10:
        this.cR.setProgress(r1);
    L11:
        com.bytedance.sdk.openadsdk.kj.so r2 = this.rCZ;
        if (r2 == null) goto L15;
        r2.ae();
        return;
    }

    public void NB() {
        if (this.dyT == false) goto L5;
        return;
    L5:
        this.dyT = true;
        vG(false);
        pvs(this.qh.getApplicationContext());
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;
        if (r0 == null) goto L8;
        r0.cRf();
    L8:
        this.bNS.removeCallbacksAndMessages(null);
        DeviceUtils.AudioInfoReceiver.icD(this);
    }

    public void NB(int r1) {
        this.NB = r1 - 1;
    }

    public void NB(boolean r2) {
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public boolean Wyp() {
        return this.Wyp;
    }

    public void bNS() {
        this.bNS.removeMessages(900);
        this.bNS.removeMessages(600);
    }

    public boolean cR() {
        return this.ZhG;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r10) {
        int r0 = r10.what;
        if (r0 != 900) goto L35;
        if (this.Wyp == true) goto L7;
    L33:
        return true;
    L7:
        if (rCZ.qh(this.IP.icD) == false) goto L33;
        int r11 = r10.arg1;
        if (r11 <= 0) goto L22;
        this.IP.cRf.Jd(true);
        int r3 = this.IP.dyT.Jd(r11);
        if (r3 != r11) goto L14;
        this.IP.cRf.pvs(String.valueOf(r11), null);
    L20:
        Message r1 = Message.obtain();
        r1.what = 900;
        r1.arg1 = r11 - 1;
        this.bNS.sendMessageDelayed(r1, 1000);
        this.IP.dyT.NB(r11);
    L32:
        this.IP.OhP.IP();
    L64:
        return true;
    L14:
        if (r3 <= 0) goto L17;
        this.IP.cRf.pvs(String.valueOf(r11), String.format(uc.pvs(this.IP.od.getApplicationContext(), "tt_skip_ad_time_text"), new Object[]{Integer.valueOf(r3)}));
        goto L20
    L17:
        if (vA() == false) goto L19;
        this.IP.zM.set(true);
        this.IP.Zm.mnm();
        goto L20
    L19:
        this.IP.cRf.pvs(String.valueOf(r11), uc.pvs(this.IP.od.getApplicationContext(), "tt_txt_skip"));
        this.IP.cRf.NB(true);
        goto L20
    L22:
        if (rCZ.vG(this.kj) == true) goto L24;
    L28:
        this.IP.cRf.Jd(false);
        this.IP.zM.set(true);
        this.IP.Zm.mnm();
    L30:
        if (this.so == true) goto L32;
        this.ZhG = true;
        goto L32
    L24:
        if (rCZ.mnm(this.kj) == true) goto L26;
    L27:
        this.IP.cRf.vG();
        this.IP.cRf.NB(true);
        goto L30
    L26:
        if (this.IP.dyT.vA() == true) goto L28;
    L35:
        if (r0 != 800) goto L64;
        PlayableLoadingView r2 = this.cR;
        if (r2 != null) goto L39;
    L43:
        JSONObject r6 = new JSONObject();
        long r4 = 0;
        r6.put("remove_loading_page_type", r10.arg1);     // Catch: JSONException -> L59
        int r12 = r10.arg2;     // Catch: JSONException -> L59
        if (r12 == 0) goto L47;
        r6.put("remove_loading_page_reason", r12);     // Catch: JSONException -> L59
    L47:
        String r13 = rCZ.NB(this.kj);     // Catch: JSONException -> L59
        pvs r5 = this.IP;     // Catch: JSONException -> L59
        if (r5 == null) goto L54;
        bNS r7 = r5.dx;     // Catch: JSONException -> L59
        if (r7 == null) goto L54;
        String r8 = r7.OT();     // Catch: JSONException -> L59
        if (TextUtils.isEmpty(r8) == true) goto L54;
        r13 = r8;
    L54:
        r6.put("playable_url", r13);     // Catch: JSONException -> L59
        PlayableLoadingView r14 = this.cR;     // Catch: JSONException -> L59
        if (r14 == null) goto L57;
        r4 = r14.getDisplayDuration();     // Catch: JSONException -> L59
    L57:
        r6.put("duration", r4);     // Catch: JSONException -> L59
    L61:
        pvs r15 = this.IP;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r15.icD, r15.NB, "remove_loading_page", r6, r4);
        this.bNS.removeMessages(800);
        if (this.qh.isFinishing() == true) goto L64;
        this.IP.dyT.so();
    L59:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFPM", "handleMessage json error", e);
        goto L61
    L39:
        if (r2.isShown() == true) goto L41;
    L42:
        return true;
    L41:
        if (this.cR.vG() == false) goto L43;
        goto L42
    }

    public void icD() {
        if (this.pvs.getAndSet(true) == false) goto L5;
        return;
    L5:
        this.mnm.jlb();
        if (rCZ.vG(this.kj) == false) goto L9;
        this.mnm.sUS();
        return;
    }

    public void icD(int r3) {
        if (r3 != 5) goto L7;
        this.so = true;
        if (rCZ.mnm(this.kj) == false) goto L7;
        this.bNS.removeMessages(900);
        this.IP.SE.sendEmptyMessage(600);
    L7:
        this.bNS.sendMessage(pvs(r3, 0));
    }

    public void icD(String r2) {
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;
        if (r0 == null) goto L6;
        r0.so(r2);
    L6:
        if (vA() == false) goto L9;
        this.IP.dx.Jd(true);
        this.IP.jlb.pvs(true);
        this.IP.ea = true;
        return;
    }

    public void icD(boolean r5) {
        if (r5 == true) goto L16;
    L10:
        if (r5 == false) goto L20;
        if (TextUtils.isEmpty(this.mnm.OT()) == true) goto L21;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().icD(this.mnm.OT());     // Catch: Throwable -> L15
        return;
    L21:
        return;
    L22:
        return;
    L20:
        return;
    L16:
        if (TextUtils.isEmpty(this.mnm.OT()) == true) goto L10;
        if (this.mnm.uc() == 0) goto L10;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs(this.mnm.OT(), this.mnm.uc(), this.mnm.rCZ());     // Catch: Throwable -> L9
        goto L10
    }

    public int kj() {
        return this.NB;
    }

    public com.bytedance.sdk.openadsdk.Mxy.Jd mnm() {
        return this.dX;
    }

    public void pvs() {
        if (this.OT == false) goto L5;
        return;
    L5:
        this.OT = true;
        pvs r0 = this.IP;
        this.mnm = r0.dx;
        this.vA = r0.cnN;
        OT();
        if (rCZ.icD(this.kj) == false) goto L9;
        DeviceUtils.AudioInfoReceiver.pvs(this);
    L9:
        if (ny() == true) goto L11;
        return;
    L11:
        if (rCZ.qh(this.kj) == true) goto L13;
        return;
    L13:
        if (rCZ.Mxy(this.kj) == false) goto L18;
        Handler r1 = this.bNS;
        r1.sendMessageDelayed(r1.obtainMessage(800, 2, rCZ.pvs(2)), rCZ.Ju(this.kj) * 1000);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.Mxy.yiw
    public void pvs(int r5) {
        if (rCZ.kj(this.IP.icD) == false) goto L8;
        if (this.IP.Wyp.get() == true) goto L8;
        return;
    L8:
        if (rCZ.qh(this.IP.icD) == true) goto L12;
        if (rCZ.kj(this.IP.icD) == true) goto L12;
        return;
    L12:
        if (this.IP.jlb.icD() == false) goto L19;
        pvs r0 = this.IP;
        boolean r3 = r0.ea;
        r0.jlb.pvs();
        if (r5 != 0) goto L17;
        this.IP.cRf.icD(true);
        this.IP.ny.icD(true);
        return;
    L17:
        this.IP.cRf.icD(false);
        this.IP.ny.icD(false);
        return;
    L19:
        this.IP.jlb.pvs(-1);
        pvs r1 = this.IP;
        boolean r4 = r1.ea;
        r1.jlb.pvs();
        pvs r2 = this.IP;
        if (r2.ZsW == false) goto L27;
        if (r5 != 0) goto L24;
        r2.ea = true;
        r2.cRf.icD(true);
        this.IP.ny.icD(true);
        return;
    L24:
        r2.ea = false;
        r2.cRf.icD(false);
        this.IP.ny.icD(false);
        return;
    }

    public void pvs(int r1, cR r2, boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.sUS = r2.AEt();
        this.yiw = com.bytedance.sdk.openadsdk.core.mnm.Jd().pvs(String.valueOf(r1), r3);
    }

    public void pvs(int r2, String r3, String r4) {
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;     // Catch: Exception -> L6
        if (r0 == null) goto L9;
        r0.pvs(r2, r3, r4);     // Catch: Exception -> L6
        return;
    L9:
        return;
    }

    public void pvs(long r3) {
        Message r0 = Message.obtain();
        r0.what = 900;
        r0.arg1 = kj();
        this.bNS.sendMessageDelayed(r0, r3);
    }

    public void pvs(DownloadListener r11) {
        SSWebView r0 = this.mnm.Mxy();
        if (r0 != null) goto L5;
        return;
    L5:
        String r1 = ZhG();
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return;
    L8:
        final Activity r5 = this.qh;
        final CvL r6 = this.mnm.qh();
        final String r7 = this.kj.neB();
        final com.bytedance.sdk.openadsdk.icD.qh r8 = null;
        final boolean r9 = false;
        r0.setWebViewClient(new AnonymousClass6(this, r5, r6, r7, r8, r9));
        r0.a_(r1);
        r0.setDisplayZoomControls(false);
        r0.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.pvs.Jd(this.mnm.qh(), this.mnm.kj()));
        r0.setDownloadListener(r11);
    }

    public void pvs(final com.bytedance.sdk.openadsdk.Mxy.NB r7, boolean r8) {
        if (rCZ.icD(this.kj) == true) goto L5;
        return;
    L5:
        if (this.IP.yWX == true) goto L8;
        return;
    L8:
        if (com.bytedance.sdk.openadsdk.core.so.icD().vA() == false) goto L10;
        com.bytedance.sdk.openadsdk.kj.yiw.pvs(Mxy);
    L10:
        com.bytedance.sdk.openadsdk.kj.pvs r1 = new AnonymousClass2(this, r7);
        com.bytedance.sdk.openadsdk.kj.vG r9 = new AnonymousClass3(this);
        JSONObject r2 = new JSONObject();
        r2.put("cid", this.kj.neB());     // Catch: Throwable -> L14 Exception -> L19
        r2.put("log_extra", this.kj.HWd());     // Catch: Throwable -> L14 Exception -> L19
        com.bytedance.sdk.openadsdk.kj.so r10 = com.bytedance.sdk.openadsdk.kj.so.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), this.IP.dx.so().getWebView(), r9, r1).sUS(this.IP.dx.OT()).NB(com.bytedance.sdk.openadsdk.common.pvs.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs())).pvs(com.bytedance.sdk.openadsdk.common.pvs.pvs()).vG(r2).pvs("sdkEdition", com.bytedance.sdk.openadsdk.common.pvs.vG()).icD(com.bytedance.sdk.openadsdk.common.pvs.NB()).Jd(com.bytedance.sdk.openadsdk.common.pvs.Jd()).vG(false).pvs(r8).pvs(rCZ.Ju(this.kj)).icD(rCZ.Ju(this.kj)).Jd(rCZ.qh(this.kj));     // Catch: Throwable -> L14 Exception -> L19
        this.rCZ = r10;     // Catch: Throwable -> L14 Exception -> L19
        if (r10 != null) goto L24;
        com.bytedance.sdk.openadsdk.Wyp.icD r11 = new AnonymousClass4(this);
    L22:
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("PlayablePlugin_init", false, r11);
    L24:
        if (this.rCZ != null) goto L26;
    L28:
        com.bytedance.sdk.openadsdk.kj.so r12 = this.rCZ;
        if (r12 == null) goto L60;
        Set<String> r13 = r12.qh();
        final WeakReference r14 = new WeakReference(this.rCZ);
        Iterator<String> r15 = r13.iterator();
    L32:
        if (r15.hasNext() == false) goto L62;
        String r0 = r15.next();
        if ("subscribe_app_ad".equals(r0) == true) goto L32;
        if ("adInfo".equals(r0) == true) goto L32;
        if ("webview_time_track".equals(r0) == true) goto L32;
        if ("download_app_ad".equals(r0) == true) goto L32;
        vA r3 = this.IP.dx.Wyp().pvs();
        if (r3 == null) goto L32;
        r3.pvs(r0, new AnonymousClass5(this, r14));
        goto L32
    L62:
        return;
    L60:
        return;
    L26:
        if (TextUtils.isEmpty(rCZ.Jd(this.kj)) == true) goto L28;
        this.rCZ.vG(rCZ.Jd(this.kj));
        goto L28
    L14:
        th = move-exception;
        if (this.rCZ != null) goto L18;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("PlayablePlugin_init", false, new AnonymousClass4(this));
    L18:
        throw th;
    L20:
        if (this.rCZ != null) goto L24;
        r11 = new AnonymousClass4(this);
        goto L22
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void pvs(com.bytedance.sdk.openadsdk.core.icD.NB r2) {
        PlayableLoadingView r0 = this.cR;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getPlayView() != null) goto L7;
        return;
    L7:
        if (rCZ.qh(this.kj) == false) goto L9;
    L10:
        this.cR.getPlayView().setOnClickListener(r2);
        this.cR.getPlayView().setOnTouchListener(r2);
        return;
    L9:
        if (rCZ.mnm(this.kj) == true) goto L10;
    }

    public void pvs(String r6) {
        if (this.vG == true) goto L5;
        return;
    L5:
        JSONObject r0 = new JSONObject();
        r0.put("duration", System.currentTimeMillis() - this.Jd);     // Catch: JSONException -> L8
    L10:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.kj, this.Ju, r6, r0);
        if ("return_foreground".equals(r6) == false) goto L16;
        this.vG = false;
        return;
    L16:
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFPM", "sendPlayableEvent error", e);
        goto L10
    }

    public void pvs(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("duration", System.currentTimeMillis() - this.Jd);     // Catch: JSONException -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFPM", "endShow json error", e);
    }

    public void pvs(boolean r2) {
        if (r2 == false) goto L5;
        this.mnm.so().setDomStorageEnabled(true);
        return;
    }

    public void pvs(boolean r2, String r3, int r4) {
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;     // Catch: Exception -> L6
        if (r0 == null) goto L9;
        r0.pvs(r2, r3, r4);     // Catch: Exception -> L6
        return;
    L9:
        return;
    }

    public int qh() {
        return this.sUS;
    }

    public void sUS() {
        HomeWatcherReceiver r0 = new HomeWatcherReceiver();     // Catch: Throwable -> L4
        this.uc = r0;     // Catch: Throwable -> L4
        r0.pvs(new AnonymousClass7(this));     // Catch: Throwable -> L4
        IntentFilter r1 = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");     // Catch: Throwable -> L4
        this.qh.getApplicationContext().registerReceiver(this.uc, r1);     // Catch: Throwable -> L4
        return;
    }

    public void sUS(int r1) {
        this.NB = r1;
    }

    public void sUS(boolean r6) {
        if (r6 == true) goto L4;
        return;
    L4:
        if (this.IP.dyT.vA() == true) goto L24;
        boolean r7 = rCZ.qh(this.kj);
        if (r7 == false) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == true) goto L15;
    L19:
        if (r7 == false) goto L23;
        this.IP.dyT.icD();
        this.IP.dx.icD(true);
        this.IP.dx.vG(true);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(System.currentTimeMillis(), this.IP.icD, this.Ju, "py_loading_success");
        return;
    L23:
        return;
    L15:
        if (this.kj.SLG() == false) goto L19;
        if (rCZ.Mxy(this.kj) == true) goto L19;
        Handler r3 = this.bNS;
        r3.sendMessageDelayed(r3.obtainMessage(800, 0, 0), 1000);
        goto L19
    L9:
        if (rCZ.mnm(this.kj) == true) goto L12;
        r2 = false;
        goto L13
    }

    public void so() {
        if (rCZ.vG(this.kj) == true) goto L10;
        if (this.cR.isShown() == false) goto L10;
        com.bytedance.sdk.openadsdk.utils.qh r0 = this.IP.Ye;
        if (r0 == null) goto L10;
        r0.pvs(qh() * 1000);
    L10:
        if (rCZ.kj(this.kj) == true) goto L12;
    L14:
        PlayableLoadingView r1 = this.cR;
        if (r1 == null) goto L18;
        r1.pvs();
    L18:
        if (this.pvs.getAndSet(true) == false) goto L21;
        return;
    L21:
        if (rCZ.icD(this.kj) == true) goto L23;
        return;
    L23:
        if (rCZ.mnm(this.kj) == false) goto L47;
        bNS r2 = this.IP.dx;
        if (r2 != null) goto L27;
        return;
    L27:
        if (r2.Pj() == false) goto L29;
        return;
    L29:
        if (rCZ.qh(this.IP.icD) == false) goto L31;
        pvs r3 = this.IP;
        int r4 = r3.sUS;
        cR r5 = r3.icD;
        pvs(r4, r5, r5.FJ());
        yiw();
        this.IP.OhP.qh();
    L31:
        this.IP.sP.pvs(false);
        this.IP.dx.dx();
        this.ny = true;
        this.IP.cRf.vG(false);
        this.IP.jlb.pvs(true);
        this.IP.ea = true;
        JSONObject r6 = new JSONObject();
        r6.put("playable_event", "PL_sdk_page_show");     // Catch: JSONException -> L37
        r6.put("playable_ts", System.currentTimeMillis());     // Catch: JSONException -> L37
        String r7 = rCZ.NB(this.kj);     // Catch: JSONException -> L37
        String r8 = this.IP.dx.OT();     // Catch: JSONException -> L37
        if (TextUtils.isEmpty(r8) == true) goto L35;
        r7 = r8;
    L35:
        r6.put("playable_url", r7);     // Catch: JSONException -> L37
        r6.put("playable_sdk_version", "6.6.0");     // Catch: JSONException -> L37
        r6.put("playable_network_type", rCZ());     // Catch: JSONException -> L37
        r6.put("render_type", 2);     // Catch: JSONException -> L37
    L38:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.kj, this.Ju, "playable_track", r6);
        if (rCZ.kj(this.kj) == false) goto L50;
        this.bNS.removeMessages(900);
        this.IP.cRf.Jd(false);
        dyT r9 = this.IP.SE;
        if (r9 == null) goto L51;
        r9.removeMessages(1);
        this.IP.SE.sendEmptyMessageDelayed(600, 1000);
        return;
    L51:
        return;
    L50:
        return;
    L47:
        return;
    L12:
        if (this.cR.isShown() == false) goto L14;
        pvs r10 = this.IP;
        r10.sP.pvs(r10.Zm);
        goto L14
    }

    public boolean vA() {
        return this.ny;
    }

    public void vG() {
        this.icD = true;
    }

    public void vG(int r2) {
        PlayableLoadingView r0 = this.cR;
        if (r0 == null) goto L6;
        r0.setProgress(r2);
        return;
    }

    public void vG(String r2) {
        com.bytedance.sdk.openadsdk.kj.so r0 = this.rCZ;
        if (r0 == null) goto L6;
        r0.yiw(r2);
        return;
    }

    public void vG(boolean r2) {
        this.Wyp = r2;
        if (r2 == true) goto L6;
        this.bNS.removeMessages(900);
        return;
    }

    public void yiw() {
        if (this.Jd <= 0) goto L5;
        return;
    L5:
        this.Jd = System.currentTimeMillis();
        Handler r0 = this.bNS;
        r0.sendMessage(r0.obtainMessage(900, qh(), 0));
        vG(true);
    }

    public boolean zM() {
        PlayableLoadingView r0 = this.cR;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isShown() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
