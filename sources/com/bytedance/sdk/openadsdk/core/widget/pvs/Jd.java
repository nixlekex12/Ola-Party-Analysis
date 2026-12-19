package com.bytedance.sdk.openadsdk.core.widget.pvs;

import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.icD.qh;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends WebChromeClient {
    private static final String pvs = null;
    private com.bytedance.sdk.openadsdk.common.icD Jd;
    private final CvL icD;
    private qh vG;

    static {
        pvs = WebChromeClient.class.getSimpleName();
    }

    public Jd(CvL r1, qh r2) {
        this.icD = r1;
        this.vG = r2;
    }

    public Jd(CvL r1, qh r2, com.bytedance.sdk.openadsdk.common.icD r3) {
        this(r1, r2);
        this.Jd = r3;
    }

    static /* synthetic */ CvL pvs(Jd r0) {
        return r0.icD;
    }

    private boolean pvs(@NonNull final String r9) {
        if (TextUtils.isEmpty(r9) == false) goto L12;
        return false;
    L12:
        if (r9.regionMatches(true, 0, "bytedance:", 0, 10) == false) goto L10;
        Ju.vG().post(new AnonymousClass1(this, r9));     // Catch: Exception -> L11
        return true;
    L10:
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String r2, int r3, String r4) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        pvs(r2);
    L5:
        super.onConsoleMessage(r2, r3, r4);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage r2) {
        if (r2 == null) goto L10;
        if (TextUtils.isEmpty(r2.message()) == true) goto L10;
        if (pvs(r2.message()) == false) goto L10;
        return true;
    L10:
        return super.onConsoleMessage(r2);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView r2, int r3) {
        super.onProgressChanged(r2, r3);
        qh r0 = this.vG;
        if (r0 == null) goto L5;
        r0.pvs(r2, r3);
    L5:
        com.bytedance.sdk.openadsdk.common.icD r1 = this.Jd;
        if (r1 == null) goto L9;
        r1.pvs(r2, r3);
        return;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View r1, WebChromeClient.CustomViewCallback r2) {
        super.onShowCustomView(r1, r2);
    }
}
