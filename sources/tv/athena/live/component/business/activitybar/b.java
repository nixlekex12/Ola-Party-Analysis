package tv.athena.live.component.business.activitybar;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.s;
import java.util.Iterator;
import tv.athena.live.api.activitybar.bean.ActivityBarConfig;
import tv.athena.live.api.activitybar.bean.EntryData;
import tv.athena.live.api.activitybar.bean.WebViewFeature;
import tv.athena.live.api.activitybar.service.IJsApiModule;
import tv.athena.live.api.activitybar.service.IWebViewUIClient;
import tv.athena.live.base.manager.d;
import tv.athena.live.component.business.activitybar.webview.fragment.h;

/* JADX INFO: loaded from: classes12.dex */
class b implements tv.athena.live.base.arch.c<tv.athena.live.component.business.activitybar.c> {
    private tv.athena.live.component.business.activitybar.c a;
    private d b;
    private int c;
    private Handler d;
    private ActivityBarConfig e;

    class a extends tv.athena.live.component.business.activitybar.webview.jsapi.d {
        final /* synthetic */ EntryData a;
        final /* synthetic */ b b;

        /* JADX INFO: renamed from: tv.athena.live.component.business.activitybar.b$a$a, reason: collision with other inner class name */
        class RunnableC2849a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ a c;

            RunnableC2849a(a r1, String r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.b.q(this.a, this.b);
            }
        }

        /* JADX INFO: renamed from: tv.athena.live.component.business.activitybar.b$a$b, reason: collision with other inner class name */
        class RunnableC2850b implements Runnable {
            final /* synthetic */ a a;

