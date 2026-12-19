package com.bytedance.sdk.component.adexpress.NB;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.component.sdk.annotation.UiThread;
import com.bytedance.sdk.component.adexpress.icD.IP;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.bytedance.sdk.component.adexpress.icD.qh;
import com.bytedance.sdk.component.adexpress.icD.so;
import com.bytedance.sdk.component.adexpress.icD.yiw;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.component.widget.SSWebView;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs implements com.bytedance.sdk.component.adexpress.icD.Jd<SSWebView>, qh, com.bytedance.sdk.component.adexpress.pvs, com.bytedance.sdk.component.adexpress.theme.pvs {
    private boolean IP;
    protected int Jd;
    private Ju Ju;
    private String Mxy;
    protected com.bytedance.sdk.component.adexpress.pvs.vG.icD NB;
    private volatile yiw Wyp;
    private int bNS;
    protected boolean icD;
    private so kj;
    private boolean mnm;
    protected JSONObject pvs;
    private boolean qh;
    protected AtomicBoolean sUS;
    private String so;
    protected SSWebView vG;
    private Context yiw;

    public pvs(Context r3, Ju r4, ThemeStatusBroadcastReceiver r5) {
        this.Jd = 8;
        this.sUS = new AtomicBoolean(false);
        this.mnm = false;
        this.yiw = r3;
        this.Ju = r4;
        this.so = r4.Jd();
        r5.pvs(this);
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L6;
        kj();
        return;
    L6:
        SSWebView r6 = Ju();
        this.vG = r6;
        if (r6 == null) goto L9;
        this.qh = true;
        return;
    L9:
        if (com.bytedance.sdk.component.adexpress.Jd.pvs() == null) goto L14;
        this.vG = new SSWebView(com.bytedance.sdk.component.adexpress.Jd.pvs());
        return;
    }

    private void IP() {
        if (this.Ju.ny() == false) goto L6;
        NB.pvs().icD(this.vG);
        return;
    L6:
        NB.pvs().vG(this.vG);
    }

    private SSWebView Ju() {
        if (this.Ju.ny() == false) goto L7;
        return NB.pvs().pvs(this.yiw, this.so);
    L7:
        return NB.pvs().icD(this.yiw, this.so);
    }

    private int icD(Activity r1) {
        return r1.hashCode();
    }

    private void kj() {
        if (this.yiw != null) goto L8;
        if (com.bytedance.sdk.component.adexpress.Jd.pvs() == null) goto L8;
        this.yiw = com.bytedance.sdk.component.adexpress.Jd.pvs();
    L8:
        if (this.yiw == null) goto L15;
        SSWebView r0 = Ju();
        this.vG = r0;
        if (r0 != null) goto L13;
        this.vG = new SSWebView(new MutableContextWrapper(this.yiw.getApplicationContext()));
        return;
    L13:
        this.qh = true;
        return;
    }

    @UiThread
    private void pvs(float r2, float r3) {
        this.Ju.NB().NB();
        int r4 = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.yiw, r2);
        int r5 = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.yiw, r3);
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) pvs().getLayoutParams();
        if (r0 != null) goto L5;
        r0 = new FrameLayout.LayoutParams(r4, r5);
    L5:
        r0.width = r4;
        r0.height = r5;
        pvs().setLayoutParams(r0);
    }

    private void pvs(int r2, String r3) {
        if (this.Wyp == null) goto L6;
        this.Wyp.pvs(r2, r3);
        return;
    }

    static /* synthetic */ void pvs(pvs r0, IP r1, float r2, float r3) {
        r0.pvs(r1, r2, r3);
    }

    private void pvs(IP r3, float r4, float r5) {
        r3.qh();
        boolean r0 = this.icD;
        if (r0 == true) goto L5;
    L10:
        if (r0 == true) goto L13;
        NB.pvs().NB(this.vG);
        return;
    L13:
        pvs(r3.qh(), r3.Wyp());
        return;
    L5:
        if (this.IP == true) goto L10;
        pvs(r4, r5);
        icD(this.Jd);
        if (this.Wyp == null) goto L15;
        this.Wyp.pvs(pvs(), r3);
        return;
    }

    public void Jd() {
        if (this.sUS.get() == false) goto L5;
        return;
    L5:
        this.sUS.set(true);
        yiw();
        if (this.vG.getParent() == null) goto L9;
        ((ViewGroup) this.vG.getParent()).removeView(this.vG);
    L9:
        if (this.icD == false) goto L12;
        IP();
        return;
    L12:
        NB.pvs().NB(this.vG);
    }

    protected void Mxy() {
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public /* synthetic */ View NB() {
        return icD();
    }

    protected void Wyp() {
    }

    public SSWebView icD() {
        return pvs();
    }

    public abstract void icD(int r1);

    public void icD(boolean r1) {
        this.mnm = r1;
    }

    public SSWebView pvs() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.component.adexpress.pvs
    public void pvs(Activity r2) {
        if (this.bNS == 0) goto L10;
        if (r2 != null) goto L7;
        return;
    L7:
        if (r2.hashCode() != this.bNS) goto L11;
        Jd();
        Wyp();
        return;
    L11:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.qh
    public void pvs(View r2, int r3, com.bytedance.sdk.component.adexpress.vG r4) {
        so r0 = this.kj;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3, r4);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.qh
    public void pvs(final IP r7) {
        if (r7 == null) goto L5;
        boolean r1 = r7.vG();
        final float r2 = (float) r7.Jd();
        final float r3 = (float) r7.NB();
        if (r2 <= 0.0f) goto L20;
        if (r3 <= 0.0f) goto L20;
        this.icD = r1;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L17;
        pvs(r7, r2, r3);
        return;
    L17:
        new Handler(Looper.getMainLooper()).post(new AnonymousClass1(this, r7, r2, r3));
        return;
    L20:
        if (this.Wyp == null) goto L24;
        this.Wyp.pvs(LocationRequest.PRIORITY_NO_POWER, "width is " + r2 + "height is " + r3);
        return;
    L24:
        return;
    L5:
        if (this.Wyp == null) goto L23;
        this.Wyp.pvs(LocationRequest.PRIORITY_NO_POWER, "renderResult is null");
        return;
    }

    public void pvs(so r1) {
        this.kj = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public void pvs(yiw r6) {
        this.Wyp = r6;
        boolean r0 = true;
        if (pvs() != null) goto L5;
    L40:
        yiw r7 = this.Wyp;
        StringBuilder r3 = new StringBuilder("SSWebview null is ");
        if (pvs() == null) goto L44;
        r0 = false;
    L44:
        r3.append(r0);
        r3.append(" or Webview is null");
        r7.pvs(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r3.toString());
        return;
    L5:
        if (pvs().getWebView() == null) goto L40;
        if (TextUtils.isEmpty(this.Mxy) == false) goto L12;
        this.Wyp.pvs(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "url is empty");
        return;
    L12:
        if (this.mnm == true) goto L22;
        if (com.bytedance.sdk.component.adexpress.pvs.icD.icD.pvs(this.pvs) == true) goto L22;
        yiw r8 = this.Wyp;
        StringBuilder r2 = new StringBuilder("data null is ");
        if (this.pvs == null) goto L19;
        r0 = false;
    L19:
        r2.append(r0);
        r8.pvs(103, r2.toString());
        return;
    L22:
        if (this.mnm == true) goto L24;
    L31:
        this.Ju.NB().pvs(this.qh);
        if (this.qh == true) goto L46;
        SSWebView r9 = pvs();
        r9.Ju();
        this.Ju.NB();
        r9.a_(this.Mxy);
        return;
    L46:
        this.vG.Ju();     // Catch: Exception -> L35
        this.Ju.NB();     // Catch: Exception -> L35
        kj.pvs(this.vG.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");     // Catch: Exception -> L35
        return;
    L35:
        e = move-exception;
        NB.pvs().NB(this.vG);
        this.Wyp.pvs(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "load exception is " + e.getMessage());
        return;
    L24:
        if (com.bytedance.sdk.component.adexpress.pvs.icD.icD.icD(this.pvs) == true) goto L31;
        yiw r10 = this.Wyp;
        StringBuilder r4 = new StringBuilder("choice ad data null is ");
        if (this.pvs == null) goto L29;
        r0 = false;
    L29:
        r4.append(r0);
        r10.pvs(103, r4.toString());
    }

    public void pvs(String r1) {
        this.Mxy = r1;
    }

    public void pvs(JSONObject r1) {
        this.pvs = r1;
    }

    public void pvs(boolean r1) {
        this.IP = r1;
    }

    public Ju qh() {
        return this.Ju;
    }

    public void sUS() {
        if (pvs() != null) goto L8;
        return;
    L8:
        pvs().getWebView().resumeTimers();     // Catch: Exception -> L7
        return;
    }

    public void so() {
        Mxy();
        Activity r0 = com.bytedance.sdk.component.utils.icD.pvs(this.vG);
        if (r0 == null) goto L6;
        this.bNS = icD(r0);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public int vG() {
        return 0;
    }

    public abstract void yiw();
}
