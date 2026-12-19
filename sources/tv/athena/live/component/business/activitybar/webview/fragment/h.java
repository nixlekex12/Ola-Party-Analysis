package tv.athena.live.component.business.activitybar.webview.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.athena.live.api.activitybar.bean.ActivityBarConfig;
import tv.athena.live.api.activitybar.bean.WebViewFeature;
import tv.athena.live.api.activitybar.service.IJsApiModule;
import tv.athena.live.api.activitybar.service.IJsSupportWebApi;
import tv.athena.live.api.activitybar.service.IWebViewFragment;
import tv.athena.live.api.activitybar.service.IWebViewUIClient;

/* JADX INFO: loaded from: classes12.dex */
public class h extends Fragment implements IWebViewFragment {
    private String A;
    private String B;
    private WebView h;
    private final WebViewFeature i;
    private String j;
    private String k;
    private View l;
    private View m;
    private Bundle n;
    private boolean o;
    private boolean p;
    private WebViewClient q;
    private WebChromeClient r;
    private DownloadListener s;
    private IWebViewUIClient t;
    private tv.athena.live.component.business.activitybar.webview.jsapi.b u;
    private IJsSupportWebApi v;
    private ValueCallback<Uri> w;
    private Handler x;
    private ActivityBarConfig y;
    private FrameLayout z;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ValueCallback b;
        final /* synthetic */ h c;

