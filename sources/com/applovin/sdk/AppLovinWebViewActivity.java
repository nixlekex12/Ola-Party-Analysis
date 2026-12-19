package com.applovin.sdk;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.x;
import com.applovin.impl.zp;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinWebViewActivity extends Activity {
    private final AtomicBoolean a;
    private String b;
    private WebView c;
    private EventListener d;

    public interface EventListener {
        void onReceivedEvent(String r1);
    }

    class a extends x {
        final /* synthetic */ k a;
        final /* synthetic */ AppLovinWebViewActivity b;

        a(AppLovinWebViewActivity r1, k r2) {
            this.b = r1;
            this.a = r2;
        }

        private /* synthetic */ void a(k r4) {
            if (((Boolean) r4.a(oj.O5)).booleanValue() == true) goto L5;
        L9:
            this.b.finish();
            return;
        L5:
            if (AppLovinWebViewActivity.c(this.b).compareAndSet(false, true) == false) goto L9;
            AppLovinWebViewActivity.a(this.b, r4);
            if (StringUtils.isValidString(AppLovinWebViewActivity.d(this.b)) == false) goto L11;
            AppLovinWebViewActivity.b(this.b).loadUrl(AppLovinWebViewActivity.d(this.b));
            return;
        }

        public static /* synthetic */ void a(a r0, k r1) {
            r0.a(r1);
        }

        @Override // com.applovin.impl.sdk.x, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r4, RenderProcessGoneDetail r5) {
            if (AppLovinWebViewActivity.b(this.b) != r4) goto L6;
            AppLovinWebViewActivity.b(this.b).destroy();
            AppLovinWebViewActivity.a(this.b, null);
            AppLovinWebViewActivity r0 = this.b;
            final k r1 = this.a;
            r0.runOnUiThread(new c(this, r1));
        L6:
            return super.onRenderProcessGone(r4, r5);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r9, String r10) {
            Uri r0 = Uri.parse(r10);
            String r1 = r0.getScheme();
            String r2 = r0.getHost();
            String r3 = r0.getPath();
            this.a.L();
            if (t.a() == false) goto L6;
            this.a.L().a("AppLovinWebViewActivity", "Handling url load: " + r10);
        L6:
            if ("applovin".equalsIgnoreCase(r1) == false) goto L29;
            if ("com.applovin.sdk".equalsIgnoreCase(r2) == false) goto L29;
            if (AppLovinWebViewActivity.a(this.b) == null) goto L29;
            if (r3.endsWith("webview_event") == false) goto L30;
            Set<String> r11 = r0.getQueryParameterNames();
            if (r11.isEmpty() == false) goto L16;
            String r12 = "";
        L18:
            if (StringUtils.isValidString(r12) == false) goto L23;
            String r13 = r0.getQueryParameter(r12);
            this.a.L();
            if (t.a() == false) goto L22;
            this.a.L().a("AppLovinWebViewActivity", "Parsed WebView event parameter name: " + r12 + " and value: " + r13);
        L22:
            AppLovinWebViewActivity.a(this.b).onReceivedEvent(r13);
            return true;
        L23:
            this.a.L();
            if (t.a() == false) goto L32;
            this.a.L().b("AppLovinWebViewActivity", "Failed to parse WebView event parameter");
            return true;
        L32:
            return true;
        L16:
            r12 = (String) r11.toArray()[0];
            goto L18
        L30:
            return true;
        L29:
            return super.shouldOverrideUrlLoading(r9, r10);
        }
    }

    public AppLovinWebViewActivity() {
        this.a = new AtomicBoolean();
    }

    static /* synthetic */ WebView a(AppLovinWebViewActivity r0, WebView r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ EventListener a(AppLovinWebViewActivity r0) {
        return r0.d;
    }

    private void a(k r3) {
        WebView r0 = zp.b(this, "WebView Activity");
        this.c = r0;
        if (r0 != null) goto L6;
        finish();
        return;
    L6:
        setContentView(r0);
        WebSettings r1 = this.c.getSettings();
        r1.setSupportMultipleWindows(false);
        r1.setJavaScriptEnabled(true);
        this.c.setVerticalScrollBarEnabled(true);
        this.c.setHorizontalScrollBarEnabled(true);
        this.c.setScrollBarStyle(33554432);
        this.c.setWebViewClient(new a(this, r3));
    }

    static /* synthetic */ void a(AppLovinWebViewActivity r0, k r1) {
        r0.a(r1);
    }

    static /* synthetic */ WebView b(AppLovinWebViewActivity r0) {
        return r0.c;
    }

    static /* synthetic */ AtomicBoolean c(AppLovinWebViewActivity r0) {
        return r0.a;
    }

    static /* synthetic */ String d(AppLovinWebViewActivity r0) {
        return r0.b;
    }

    public void loadUrl(String r2, EventListener r3) {
        this.d = r3;
        this.b = r2;
        this.a.set(false);
        WebView r4 = this.c;
        if (r4 == null) goto L6;
        r4.loadUrl(r2);
        return;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        EventListener r0 = this.d;
        if (r0 == null) goto L5;
        r0.onReceivedEvent("dismissed_via_back_button");
    L5:
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        String r4 = getIntent().getStringExtra("sdk_key");
        if (TextUtils.isEmpty(r4) == false) goto L6;
        t.h("AppLovinWebViewActivity", "No SDK key specified");
        finish();
        return;
    L6:
        a(AppLovinSdk.getInstance(r4, new AppLovinSdkSettings(getApplicationContext()), getApplicationContext()).a());
        if (getIntent().getBooleanExtra("immersive_mode_on", false) == false) goto L9;
        getWindow().getDecorView().setSystemUiVisibility(5894);
    L9:
        String r5 = getIntent().getStringExtra("load_url");
        if (StringUtils.isValidString(r5) == false) goto L13;
        this.b = r5;
    L13:
        if (StringUtils.isValidString(this.b) == false) goto L16;
        this.c.loadUrl(this.b);
        return;
    }
}
