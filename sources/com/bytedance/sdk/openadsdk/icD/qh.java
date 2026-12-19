package com.bytedance.sdk.openadsdk.icD;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.widget.PangleWebView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qh {
    private static final int[] icD = null;
    private final AtomicInteger CvL;
    private WebView Gp;
    private final Context IP;
    private long Jd;
    private String Ju;
    private final AtomicBoolean Mxy;
    private int NB;
    private long OT;
    private volatile long OhP;
    private volatile long Pj;
    private volatile long SE;
    private int Wyp;
    private long ZhG;
    private boolean ae;
    private com.bytedance.sdk.openadsdk.core.widget.pvs.sUS bNS;
    private final cR cR;
    private final AtomicInteger cRf;
    private final boolean dX;
    private Wyp dx;
    private boolean dyT;
    private long ea;
    private com.bytedance.sdk.openadsdk.icD.vG.NB gA;
    private final AtomicBoolean gSd;
    private volatile long jhZ;
    private boolean jlb;
    private String kj;
    private boolean mnm;
    private long ny;
    private int od;
    public com.bytedance.sdk.openadsdk.core.widget.pvs.sUS.pvs pvs;
    private volatile int qD;
    private boolean qh;
    private long rCZ;
    private final AtomicInteger sP;
    private final AtomicBoolean sUS;
    private final AtomicBoolean so;
    private String sq;
    private long uc;
    private so vA;
    private int vG;
    private final AtomicBoolean yWX;
    private final AtomicBoolean yiw;
    private String zM;

    private class pvs {
        final /* synthetic */ qh pvs;

        private pvs(qh r1) {
            this.pvs = r1;
        }

        /* synthetic */ pvs(qh r1, AnonymousClass1 r2) {
            this(r1);
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String r3) {
            int r0 = 0;
            int r4 = Float.valueOf(r3).intValue();     // Catch: Throwable -> L12
            if (r4 <= 100) goto L7;
            r0 = 100;
            goto L10
        L7:
            if (r4 < 0) goto L10;
            r0 = r4;
        L10:
            qh.icD(this.pvs).set(r0);
        }
    }

    static {
        icD = new int[]{10, 30, 50, 75, 100};
    }

    public qh(cR r8, WebView r9) {
        this.Jd = -1;
        this.NB = 1;
        this.sUS = new AtomicBoolean(false);
        this.yiw = new AtomicBoolean(false);
        this.so = new AtomicBoolean(false);
        this.Mxy = new AtomicBoolean(false);
        this.Wyp = -1;
        this.zM = "landingpage";
        this.uc = 0;
        this.rCZ = 0;
        this.OT = 0;
        this.ny = 0;
        this.ZhG = 0;
        this.dyT = false;
        this.dX = false;
        this.CvL = new AtomicInteger(0);
        this.ae = false;
        this.jlb = false;
        this.Pj = 0;
        this.cRf = new AtomicInteger(0);
        this.sP = new AtomicInteger(0);
        this.gSd = new AtomicBoolean(false);
        this.qD = 0;
        this.od = -1;
        this.yWX = new AtomicBoolean(false);
        Context r2 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        this.IP = r2;
        this.cR = r8;
        this.Gp = r9;
        if (r8 != null) goto L5;
    L7:
        if (r9 != null) goto L9;
        return;
    L9:
        if (r8 == null) goto L16;
        if (r8.SE() == false) goto L16;
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().mRq() == false) goto L16;
        this.vA = new so(r8, r9);
    L16:
        if ((r9 instanceof PangleWebView) == false) goto L18;
        long r3 = ((PangleWebView) this.Gp).pvs;
    L19:
        this.ea = r3;
        this.Gp.addJavascriptInterface(new pvs(this, null), "JS_LANDING_PAGE_LOG_OBJ");     // Catch: Exception -> L22
    L24:
        if (r8 != null) goto L26;
        return;
    L26:
        if (r8.Je() == null) goto L32;
        this.Jd = r8.Je().optLong("page_id", -1);
        return;
    L32:
        return;
    L22:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("LandingPageLog", "addJavascriptInterface exception", e);
        goto L24
    L18:
        r3 = System.currentTimeMillis();
        goto L19
    L5:
        if (r8.SE() == false) goto L7;
        com.bytedance.sdk.openadsdk.core.widget.pvs.sUS r4 = new com.bytedance.sdk.openadsdk.core.widget.pvs.sUS(this.Gp, r8, r2);
        this.bNS = r4;
        this.pvs = r4.vG();
        goto L7
    }

    public qh(cR r1, WebView r2, Wyp r3, int r4) {
        this(r1, r2);
        this.dx = r3;
        this.od = r4;
    }

    private boolean Mxy() {
        if (this.jlb == false) goto L10;
        cR r0 = this.cR;
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.XPz() == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    private int Wyp() {
        WebView r0 = this.Gp;
        if (r0 != null) goto L12;
    L10:
        return 0;
    L12:
        WebBackForwardList r1 = r0.copyBackForwardList();     // Catch: Throwable -> L11
        if (r1 == null) goto L10;
        if (r1.getCurrentIndex() != 0) goto L10;
        return 1;
    }

    static /* synthetic */ AtomicInteger icD(qh r0) {
        return r0.CvL;
    }

    static /* synthetic */ cR pvs(qh r0) {
        return r0.cR;
    }

    private void pvs(int r9, String r10) {
    L22:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
        return;
    L4:
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.yiw.icD) == false) goto L6;
        return;
    L6:
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L22
        StringBuilder r2 = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.yiw.icD);     // Catch: Throwable -> L22
        r1.putOpt("cid", pvs().neB());     // Catch: Throwable -> L22
        r1.putOpt("ad_id", pvs().neB());     // Catch: Throwable -> L22
        r1.put("log_extra", pvs().HWd());     // Catch: Throwable -> L22
        jlb.pvs(r2, "\"/** adInfo **/\"", r1.toString());     // Catch: Throwable -> L22
        jlb.pvs(r2, "\"/** first_page **/\"", String.valueOf(r9));     // Catch: Throwable -> L22
        String r3 = "0";
        if (this.Jd == (-1)) goto L10;
        String r4 = "1";
    L11:
        jlb.pvs(r2, "\"/** ix_to_externalurl **/\"", r4);     // Catch: Throwable -> L22
        if (this.od != 2) goto L14;
        r3 = "2";
    L14:
        jlb.pvs(r2, "\"/** preload_status **/\"", r3);     // Catch: Throwable -> L22
        jlb.pvs(r2, "\"/** scene_state **/\"", r10);     // Catch: Throwable -> L22
        jlb.pvs(r2, "\"/** web_init_time **/\"", String.valueOf(this.ea));     // Catch: Throwable -> L22
        jlb.pvs(r2, "\"/** channel_name **/\"", "\"" + pvs().tQ() + "\"");     // Catch: Throwable -> L22
        jlb.pvs(r2, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");     // Catch: Throwable -> L22
        jlb.pvs(r2, "\"/** web_url **/\"", "\"" + pvs().CjQ() + "\"");     // Catch: Throwable -> L22
        String r11 = r2.toString();     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r11) == true) goto L27;
        final String r12 = vG(r11);     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r12) == false) goto L19;
        return;
    L19:
        if (this.Gp == null) goto L29;
        ae.pvs(new AnonymousClass3(this, r12));     // Catch: Throwable -> L22
        return;
    L29:
        return;
    L27:
        return;
    L10:
        r4 = "0";
        goto L11
    }

    static /* synthetic */ void pvs(qh r0, int r1, String r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(String r6, String r7, long r8) {
        if (this.so.compareAndSet(false, true) == false) goto L22;
        JSONObject r0 = new JSONObject();
        if (r6.length() <= 200) goto L16;
        int r2 = r6.indexOf(38, CrashConfig.DEFAULT_MAX_NO_OF_LINES);     // Catch: Throwable -> L19
        int r4 = 300;
        if (r2 == (-1)) goto L10;
        if (r2 > 300) goto L10;
    L11:
        if (r2 == (-1)) goto L15;
        if (r2 > 300) goto L15;
        r4 = r2;
    L15:
        r6 = r6.substring(0, r4);     // Catch: Throwable -> L19
    L10:
        r2 = r6.indexOf(63);     // Catch: Throwable -> L19
    L16:
        r0.put(RemoteMessageConst.Notification.URL, r6);     // Catch: Throwable -> L19
        r0.put("type", r7);     // Catch: Throwable -> L19
    L17:
        pvs("load_finish_progress", r0, r8);
        return;
    }

    private void pvs(String r3, JSONObject r4) {
        pvs(r3, r4, -1);
    }

    private void pvs(String r8, final JSONObject r9, final long r10) {
        if (this.ae == true) goto L6;
        return;
    L6:
        if (this.cR != null) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r8) == true) goto L13;
        vG.pvs(System.currentTimeMillis(), this.cR, this.zM, r8, new AnonymousClass1(this, r9, r10));
        return;
    }

    private void pvs(boolean r3, final String r4) {
        if (r3 == true) goto L4;
        return;
    L4:
        final int r5 = Wyp();
        final String r1 = "sendPrefLog";
        vG.pvs(new AnonymousClass2(this, r1, r4, r5));
    }

    private boolean pvs(com.bytedance.sdk.openadsdk.core.settings.yiw r4, String r5) {
        r5.hashCode();
        byte r2 = -1;
        switch(r5.hashCode()) {
            case 48: goto L14;
            case 49: goto L10;
            case 50: goto L6;
            default: goto L17;
        };
    L17:
        switch(r2) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            default: goto L18;
        };
    L18:
        return false;
    L20:
        return r4.sUS;
    L22:
        return r4.NB;
    L24:
        return r4.Jd;
    L6:
        if (r5.equals("2") == false) goto L17;
        r2 = 2;
        goto L17
    L10:
        if (r5.equals("1") == false) goto L17;
        r2 = 1;
        goto L17
    L14:
        if (r5.equals("0") == false) goto L17;
        r2 = 0;
        goto L17
    }

    static /* synthetic */ boolean pvs(qh r0, com.bytedance.sdk.openadsdk.core.settings.yiw r1, String r2) {
        return r0.pvs(r1, r2);
    }

    static /* synthetic */ WebView vG(qh r0) {
        return r0.Gp;
    }

    private String vG(String r2) {
        return "javascript:".concat(String.valueOf(r2));
    }

    public void Jd() {
        if (Mxy() == false) goto L6;
        this.OhP = SystemClock.elapsedRealtime();
        vG.pvs(this.cR, this.sq);
        return;
    }

    public void NB() {
        if (Mxy() == false) goto L6;
        this.jhZ = SystemClock.elapsedRealtime();
        sUS();
        return;
    }

    public com.bytedance.sdk.openadsdk.icD.vG.NB icD() {
        return this.gA;
    }

    public void icD(int r3) {
        com.bytedance.sdk.openadsdk.core.widget.pvs.sUS r0 = this.bNS;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mnm == false) goto L9;
        r0.pvs(r3);
        return;
    }

    public void icD(WebView r2, String r3, boolean r4) {
        so r0 = this.vA;
        if (r0 == null) goto L7;
        if (r4 == false) goto L8;
        r0.pvs(r2, r3);
        return;
    L8:
        return;
    }

    public void icD(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.sq = r2;
    }

    public void icD(boolean r1) {
        this.jlb = r1;
    }

    public cR pvs() {
        return this.cR;
    }

    public qh pvs(boolean r1) {
        this.ae = r1;
        return this;
    }

    public void pvs(int r1) {
        this.od = r1;
    }

    public void pvs(long r1) {
        this.rCZ = r1;
    }

    public void pvs(MotionEvent r7) {
        com.bytedance.sdk.openadsdk.core.widget.pvs.sUS r0 = this.bNS;
        if (r0 != null) goto L5;
    L7:
        int r8 = r7.getActionMasked();
        if (this.Pj != 0) goto L10;
        return;
    L10:
        if (r8 != 1) goto L12;
    L14:
        this.sP.incrementAndGet();
        if (this.gSd.getAndSet(true) == true) goto L24;
        JSONObject r9 = new JSONObject();
        r9.put(RemoteMessageConst.Notification.URL, this.cR.CjQ());     // Catch: JSONException -> L20
    L18:
        pvs("click_time", r9, Math.max(SystemClock.elapsedRealtime() - this.Pj, 0));
        return;
    L24:
        return;
    L12:
        if (r8 == 3) goto L14;
        return;
    L5:
        if (this.mnm == false) goto L7;
        r0.pvs(r7);
        goto L7
    }

    public void pvs(WebView r11, int r12) {
        if (r11 != null) goto L5;
        return;
    L5:
        if (this.Pj != 0) goto L8;
        this.Pj = SystemClock.elapsedRealtime();
    L8:
        if (this.OT != 0) goto L12;
        if (r12 <= 0) goto L12;
        this.OT = System.currentTimeMillis();
    L16:
        if (this.vG != icD.length) goto L18;
    L38:
        if (r12 != 100) goto L47;
        pvs(r11.getUrl(), "progress", Math.min(this.ny - this.OT, 600000));
        return;
    L47:
        return;
    L18:
        if ("landingpage".equals(this.zM) == false) goto L20;
    L27:
        int r0 = this.vG;
    L28:
        int[] r1 = icD;
        if (r0 >= r1.length) goto L38;
        if (r12 < r1[this.vG]) goto L38;
        int r2 = r0 + 1;
        this.vG = r2;
        JSONObject r3 = new JSONObject();
        r3.put(RemoteMessageConst.Notification.URL, r11.getUrl());     // Catch: Exception -> L41
        long r5 = this.Jd;     // Catch: Exception -> L41
        if (r5 == (-1)) goto L36;
        r3.put("page_id", r5);     // Catch: Exception -> L41
    L36:
        r3.putOpt("render_type", "h5");     // Catch: Exception -> L41
        r3.putOpt("render_type_2", 0);     // Catch: Exception -> L41
        r3.put("pct", r1[r0]);     // Catch: Exception -> L41
    L37:
        pvs("progress_load_finish", r3);
        r0 = r2;
        goto L28
    L20:
        if ("landingpage_endcard".equals(this.zM) == true) goto L27;
        if ("landingpage_split_screen".equals(this.zM) == true) goto L27;
        if ("landingpage_direct".equals(this.zM) == true) goto L27;
        if ("aggregate_page".equals(this.zM) == false) goto L38;
    L12:
        if (this.ny != 0) goto L16;
        if (r12 != 100) goto L16;
        this.ny = System.currentTimeMillis();
        goto L16
    }

    public void pvs(WebView r2, int r3, String r4, String r5, String r6, boolean r7) {
        com.bytedance.sdk.openadsdk.icD.vG.NB r8 = this.gA;
        if (r8 == null) goto L5;
        r8.pvs(null);
    L5:
        if (r6 != null) goto L7;
    L9:
        boolean r9 = false;
    L10:
        if (r9 == false) goto L12;
    L14:
        this.Wyp = r3;
        this.kj = r4;
        this.Ju = r5;
        this.qh = r7;
        return;
    L12:
        if (this.NB == 2) goto L14;
        this.NB = 3;
        goto L14
    L7:
        if (r6.startsWith("image") == false) goto L9;
        r9 = true;
        goto L10
    }

    public void pvs(WebView r2, String r3, Bitmap r4, boolean r5) {
        this.mnm = r5;
        com.bytedance.sdk.openadsdk.core.widget.pvs.sUS r6 = this.bNS;
        if (r6 == null) goto L6;
        if (r5 == false) goto L6;
        r6.icD(r3);
        this.bNS.icD();
    L6:
        so r7 = this.vA;
        if (r7 == null) goto L10;
        if (r5 == false) goto L10;
        r7.pvs(r3);
    L10:
        WebView r8 = this.Gp;
        if (r8 == null) goto L22;
        WebBackForwardList r9 = r8.copyBackForwardList();     // Catch: Exception -> L19
        if (r9 != null) goto L15;
    L17:
        this.qD = r9.getCurrentIndex();     // Catch: Exception -> L19
        goto L22
    L15:
        if (r9.getCurrentIndex() <= this.qD) goto L17;
        this.cRf.incrementAndGet();     // Catch: Exception -> L19
    L19:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("LandingPageLog", "copyBackForwardList exception", e);
    L22:
        if (this.Pj != 0) goto L24;
        this.Pj = SystemClock.elapsedRealtime();
    L24:
        com.bytedance.sdk.openadsdk.icD.vG.NB r10 = this.gA;
        if (r10 == null) goto L28;
        r10.NB();
    L28:
        if (this.sUS.compareAndSet(false, true) == false) goto L40;
        JSONObject r11 = new JSONObject();
        r11.putOpt("render_type", "h5");     // Catch: Exception -> L35
        r11.putOpt("render_type_2", 0);     // Catch: Exception -> L35
        int r12 = this.od;     // Catch: Exception -> L35
        if (r12 < 0) goto L33;
        r11.putOpt("preload_status", Integer.valueOf(r12));     // Catch: Exception -> L35
    L33:
        pvs("load_start", r11);
        return;
    }

    public void pvs(WebView r17, String r18, boolean r19) {
        com.bytedance.sdk.openadsdk.core.widget.pvs.sUS r4 = this.bNS;
        if (r4 == null) goto L6;
        if (r19 == false) goto L6;
        r4.pvs();
    L6:
        com.bytedance.sdk.openadsdk.icD.vG.NB r5 = this.gA;
        if (r5 == null) goto L9;
        r5.sUS();
    L9:
        so r6 = this.vA;
        if (r6 == null) goto L13;
        if (r19 == false) goto L13;
        r6.icD(r18);
    L13:
        boolean r7 = true;
        if (r17 == null) goto L21;
        if (this.dyT == true) goto L21;
        if (this.ae == false) goto L21;
        this.dyT = true;
        com.bytedance.sdk.component.utils.kj.pvs(r17, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
    L21:
        if (this.yiw.compareAndSet(false, true) == true) goto L24;
        return;
    L24:
        if (this.NB == 3) goto L26;
        this.NB = 2;
    L26:
        this.uc = System.currentTimeMillis();
        if (this.NB == 2) goto L30;
        r7 = false;
    L30:
        int r1 = Wyp();
        if (r7 == false) goto L46;
        long r8 = this.ny - this.OT;
        JSONObject r2 = new JSONObject();
        r2.put("error_code", this.Wyp);     // Catch: Exception -> L38
        r2.put("error_msg", this.kj);     // Catch: Exception -> L38
        r2.put("error_url", this.Ju);     // Catch: Exception -> L38
        int r3 = this.od;     // Catch: Exception -> L38
        if (r3 < 0) goto L36;
        r2.put("preload_status", r3);     // Catch: Exception -> L38
    L36:
        r2.put("first_page", r1);     // Catch: Exception -> L38
        r2.putOpt("render_type", "h5");     // Catch: Exception -> L38
        r2.putOpt("render_type_2", 0);     // Catch: Exception -> L38
        r2.put(RemoteMessageConst.Notification.URL, this.cR.CjQ());     // Catch: Exception -> L38
        r2.put("preload_h5_type", this.cR.CL());     // Catch: Exception -> L38
    L39:
        pvs(r19, "0");
        long r9 = Math.min(r8, 600000);
        pvs("load_finish", r2, r9);
        if (Mxy() == false) goto L42;
        this.SE = SystemClock.elapsedRealtime();
        sUS();
        vG.pvs(this.cR, this.sq, this.SE - this.OhP);
    L42:
        pvs(r18, "load_finish", r9);
        Wyp r10 = this.dx;
        if (r10 == null) goto L64;
        r10.pvs(r1);
        return;
    L64:
        return;
    L46:
        JSONObject r11 = new JSONObject();
        r11.put("error_code", this.Wyp);     // Catch: Exception -> L52
        r11.put("error_msg", this.kj);     // Catch: Exception -> L52
        r11.put("error_url", this.Ju);     // Catch: Exception -> L52
        r11.put("first_page", r1);     // Catch: Exception -> L52
        int r12 = this.od;     // Catch: Exception -> L52
        if (r12 < 0) goto L50;
        r11.put("preload_status", r12);     // Catch: Exception -> L52
    L50:
        r11.putOpt("render_type", "h5");     // Catch: Exception -> L52
        r11.putOpt("render_type_2", 0);     // Catch: Exception -> L52
        r11.put(RemoteMessageConst.Notification.URL, this.cR.CjQ());     // Catch: Exception -> L52
        r11.put("preload_h5_type", this.cR.CL());     // Catch: Exception -> L52
    L53:
        pvs(r19, "2");
        pvs("load_fail", r11);
        if (Mxy() == false) goto L57;
        long r13 = SystemClock.elapsedRealtime();
        vG.pvs(this.cR, this.sq, r13 - this.OhP, this.Wyp, this.kj, this.Ju);
    L57:
        if (this.qh == false) goto L65;
        r11.remove("render_type");
        r11.remove("render_type_2");
        pvs("load_fail_main", r11);
        return;
    }

    public void pvs(SSWebView r9) {
        if ("landingpage".equals(this.zM) == false) goto L5;
    L12:
        int r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().cGU();
        if (r0 != 0) goto L16;
        return;
    L16:
        if ((new Random().nextInt(100) + 1) <= r0) goto L18;
        return;
    L18:
        if (r9 != null) goto L20;
        return;
    L20:
        if (r9.getWebView() != null) goto L22;
        return;
    L22:
        if (r9.getVisibility() != 0) goto L35;
        Bitmap r4 = Pj.pvs(r9);
        if (r4 == null) goto L33;
        cR r1 = this.cR;
        if (r1 == null) goto L34;
        Pj.pvs(r1, this.zM, "landing_page_blank", r4, r9.getUrl(), this.Jd);
        return;
    L34:
        return;
    L33:
        return;
    L35:
        return;
    L5:
        if ("landingpage_endcard".equals(this.zM) == true) goto L12;
        if ("landingpage_split_screen".equals(this.zM) == true) goto L12;
        if ("landingpage_direct".equals(this.zM) == true) goto L12;
        if ("aggregate_page".equals(this.zM) == true) goto L12;
    }

    public void pvs(com.bytedance.sdk.openadsdk.icD.vG.NB r1) {
        this.gA = r1;
    }

    public void pvs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.core.widget.pvs.sUS r0 = this.bNS;
        if (r0 == null) goto L8;
        r0.pvs(r2);
    L8:
        so r1 = this.vA;
        if (r1 == null) goto L11;
        r1.Jd(r2);
    L11:
        this.zM = r2;
    }

    public void pvs(String r2, boolean r3) {
        com.bytedance.sdk.openadsdk.core.widget.pvs.sUS r0 = this.bNS;
        if (r0 == null) goto L6;
        if (r3 == false) goto L6;
        r0.vG(r2);
    L6:
        so r1 = this.vA;
        if (r1 == null) goto L11;
        if (r3 == false) goto L12;
        r1.vG(r2);
        return;
    L12:
        return;
    }

    public void sUS() {
        if (Mxy() == true) goto L6;
        return;
    L6:
        if (this.jhZ > 0) goto L8;
        return;
    L8:
        if (this.SE > 0) goto L10;
        return;
    L10:
        if (this.yWX.getAndSet(true) == true) goto L15;
        vG.icD(this.SE - this.jhZ, this.cR, this.sq, null);
        return;
    }

    public void so() {
        if ("landingpage".equals(this.zM) == true) goto L14;
        if ("landingpage_endcard".equals(this.zM) == true) goto L14;
        if ("landingpage_split_screen".equals(this.zM) == true) goto L14;
        if ("landingpage_direct".equals(this.zM) == true) goto L14;
        if ("aggregate_page".equals(this.zM) == true) goto L14;
        return;
    L14:
        if (this.NB != 2) goto L16;
        boolean r0 = true;
    L17:
        if (r0 == true) goto L19;
        return;
    L19:
        if (this.rCZ <= 0) goto L21;
    L23:
        long r1 = System.currentTimeMillis() - Math.max(this.uc, this.rCZ);
        JSONObject r4 = new JSONObject();
        r4.put("load_status", this.NB);     // Catch: JSONException -> L27
        r4.put("max_scroll_percent", this.CvL.get());     // Catch: JSONException -> L27
        r4.put("jump_times", this.cRf.getAndSet(0));     // Catch: JSONException -> L27
        r4.put("click_times", this.sP.getAndSet(0));     // Catch: JSONException -> L27
        r4.putOpt("render_type", "h5");     // Catch: JSONException -> L27
        r4.putOpt("render_type_2", 0);     // Catch: JSONException -> L27
    L25:
        this.Mxy.set(true);
        pvs("stay_page", r4, Math.min(r1, 600000));
        return;
    L21:
        if (vG() == false) goto L23;
        return;
    L16:
        r0 = false;
        goto L17
    }

    public void vG(boolean r7) {
        WebView r0 = this.Gp;
        if (r0 == null) goto L9;
        r0.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("LandingPageLog", "removeJavascriptInterface exception", e);
    L9:
        if (this.yiw.compareAndSet(false, true) == false) goto L14;
        pvs(r7, "1");
        if (this.ae == false) goto L20;
        vG.pvs(this.cR, this.zM, System.currentTimeMillis() - this.ZhG, this.od, Wyp());
    L20:
        this.Gp = null;
        return;
    L14:
        if (this.NB != 2) goto L20;
        if (this.Mxy.get() == true) goto L20;
        JSONObject r8 = new JSONObject();
        r8.put("load_status", this.NB);     // Catch: JSONException -> L22
        r8.put("max_scroll_percent", this.CvL.get());     // Catch: JSONException -> L22
        r8.put("jump_times", this.cRf.getAndSet(0));     // Catch: JSONException -> L22
        r8.put("click_times", this.sP.getAndSet(0));     // Catch: JSONException -> L22
        r8.putOpt("render_type", "h5");     // Catch: JSONException -> L22
        r8.putOpt("render_type_2", 0);     // Catch: JSONException -> L22
    L19:
        pvs("stay_page", r8, 0);
        goto L20
    }

    public boolean vG() {
        return this.jlb;
    }

    public void yiw() {
        if (this.ZhG != 0) goto L5;
        this.ZhG = System.currentTimeMillis();
    L5:
        this.uc = System.currentTimeMillis();
    }
}
