package com.huawei.secure.android.common.webview;

import android.util.Log;
import android.webkit.WebView;
import com.huawei.secure.android.common.util.b;
import com.huawei.secure.android.common.util.c;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class SafeGetUrl {
    private String a;
    private WebView b;

    class a implements Runnable {
        final /* synthetic */ CountDownLatch a;
        final /* synthetic */ SafeGetUrl b;

        a(SafeGetUrl r1, CountDownLatch r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SafeGetUrl r0 = this.b;
            r0.setUrl(SafeGetUrl.a(r0).getUrl());
            this.a.countDown();
        }
    }

    public SafeGetUrl() {
    }

    public SafeGetUrl(WebView r1) {
        this.b = r1;
    }

    static /* synthetic */ WebView a(SafeGetUrl r0) {
        return r0.b;
    }

    public String getUrlMethod() {
        if (this.b != null) goto L7;
        return "";
    L7:
        if (b.a() == true) goto L9;
        CountDownLatch r0 = new CountDownLatch(1);
        c.a(new a(this, r0));
        r0.await();     // Catch: InterruptedException -> L13
    L16:
        return this.a;
    L13:
        e = move-exception;
        Log.e("SafeGetUrl", "getUrlMethod: InterruptedException " + e.getMessage(), e);
        goto L16
    L9:
        return this.b.getUrl();
    }

    public WebView getWebView() {
        return this.b;
    }

    public void setUrl(String r1) {
        this.a = r1;
    }

    public void setWebView(WebView r1) {
        this.b = r1;
    }
}
