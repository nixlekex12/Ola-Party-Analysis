package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Intent;
import android.webkit.WebView;
import com.applovin.impl.c4;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinUserService;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class j implements AppLovinWebViewActivity.EventListener, i.a {
    private static final AtomicBoolean h = null;
    private static WeakReference i;
    private final k a;
    private final t b;
    private AppLovinUserService.OnConsentDialogDismissListener c;
    private i d;
    private WeakReference e;
    private com.applovin.impl.p f;
    private AtomicBoolean g;

    class a extends com.applovin.impl.p {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r3) {
            j.a(this.a, new WeakReference(r3));
        }
    }

    class b extends com.applovin.impl.p {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r3) {
            if ((r3 instanceof AppLovinWebViewActivity) == true) goto L5;
            return;
        L5:
            if (this.a.f() == true) goto L7;
        L8:
            AppLovinWebViewActivity r4 = (AppLovinWebViewActivity) r3;
            j.a(new WeakReference(r4));
            r4.loadUrl((String) j.a(this.a).a(oj.h0), this.a);
        L9:
            j.d().set(false);
            return;
        L7:
            if (j.c().get() == r3) goto L9;
            goto L8
        }
    }

    static {
        h = new AtomicBoolean();
    }

    j(k r3) {
        this.e = new WeakReference(null);
        this.g = new AtomicBoolean();
        this.a = r3;
        this.b = r3.L();
        if (r3.H() == null) goto L5;
        this.e = new WeakReference(r3.H());
    L5:
        k.a(k.k()).a(new a(this));
        this.d = new i(this, r3);
    }

    static /* synthetic */ k a(j r0) {
        return r0.a;
    }

    static /* synthetic */ WeakReference a(j r0, WeakReference r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ WeakReference a(WeakReference r0) {
        i = r0;
        return r0;
    }

    private /* synthetic */ void a(long r4) {
        if (t.a() == false) goto L5;
        this.b.a("ConsentDialogManager", "Scheduling repeating consent alert");
    L5:
        this.d.a(r4, this.a, this);
    }

    private /* synthetic */ void a(Activity r2) {
        a(r2, null);
    }

    public static /* synthetic */ void a(j r0, AppLovinUserService.OnConsentDialogDismissListener r1, Activity r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(AppLovinUserService.OnConsentDialogDismissListener r3, Activity r4) {
        if (a(this.a) == true) goto L5;
    L9:
        if (r3 == null) goto L12;
        r3.onDismiss();
        return;
    L12:
        return;
    L5:
        if (h.getAndSet(true) == true) goto L9;
        this.e = new WeakReference(r4);
        this.c = r3;
        this.f = new b(this);
        this.a.e().a(this.f);
        Intent r5 = new Intent(r4, AppLovinWebViewActivity.class);
        r5.putExtra("sdk_key", this.a.d0());
        r5.putExtra("immersive_mode_on", (Serializable) this.a.a(oj.i0));
        r4.startActivity(r5);
    }

    private /* synthetic */ void a(String r4) {
        WebView r0 = zp.a(k.k(), "preloading consent dialog", true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.loadUrl(r4);
    }

    private void a(boolean r1, long r2) {
        e();
        if (r1 == false) goto L6;
        b(r2);
        return;
    }

    private boolean a(k r4) {
        if (f() == false) goto L8;
        String r5 = "Consent dialog already showing";
    L5:
        t.h("AppLovinSdk", r5);
        return false;
    L8:
        if (c4.a(k.k()) == true) goto L11;
        r5 = "No internet available, skip showing of consent dialog";
        goto L5
    L11:
        if (((Boolean) r4.a(oj.g0)).booleanValue() == true) goto L17;
        if (t.a() == false) goto L15;
        this.b.b("ConsentDialogManager", "Blocked publisher from showing consent dialog");
    L15:
        return false;
    L17:
        if (StringUtils.isValidString((String) r4.a(oj.h0)) == false) goto L19;
        return true;
    L19:
        if (t.a() == false) goto L21;
        this.b.b("ConsentDialogManager", "AdServer returned empty consent dialog URL");
    L21:
        return false;
    }

    public static /* synthetic */ void b(j r0, long r1) {
        r0.a(r1);
    }

    static /* synthetic */ WeakReference c() {
        return i;
    }

    public static /* synthetic */ void c(j r0, String r1) {
        r0.a(r1);
    }

    static /* synthetic */ AtomicBoolean d() {
        return h;
    }

    public static /* synthetic */ void d(j r0, Activity r1) {
        r0.a(r1);
    }

    private void e() {
        this.a.e().b(this.f);
        if (f() == false) goto L10;
        AppLovinWebViewActivity r0 = (AppLovinWebViewActivity) i.get();
        i = null;
        if (r0 == null) goto L11;
        r0.finish();
        AppLovinUserService.OnConsentDialogDismissListener r1 = this.c;
        if (r1 == null) goto L12;
        r1.onDismiss();
        this.c = null;
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.applovin.impl.sdk.i.a
    public void a() {
    }

    public void a(final Activity r2, final AppLovinUserService.OnConsentDialogDismissListener r3) {
        r2.runOnUiThread(new s0(this, r3, r2));
    }

    @Override // com.applovin.impl.sdk.i.a
    public void b() {
        final Activity r0 = (Activity) this.e.get();
        if (r0 == null) goto L6;
        Long r1 = (Long) this.a.a(oj.j0);
        AppLovinSdkUtils.runOnUiThreadDelayed(new q0(this, r0), r1.longValue());
        return;
    }

    public void b(final long r2) {
        AppLovinSdkUtils.runOnUiThread(new r0(this, r2));
    }

    boolean f() {
        WeakReference r0 = i;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.get() == null) goto L7;
        return true;
    }

    public void g() {
        if (this.g.getAndSet(true) == false) goto L5;
        return;
    L5:
        final String r0 = (String) this.a.a(oj.h0);
        AppLovinSdkUtils.runOnUiThread(new p0(this, r0));
    }

    @Override // com.applovin.sdk.AppLovinWebViewActivity.EventListener
    public void onReceivedEvent(String r3) {
        if ("accepted".equalsIgnoreCase(r3) == false) goto L6;
        AppLovinPrivacySettings.setHasUserConsent(true, k.k());
        e();
        return;
    L6:
        if ("rejected".equalsIgnoreCase(r3) == false) goto L10;
        AppLovinPrivacySettings.setHasUserConsent(false, k.k());
        boolean r4 = ((Boolean) this.a.a(oj.k0)).booleanValue();
        k r0 = this.a;
        oj r1 = oj.p0;
    L8:
        a(r4, ((Long) r0.a(r1)).longValue());
        return;
    L10:
        if ("closed".equalsIgnoreCase(r3) == false) goto L13;
        r4 = ((Boolean) this.a.a(oj.l0)).booleanValue();
        r0 = this.a;
        r1 = oj.q0;
        goto L8
    L13:
        if ("dismissed_via_back_button".equalsIgnoreCase(r3) == false) goto L17;
        r4 = ((Boolean) this.a.a(oj.m0)).booleanValue();
        r0 = this.a;
        r1 = oj.r0;
        goto L8
    }
}