        a(h r1, String r2, ValueCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.f(this.c) == null) goto L13;
            h.f(this.c).evaluateJavascript(this.a, this.b);     // Catch: Exception -> L6
            return;
        L6:
            e = move-exception;
            tv.athena.live.utils.a.d("WebViewFragment", "", e);
            if (h.f(this.c) == null) goto L14;
            h.f(this.c).getSettings().setAllowContentAccess(false);
            h.f(this.c).getSettings().setGeolocationEnabled(false);
            h.f(this.c).getSettings().setAllowFileAccess(false);
            h.f(this.c).loadUrl(this.a);
            return;
        L14:
            return;
        }
    }

    class b extends WebChromeClient {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView r2, String r3) {
            if (h.g(this.a) == null) goto L8;
            if (h.g(this.a).getIActivityBarUI() == null) goto L8;
            h.g(this.a).getIActivityBarUI().onReceivedTitle(r2, r3);
        L8:
            if (h.h(this.a) == null) goto L10;
            h.h(this.a).onReceivedTitle(r2, r3);
        L10:
            super.onReceivedTitle(r2, r3);
        }

        public void openFileChooser(ValueCallback r1, String r2) {
            h.i(this.a, r1);
        }

        public void openFileChooser(ValueCallback<Uri> r1, String r2, String r3) {
            h.i(this.a, r1);
        }
    }

    class c extends WebViewClient {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r2, String r3) {
            if (h.g(this.a) == null) goto L8;
            if (h.g(this.a).getIActivityBarUI() == null) goto L8;
            h.g(this.a).getIActivityBarUI().onPageFinished(r2, r3);
        L8:
            if (h.h(this.a) == null) goto L10;
            h.h(this.a).onPageFinished(r2, r3);
        L10:
            super.onPageFinished(r2, r3);
            if (h.f(this.a) == null) goto L13;
            h.f(this.a).getSettings().setBlockNetworkImage(false);
        L13:
            this.a.F();
            this.a.hideLoading();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r2, String r3, Bitmap r4) {
            this.a.showLoading();
            if (h.g(this.a) == null) goto L8;
            if (h.g(this.a).getIActivityBarUI() == null) goto L8;
            h.g(this.a).getIActivityBarUI().onPageStarted(r2, r3, r4);
        L8:
            if (h.h(this.a) == null) goto L10;
            h.h(this.a).onPageStarted(r2, r3, r4);
        L10:
            super.onPageStarted(r2, r3, r4);
            if (r3 != null) goto L13;
            return;
        L13:
            if (r3.contains("file://") == true) goto L17;
            h.k(this.a, r3);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
            tv.athena.live.utils.a.g("WebViewFragment", "onReceivedSslError error=" + r5);
            if (h.g(this.a) != null) goto L5;
            return;
        L5:
            if (h.g(this.a).getErrorCallback() == null) goto L9;
            h.g(this.a).getErrorCallback().onReceivedSslError(r3, r4, r5);
            return;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r1, RenderProcessGoneDetail r2) {
            h.l(this.a);
            h.m(this.a);
            this.a.I();
            this.a.H();
            h.f(this.a).loadUrl(h.j(this.a));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView r3, KeyEvent r4) {
            if (r4.getKeyCode() != 4) goto L7;
            return true;
        L7:
            return super.shouldOverrideKeyEvent(r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r4, String r5) {
            if (h.g(this.a) != null) goto L5;
        L7:
            boolean r0 = false;
        L9:
            if (r0 == false) goto L12;
            return true;
        L12:
            if (h.h(this.a) == null) goto L14;
            r0 = h.h(this.a).shouldOverrideUrlLoading(r4, r5);
        L14:
            if (r0 == false) goto L17;
            return true;
        L17:
            if (tv.athena.util.c.a(r5) == false) goto L19;
        L21:
            if (r4 == null) goto L31;
            if (tv.athena.util.c.a(r5) == true) goto L31;
            if (r5.startsWith("http://") == false) goto L27;
        L28:
            r4.loadUrl(r5);
            return true;
        L27:
            if (r5.startsWith("https://") == true) goto L28;
        L31:
            return super.shouldOverrideUrlLoading(r4, r5);
        L19:
            if (r5.startsWith("http") == false) goto L21;
            h.k(this.a, r5);
            goto L21
        L5:
            if (h.g(this.a).getIActivityBarUI() == null) goto L7;
            r0 = h.g(this.a).getIActivityBarUI().shouldOverrideUrlLoading(r4, r5);
            goto L9
        }
    }

    class d implements DownloadListener {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String r4, String r5, String r6, String r7, long r8) {
            tv.athena.live.utils.a.f("WebViewFragment", "url=" + r4);
            tv.athena.live.utils.a.f("WebViewFragment", "userAgent=" + r5);
            tv.athena.live.utils.a.f("WebViewFragment", "contentDisposition=" + r6);
            tv.athena.live.utils.a.f("WebViewFragment", "mimetype=" + r7);
            tv.athena.live.utils.a.f("WebViewFragment", "contentLength=" + r8);
            Intent r9 = new Intent("android.intent.action.VIEW", Uri.parse(r4));
            if (this.a.getActivity() != null) goto L5;
            return;
        L5:
            if (r9.resolveActivity(this.a.getActivity().getPackageManager()) == null) goto L7;
            this.a.startActivity(r9);
            return;
        L7:
            tv.athena.live.utils.a.f("WebViewFragment", "can not found activity by this intent:" + r9);
            if (h.g(this.a) != null) goto L10;
            return;
        L10:
            if (h.g(this.a).getErrorCallback() == null) goto L16;
            h.g(this.a).getErrorCallback().onError(11);
            return;
        }
    }

    class e {
        Activity a;
        final /* synthetic */ h b;

        e(h r1, Activity r2) {
            this.b = r1;
            this.a = r2;
        }

        @JavascriptInterface
        public void finishActivity() {
            this.a.finish();
        }
    }

    public h() {
        this.p = true;
        this.x = new Handler(Looper.getMainLooper());
        this.A = "AndroidJSInterfaceV2";
        this.i = new WebViewFeature();
    }

    private void A(String r5, HashMap<String, String> r6) {
        WebView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        this.k = r5;
        boolean r1 = true;
        r0.getSettings().setBlockNetworkImage(true);
        if (this.h.getUrl() != null) goto L8;
    L12:
        r1 = false;
    L13:
        if (r1 == false) goto L15;
        this.h.reload();
        return;
    L15:
        this.h.loadUrl(r5, r6);
        return;
    L8:
        if (this.k.equals(this.h.getUrl()) == true) goto L13;
        if (this.h.getUrl().equals(this.k + "#/") == false) goto L12;
        goto L12
    }

    public static h B(Context r2, String r3, int r4) {
        h r5 = new h();
        Bundle r0 = new Bundle();
        r0.putString("load_url", tv.athena.live.component.business.activitybar.webview.util.a.a(r3));
        r0.putInt("web_view_feature", r4);
        r5.setArguments(r0);
        return r5;
    }

    public static h C(Context r2, String r3, String r4, WebViewFeature r5) {
        h r6 = new h();
        Bundle r0 = new Bundle();
        r0.putString("load_url", tv.athena.live.component.business.activitybar.webview.util.a.a(r3));
        r0.putString("load_data", r4);
        r0.putInt("web_view_feature", r5.getFeatureValue());
        r6.setArguments(r0);
        return r6;
    }

    public static h D(Context r1, String r2, WebViewFeature r3) {
        return C(r1, r2, "", r3);
    }

    private void G() {
        WebView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        this.u = new tv.athena.live.component.business.activitybar.webview.jsapi.b(r0, this.v);
        ActivityBarConfig r1 = this.y;
        if (r1 != null) goto L8;
    L18:
        ActivityBarConfig r2 = this.y;
        if (r2 != null) goto L21;
    L23:
        this.h.addJavascriptInterface(this.u, this.A);
        return;
    L21:
        if (TextUtils.isEmpty(r2.getJsRegisterName()) == true) goto L23;
        this.A = this.y.getJsRegisterName();
        goto L23
    L8:
        if (r1.getIJsApiModules() == null) goto L18;
        if (this.y.getIJsApiModules().size() <= 0) goto L18;
        Iterator<IJsApiModule> r3 = this.y.getIJsApiModules().iterator();
    L13:
        if (r3.hasNext() == false) goto L18;
        IJsApiModule r4 = r3.next();
        if (r4 == null) goto L13;
        this.u.a(r4);
        goto L13
    }

    public static /* synthetic */ void a(h r0, String[] r1, int r2) {
        r0.u(r1, r2);
    }

    public static /* synthetic */ void b(h r0, int r1, int r2, String r3) {
        r0.w(r1, r2, r3);
    }

    public static /* synthetic */ boolean c(View r0) {
        return t(r0);
    }

    public static /* synthetic */ void d(h r0, int r1, Intent r2) {
        r0.v(r1, r2);
    }

    public static /* synthetic */ void e(h r0, String r1, int r2) {
        r0.x(r1, r2);
    }

    static /* synthetic */ WebView f(h r0) {
        return r0.h;
    }

    static /* synthetic */ ActivityBarConfig g(h r0) {
        return r0.y;
    }

    static /* synthetic */ IWebViewUIClient h(h r0) {
        return r0.t;
    }

    static /* synthetic */ ValueCallback i(h r0, ValueCallback r1) {
        r0.w = r1;
        return r1;
    }

    static /* synthetic */ String j(h r0) {
        return r0.k;
    }

    static /* synthetic */ String k(h r0, String r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ void l(h r0) {
        r0.n();
    }

    static /* synthetic */ void m(h r0) {
        r0.G();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void n() {
        if (this.h != null) goto L6;
        tv.athena.live.utils.a.g("WebViewFragment", "warnning: fail apply webview feature, target webview is null.");
        return;
    L6:
        this.p = this.i.isSupportFeature(32);
        if (this.i.isSupportFeature(16) == false) goto L39;
        this.h.setBackgroundColor(0);
        if (this.h.getBackground() == null) goto L39;
        this.h.getBackground().setAlpha(0);
    L39:
    L17:
        th = move-exception;
        tv.athena.live.utils.a.d("WebViewFragment", "", th);
    L19:
        int r3 = 2;
        if (this.i.isSupportFeature(2) == false) goto L22;
        WebSettings r1 = this.h.getSettings();
        r3 = -1;
    L23:
        r1.setCacheMode(r3);
        if (this.i.isSupportFeature(4) == false) goto L27;
        this.h.clearFormData();
    L27:
        if (this.i.isSupportFeature(8) == false) goto L30;
        this.h.clearHistory();
    L30:
        if (this.i.isSupportFeature(64) == false) goto L34;
        WebView r2 = this.h;
        if ((r2 instanceof View) == false) goto L34;
        r2.setOnLongClickListener(new tv.athena.live.component.business.activitybar.webview.fragment.d());
    L34:
        this.h.getSettings().setBuiltInZoomControls(false);
        this.h.getSettings().setUseWideViewPort(true);
        this.h.getSettings().setDomStorageEnabled(true);
        this.h.getSettings().setMixedContentMode(0);
        this.h.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        if (tv.athena.util.c.a(tv.athena.live.component.business.activitybar.webview.a.a()) == true) goto L41;
        this.h.getSettings().setUserAgentString(this.h.getSettings().getUserAgentString() + " " + tv.athena.live.component.business.activitybar.webview.a.a());
        return;
    L41:
        return;
    L22:
        r1 = this.h.getSettings();
        goto L23
    L13:
        if (this.i.isSupportFeature(1) == false) goto L15;
        this.h.addJavascriptInterface(new e(this, getActivity()), "YYClient");     // Catch: Throwable -> L17
        this.h.getSettings().setJavaScriptEnabled(true);     // Catch: Throwable -> L17
    L38:
        goto L19
    L15:
        this.h.getSettings().setJavaScriptEnabled(false);     // Catch: Throwable -> L17
        goto L38
    }

    private String o() {
        return this.k;
    }

    private void q(int r5, int r6, Intent r7) {
        WebView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        final int r1 = 0;
        if (r0.getSettings() == null) goto L9;
        this.h.getSettings().setAllowContentAccess(false);
        this.h.getSettings().setGeolocationEnabled(false);
    L9:
        if (this.h.getSettings() == null) goto L14;
        if (this.h.getSettings().getJavaScriptEnabled() == false) goto L14;
        this.h.getSettings().setAllowFileAccess(false);
        this.h.getSettings().setAllowFileAccessFromFileURLs(false);
        this.h.getSettings().setAllowUniversalAccessFromFileURLs(false);
    L14:
        if (r6 == 0) goto L24;
        if (r7 == null) goto L24;
        switch(r5) {
            case 6101: goto L22;
            case 6102: goto L21;
            case 6103: goto L20;
            default: goto L19;
        };
    L19:
        final String[] r8 = new String[0];
    L23:
        tv.athena.live.component.business.activitybar.webview.util.c.a().b(new tv.athena.live.component.business.activitybar.webview.fragment.c(this, r8, r1), 0);
        return;
    L20:
        r8 = r7.getStringArrayExtra("portrait_clip_key");
        r1 = 3;
        goto L23
    L21:
        r8 = new String[]{r7.getStringExtra("portrait_clip_key")};
        r1 = 2;
        goto L23
    L22:
        r8 = r7.getStringArrayExtra("portrait_clip_key");
        r1 = 1;
    L24:
        String r9 = String.format("javascript:try{window.unifiedResultToWeb('%s','{\"code\":%s,\"message\":\"%s\",\"data\":%s}');}catch(e){if(console)console.log(e)}", new Object[]{0, 2, "", "[]"});
        tv.athena.live.utils.a.f("WebViewFragment", "[handlePictureTaker].[cancel]");
        this.h.loadUrl(r9);
    }

    private String r(String[] r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length <= 0) goto L21;
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L7:
        if (r1 >= r4.length) goto L13;
        JSONObject r2 = tv.athena.live.component.business.activitybar.webview.util.d.c(r4[r1]);
        if (r2 == null) goto L11;
        r0.put(r2);
    L11:
        r1 = r1 + 1;
        goto L7
    L13:
        if (r0.length() <= 0) goto L22;
        tv.athena.live.utils.a.f("handleThumbnailRetToWeb", "[ReturnBase64ImgToWeb].imgSizes=" + r0.length());
        return r0.toString();
    L22:
        return null;
    L21:
        return null;
    }

    private void s(final int r4, int r5, final Intent r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r5 != (-1)) goto L8;
        tv.athena.live.component.business.activitybar.webview.util.c.a().b(new tv.athena.live.component.business.activitybar.webview.fragment.e(this, r4, r6), 0);
        return;
    }

    private static /* synthetic */ boolean t(View r0) {
        return true;
    }

    private /* synthetic */ void u(String[] r4, final int r5) {
        if (tv.athena.util.c.b(r4) == false) goto L5;
        final int r6 = 2;
        final String r0 = "[]";
    L6:
        Handler r1 = this.x;
        if (r1 == null) goto L10;
        r1.post(new g(this, r5, r6, r0));
        return;
    L10:
        return;
    L5:
        r0 = tv.athena.live.component.business.activitybar.webview.util.d.b(r4);
        r6 = 1;
        goto L6
    }

    private /* synthetic */ void v(int r5, Intent r6) {
        final int r1 = 0;
        if (r5 != 2010) goto L5;
        final String r7 = r(r6.getStringArrayExtra("portrait_clip_key"));
        r1 = 3;
    L15:
        Handler r8 = this.x;
        if (r8 == null) goto L19;
        r8.post(new f(this, r7, r1));
        return;
    L19:
        return;
    L5:
        if (r5 != 2011) goto L7;
        r7 = r(r6.getStringArrayExtra("portrait_clip_key"));
        r1 = 2;
        goto L15
    L7:
        if (r5 != 3010) goto L9;
        r7 = r(new String[]{r6.getStringExtra("portrait_clip_key")});
        r1 = 4;
        goto L15
    L9:
        if (r5 == 3011) goto L11;
        r7 = null;
        goto L15
    L11:
        r7 = r(new String[]{r6.getStringExtra("portrait_clip_key")});
        r1 = 5;
        goto L15
    }

    private /* synthetic */ void w(int r4, int r5, String r6) {
        if (this.h == null) goto L6;
        String r7 = String.format("javascript:try{window.unifiedResultToWeb('%s','{\"code\":%s,\"message\":\"%s\",\"data\":%s}');}catch(e){if(console)console.log(e)}", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), "", r6});
        tv.athena.live.utils.a.f("WebViewFragment", "[handlePictureTaker].type=" + r4 + ",len=" + r7.length());
        this.h.loadUrl(r7);
        return;
    }

    private /* synthetic */ void x(String r4, int r5) {
        if (tv.athena.util.c.a(r4) == false) goto L5;
        return;
    L5:
        if (this.h == null) goto L10;
        if (r5 == 0) goto L11;
        String r6 = String.format("javascript:try{window.unifiedResultToWeb('%s',JSON.parse('%s'));}catch(e){if(console)console.log(e)}", new Object[]{Integer.valueOf(r5), r4});
        tv.athena.live.utils.a.f("WebViewFragment", "[base64ImageToWeb].type=" + r5 + ",len=" + r6.length());
        this.h.loadUrl(r6);
        return;
    L11:
        return;
    }

    private void y(String r4) {
        WebView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.getSettings().setBlockNetworkImage(true);
        this.h.loadData(r4, "text/html", "utf-8");
    }

    private void z(String r5) {
        WebView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        this.k = r5;
        boolean r1 = true;
        r0.getSettings().setBlockNetworkImage(true);
        if (this.h.getUrl() != null) goto L8;
    L12:
        r1 = false;
    L13:
        if (r1 == false) goto L15;
        this.h.reload();
        return;
    L15:
        this.h.loadUrl(r5);
        return;
    L8:
        if (this.k.equals(this.h.getUrl()) == true) goto L13;
        if (this.h.getUrl().equals(this.k + "#/") == false) goto L12;
        goto L12
    }

    public void E(ActivityBarConfig r1) {
        this.y = r1;
    }

    protected void F() {
        if (this.h != null) goto L6;
        return;
    L6:
        if (this.s != null) goto L8;
        this.s = new d(this);
    L8:
        this.h.setDownloadListener(this.s);
    }

    protected void H() {
        if (this.h != null) goto L6;
        return;
    L6:
        if (this.r != null) goto L8;
        this.r = new b(this);
    L8:
        this.h.setWebChromeClient(this.r);
    }

    protected void I() {
        if (this.h != null) goto L6;
        return;
    L6:
        if (this.q != null) goto L8;
        this.q = new c(this);
    L8:
        this.h.setWebViewClient(this.q);
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void addJsApiModule(IJsApiModule r2) {
        tv.athena.live.component.business.activitybar.webview.jsapi.b r0 = this.u;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    @SuppressLint({"JavascriptInterface"})
    public void addJsInterface(Object r2, String r3) {
        WebView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.addJavascriptInterface(r2, r3);
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public Fragment getFragment() {
        return this;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public WebView getWebView() {
        return this.h;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void hideLoading() {
        ActivityBarConfig r0 = this.y;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        if (this.p == false) goto L14;
        this.l.setVisibility(8);
        return;
    L14:
        return;
    L5:
        if (r0.getIActivityBarUI() == null) goto L7;
        r1 = this.y.getIActivityBarUI().hideDialog();
        goto L8
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void loadJavaScript(String r3, ValueCallback<String> r4) {
        this.x.post(new a(this, r3, r4));
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void loadUrl(String r2) {
        if (this.h != null) goto L7;
        this.B = r2;
        return;
    L7:
        if (tv.athena.util.c.a(r2) == false) goto L14;
        ActivityBarConfig r3 = this.y;
        if (r3 != null) goto L11;
        return;
    L11:
        if (r3.getErrorCallback() == null) goto L17;
        this.y.getErrorCallback().onError(10);
        return;
    L17:
        return;
    L14:
        z(tv.athena.live.component.business.activitybar.webview.util.a.a(r2));
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void loadUrl(String r2, HashMap<String, String> r3) {
        if (this.h != null) goto L6;
        return;
    L6:
        if (tv.athena.util.c.a(r2) == false) goto L13;
        ActivityBarConfig r4 = this.y;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.getErrorCallback() == null) goto L16;
        this.y.getErrorCallback().onError(10);
        return;
    L16:
        return;
    L13:
        A(tv.athena.live.component.business.activitybar.webview.util.a.a(r2), r3);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle r2) {
        super.onActivityCreated(r2);
        if (r2 == null) goto L5;
        this.k = tv.athena.live.component.business.activitybar.webview.util.a.a(r2.getString("current_url"));
    L5:
        n();
        G();
        I();
        H();
        showLoading();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int r4, int r5, Intent r6) {
        super.onActivityResult(r4, r5, r6);
        if (r4 != 7100) goto L6;
        loadUrl(this.k);
        return;
    L6:
        Uri r2 = null;
        if (r4 != 7200) goto L16;
        WebView r7 = this.h;
        if (r7 == null) goto L34;
        r7.evaluateJavascript("javascript:reshPart()", null);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        tv.athena.live.utils.a.d("WebViewFragment", "", e);
        this.h.loadUrl("javascript:reshPart()");
        return;
    L34:
        return;
    L16:
        if (r4 != 2001) goto L26;
        if (r6 != null) goto L19;
    L22:
        ValueCallback<Uri> r0 = this.w;
        if (r0 == null) goto L26;
        r0.onReceiveValue(r2);
        goto L26
    L19:
        if (r5 != (-1)) goto L22;
        r2 = r6.getData();
    L26:
        if (r4 > 6100) goto L28;
    L30:
        s(r4, r5, r6);
        return;
    L28:
        if (r4 >= 6900) goto L30;
        q(r4, r5, r6);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle r1) {
        super.onCreate(r1);
        this.n = getArguments();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater r1, ViewGroup r2, Bundle r3) {
        View r4 = new View(r2.getContext());
        WebView r5 = this.h;
        if (r5 == null) goto L5;
        r5.destroy();
    L5:
        int r6 = this.n.getInt("web_view_feature");
        if (r6 == 0) goto L8;
        this.i.setFeatureValue(r6);
    L8:
        this.m = r4;
        return r4;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.p == false) goto L5;
        hideLoading();
    L5:
        WebView r0 = this.h;
        if (r0 == null) goto L15;
        r0.removeJavascriptInterface("YYClient");
        this.h.setDownloadListener(null);
        ViewGroup r1 = (ViewGroup) this.h.getParent();
        if (r1 == null) goto L17;
        r1.removeView(this.h);
    L17:
        this.h.stopLoading();     // Catch: Throwable -> L12
        this.u.b();     // Catch: Throwable -> L12
        this.h.removeJavascriptInterface(this.A);     // Catch: Throwable -> L12
        this.h.destroy();     // Catch: Throwable -> L12
    L14:
        this.h = null;
    L12:
        th = move-exception;
        tv.athena.live.utils.a.d("WebViewFragment", "webview destroy error!!!", th);
    L15:
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View r0 = this.m;
        if (r0 != null) goto L5;
    L7:
        FrameLayout r1 = this.z;
        if (r1 == null) goto L11;
        r1.removeAllViews();
        return;
    L11:
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) this.m.getParent()).removeView(this.m);
        goto L7
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        if (this.h != null) goto L5;
        return;
    L5:
        super.onPause();
        this.h.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        this.h.onResume();
        super.onResume();
        String r0 = this.n.getString("load_data");
        if (tv.athena.util.c.a(r0) == true) goto L7;
        y(r0);
        return;
    L7:
        if (tv.athena.util.c.a(this.j) == true) goto L11;
        y(r0);
        return;
    L11:
        if (o() == null) goto L13;
        String r1 = o();
    L17:
        if (TextUtils.isEmpty(r1) == false) goto L19;
        return;
    L19:
        if (r1.equals(this.k) == false) goto L22;
        return;
    L22:
        if (this.n.containsKey("request_header") == false) goto L28;
        HashMap<String, String> r2 = (HashMap) this.n.getSerializable("request_header");
        if (r2 != null) goto L26;
        return;
    L26:
        if (r2.isEmpty() == true) goto L32;
        loadUrl(r1, r2);
        return;
    L32:
        return;
    L28:
        loadUrl(r1);
        return;
    L13:
        r1 = this.n.getString("load_url");
        if (TextUtils.isEmpty(r1) == false) goto L17;
        r1 = this.B;
        goto L17
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle r3) {
        super.onSaveInstanceState(r3);
        r3.putString("current_url", this.h.getUrl());
        r3.putBoolean("WEB_VIEW_PULL", this.o);
    }

    public FrameLayout p() {
        return this.z;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void setDownloadListener(DownloadListener r1) {
        this.s = r1;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void setIJsSupportWebApi(IJsSupportWebApi r1) {
        this.v = r1;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void setLocalUrl(String r1) {
        this.j = r1;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void setWebViewFeature(WebViewFeature r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.i == null) goto L12;
        int r3 = r2.getFeatureValue();
        if (r3 == 0) goto L11;
        this.i.setFeatureValue(r3);
        return;
    L11:
        return;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void setWebViewUIClient(IWebViewUIClient r1) {
        this.t = r1;
    }

    @Override // tv.athena.live.api.activitybar.service.IWebViewFragment
    public void showLoading() {
        ActivityBarConfig r0 = this.y;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        if (this.p == false) goto L14;
        this.l.setVisibility(0);
        return;
    L14:
        return;
    L5:
        if (r0.getIActivityBarUI() == null) goto L7;
        r1 = this.y.getIActivityBarUI().showLoadingDialog();
        goto L8
    }
}
