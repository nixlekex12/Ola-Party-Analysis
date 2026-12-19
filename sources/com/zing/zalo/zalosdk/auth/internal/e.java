package com.zing.zalo.zalosdk.auth.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.applovin.impl.adview.g0;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.servicemap.ServiceMapManager;
import com.zing.zalo.zalosdk.oauth.ZaloSDK;
import com.zing.zalo.zalosdk.oauth.model.LoginResponse;
import com.zing.zalo.zalosdk.payment.direct.Utils;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class e extends c {
    WebView b;
    ProgressBar c;
    CookieManager d;

    private static class a extends WebViewClient {
        private String a;
        private WeakReference<e> b;

        public a(WeakReference<e> r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        private boolean a(String r9) {
            String r1 = "";
            if (r9.indexOf(this.a) == 0) goto L5;
            return false;
        L5:
            Uri r10 = Uri.parse(r9);
            long r4 = 0;
        L17:
            e = e;
            String r0 = r1;
        L19:
            Log.e(e);
            String r2 = r0;
            int r11 = 0;
        L20:
            int r3 = 0;
        L22:
            if (this.b.get() == null) goto L31;
            LoginResponse r6 = new LoginResponse();
            r6.setError(r11).setUid(r4).setOauth(r1).setZprotect(r3).setName(r2).setRegister(false);
            this.b.get().a(r6);
            return true;
        L31:
            return true;
        L7:
            if (r10.getQueryParameter("error") == null) goto L9;
            r11 = Integer.parseInt(r10.getQueryParameter("error"));     // Catch: Exception -> L17
            r2 = "";
        L28:
            goto L20
        L9:
            r4 = Long.parseLong(r10.getQueryParameter("uid"));     // Catch: Exception -> L17
            String r5 = r10.getQueryParameter("code");     // Catch: Exception -> L17
            r1 = r10.getQueryParameter("display_name");     // Catch: Exception -> L15
            String r12 = r10.getQueryParameter("zprotect");     // Catch: Exception -> L15
            if (r12 == null) goto L14;
            r2 = r1;
            r1 = r5;
            r3 = Integer.parseInt(r12);     // Catch: Exception -> L15
            r11 = 0;
            goto L22
        L14:
            r2 = r1;
            r11 = 0;
            r1 = r5;
        L15:
            e = e;
            String r7 = r1;
            r1 = r5;
            r0 = r7;
            goto L19
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r1, String r2) {
            super.onPageFinished(r1, r2);
            if (this.b.get() == null) goto L6;
            this.b.get().c.setVisibility(8);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            if (this.b.get() == null) goto L5;
            this.b.get().c.setVisibility(0);
        L5:
            super.onPageStarted(r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r2, WebResourceRequest r3, WebResourceError r4) {
            super.onReceivedError(r2, r3, r4);
            if (this.b.get() == null) goto L12;
            this.b.get().c.setVisibility(8);
            int r5 = -1;
            if (Build.VERSION.SDK_INT >= 23) goto L7;
        L10:
            LoginResponse r6 = new LoginResponse();
            r6.setError(r5).setErrorMsg("").setErrorReason("").setErrorDescription("").setFromSource("web_view");
            this.b.get().b(r6);
            return;
        L7:
            if (g0.a(r4) != (-2)) goto L9;
            r5 = -8001;
            goto L10
        L9:
            r5 = g0.a(r4);
            goto L10
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            if (a(r3) == false) goto L7;
            return true;
        L7:
            return super.shouldOverrideUrlLoading(r2, r3);
        }
    }

    static {
        Pattern.compile("(wzuin=[\\d\\w]*)");
    }

    public e() {
    }

    private String a(Context r6) {
        StringBuilder r1 = new StringBuilder();
        r1.append(ServiceMapManager.getInstance().urlFor("oauth_http_s", "/v3/auth?app_id="));
        r1.append(ZaloSDK.Instance.getAppID());     // Catch: UnsupportedEncodingException -> L5
        r1.append("&sign_key=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(URLEncoder.encode(AppInfo.getApplicationHashKey(r6), "UTF-8"));     // Catch: UnsupportedEncodingException -> L5
        r1.append("&pkg_name=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(URLEncoder.encode(AppInfo.getPackageName(r6), "UTF-8"));     // Catch: UnsupportedEncodingException -> L5
        r1.append("&orientation=");     // Catch: UnsupportedEncodingException -> L5
        r1.append(r6.getResources().getConfiguration().orientation);     // Catch: UnsupportedEncodingException -> L5
        r1.append("&zregister=true");     // Catch: UnsupportedEncodingException -> L5
        r1.append("&ts=" + System.currentTimeMillis());     // Catch: UnsupportedEncodingException -> L5
        r1.append("&lang=" + Utils.getLanguage(r6));     // Catch: UnsupportedEncodingException -> L5
        r1.append("#register");     // Catch: UnsupportedEncodingException -> L5
    L8:
        return r1.toString();
    L5:
        e = move-exception;
        Log.w(e.getMessage());
        goto L8
    }

    private void a(View r6) {
        Context r0 = getContext();
        this.b = (WebView) r6.findViewById(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(r0, "zalosdk_login_webview", "id"));
        String r7 = "http://" + AppInfo.getPackageName(r0);
        this.b.getSettings().setJavaScriptEnabled(true);
        this.b.getSettings().setDomStorageEnabled(true);
        this.b.getSettings().setCacheMode(2);
        this.b.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        this.b.getSettings().setAllowContentAccess(true);
        this.b.setWebViewClient(new a(new WeakReference(this), r7));
        String r8 = this.b.getSettings().getUserAgentString();     // Catch: Exception -> L11
        String r1 = "ZaloSDK";
        if (r8 != null) goto L7;
    L9:
        this.b.getSettings().setUserAgentString(r1);     // Catch: Exception -> L11
    L13:
        this.b.setLayerType(2, null);
        this.b.loadUrl(a(r0));
        return;
    L7:
        if (TextUtils.isEmpty(r8) == true) goto L9;
        r1 = r8 + "ZaloSDK";     // Catch: Exception -> L11
    L11:
        e = move-exception;
        Log.w(e.toString());
        goto L13
    }

    public static e b() {
        e r0 = new e();
        r0.setArguments(new Bundle());
        return r0;
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.c
    protected void a(LoginResponse r2) {
        super.a(r2);
        this.d.removeSessionCookies(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle r1) {
        super.onCreate(r1);
        CookieSyncManager.createInstance(getActivity());
        this.d = CookieManager.getInstance();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater r3, ViewGroup r4, Bundle r5) {
        View r6 = r3.inflate(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(getContext(), "zalosdk_fragment_zalo_web_login", "layout"), r4, false);
        a(r6);
        ProgressBar r7 = (ProgressBar) r6.findViewById(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(getContext(), "zalosdk_progress", "id"));
        this.c = r7;
        r7.setVisibility(8);
        if (getActivity() == null) goto L5;
        getActivity().getWindow().setSoftInputMode(18);
    L5:
        return r6;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        a(getString(com.zing.zalo.zalosdk.core.helper.Utils.getResourceId(getActivity(), "txt_regis_acc", "string")));
        a();
    }
}
