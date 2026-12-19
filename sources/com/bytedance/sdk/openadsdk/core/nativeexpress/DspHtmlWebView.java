package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.ae;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DspHtmlWebView extends SSWebView implements com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG {
    AtomicBoolean Jd;
    private long Ju;
    private int Mxy;
    private mnm NB;
    private List<String> Wyp;
    protected boolean icD;
    private int kj;
    protected boolean pvs;
    private icD qh;
    private vG sUS;
    private String so;
    AtomicBoolean vG;
    private cR yiw;

    public interface icD {
        void f_();

        View icD();

        View pvs();

        void pvs(int r1, int r2);

        void pvs(View r1, int r2);
    }

    static class pvs extends SSWebView.pvs {
        public static final Set<String> pvs = null;
        com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG icD;

        static {
            pvs = new AnonymousClass1();
        }

        public pvs(com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG r1) {
            this.icD = r1;
        }

        private void pvs(String r3) {
            if (TextUtils.isEmpty(r3) == false) goto L5;
            return;
        L5:
            int r0 = r3.lastIndexOf(".");
            if (r0 <= 0) goto L13;
            String r1 = r3.substring(r0).toLowerCase();
            if (pvs.contains(r1) == false) goto L14;
            com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG r2 = this.icD;
            if (r2 == null) goto L15;
            r2.icD(r3);
            return;
        L15:
            return;
        L14:
            return;
        }

        private void pvs(String r1, int r2, String r3) {
            com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG r4 = this.icD;
            if (r4 == null) goto L6;
            r4.pvs(106, r2);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r1, String r2) {
            super.onPageFinished(r1, r2);
            com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG r3 = this.icD;
            if (r3 == null) goto L6;
            r3.pvs();
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r1, int r2, String r3, String r4) {
            super.onReceivedError(r1, r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r1, WebResourceRequest r2, WebResourceError r3) {
            super.onReceivedError(r1, r2, r3);
            if (r2 != null) goto L5;
            return;
        L5:
            if (r2.getUrl() == null) goto L9;
            pvs(r2.getUrl().toString());
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView r2, WebResourceRequest r3, WebResourceResponse r4) {
            super.onReceivedHttpError(r2, r3, r4);
            if (r3 == null) goto L12;
            if (r4 != null) goto L6;
            return;
        L6:
            if (r3.getUrl() != null) goto L8;
            return;
        L8:
            if (r3.isForMainFrame() == false) goto L10;
            pvs(r3.getUrl().toString(), r4.getStatusCode(), "");
        L10:
            pvs(r3.getUrl().toString());
            return;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
            this.icD.pvs(r2);
            return true;
        }
    }

    public static class vG {
        private com.bytedance.sdk.openadsdk.core.yiw.sUS icD;
        protected int pvs;

        vG() {
            this.icD = com.bytedance.sdk.openadsdk.core.yiw.sUS.pvs();
        }

        public void icD() {
            pvs();
        }

        public void pvs() {
            int r0 = this.pvs;
            if (r0 == 0) goto L8;
            if (r0 == 4) goto L8;
            com.bytedance.sdk.openadsdk.core.yiw.sUS r1 = this.icD;
            if (r1 == null) goto L8;
            r1.Jd();
        L8:
            this.pvs = 4;
            this.icD = null;
        }

        public void pvs(@Nullable View r2, @Nullable FriendlyObstructionPurpose r3) {
            com.bytedance.sdk.openadsdk.core.yiw.sUS r0 = this.icD;
            if (r0 == null) goto L6;
            r0.pvs(r2, r3);
            return;
        }

        public void pvs(WebView r2) {
            if (r2 != null) goto L5;
            return;
        L5:
            if (this.pvs == 0) goto L7;
            return;
        L7:
            if (this.icD != null) goto L9;
            this.icD = com.bytedance.sdk.openadsdk.core.yiw.sUS.pvs();
        L9:
            this.icD.pvs(r2);
            this.icD.icD();
            this.pvs = 1;
        }

        public void pvs(boolean r3) {
            if (this.pvs != 1) goto L9;
            if (r3 == false) goto L10;
            com.bytedance.sdk.openadsdk.core.yiw.sUS r4 = this.icD;
            if (r4 == null) goto L11;
            r4.vG();
            this.pvs = 3;
            return;
        L11:
            return;
        L10:
            return;
        }
    }

    public DspHtmlWebView(Context r2) {
        super(r2);
        this.vG = new AtomicBoolean(false);
        this.Jd = new AtomicBoolean(false);
        this.Mxy = 0;
    }

    static /* synthetic */ String Jd(DspHtmlWebView r0) {
        return r0.so;
    }

    static /* synthetic */ List icD(DspHtmlWebView r0) {
        return r0.Wyp;
    }

    static /* synthetic */ int pvs(DspHtmlWebView r0, int r1) {
        r0.kj = r1;
        return r1;
    }

    static /* synthetic */ mnm pvs(DspHtmlWebView r0) {
        return r0.NB;
    }

    static /* synthetic */ List pvs(DspHtmlWebView r0, List r1) {
        r0.Wyp = r1;
        return r1;
    }

    private void vA() {
        if (this.Wyp != null) goto L6;
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.yiw, this.so, "dsp_html_success_url", null);
        return;
    L6:
        final String r1 = "dsp_html_error_url";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass3(this, r1));
    }

    static /* synthetic */ cR vG(DspHtmlWebView r0) {
        return r0.yiw;
    }

    public void bNS() {
        icD r0 = this.qh;
        if (r0 == null) goto L5;
        r0.f_();
    L5:
        JSONObject r1 = new JSONObject();
        r1.put("render_duration", SystemClock.elapsedRealtime() - this.Ju);     // Catch: Throwable -> L9
    L7:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.yiw, this.so, "render_html_success", r1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG
    public void icD(String r2) {
        if (this.Wyp != null) goto L5;
        this.Wyp = new ArrayList();
    L5:
        this.Wyp.add(r2);
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView
    public void kj() {
        super.kj();
        this.sUS.icD();
    }

    public void mnm() {
        this.vG.set(false);
        String r0 = this.yiw.Tdd();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        String r2 = com.bytedance.sdk.openadsdk.core.yiw.NB.pvs(r0);
        if (TextUtils.isEmpty(r2) == false) goto L8;
        String r6 = r0;
    L9:
        this.Mxy = 0;
        pvs(null, r6, "text/html", "UTF-8", null);
        this.Ju = SystemClock.elapsedRealtime();
        return;
    L8:
        r6 = r2;
        goto L9
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.pvs == false) goto L6;
        this.sUS.pvs(getWebView());
        return;
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        JSONObject r0 = new JSONObject();
        r0.put("rate", this.kj / 100.0f);     // Catch: Throwable -> L6
    L4:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.yiw, this.so, "load_rate", r0);
        this.sUS.pvs();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 != 0) goto L5;
        boolean r3 = true;
    L6:
        this.icD = r3;
        this.sUS.pvs(r3);
        return;
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG
    public void pvs() {
        if (this.vG.compareAndSet(false, true) == false) goto L6;
        this.pvs = true;
        this.sUS.pvs(getWebView());
        this.sUS.pvs(this.icD);
        bNS();
        vA();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG
    public void pvs(int r5, int r6) {
        icD r0 = this.qh;
        if (r0 == null) goto L5;
        r0.pvs(r5, r6);
    L5:
        this.Mxy = r6;
        JSONObject r7 = new JSONObject();
        r7.put("error_code", r6);     // Catch: Throwable -> L9
        r7.put("render_duration", SystemClock.elapsedRealtime() - this.Ju);     // Catch: Throwable -> L9
    L7:
        com.bytedance.sdk.openadsdk.icD.vG.icD(this.yiw, this.so, "render_html_fail", r7);
    }

    public void pvs(@Nullable View r2, @Nullable FriendlyObstructionPurpose r3) {
        this.sUS.pvs(r2, r3);
    }

    public void pvs(cR r1, icD r2, String r3) {
        this.qh = r2;
        this.yiw = r1;
        this.so = r3;
        this.sUS = new vG();
        this.NB = new mnm(getContext());
        setWebViewClient(new pvs(this));
        setWebChromeClient(new AnonymousClass1(this));
        com.bytedance.sdk.component.utils.so.icD().post(new AnonymousClass2(this));
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.icD.vG
    public void pvs(String r21) {
        if (TextUtils.isEmpty(r21) == false) goto L5;
        return;
    L5:
        if (this.yiw != null) goto L8;
        return;
    L8:
        if (this.NB.icD() == true) goto L10;
        return;
    L10:
        int r1 = jlb.pvs(this.so);
        View r10 = null;
        if (com.bytedance.sdk.component.utils.mnm.pvs(r21) == false) goto L13;
    L17:
        String r8 = r21;
    L18:
        this.yiw.pvs(true);
        boolean r2 = false;
        cR r3 = this.yiw;
        if (r3 != null) goto L21;
    L29:
        String r9 = r8;
    L30:
        if (r2 == true) goto L36;
        if (TextUtils.isEmpty(r9) == true) goto L34;
        ae.pvs(getContext(), this.yiw, r1, null, null, this.so, true, r9);
        goto L36
    L34:
        return;
    L36:
        if (this.NB == null) goto L46;
        icD r4 = this.qh;
        if (r4 == null) goto L40;
        View r11 = r4.pvs();
        View r5 = this.qh.icD();
        this.qh.pvs(this, 2);
        r10 = r5;
        View r6 = r11;
    L41:
        com.bytedance.sdk.openadsdk.core.model.Wyp r14 = this.NB.pvs(getContext(), r10, r6);
        HashMap r7 = new HashMap();
        r7.put("click_scence", 1);
        cR r13 = this.yiw;
        String r15 = this.so;
        if (this.NB.icD() == false) goto L44;
        int r18 = 1;
    L45:
        com.bytedance.sdk.openadsdk.icD.vG.pvs("click", r13, r14, r15, true, r7, r18);
        goto L46
    L44:
        r18 = 2;
        goto L45
    L40:
        r6 = null;
    L46:
        mnm r12 = this.NB;
        if (r12 == null) goto L51;
        r12.pvs();
        return;
    L51:
        return;
    L21:
        if (r3.Zm() == null) goto L29;
        if (TextUtils.isEmpty(this.yiw.Zm().pvs()) == true) goto L29;
        r2 = ae.pvs(getContext(), this.yiw, r1, this.so, true, null);
        if (r2 == true) goto L29;
        if (TextUtils.isEmpty(this.yiw.Zm().icD()) == true) goto L29;
        String r16 = this.yiw.Zm().icD();
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.yiw, this.so, "open_fallback_url", null);
        r9 = r16;
        goto L30
    L13:
        if (this.yiw.Zm() != null) goto L15;
    L16:
        com.bytedance.sdk.openadsdk.core.model.qh r17 = new com.bytedance.sdk.openadsdk.core.model.qh();
        r17.pvs(r21);
        this.yiw.pvs(r17);
        r8 = null;
        goto L18
    L15:
        if (TextUtils.isEmpty(this.yiw.Zm().pvs()) == false) goto L17;
        goto L16
    }
}
