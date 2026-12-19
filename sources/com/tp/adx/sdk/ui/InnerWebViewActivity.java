package com.tp.adx.sdk.ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.ResourceUtils;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.lang.reflect.Method;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class InnerWebViewActivity extends Activity {
    public boolean a;
    public TPPayloadInfo b;

    public class a extends WebViewClient {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ InnerWebViewActivity d;

        public a(InnerWebViewActivity r1, String r2, String r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
            this.a = 0;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r4, String r5) {
            int r6 = this.a - 1;
            this.a = r6;
            if (r6 != 0) goto L13;
            InnerWebViewActivity r7 = this.d;
            if (r7.a == false) goto L7;
            return;
        L7:
            InnerWebViewActivity.a(r7, true);
            if (this.b != null) goto L10;
            return;
        L10:
            if (this.c == null) goto L15;
            InnerSendEventMessage.sendOpenAd(this.d.getApplicationContext(), this.b, this.c, 1, this.d.b);
            return;
        L15:
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            this.a = Math.max(this.a, 1);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            this.a++;
            return super.shouldOverrideUrlLoading(r2, r3);
        }
    }

    public InnerWebViewActivity() {
        this.a = false;
    }

    public static /* synthetic */ boolean a(InnerWebViewActivity r0, boolean r1) {
        r0.a = r1;
        return r1;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        InnerLog.v("onBackPressed");
        WebView r0 = (WebView) findViewById(ResourceUtils.getViewIdByName(this, "tp_inner_activity_webview"));
        if (r0.canGoBack() == false) goto L5;
        r0.goBack();
        return;
    L5:
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r12) {
        super.onCreate(r12);
        Window r13 = getWindow();
        requestWindowFeature(1);
        r13.setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
        setContentView(ResourceUtils.getLayoutIdByName(this, "tp_activity_inner_web_view"));
        Intent r14 = getIntent();
        String r1 = null;
        if (r14 != null) goto L45;
        String r2 = null;
        String r3 = null;
    L16:
        InnerLog.v("onCreate url:" + r1 + " requestId:" + r3 + " pid:" + r2);
        if (r1 != null) goto L19;
        finish();
    L19:
        WebView r15 = (WebView) findViewById(ResourceUtils.getViewIdByName(this, "tp_inner_activity_webview"));
        r15.setHorizontalScrollBarEnabled(false);
        r15.setHorizontalScrollbarOverlay(false);
        r15.setVerticalScrollBarEnabled(false);
        r15.setVerticalScrollbarOverlay(false);
        r15.requestFocus();
        WebSettings r5 = r15.getSettings();
        r5.setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 33) goto L22;
        r5.setAppCacheEnabled(true);
        r5.setAppCacheMaxSize(1048576);
        r5.setAppCachePath(getCacheDir().getAbsolutePath());
    L22:
        r5.setAllowFileAccess(true);
        r5.setBuiltInZoomControls(true);
        r5.setJavaScriptCanOpenWindowsAutomatically(true);
        r5.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        r5.setDomStorageEnabled(true);
        r5.setSupportZoom(false);
        r5.setSavePassword(false);
        r5.setDatabaseEnabled(true);
        r5.setUseWideViewPort(true);
        r5.setLoadWithOverviewMode(true);
        r5.setRenderPriority(WebSettings.RenderPriority.HIGH);
        r15.removeJavascriptInterface("searchBoxJavaBridge_");
        r15.removeJavascriptInterface("accessibility");
        r15.removeJavascriptInterface("accessibilityTraversal");
        if (PrivacyDataInfo.getInstance().getOSVersion() < 17) goto L43;
        r5.setMediaPlaybackRequiresUserGesture(false);
    L43:
        r5.setAllowUniversalAccessFromFileURLs(false);     // Catch: Throwable -> L27
        r5.setAllowFileAccessFromFileURLs(false);     // Catch: Throwable -> L27
    L47:
    L33:
        e = move-exception;
        e.printStackTrace();
    L36:
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 11) goto L51;
    L38:
        r15.loadUrl(r1);
        r15.setWebViewClient(new a(this, r3, r2));
        return;
    L51:
        Method r6 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", new Class[]{Boolean.TYPE});     // Catch: Exception -> L40
        r6.setAccessible(true);     // Catch: Exception -> L40
        r6.invoke(r5, new Object[]{Boolean.FALSE});     // Catch: Exception -> L40
        goto L38
    L30:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L36;
        r5.setMixedContentMode(0);     // Catch: Exception -> L33
    L27:
        th = move-exception;
        th.printStackTrace();
        goto L47
    L45:
        String r4 = r14.getStringExtra("inner_adx_url");     // Catch: Exception -> L12
        r3 = r14.getStringExtra("inner_adx_request_id");     // Catch: Exception -> L10
        r1 = r14.getStringExtra("inner_adx_pid");     // Catch: Exception -> L8
        this.b = (TPPayloadInfo) r14.getSerializableExtra("inner_adx_tp");     // Catch: Exception -> L8
        r2 = r1;
        r1 = r4;
    L8:
        e = e;
        r2 = r1;
        r1 = r4;
    L14:
        e.printStackTrace();
    L10:
        e = e;
        r3 = null;
        r1 = r4;
        r2 = null;
    L12:
        e = e;
        r2 = null;
        r3 = null;
        goto L14
    }
}
