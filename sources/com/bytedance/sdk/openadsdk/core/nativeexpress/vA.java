package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Gp;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vA extends com.bytedance.sdk.component.adexpress.NB.pvs {
    private com.bytedance.sdk.openadsdk.icD.qh IP;
    private String Ju;
    private String Mxy;
    private final Runnable OT;
    private cR Wyp;
    private final Map<String, com.com.bytedance.overseas.sdk.pvs.vG> bNS;
    private cR.pvs cR;
    private com.bytedance.sdk.openadsdk.icD.vG.NB kj;
    private CvL mnm;
    private JSONObject qh;
    private final com.bytedance.sdk.component.so.so rCZ;
    private Context so;
    private so uc;
    private com.bytedance.sdk.component.adexpress.icD.yiw vA;
    com.bytedance.sdk.openadsdk.utils.pvs yiw;
    private volatile int zM;

    public vA(Context r3, com.bytedance.sdk.component.adexpress.icD.Ju r4, ThemeStatusBroadcastReceiver r5, com.bytedance.sdk.openadsdk.icD.vG.NB r6, cR r7) {
        super(r3, r4, r5);
        this.bNS = Collections.synchronizedMap(new HashMap());
        this.zM = 0;
        final String r1 = "webviewrender_template";
        this.rCZ = new AnonymousClass1(this, r1);
        this.OT = new AnonymousClass2(this);
        if (this.vG != null) goto L5;
        return;
    L5:
        this.so = r3;
        this.Mxy = r4.Jd();
        this.Wyp = r7;
        this.kj = r6;
        r5.pvs(this);
        vA();
    }

    static /* synthetic */ int Jd(vA r0) {
        return r0.zM;
    }

    static /* synthetic */ void Mxy(vA r0) {
        r0.cR();
    }

    static /* synthetic */ void NB(vA r0) {
        r0.vA();
    }

    static /* synthetic */ SSWebView Wyp(vA r0) {
        return r0.vG;
    }

    private void cR() {
        SSWebView r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getWebView() != null) goto L8;
        return;
    L8:
        if (this.zM != 2) goto L10;
        return;
    L10:
        this.Ju = pvs(this.Wyp);
        this.vG.setDisplayZoomControls(false);
        pvs(Gp.pvs(this.Ju));
        Ju();
        CvL r1 = new CvL(this.so);
        this.mnm = r1;
        r1.Jd(true);
        IP();
        this.zM = 2;
    }

    static /* synthetic */ cR icD(vA r0) {
        return r0.Wyp;
    }

    public static boolean icD(String r1) {
        if ("banner_call".equals(r1) == false) goto L5;
        return true;
    L5:
        if ("banner_ad".equals(r1) == false) goto L7;
        return true;
    L7:
        if ("slide_banner_ad".equals(r1) == false) goto L9;
        return true;
    L9:
        if ("banner_ad_landingpage".equals(r1) == true) goto L17;
        return false;
    L17:
        return true;
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.pvs.vG.icD pvs(vA r0, com.bytedance.sdk.component.adexpress.pvs.vG.icD r1) {
        r0.NB = r1;
        return r1;
    }

    public static String pvs(cR r0) {
        if (r0 == null) goto L6;
        cR.pvs r1 = r0.gSd();
        if (r1 == null) goto L6;
        String r2 = r1.kj();
    L8:
        return com.bytedance.sdk.component.adexpress.pvs.icD.icD.Jd(r2);
    L6:
        r2 = null;
        goto L8
    }

    static /* synthetic */ AtomicBoolean pvs(vA r0) {
        return r0.sUS;
    }

    static /* synthetic */ JSONObject pvs(vA r0, JSONObject r1) {
        r0.qh = r1;
        return r1;
    }

    private void pvs(SSWebView r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        com.bytedance.sdk.openadsdk.core.widget.pvs.vG.pvs(this.so).pvs(false).pvs(r5.getWebView());     // Catch: Exception -> L6
        r5.setVerticalScrollBarEnabled(false);     // Catch: Exception -> L6
        r5.setHorizontalScrollBarEnabled(false);     // Catch: Exception -> L6
        r5.pvs(true);     // Catch: Exception -> L6
        r5.Wyp();     // Catch: Exception -> L6
        r5.setUserAgentString(com.bytedance.sdk.openadsdk.utils.bNS.pvs(r5.getWebView(), BuildConfig.VERSION_CODE));     // Catch: Exception -> L6
        r5.setMixedContentMode(0);     // Catch: Exception -> L6
        r5.setJavaScriptEnabled(true);     // Catch: Exception -> L6
        r5.setJavaScriptCanOpenWindowsAutomatically(true);     // Catch: Exception -> L6
        r5.setDomStorageEnabled(true);     // Catch: Exception -> L6
        r5.setDatabaseEnabled(true);     // Catch: Exception -> L6
        r5.setAppCacheEnabled(true);     // Catch: Exception -> L6
        r5.setAllowFileAccess(false);     // Catch: Exception -> L6
        r5.setSupportZoom(true);     // Catch: Exception -> L6
        r5.setBuiltInZoomControls(true);     // Catch: Exception -> L6
        r5.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);     // Catch: Exception -> L6
        r5.setUseWideViewPort(true);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.WebViewRender", e.toString());
    }

    static /* synthetic */ void pvs(vA r0, com.bytedance.sdk.component.adexpress.icD.yiw r1) {
        super.pvs(r1);
    }

    static /* synthetic */ Runnable sUS(vA r0) {
        return r0.OT;
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.icD.yiw so(vA r0) {
        return r0.vA;
    }

    private void vA() {
        if (this.vG.getWebView() != null) goto L5;
    L8:
        this.zM = 1;
        ae.pvs(new AnonymousClass3(this));
        return;
    L5:
        if (ae.NB() == false) goto L8;
        cR();
    }

    static /* synthetic */ JSONObject vG(vA r0) {
        return r0.qh;
    }

    private void vG(boolean r3) {
        if (this.mnm != null) goto L5;
        return;
    L5:
        if (this.vG == null) goto L13;
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L9
        r0.put("adVisible", r3);     // Catch: Exception -> L9
        this.mnm.pvs("expressAdShow", r0);     // Catch: Exception -> L9
        return;
    L14:
        return;
    }

    static /* synthetic */ AtomicBoolean yiw(vA r0) {
        return r0.sUS;
    }

    public void IP() {
        SSWebView r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getWebView() == null) goto L13;
        this.vG.setBackgroundColor(0);
        this.vG.setBackgroundResource(R.color.transparent);
        pvs(this.vG);
        if (pvs() == null) goto L10;
        this.IP = new com.bytedance.sdk.openadsdk.icD.qh(this.Wyp, pvs().getWebView()).pvs(false);
    L10:
        this.IP.pvs(this.kj);
        so r1 = new so(this.so, this.mnm, this.Wyp, this.IP);
        this.uc = r1;
        this.vG.setWebViewClient(r1);
        this.vG.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.pvs.Jd(this.mnm, this.IP));
        com.bytedance.sdk.component.adexpress.NB.NB.pvs().pvs(this.vG, this.mnm);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    public void Jd() {
        if (this.sUS.get() == false) goto L5;
        return;
    L5:
        CvL r0 = this.mnm;
        if (r0 == null) goto L8;
        r0.icD();
        this.mnm.qh();
        this.mnm = null;
    L8:
        com.bytedance.sdk.openadsdk.icD.qh r1 = this.IP;
        if (r1 == null) goto L11;
        r1.vG(false);
    L11:
        super.Jd();
        com.bytedance.sdk.openadsdk.core.Ju.vG().removeCallbacks(this.OT);
        this.bNS.clear();
    }

    public void Ju() {
        cR r0 = this.Wyp;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.gSd() == null) goto L9;
        this.cR = this.Wyp.gSd();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    protected void Mxy() {
        super.Mxy();
        com.bytedance.sdk.openadsdk.utils.pvs r0 = com.bytedance.sdk.openadsdk.core.IP.pvs().NB();
        this.yiw = r0;
        r0.pvs(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    protected void Wyp() {
        super.Wyp();
        com.bytedance.sdk.openadsdk.utils.pvs r0 = this.yiw;
        if (r0 == null) goto L6;
        r0.icD(this);
        return;
    }

    public so bNS() {
        return this.uc;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    public void icD(int r2) {
        if (r2 != this.Jd) goto L5;
        return;
    L5:
        this.Jd = r2;
        if (r2 != 0) goto L8;
        boolean r3 = true;
    L9:
        vG(r3);
        return;
    L8:
        r3 = false;
        goto L9
    }

    public void kj() {
        SSWebView r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getWebView() == null) goto L12;
        CvL r1 = this.mnm;
        if (r1 == null) goto L13;
        r1.icD(this.vG).pvs(this.Wyp).vG(this.Wyp.neB()).Jd(this.Wyp.HWd()).icD(jlb.pvs(this.Mxy)).NB(this.Wyp.Sn()).pvs(this).pvs(this.qh).pvs(this.vG).pvs(this.kj);
        return;
    L13:
        return;
    }

    public CvL mnm() {
        return this.mnm;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    public SSWebView pvs() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.pvs
    public void pvs(int r3) {
        if (this.mnm != null) goto L5;
        return;
    L5:
        JSONObject r0 = new JSONObject();
        r0.put("status", r3);     // Catch: JSONException -> L9
    L7:
        this.mnm.pvs("themeChange", r0);
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs, com.bytedance.sdk.component.adexpress.icD.qh
    public void pvs(com.bytedance.sdk.component.adexpress.icD.IP r4) {
        super.pvs(r4);
        if (this.icD == true) goto L5;
        return;
    L5:
        com.bytedance.sdk.component.utils.so.icD().postDelayed(new AnonymousClass4(this), 2000);
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs, com.bytedance.sdk.component.adexpress.icD.Jd
    public void pvs(com.bytedance.sdk.component.adexpress.icD.yiw r1) {
        this.vA = r1;
        ae.icD(this.rCZ);
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    public void sUS() {
        if (pvs() != null) goto L8;
        return;
    L8:
        pvs().getWebView().resumeTimers();     // Catch: Exception -> L7
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    public void so() {
        super.so();
        if (this.mnm != null) goto L8;
        return;
    L8:
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L7
        r1.put("expressShow", true);     // Catch: Exception -> L7
        this.mnm.pvs("expressShow", r1);     // Catch: Exception -> L7
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.NB.pvs
    public void yiw() {
        CvL r0 = this.mnm;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs("expressWebviewRecycle", null);
    }
}
