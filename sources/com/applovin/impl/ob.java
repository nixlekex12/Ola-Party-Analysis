package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ob implements AppLovinInterstitialAdDialog {
    protected final com.applovin.impl.sdk.k a;
    private final WeakReference b;
    private final Map c;
    private volatile AppLovinAdLoadListener d;
    private volatile AppLovinAdDisplayListener e;
    private volatile AppLovinAdVideoPlaybackListener f;
    private volatile AppLovinAdClickListener g;
    private volatile com.applovin.impl.sdk.ad.b h;

    class a implements AppLovinAdLoadListener {
        final /* synthetic */ ob a;

        a(ob r1) {
            this.a = r1;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd r2) {
            ob.a(this.a, r2);
            this.a.showAndRender(r2);
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int r2) {
            ob.a(this.a, r2);
        }
    }

    class b implements n9.d {
        final /* synthetic */ Context a;
        final /* synthetic */ AppLovinFullscreenAdViewObserver b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ ob d;

        b(ob r1, Context r2, AppLovinFullscreenAdViewObserver r3, ViewGroup r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.applovin.impl.n9.d
        public void a(n9 r5) {
            if (r.a((Activity) this.a) == false) goto L6;
            com.applovin.impl.sdk.t.h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad when parent activity is finishing");
            ob.a(ob.a(this.d), ob.b(this.d), "Failed to show interstitial: attempting to show ad when parent activity is finishing", null, null);
            return;
        L6:
            this.b.setPresenter(r5);
            r5.a(this.c);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            String r6 = "Failed to show interstitial: presenter threw exception " + th;
            com.applovin.impl.sdk.t.h("InterstitialAdDialogWrapper", r6);
            ob.a(ob.a(this.d), ob.b(this.d), r6, null, null);
        }

        @Override // com.applovin.impl.n9.d
        public void a(String r4, Throwable r5) {
            ob.a(ob.a(this.d), ob.b(this.d), r4, r5, null);
        }
    }

    public ob(AppLovinSdk r2, Context r3) {
        this.c = Collections.synchronizedMap(new HashMap());
        if (r2 == null) goto L10;
        if (r3 == null) goto L8;
        this.a = r2.a();
        this.b = new WeakReference(r3);
        return;
    L8:
        throw new IllegalArgumentException("No context specified");
    L10:
        throw new IllegalArgumentException("No sdk specified");
    }

    static /* synthetic */ com.applovin.impl.sdk.ad.b a(ob r0) {
        return r0.h;
    }

    private String a(AppLovinAd r2, AppLovinAd r3, Context r4) {
        if (r4 != null) goto L6;
        com.applovin.impl.sdk.t.h("InterstitialAdDialogWrapper", "Failed to show interstitial: stale activity reference provided");
        return "Failed to show interstitial: stale activity reference provided";
    L6:
        if (r2 != null) goto L10;
        com.applovin.impl.sdk.t.h("InterstitialAdDialogWrapper", "Unable to retrieve the loaded ad: " + r3);
        return "Unable to retrieve the loaded ad";
    L10:
        if (((AppLovinAdImpl) r2).hasShown() == true) goto L12;
        return null;
    L12:
        if (((Boolean) this.a.a(oj.Y1)).booleanValue() == false) goto L17;
        com.applovin.impl.sdk.t.h("InterstitialAdDialogWrapper", "Attempting to show ad again: " + r2);
        return "Attempting to show ad again";
    L17:
        return null;
    }

    private /* synthetic */ void a(int r2) {
        if (this.d == null) goto L6;
        this.d.failedToReceiveAd(r2);
        return;
    }

    private /* synthetic */ void a(Context r4) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("InterstitialAdDialogWrapper", "Presenting ad in a fullscreen activity");
    L5:
        b(r4);
    }

    private /* synthetic */ void a(final Context r3, long r4) {
        new Handler(r3.getMainLooper()).postDelayed(new c10(this, r3), r4);
    }

    private /* synthetic */ void a(final Context r3, final ViewGroup r4, final AppLovinFullscreenAdViewObserver r5, long r6) {
        new Handler(r3.getMainLooper()).postDelayed(new z00(this, r4, r3, r5), r6);
    }

    private /* synthetic */ void a(ViewGroup r10, Context r11, AppLovinFullscreenAdViewObserver r12) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("InterstitialAdDialogWrapper", "Presenting ad in a containerView(" + r10 + ")");
    L5:
        r10.setBackgroundColor(-16777216);
        n9.a(this.h, this.g, this.e, this.f, this.c, this.a, (Activity) r11, new b(this, r11, r12, r10));
    }

    static /* synthetic */ void a(ob r0, int r1) {
        r0.b(r1);
    }

    static /* synthetic */ void a(ob r0, AppLovinAd r1) {
        r0.b(r1);
    }

    private /* synthetic */ void a(com.applovin.impl.sdk.ad.b r4) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("InterstitialAdDialogWrapper", "Re-showing the current ad after app launch.");
    L5:
        showAndRender(r4);
    }

    private void a(com.applovin.impl.sdk.ad.b r6, final Context r7) {
        h();
        this.a.f().a(r6);
        this.h = r6;
        final long r0 = Math.max(0, ((Long) this.a.a(oj.o2)).longValue());
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("InterstitialAdDialogWrapper", "Presenting ad with delay of " + r0);
    L5:
        a(r6, r7, new a10(this, r7, r0));
    }

    private void a(com.applovin.impl.sdk.ad.b r2, Context r3, final Runnable r4) {
        if (TextUtils.isEmpty(r2.H()) == true) goto L5;
    L11:
        r4.run();
        return;
    L5:
        if (r2.Y0() == false) goto L11;
        if (c4.a(r3) == true) goto L11;
        if ((r3 instanceof Activity) == false) goto L11;
        AlertDialog r5 = new AlertDialog.Builder(r3).setTitle(r2.O()).setMessage(r2.N()).setPositiveButton(r2.M(), null).create();
        r5.setOnDismissListener(new d10(r4));
        r5.show();
    }

    private void a(com.applovin.impl.sdk.ad.b r12, final ViewGroup r13, final AppLovinFullscreenAdViewObserver r14, final Context r15) {
        h();
        this.a.f().a(r12);
        this.h = r12;
        final long r9 = Math.max(0, ((Long) this.a.a(oj.o2)).longValue());
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("InterstitialAdDialogWrapper", "Presenting ad with delay of " + r9);
    L5:
        a(r12, r15, new g10(this, r15, r13, r14, r9));
    }

    public static void a(com.applovin.impl.sdk.ad.b r1, AppLovinAdDisplayListener r2, String r3, Throwable r4, AppLovinFullscreenActivity r5) {
        com.applovin.impl.sdk.t.c("InterstitialAdDialogWrapper", r3, r4);
        if ((r2 instanceof lb) == false) goto L5;
        bc.a(r2, r3);
    L6:
        if (r5 == null) goto L9;
        r5.dismiss();
        return;
    L9:
        return;
    L5:
        bc.b(r2, r1);
        goto L6
    }

    private /* synthetic */ void a(AppLovinAd r2) {
        if (this.d == null) goto L6;
        this.d.adReceived(r2);
        return;
    }

    private void a(AppLovinAd r2, String r3) {
        if (this.e != null) goto L5;
        return;
    L5:
        if ((this.e instanceof lb) == false) goto L7;
        ((lb) this.e).onAdDisplayFailed(r3);
        return;
    L7:
        this.e.adHidden(r2);
    }

    private void a(AppLovinAdLoadListener r3) {
        this.a.i().loadNextAd(AppLovinAdSize.INTERSTITIAL, r3);
    }

    private static /* synthetic */ void a(Runnable r0, DialogInterface r1) {
        r0.run();
    }

    static /* synthetic */ AppLovinAdDisplayListener b(ob r0) {
        return r0.e;
    }

    private void b(final int r2) {
        AppLovinSdkUtils.runOnUiThread(new b10(this, r2));
    }

    private void b(Context r4) {
        Intent r0 = new Intent(r4, AppLovinFullscreenActivity.class);
        r0.putExtra("com.applovin.interstitial.sdk_key", this.a.d0());
        AppLovinFullscreenActivity.parentInterstitialWrapper = this;
        if (this.a.e().a() == null) goto L5;
    L7:
        StrictMode.ThreadPolicy r1 = StrictMode.allowThreadDiskReads();
        if ((r4 instanceof Activity) == false) goto L10;
        r4.startActivity(r0);
        ((Activity) r4).overridePendingTransition(0, 0);
    L11:
        StrictMode.setThreadPolicy(r1);
        return;
    L10:
        r0.addFlags(268435456);
        r4.startActivity(r0);
        goto L11
    L5:
        if (((Boolean) this.a.a(oj.K2)).booleanValue() == false) goto L7;
        r0.addFlags(8388608);
        goto L7
    }

    public static /* synthetic */ void b(ob r0, int r1) {
        r0.a(r1);
    }

    private void b(final AppLovinAd r2) {
        AppLovinSdkUtils.runOnUiThread(new e10(this, r2));
    }

    public static /* synthetic */ void c(ob r0, Context r1, long r2) {
        r0.a(r1, r2);
    }

    public static /* synthetic */ void d(ob r0, Context r1) {
        r0.a(r1);
    }

    private Context e() {
        return (Context) this.b.get();
    }

    public static /* synthetic */ void e(ob r0, AppLovinAd r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void f(Runnable r0, DialogInterface r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void g(ob r0, Context r1, ViewGroup r2, AppLovinFullscreenAdViewObserver r3, long r4) {
        r0.a(r1, r2, r3, r4);
    }

    private void h() {
        if (this.a.e().a() != null) goto L6;
        this.a.F().c(aa.r);
        return;
    }

    public static /* synthetic */ void h(ob r0, ViewGroup r1, Context r2, AppLovinFullscreenAdViewObserver r3) {
        r0.a(r1, r2, r3);
    }

    public static /* synthetic */ void i(ob r0, com.applovin.impl.sdk.ad.b r1) {
        r0.a(r1);
    }

    public void a() {
        this.g = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public AppLovinAdClickListener b() {
        return this.g;
    }

    public AppLovinAdDisplayListener c() {
        return this.e;
    }

    public AppLovinAdVideoPlaybackListener d() {
        return this.f;
    }

    public com.applovin.impl.sdk.ad.b f() {
        return this.h;
    }

    public Map g() {
        return this.c;
    }

    public void i() {
        final com.applovin.impl.sdk.ad.b r0 = this.h;
        long r1 = r0.d();
        if (r0.canExpire() == false) goto L9;
        if (r0.getTimeToLiveMillis() > r1) goto L9;
        r0.setExpired();
        bc.b(this.e, r0);
        return;
    L9:
        if (r1 < 0) goto L12;
        AppLovinSdkUtils.runOnUiThreadDelayed(new f10(this, r0), r1);
        return;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdClickListener(AppLovinAdClickListener r1) {
        this.g = r1;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdDisplayListener(AppLovinAdDisplayListener r1) {
        this.e = r1;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdLoadListener(AppLovinAdLoadListener r1) {
        this.d = r1;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener r1) {
        this.f = r1;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setExtraInfo(String r2, Object r3) {
        if (r2 == null) goto L6;
        this.c.put(r2, r3);
        return;
    L6:
        throw new IllegalArgumentException("No key specified");
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void show() {
        a(new a(this));
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd r5) {
        AppLovinAd r0 = zp.a(r5, this.a);
        Context r1 = e();
        String r2 = a(r0, r5, r1);
        if (StringUtils.isValidString(r2) == false) goto L6;
        a(r5, r2);
        return;
    L6:
        a((com.applovin.impl.sdk.ad.b) r0, r1);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd r5, ViewGroup r6, Lifecycle r7) {
        if (r6 == null) goto L11;
        if (r7 == null) goto L11;
        AppLovinAd r0 = zp.a(r5, this.a);
        Context r1 = e();
        String r2 = a(r0, r5, r1);
        if (StringUtils.isValidString(r2) == false) goto L9;
        a(r5, r2);
        return;
    L9:
        AppLovinFullscreenAdViewObserver r8 = new AppLovinFullscreenAdViewObserver(r7, this, this.a);
        r7.a(r8);
        a((com.applovin.impl.sdk.ad.b) r0, r6, r8, r1);
        return;
    L11:
        com.applovin.impl.sdk.t.h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
        a(r5, "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
    }

    public String toString() {
        return "AppLovinInterstitialAdDialog{}";
    }
}
