package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.settings.mnm;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements dyT.pvs {
    private int IP;
    private final SSWebView Jd;
    private Pattern Ju;
    private int Mxy;
    private ArbitrageLoadingLayout NB;
    private long Wyp;
    private boolean bNS;
    private final boolean icD;
    private final AtomicBoolean kj;
    private long mnm;
    private final cR pvs;
    private String qh;
    private String sUS;
    private float so;
    private WebView vG;
    private final Handler yiw;

    public icD(cR r2, SSWebView r3, String r4, boolean r5) {
        this.sUS = "landingpage";
        this.yiw = new dyT(Ju.icD().getLooper(), this);
        this.kj = new AtomicBoolean(false);
        this.Ju = null;
        this.pvs = r2;
        this.Jd = r3;
        this.icD = r5;
        pvs();
    }

    static /* synthetic */ ArbitrageLoadingLayout Jd(icD r0) {
        return r0.NB;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void Jd() {
        if (ae.NB() == false) goto L6;
        NB();
        return;
    L6:
        com.bytedance.sdk.component.utils.so.icD().post(new AnonymousClass2(this));
    }

    static /* synthetic */ long Mxy(icD r2) {
        return r2.Wyp;
    }

    static /* synthetic */ AtomicBoolean NB(icD r0) {
        return r0.kj;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void NB() {
        this.bNS = false;
        if (this.kj.getAndSet(true) == true) goto L12;
        this.Wyp = SystemClock.elapsedRealtime();
        this.mnm = System.currentTimeMillis();
        WebView r1 = this.vG;
        if (r1 == null) goto L7;
        this.qh = r1.getUrl();
    L7:
        ArbitrageLoadingLayout r2 = this.NB;
        if (r2 != null) goto L10;
        return;
    L10:
        r2.setVisibility(0);
        this.NB.pvs(this.pvs, this.sUS, this.icD);
        this.NB.pvs();
        this.NB.setAlpha(this.so);
        this.NB.setOnTouchListener(new AnonymousClass3(this));
        vG();
        icD();
        return;
    }

    static /* synthetic */ boolean Wyp(icD r0) {
        return r0.bNS;
    }

    private void icD() {
        Handler r0 = this.yiw;
        if (r0 == null) goto L6;
        r0.sendEmptyMessageDelayed(1, this.Mxy);
        return;
    }

    static /* synthetic */ void icD(icD r0) {
        r0.Jd();
    }

    static /* synthetic */ long kj(icD r2) {
        return r2.mnm;
    }

    static /* synthetic */ int pvs(icD r0, int r1) {
        r0.IP = r1;
        return r1;
    }

    private void pvs() {
        SSWebView r0 = this.Jd;
        if (r0 == null) goto L7;
        this.vG = r0.getWebView();
        View r1 = this.Jd.getArbitrageLoadingView();
        if ((r1 instanceof ArbitrageLoadingLayout) == false) goto L7;
        this.NB = (ArbitrageLoadingLayout) r1;
    L7:
        this.Mxy = mnm.Lxj().SJ();
        this.so = mnm.Lxj().ig();
    }

    private void pvs(final int r3) {
        com.bytedance.sdk.component.utils.so.icD().post(new AnonymousClass4(this, r3));
        vG();
    }

    static /* synthetic */ boolean pvs(icD r0) {
        return r0.sUS();
    }

    static /* synthetic */ int qh(icD r0) {
        return r0.IP;
    }

    static /* synthetic */ cR sUS(icD r0) {
        return r0.pvs;
    }

    private boolean sUS() {
        if (yiw() > 0) goto L5;
        return false;
    L5:
        if (this.kj.get() == true) goto L10;
        return true;
    L10:
        return false;
    }

    static /* synthetic */ String so(icD r0) {
        return r0.qh;
    }

    private void vG() {
        Handler r0 = this.yiw;
        if (r0 == null) goto L6;
        r0.removeCallbacksAndMessages(null);
        return;
    }

    static /* synthetic */ void vG(icD r0) {
        r0.NB();
    }

    private int yiw() {
        return this.vG.copyBackForwardList().getCurrentIndex() + 1;
    L4:
        return 0;
    }

    static /* synthetic */ String yiw(icD r0) {
        return r0.sUS;
    }

    public void icD(WebView r1, String r2, boolean r3) {
        if (r3 == true) goto L4;
        return;
    L4:
        if (this.NB == null) goto L8;
        pvs(1);
        return;
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r2) {
        if (r2.what != 1) goto L6;
        pvs(0);
        return;
    }

    public void pvs(WebView r1, int r2) {
        if (this.NB != null) goto L5;
        return;
    L5:
        if (r2 != 100) goto L9;
        pvs(1);
        return;
    }

    public void pvs(WebView r1, String r2) {
        cR r3 = this.pvs;
        if (r3 != null) goto L5;
        return;
    L5:
        if (com.bytedance.sdk.component.widget.icD.pvs(r3.Wyp().pvs(), r2) == false) goto L9;
        this.IP++;
        com.bytedance.sdk.component.utils.so.icD().post(new AnonymousClass1(this));
        return;
    }

    public void pvs(WebView r1, String r2, boolean r3) {
        if (r3 == true) goto L4;
        return;
    L4:
        if (sUS() == false) goto L8;
        Jd();
        return;
    }

    public void pvs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.sUS = r2;
    }

    public void vG(WebView r1, String r2, boolean r3) {
        if (r3 == false) goto L5;
        this.bNS = true;
        return;
    }
}