            RunnableC2850b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.b.g();
            }
        }

        class c implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ a b;

            c(a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.b.k(this.a);
            }
        }

        a(b r1, EntryData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public void closePopupWebView() {
            b.d(this.b).post(new RunnableC2850b(this));
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public Activity getActivity() {
            return b.c(this.b).a();
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public EntryData getEntryData() {
            return this.a;
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public String getOwnerName() {
            return b.e(this.b);
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public long getOwnerUid() {
            return b.c(this.b).b().b().longValue();
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public long getSid() {
            return b.c(this.b).b().d().longValue();
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public void loadJavascript(String r3) {
            b.d(this.b).post(new c(this, r3));
        }

        @Override // tv.athena.live.api.activitybar.service.IJsSupportWebApi
        public void showPopupWebView(String r3, String r4) {
            tv.athena.live.utils.a.f("JavaScriptInterface", "ActivityBarView, showPopupWebView url=" + r3);
            b.d(this.b).post(new RunnableC2849a(this, r3, r4));
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.activitybar.b$b, reason: collision with other inner class name */
    class C2851b implements IWebViewUIClient {
        final /* synthetic */ View a;
        final /* synthetic */ h b;
        final /* synthetic */ b c;

        /* JADX INFO: renamed from: tv.athena.live.component.business.activitybar.b$b$a */
        class a implements Runnable {
            final /* synthetic */ C2851b a;

            a(C2851b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                View r0 = this.a.a;
                if (r0 == null) goto L6;
                r0.setVisibility(0);
                return;
            }
        }

        C2851b(b r1, View r2, h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // tv.athena.live.api.activitybar.service.IWebViewUIClient
        public void onPageFinished(WebView r3, String r4) {
            this.a.postDelayed(new a(this), 400);
            this.b.setWebViewUIClient(null);
        }

        @Override // tv.athena.live.api.activitybar.service.IWebViewUIClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
        }

        @Override // tv.athena.live.api.activitybar.service.IWebViewUIClient
        public void onReceivedTitle(WebView r1, String r2) {
        }

        @Override // tv.athena.live.api.activitybar.service.IWebViewUIClient
        public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
            return false;
        }
    }

    class c implements ValueCallback<String> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        public void a(String r3) {
            tv.athena.live.utils.a.a("ActivityBarView", "onReceiveValue: " + r3);
        }

        @Override // android.webkit.ValueCallback
        public /* bridge */ /* synthetic */ void onReceiveValue(String r1) {
            a(r1);
        }
    }

    public b() {
        this.c = -100;
        this.d = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ d c(b r0) {
        return r0.b;
    }

    static /* synthetic */ Handler d(b r0) {
        return r0.d;
    }

    static /* synthetic */ String e(b r0) {
        return r0.h();
    }

    private String h() {
        Long r0 = this.b.b().b();
        if (r0 != null) goto L7;
        return "";
    L7:
        return String.valueOf(r0);
    }

    private boolean i() {
        if (this.b.a() != null) goto L5;
    L10:
        return true;
    L5:
        if (this.b.a().isDestroyed() == true) goto L10;
        if (this.b.a().isFinishing() == true) goto L10;
        return false;
    }

    private boolean r(Integer r3) {
        if (r3 != null) goto L5;
    L13:
        return false;
    L5:
        if (r3.intValue() <= 0) goto L13;
        View r4 = this.b.a().findViewById(r3.intValue());
        if (r4 == null) goto L13;
        if ((r4 instanceof ViewGroup) == false) goto L13;
        return true;
    }

    @Override // tv.athena.live.base.arch.c
    public void a(androidx.collection.a<String, Integer> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.b == null) goto L9;
        o(r2.get("activity_bar_layout"));
        return;
    }

    @Override // tv.athena.live.base.arch.c
    public /* bridge */ /* synthetic */ void b(tv.athena.live.base.arch.d r1) {
        m((tv.athena.live.component.business.activitybar.c) r1);
    }

    public void f() {
        g();
        ActivityBarConfig r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getIJsApiModules() == null) goto L21;
        Iterator<IJsApiModule> r1 = this.e.getIJsApiModules().iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        IJsApiModule r2 = r1.next();
        if (r2 == null) goto L8;
        r2.release();
        goto L8
    L13:
        this.e.getIJsApiModules().clear();
        return;
    }

    public void g() {
        tv.athena.live.utils.a.a("ActivityBarView", "close");
        if (i() == false) goto L5;
        return;
    L5:
        tv.athena.live.component.business.activitybar.webview.fragment.b r0 = (tv.athena.live.component.business.activitybar.webview.fragment.b) this.b.a().getSupportFragmentManager().findFragmentByTag("WebViewDialogFragment");
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.isAdded() == false) goto L12;
        r0.dismissAllowingStateLoss();
        return;
    }

    public boolean j() {
        if (this.c == (-100)) goto L5;
        return true;
    L5:
        return false;
    }

    public void k(String r2) {
        l(r2, null);
    }

    public void l(String r3, ValueCallback<String> r4) {
        if (i() == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L15;
        h r0 = (h) this.b.a().getSupportFragmentManager().findFragmentByTag("activityBar");
        if (r0 == null) goto L14;
        if (r4 != null) goto L11;
        r4 = new c(this);
    L11:
        r0.loadJavaScript(r3, r4);
        return;
    L14:
        return;
    }

    public void m(tv.athena.live.component.business.activitybar.c r1) {
        this.a = r1;
    }

    public void n(d r1) {
        this.b = r1;
    }

    public void o(Integer r2) {
        if (r(r2) == false) goto L6;
        this.c = r2.intValue();
        return;
    }

    public void p(ActivityBarConfig r4, String r5, EntryData r6) {
        this.e = r4;
        View r0 = this.b.a().findViewById(this.c);
        r0.setVisibility(4);
        WebViewFeature r1 = new WebViewFeature(19);
        if (r4 == null) goto L5;
        r5 = tv.athena.live.component.business.activitybar.webview.c.a(r5, r4.getUrlCommonParams());
    L5:
        h r7 = h.D(this.b.a().getApplication(), r5, r1);
        r7.E(r4);
        r7.setIJsSupportWebApi(new a(this, r6));
        s r8 = this.b.a().getSupportFragmentManager().beginTransaction();
        r8.q(this.c, r7, "activityBar");
        r8.i();
        r7.setWebViewUIClient(new C2851b(this, r0, r7));
    }

    public void q(String r4, String r5) {
        if (tv.athena.util.c.a(r4) == false) goto L5;
        return;
    L5:
        if (i() == true) goto L25;
        WebViewFeature r1 = new WebViewFeature(115);
        ActivityBarConfig r2 = this.e;
        if (r2 == null) goto L10;
        r4 = tv.athena.live.component.business.activitybar.webview.c.a(r4, r2.getUrlCommonParams());
    L10:
        tv.athena.live.component.business.activitybar.webview.fragment.b r6 = tv.athena.live.component.business.activitybar.webview.fragment.b.e(r4, r1.getFeatureValue(), r5);
        r6.h(this.e);     // Catch: IllegalStateException -> L19
        r6.i(h());     // Catch: IllegalStateException -> L19
        if (this.b.b().d() == null) goto L14;
        r6.k(this.b.b().d().longValue());     // Catch: IllegalStateException -> L19
    L14:
        r6.j(this.b.b().b().longValue());     // Catch: IllegalStateException -> L19
        if (r6.isAdded() == true) goto L17;
        r6.show(this.b.a().getSupportFragmentManager(), "WebViewDialogFragment");     // Catch: IllegalStateException -> L19
        return;
    L17:
        tv.athena.live.utils.a.f("ActivityBarView", "DialogFragment is add");     // Catch: IllegalStateException -> L19
        return;
    L19:
        e = move-exception;
        tv.athena.live.utils.a.b("ActivityBarView", "mWebViewDialogFragment.show error ", e);
        return;
    }
}
