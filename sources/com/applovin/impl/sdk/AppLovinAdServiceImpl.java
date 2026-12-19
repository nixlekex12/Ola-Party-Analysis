package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.ar;
import com.applovin.impl.bc;
import com.applovin.impl.c4;
import com.applovin.impl.h8;
import com.applovin.impl.mb;
import com.applovin.impl.n9;
import com.applovin.impl.nm;
import com.applovin.impl.oj;
import com.applovin.impl.pm;
import com.applovin.impl.qj;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.tm;
import com.applovin.impl.up;
import com.applovin.impl.xl;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdServiceImpl implements AppLovinAdService, com.applovin.impl.sdk.a.InterfaceC0138a {
    private final k a;
    private final t b;
    private final Map c;
    private final Object d;
    private final Map e;
    private final AtomicReference f;

    class a implements ArrayService.DirectDownloadListener {
        final /* synthetic */ com.applovin.impl.sdk.ad.b a;
        final /* synthetic */ Uri b;
        final /* synthetic */ n9 c;
        final /* synthetic */ Context d;
        final /* synthetic */ AppLovinAdServiceImpl e;

        a(AppLovinAdServiceImpl r1, com.applovin.impl.sdk.ad.b r2, Uri r3, n9 r4, Context r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDismissed() {
            AppLovinAdServiceImpl.a(this.e).f0().resumeForClick();
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDisplayed() {
            AppLovinAdServiceImpl.a(this.e).f0().pauseForClick();
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            AppLovinAdServiceImpl.b(this.e);
            if (t.a() == false) goto L5;
            AppLovinAdServiceImpl.b(this.e).a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
        L5:
            AppLovinAdServiceImpl.a(this.e, this.a, this.b, this.c, this.d);
        }
    }

    class b implements ArrayService.DirectDownloadListener {
        final /* synthetic */ com.applovin.impl.adview.a a;
        final /* synthetic */ com.applovin.impl.sdk.ad.b b;
        final /* synthetic */ AppLovinAdView c;
        final /* synthetic */ Uri d;
        final /* synthetic */ AppLovinAdServiceImpl e;

        b(AppLovinAdServiceImpl r1, com.applovin.impl.adview.a r2, com.applovin.impl.sdk.ad.b r3, AppLovinAdView r4, Uri r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDismissed() {
            if (this.a == null) goto L6;
            AppLovinAdServiceImpl.a(this.e).f0().resumeForClick();
            bc.a(this.a.e(), this.b, this.c);
            return;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onAppDetailsDisplayed() {
            AppLovinAdServiceImpl.a(this.e).f0().pauseForClick();
            com.applovin.impl.adview.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.x();
            bc.c(this.a.e(), this.b, this.c);
            return;
        }

        @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
        public void onFailure() {
            AppLovinAdServiceImpl.b(this.e);
            if (t.a() == false) goto L5;
            AppLovinAdServiceImpl.b(this.e).a("AppLovinAdService", "Could not execute Direct Install/Direct Download - falling back to normal click logic");
        L5:
            AppLovinAdServiceImpl.a(this.e, this.b, this.c, this.a, this.d);
        }
    }

    private class c implements mb {
        private AppLovinAdLoadListener a;
        final /* synthetic */ AppLovinAdServiceImpl b;

        public c(AppLovinAdServiceImpl r1, AppLovinAdLoadListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd r3) {
            if ((r3 instanceof com.applovin.impl.sdk.ad.c) == true) goto L8;
            AppLovinAdImpl r4 = (AppLovinAdImpl) r3;
            AppLovinAdServiceImpl.a(this.b).g().a(r4);
            if (r4.canExpire() == false) goto L7;
            AppLovinAdServiceImpl.a(this.b).f().a(r4, this.b);
        L7:
            r3 = new com.applovin.impl.sdk.ad.c(r4.getAdZone(), AppLovinAdServiceImpl.a(this.b));
        L8:
            AppLovinAdLoadListener r0 = this.a;
            if (r0 == null) goto L12;
            r0.adReceived(r3);
            return;
        L12:
            if (((Boolean) AppLovinAdServiceImpl.a(this.b).a(oj.D)).booleanValue() == true) goto L15;
            return;
        L15:
            throw new IllegalStateException("Unable to notify listener about ad load");
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int r3) {
            failedToReceiveAdV2(new AppLovinError(r3, ""));
        }

        @Override // com.applovin.impl.mb
        public void failedToReceiveAdV2(AppLovinError r3) {
            AppLovinAdServiceImpl.a(this.b, r3, this.a);
            this.a = null;
        }
    }

    private class d implements mb {
        private final com.applovin.impl.h0 a;
        private final e b;
        private final int c;
        final /* synthetic */ AppLovinAdServiceImpl d;

        private d(AppLovinAdServiceImpl r1, com.applovin.impl.h0 r2, e r3) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            if (Boolean.parseBoolean(AppLovinAdServiceImpl.a(r1).g0().getExtraParameters().get("disable_auto_retries")) == false) goto L5;
            int r4 = -1;
        L6:
            this.c = r4;
            return;
        L5:
            r4 = ((Integer) AppLovinAdServiceImpl.a(r1).a(oj.G)).intValue();
            goto L6
        }

        /* synthetic */ d(AppLovinAdServiceImpl r1, com.applovin.impl.h0 r2, e r3, a r4) {
            this(r1, r2, r3);
        }

        private /* synthetic */ void a() {
            AppLovinAdServiceImpl.a(this.d, this.a, this);
        }

        public static /* synthetic */ void a(d r0) {
            r0.a();
        }

        private boolean a(AppLovinAdSize r3) {
            if (r3 != null) goto L6;
            return ((Boolean) AppLovinAdServiceImpl.a(this.d).a(oj.I)).booleanValue();
        L6:
            return AppLovinAdServiceImpl.a(this.d).c(oj.H).contains(r3.getLabel());
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd r5) {
            if ((r5 instanceof com.applovin.impl.sdk.ad.c) == true) goto L8;
            AppLovinAdImpl r6 = (AppLovinAdImpl) r5;
            AppLovinAdServiceImpl.a(this.d).g().a(r6);
            if (r6.canExpire() == false) goto L7;
            AppLovinAdServiceImpl.a(this.d).f().a(r6, this.d);
        L7:
            r5 = new com.applovin.impl.sdk.ad.c(r6.getAdZone(), AppLovinAdServiceImpl.a(this.d));
        L8:
            Collection r0 = Collections.emptySet();
            Object r1 = this.b.a;
            monitor-enter(r1);
        L20:
            th = move-exception;
            throw th;
        L11:
            if (this.b.d == true) goto L13;
            r0 = new HashSet(this.b.e);     // Catch: Throwable -> L20
            this.b.e.clear();     // Catch: Throwable -> L20
        L13:
            e r2 = this.b;     // Catch: Throwable -> L20
            r2.c = 0;     // Catch: Throwable -> L20
            r2.b = false;     // Catch: Throwable -> L20
            r2.d = false;     // Catch: Throwable -> L20
            monitor-exit(r1);     // Catch: Throwable -> L20
            Iterator r3 = r0.iterator();
        L17:
            if (r3.hasNext() == false) goto L19;
            AppLovinAdLoadListener r4 = (AppLovinAdLoadListener) r3.next();
            AppLovinAdServiceImpl.a(this.d, r5, r4);
            goto L17
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int r3) {
            failedToReceiveAdV2(new AppLovinError(r3, ""));
        }

        @Override // com.applovin.impl.mb
        public void failedToReceiveAdV2(AppLovinError r7) {
            Collections.emptySet();
            Object r0 = this.b.a;
            monitor-enter(r0);
            AppLovinAdSize r1 = this.a.f();     // Catch: Throwable -> L18
            if (a(r1) == false) goto L12;
            e r2 = this.b;     // Catch: Throwable -> L18
            int r3 = r2.c;     // Catch: Throwable -> L18
            if (r3 >= this.c) goto L12;
            int r4 = r3 + 1;     // Catch: Throwable -> L18
            r2.c = r4;     // Catch: Throwable -> L18
            int r8 = (int) Math.pow(2.0d, r4);     // Catch: Throwable -> L18
            AppLovinAdServiceImpl.b(this.d);     // Catch: Throwable -> L18
            if (t.a() == false) goto L11;
            AppLovinAdServiceImpl.b(this.d).a("AppLovinAdService", "Failed to load ad of zone {" + this.a.e() + "} with size " + r1 + ". Current retry attempt: " + this.b.c + " of " + this.c + ". Retrying again in " + r8 + " seconds...");     // Catch: Throwable -> L18
        L11:
            AppLovinSdkUtils.runOnUiThreadDelayed(new b0(this), TimeUnit.SECONDS.toMillis(r8));     // Catch: Throwable -> L18
        L16:
            monitor-exit(r0);     // Catch: Throwable -> L18
            return;
        L12:
            HashSet r5 = new HashSet(this.b.e);     // Catch: Throwable -> L18
            this.b.e.clear();     // Catch: Throwable -> L18
            e r6 = this.b;     // Catch: Throwable -> L18
            r6.c = 0;     // Catch: Throwable -> L18
            r6.b = false;     // Catch: Throwable -> L18
            r6.d = false;     // Catch: Throwable -> L18
            Iterator r9 = r5.iterator();     // Catch: Throwable -> L18
        L14:
            if (r9.hasNext() == false) goto L16;
            AppLovinAdServiceImpl.a(this.d, r7, (AppLovinAdLoadListener) r9.next());     // Catch: Throwable -> L18
        L18:
            th = move-exception;
            throw th;
        }
    }

    private static class e {
        final Object a;
        boolean b;
        int c;
        boolean d;
        final Collection e;

        private e() {
            this.a = new Object();
            this.e = new HashSet();
        }

        /* synthetic */ e(a r1) {
            this();
        }

        public String toString() {
            return "AdLoadState{, isWaitingForAd=" + this.b + ", isReloadingExpiredAd=" + this.d + ", pendingAdListeners=" + this.e + '}';
        }
    }

    AppLovinAdServiceImpl(k r4) {
        this.d = new Object();
        this.e = Collections.synchronizedMap(new HashMap());
        this.f = new AtomicReference();
        this.a = r4;
        this.b = r4.L();
        HashMap r5 = new HashMap(6);
        this.c = r5;
        a r2 = null;
        r5.put(com.applovin.impl.h0.c(), new e(r2));
        r5.put(com.applovin.impl.h0.k(), new e(r2));
        r5.put(com.applovin.impl.h0.j(), new e(r2));
        r5.put(com.applovin.impl.h0.m(), new e(r2));
        r5.put(com.applovin.impl.h0.b(), new e(r2));
        r5.put(com.applovin.impl.h0.h(), new e(r2));
    }

    private e a(com.applovin.impl.h0 r4) {
        Object r0 = this.d;
        monitor-enter(r0);
        e r1 = (e) this.c.get(r4);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new e(null);     // Catch: Throwable -> L9
        this.c.put(r4, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ k a(AppLovinAdServiceImpl r0) {
        return r0.a;
    }

    private String a(String r4, long r5, int r7, String r8, boolean r9) {
    L12:
        th = move-exception;
        if (t.a() == false) goto L16;
        this.b.a("AppLovinAdService", "Unknown error parsing the video end url: " + r4, th);
    L16:
        this.a.B().a("AppLovinAdService", "buildVideoEndUrl", th);
        return null;
    L4:
        if (StringUtils.isValidString(r4) == false) goto L11;
        if (r7 >= 0) goto L7;
    L8:
        r7 = 0;
    L9:
        return Uri.parse(r4).buildUpon().appendQueryParameter("et_s", Long.toString(r5)).appendQueryParameter("pv", Integer.toString(r7)).appendQueryParameter("vid_ts", r8).appendQueryParameter("uvs", Boolean.toString(r9)).build().toString();
    L7:
        if (r7 <= 100) goto L9;
    L11:
        return null;
    }

    private String a(String r2, long r3, long r5, List r7, boolean r8, int r9) {
        if (StringUtils.isValidString(r2) == false) goto L14;
        Uri.Builder r4 = Uri.parse(r2).buildUpon().appendQueryParameter("et_ms", Long.toString(r3)).appendQueryParameter("vs_ms", Long.toString(r5));
        if (r7 == null) goto L10;
        if (r7.size() <= 0) goto L10;
        r4.appendQueryParameter("ec_ms", r7.toString());
    L10:
        if (r9 == f.i) goto L13;
        r4.appendQueryParameter("musw_ch", Boolean.toString(r8));
        r4.appendQueryParameter("musw_st", Boolean.toString(f.a(r9)));
    L13:
        return r4.build().toString();
    L14:
        return null;
    }

    private List a(Uri r7, String r8) {
        List<String> r9 = r7.getQueryParameters(r8);
        ArrayList r0 = new ArrayList(r9.size());
        Iterator<String> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L13;
        r0.add(Uri.parse(r10.next()));     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        this.a.L();
        if (t.a() == false) goto L12;
        this.a.L().k("AppLovinAdService", "Unable to parse query parameter into Uri: " + r8);
    L12:
        this.a.B().a("AppLovinAdService", "buildDeepLinkPlusUrlList", th);
        goto L4
    L13:
        return r0;
    }

    private void a() {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Tracking app killed during ad from previous run.");
    L5:
        String r0 = (String) this.a.b(qj.N);
        if (r0 == null) goto L9;
        JSONObject r1 = JsonUtils.jsonObjectFromJsonString(r0, null);
        a(new com.applovin.impl.s(JsonUtils.getString(r1, "app_killed_postback_url", null), JsonUtils.getString(r1, "app_killed_postback_backup_url", null)));
        return;
    L9:
        if (t.a() == false) goto L13;
        this.b.k("AppLovinAdService", "Unable to track app killed during ad from previous run. Missing app killed tracking URLs.");
        return;
    }

    private void a(Uri r2, com.applovin.impl.sdk.ad.b r3, AppLovinAdView r4, com.applovin.impl.adview.a r5, Context r6) {
        if (up.a(r2, r6, this.a) == false) goto L5;
        bc.b(r5.e(), r3, r4);
    L5:
        r5.x();
    }

    private void a(Uri r13, com.applovin.impl.sdk.ad.b r14, AppLovinAdView r15, com.applovin.impl.adview.a r16, Context r17, k r18) {
        if (r13 != null) goto L5;
    L18:
        r18.L();
        if (t.a() == false) goto L25;
        r18.L().b("AppLovinAdService", "Failed to execute Deep Link+ command - no query parameters found");
        return;
    L25:
        return;
    L5:
        if (StringUtils.isValidString(r13.getQuery()) == false) goto L18;
        Uri r2 = b(r13, "primaryUrl");
        List r3 = a(r13, "primaryTrackingUrl");
        Uri r10 = b(r13, "fallbackUrl");
        List r11 = a(r13, "fallbackTrackingUrl");
        if (r2 != null) goto L14;
        if (r10 != null) goto L14;
        r18.L();
        if (t.a() == false) goto L22;
        r18.L().b("AppLovinAdService", "Failed to parse both primary and backup URLs for Deep Link+ command");
        return;
    L22:
        return;
    L14:
        if (a(r2, "primary", r3, r14, r15, r16, r17, r18) == true) goto L16;
        a(r10, "backup", r11, r14, r15, r16, r17, r18);
    L16:
        if (r16 == null) goto L23;
        r16.x();
        return;
    }

    private void a(Uri r5, com.applovin.impl.sdk.ad.b r6, com.applovin.impl.adview.a r7, final n9 r8) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Forwarding click " + r5);
    L5:
        r6.setMaxAdValue("forwarding_clicked_url", r5.toString());
        String r9 = this.a.g0().getExtraParameters().get("close_ad_on_forwarding_click_scheme");
        if (StringUtils.isValidString(r9) == true) goto L8;
        return;
    L8:
        if (Boolean.parseBoolean(r9) == false) goto L20;
        if (r8 == null) goto L11;
        AppLovinSdkUtils.runOnUiThread(true, new y(this, r8));
        return;
    L11:
        if (r7 != null) goto L13;
        return;
    L13:
        if (zp.a(r6.getSize()) == false) goto L15;
        return;
    L15:
        if (t.a() == false) goto L17;
        this.b.a("AppLovinAdService", "Closing ad after forwarding click");
    L17:
        r7.y();
        return;
    }

    private void a(com.applovin.impl.h0 r5, d r6) {
        AppLovinAdImpl r0 = this.a.g().e(r5);
        if (r0 != null) goto L5;
    L10:
        a(new nm(r5, r6, this.a));
        return;
    L5:
        if (r0.isExpired() == true) goto L10;
        if (t.a() == false) goto L9;
        this.b.a("AppLovinAdService", "Using pre-loaded ad: " + r0 + " for " + r5);
    L9:
        r6.adReceived(r0);
    }

    private void a(com.applovin.impl.h0 r4, AppLovinAdLoadListener r5) {
        if (r4 == null) goto L23;
        if (r5 == null) goto L21;
        this.a.L();
        if (t.a() == false) goto L7;
        this.a.L().a("AppLovinAdService", "Loading next ad of zone {" + r4 + "}...");
    L7:
        e r0 = a(r4);
        Object r1 = r0.a;
        monitor-enter(r1);
        r0.e.add(r5);     // Catch: Throwable -> L17
        if (r0.b == true) goto L13;
        r0.b = true;     // Catch: Throwable -> L17
        a(r4, new d(this, r4, r0, null));     // Catch: Throwable -> L17
    L15:
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L13:
        if (t.a() == false) goto L15;
        this.b.a("AppLovinAdService", "Already waiting on an ad load...");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L21:
        throw new IllegalArgumentException("No callback specified");
    L23:
        throw new IllegalArgumentException("No zone specified");
    }

    private /* synthetic */ void a(n9 r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (t.a() == false) goto L6;
        this.b.a("AppLovinAdService", "Dismissing ad after forwarding click");
    L6:
        r4.f();
    }

    private void a(com.applovin.impl.s r5) {
        if (StringUtils.isValidString(r5.c()) == false) goto L10;
        String r0 = r5.c();
        if (StringUtils.isValidString(r5.a()) == false) goto L7;
        String r1 = r5.a();
    L8:
        this.a.Z().e(com.applovin.impl.sdk.network.d.b().d(r0).a(r1).a(r5.b()).a(false).b(r5.d()).a());
        return;
    L7:
        r1 = null;
        goto L8
    L10:
        if (t.a() == false) goto L14;
        this.b.k("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        return;
    }

    static /* synthetic */ void a(AppLovinAdServiceImpl r0, com.applovin.impl.h0 r1, d r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(AppLovinAdServiceImpl r0, AppLovinError r1, AppLovinAdLoadListener r2) {
        r0.b(r1, r2);
    }

    static /* synthetic */ void a(AppLovinAdServiceImpl r0, com.applovin.impl.sdk.ad.b r1, Uri r2, n9 r3, Context r4) {
        r0.a(r1, r2, r3, r4);
    }

    static /* synthetic */ void a(AppLovinAdServiceImpl r0, com.applovin.impl.sdk.ad.b r1, AppLovinAdView r2, com.applovin.impl.adview.a r3, Uri r4) {
        r0.a(r1, r2, r3, r4);
    }

    static /* synthetic */ void a(AppLovinAdServiceImpl r0, AppLovinAd r1, AppLovinAdLoadListener r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(AppLovinError r4, AppLovinAdLoadListener r5) {
        c(r4, r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        t.c("AppLovinAdService", "Unable to notify listener about ad load failure", th);
        StringBuilder r1 = new StringBuilder();
        r1.append("notifyAdLoadFailedCallback");
        if ((r5 instanceof mb) == false) goto L8;
        String r6 = "V2";
    L9:
        r1.append(r6);
        String r7 = r1.toString();
        this.a.B().a("AppLovinAdService", r7, th);
        return;
    L8:
        r6 = "";
        goto L9
    }

    private void a(com.applovin.impl.sdk.ad.b r8, Uri r9, n9 r10, Context r11) {
        if (a(r9.getScheme()) == false) goto L6;
        a(r9, r8, null, r10);
        return;
    L6:
        if (up.b(r9) == false) goto L8;
        a(r9, r8, null, null, r11, this.a);
        return;
    L8:
        up.a(r9, r11, this.a);
    }

    private void a(com.applovin.impl.sdk.ad.b r9, AppLovinAdView r10, com.applovin.impl.adview.a r11, Uri r12) {
        if (((Boolean) this.a.a(oj.N)).booleanValue() == false) goto L7;
        Context r0 = ar.a(r10, this.a);
        if (r0 == null) goto L7;
    L8:
        Context r6 = r0;
        if (a(r12.getScheme()) == false) goto L12;
        a(r12, r9, r11, null);
        return;
    L12:
        if (up.b(r12) == false) goto L14;
        a(r12, r9, r10, r11, r6, this.a);
        return;
    L14:
        a(r12, r9, r10, r11, r6);
        return;
    L7:
        r0 = r10.getContext();
        goto L8
    }

    private void a(xl r3) {
        if (this.a.y0() == true) goto L5;
        t.j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
    L5:
        this.a.c();
        this.a.l0().a(r3, sm.b.a);
    }

    private void a(final AppLovinAd r2, final AppLovinAdLoadListener r3) {
        AppLovinSdkUtils.runOnUiThread(true, new a0(this, r3, r2));
    }

    private /* synthetic */ void a(AppLovinAdLoadListener r3, AppLovinAd r4) {
        r3.adReceived(r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        t.c("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
        this.a.B().a("AppLovinAdService", "notifyAdLoadedCallback", th);
    }

    private boolean a(Uri r5, String r6, List r7, com.applovin.impl.sdk.ad.b r8, AppLovinAdView r9, com.applovin.impl.adview.a r10, Context r11, k r12) {
        r12.L();
        if (t.a() == false) goto L5;
        r12.L().a("AppLovinAdService", "Opening " + r6 + " URL: " + r5);
    L5:
        boolean r13 = up.a(r5, r11, r12);
        r12.L();
        boolean r14 = t.a();
        if (r13 == false) goto L15;
        if (r14 == false) goto L9;
        r12.L().a("AppLovinAdService", "URL opened successfully, dispatching tracking URLs: " + r7);
    L9:
        Iterator r15 = r7.iterator();
    L11:
        if (r15.hasNext() == false) goto L13;
        r12.a0().dispatchPostbackAsync(((Uri) r15.next()).toString(), null);
        goto L11
    L13:
        if (r10 == null) goto L17;
        bc.b(r10.e(), r8, r9);
    L17:
        return r13;
    L15:
        if (r14 == false) goto L17;
        r12.L().b("AppLovinAdService", "URL failed to open");
        goto L17
    }

    private boolean a(String r3) {
        String r0 = this.a.g0().getExtraParameters().get("forwarding_click_scheme");
        if (StringUtils.isValidString(r0) == true) goto L5;
    L9:
        return false;
    L5:
        if (StringUtils.isValidString(r3) == false) goto L9;
        if (r3.equalsIgnoreCase(r0) == false) goto L9;
        return true;
    }

    private Uri b(Uri r5, String r6) {
        return Uri.parse(r5.getQueryParameter(r6));
    L4:
        th = move-exception;
        this.a.L();
        if (t.a() == false) goto L8;
        this.a.L().k("AppLovinAdService", "Unable to parse query parameter into Uri: " + r6);
    L8:
        this.a.B().a("AppLovinAdService", "buildDeepLinkPlusUrl", th);
        return null;
    }

    static /* synthetic */ t b(AppLovinAdServiceImpl r0) {
        return r0.b;
    }

    public static /* synthetic */ void b(AppLovinAdServiceImpl r0, AppLovinError r1, AppLovinAdLoadListener r2) {
        r0.a(r1, r2);
    }

    private void b(final AppLovinError r2, final AppLovinAdLoadListener r3) {
        AppLovinSdkUtils.runOnUiThread(true, new z(this, r2, r3));
    }

    private boolean b() {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return true;
    L5:
        Context r0 = k.k();
        ApplicationExitInfo r1 = (ApplicationExitInfo) androidx.work.impl.utils.c.a((ActivityManager) r0.getSystemService("activity"), r0.getPackageName(), 0, 1).get(0);
        if (androidx.work.impl.utils.d.a(r1) != 10) goto L8;
        return true;
    L8:
        if (androidx.work.impl.utils.d.a(r1) == 11) goto L13;
        return false;
    L13:
        return true;
    }

    public static /* synthetic */ void c(AppLovinAdServiceImpl r0, n9 r1) {
        r0.a(r1);
    }

    private void c(AppLovinError r2, AppLovinAdLoadListener r3) {
        if ((r3 instanceof mb) == false) goto L5;
        ((mb) r3).failedToReceiveAdV2(r2);
        return;
    L5:
        r3.failedToReceiveAd(r2.getCode());
    }

    public static /* synthetic */ void d(AppLovinAdServiceImpl r0, AppLovinAdLoadListener r1, AppLovinAd r2) {
        r0.a(r1, r2);
    }

    public void addCustomQueryParams(Map<String, String> r2) {
        this.e.putAll(r2);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void collectBidToken(AppLovinBidTokenCollectionListener r4) {
        if (t.a() == false) goto L6;
        this.b.a("AppLovinAdService", "collectBidToken(listener=" + r4 + ")");
    L6:
        if (this.a.y() == null) goto L8;
        this.a.y().a(r4);
        return;
    L8:
        this.a.x().a(r4);
    }

    public AppLovinAd dequeueAd(com.applovin.impl.h0 r5) {
        AppLovinAdImpl r0 = this.a.g().a(r5);
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Dequeued ad: " + r0 + " for zone: " + r5 + "...");
    L5:
        return r0;
    }

    public JSONObject getAndResetCustomPostBody() {
        return (JSONObject) this.f.getAndSet(null);
    }

    public Map<String, String> getAndResetCustomQueryParams() {
        Map r0 = this.e;
        monitor-enter(r0);
        Map<String, String> r1 = CollectionUtils.map(this.e);     // Catch: Throwable -> L7
        this.e.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public String getBidToken() {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "getBidToken()");
    L5:
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskReads();
        if (this.a.y() == null) goto L8;
        String r2 = this.a.y().h();
    L9:
        StrictMode.setThreadPolicy(r0);
        if (StringUtils.isValidString(r2) == true) goto L12;
    L14:
        return r2;
    L12:
        if (t.a() == false) goto L14;
        this.b.a("AppLovinAdService", "Successfully retrieved bid token");
        goto L14
    L8:
        r2 = this.a.x().C();
        goto L9
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAd(AppLovinAdSize r2, AppLovinAdLoadListener r3) {
        a(com.applovin.impl.h0.a(r2, AppLovinAdType.REGULAR), r3);
    }

    public void loadNextAd(String r4, AppLovinAdSize r5, AppLovinAdLoadListener r6) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Loading next ad of zone {" + r4 + "} with size " + r5);
    L5:
        a(com.applovin.impl.h0.a(r5, AppLovinAdType.REGULAR, r4), r6);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForAdToken(String r6, AppLovinAdLoadListener r7) {
        if (r6 == null) goto L4;
        String r8 = r6.trim();
    L6:
        if (TextUtils.isEmpty(r8) == false) goto L9;
        t.h("AppLovinAdService", "Empty ad token");
        c(new AppLovinError(-8, "Empty ad token"), r7);
        return;
    L9:
        com.applovin.impl.w r0 = new com.applovin.impl.w(r8, this.a);
        if (((Boolean) this.a.a(oj.C)).booleanValue() == false) goto L12;
        AppLovinAdLoadListener r9 = new c(this, r7);
    L14:
        if (r0.c() != com.applovin.impl.w.a.c) goto L20;
        if (t.a() == false) goto L18;
        this.b.a("AppLovinAdService", "Loading next ad for token: " + r0);
    L18:
        a(new pm(r0, r9, this.a));
        return;
    L20:
        if (r0.c() != com.applovin.impl.w.a.d) goto L34;
        JSONObject r3 = r0.a();
        if (r3 == null) goto L33;
        c4.c(r3, this.a);
        c4.b(r3, this.a);
        c4.a(r3, this.a);
        com.applovin.impl.sdk.e.b(this.a);
        if (JsonUtils.getJSONArray(r3, "ads", new JSONArray()).length() <= 0) goto L30;
        if (t.a() == false) goto L28;
        this.b.a("AppLovinAdService", "Rendering ad for token: " + r0);
    L28:
        a(new tm(r3, zp.a(r3, this.a), r9, this.a));
        return;
    L30:
        if (t.a() == false) goto L32;
        this.b.b("AppLovinAdService", "No ad returned from the server for token: " + r0);
    L32:
        AppLovinError r10 = AppLovinError.NO_FILL;
    L35:
        c(r10, r7);
        return;
    L33:
        String r11 = "Unable to retrieve ad response JSON from token: " + r0.b();
        AppLovinError r1 = new AppLovinError(-8, r11);
        t.h("AppLovinAdService", r11);
        c(r1, r7);
        return;
    L34:
        r10 = new AppLovinError(-8, "Invalid token type");
        t.h("AppLovinAdService", "Invalid token type");
        goto L35
    L12:
        r9 = r7;
        goto L14
    L4:
        r8 = null;
        goto L6
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneId(String r4, AppLovinAdLoadListener r5) {
        if (TextUtils.isEmpty(r4) == true) goto L10;
        if (t.a() == false) goto L7;
        this.b.a("AppLovinAdService", "Loading next ad of zone {" + r4 + "}");
    L7:
        a(com.applovin.impl.h0.a(r4), r5);
        return;
    L10:
        throw new IllegalArgumentException("No zone id specified");
    }

    public void loadNextIncentivizedAd(String r4, AppLovinAdLoadListener r5) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Loading next incentivized ad of zone {" + r4 + "}");
    L5:
        a(com.applovin.impl.h0.b(r4), r5);
    }

    public void maybeFireAppKilledWhilePlayingAdPostback() {
        if (((Boolean) this.a.a(oj.s2)).booleanValue() == true) goto L5;
        return;
    L5:
        Long r0 = (Long) this.a.b(qj.M);
        if (r0 != null) goto L9;
        return;
    L9:
        if ((System.currentTimeMillis() - r0.longValue()) <= ((Long) this.a.a(oj.t2)).longValue()) goto L11;
        return;
    L11:
        if (b() == true) goto L13;
        return;
    L13:
        a();
    }

    public void maybeSubmitPersistentPostbacks(List<com.applovin.impl.s> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L11;
        Iterator<com.applovin.impl.s> r3 = r2.iterator();
    L7:
        if (r3.hasNext() == false) goto L12;
        a(r3.next());
        goto L7
    L12:
        return;
    }

    @Override // com.applovin.impl.sdk.a.InterfaceC0138a
    public void onAdExpired(h8 r7) {
        AppLovinAdImpl r8 = (AppLovinAdImpl) r7;
        com.applovin.impl.h0 r0 = r8.getAdZone();
        if (t.a() == false) goto L5;
        this.b.k("AppLovinAdService", "Ad expired for zone: " + r0);
    L5:
        this.a.g().b(r8);
        if (this.a.D0() == false) goto L8;
        return;
    L8:
        if (((Boolean) this.a.a(oj.q1)).booleanValue() == false) goto L29;
        e r9 = a(r0);
        Object r1 = r9.a;
        monitor-enter(r1);
    L23:
        th = move-exception;
        throw th;
    L13:
        if (r9.b == true) goto L19;
        this.a.L();     // Catch: Throwable -> L23
        if (t.a() == false) goto L17;
        this.a.L().a("AppLovinAdService", "Reloading ad after expiration for zone {" + r0 + "}...");     // Catch: Throwable -> L23
    L17:
        r9.b = true;     // Catch: Throwable -> L23
        r9.d = true;     // Catch: Throwable -> L23
        a(r0, new d(this, r0, r9, null));     // Catch: Throwable -> L23
    L21:
        monitor-exit(r1);     // Catch: Throwable -> L23
        return;
    L19:
        if (t.a() == false) goto L21;
        this.b.a("AppLovinAdService", "Cancelled expired ad reload. Already waiting on an ad load...");     // Catch: Throwable -> L23
        goto L21
    }

    public void setCustomPostBody(JSONObject r2) {
        this.f.set(r2);
    }

    @NonNull
    public String toString() {
        return "AppLovinAdService{adLoadStates=" + this.c + '}';
    }

    public void trackAndLaunchClick(com.applovin.impl.sdk.ad.b r7, AppLovinAdView r8, com.applovin.impl.adview.a r9, Uri r10, @Nullable MotionEvent r11, boolean r12, @Nullable Bundle r13) {
        if (r7 == null) goto L5;
        if (r13 == null) goto L15;
        if (Boolean.parseBoolean(r13.getString("skip_click_tracking")) == false) goto L15;
        if (t.a() == false) goto L26;
        this.b.a("AppLovinAdService", "Skipping tracking for click on an ad...");
    L26:
        if (r8 == null) goto L33;
        if (r10 == null) goto L33;
        if (r7.isDirectDownloadEnabled() == false) goto L31;
        this.a.l().startDirectInstallOrDownloadProcess(r7, r13, new b(this, r9, r7, r8, r10));
        return;
    L31:
        a(r7, r8, r9, r10);
        return;
    L33:
        if (t.a() == false) goto L39;
        this.b.b("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
        return;
    L39:
        return;
    L15:
        if (t.a() == false) goto L18;
        this.b.a("AppLovinAdService", "Tracking click on an ad...");
    L18:
        if (r13 != null) goto L20;
    L22:
        boolean r2 = false;
    L23:
        maybeSubmitPersistentPostbacks(r7.b(r11, r12, r2));
        if (this.a.b0() == null) goto L26;
        List r14 = r7.d(r11, false, r2);
        this.a.b0().b(r14, r11);
        goto L26
    L20:
        if (Boolean.parseBoolean(r13.getString("install_click")) == false) goto L22;
        r2 = true;
        goto L23
    L5:
        if (t.a() == false) goto L36;
        this.b.b("AppLovinAdService", "Unable to track ad view click. No ad specified");
        return;
    }

    public void trackAndLaunchVideoClick(com.applovin.impl.sdk.ad.b r8, Uri r9, MotionEvent r10, @Nullable Bundle r11, n9 r12, Context r13) {
        if (r8 == null) goto L5;
        if (r11 == null) goto L15;
        if (Boolean.parseBoolean(r11.getString("skip_click_tracking")) == false) goto L15;
        if (t.a() == false) goto L27;
        this.b.a("AppLovinAdService", "Skipping tracking for VIDEO click on an ad...");
    L27:
        if (r8.isDirectDownloadEnabled() == false) goto L29;
        this.a.l().startDirectInstallOrDownloadProcess(r8, r11, new a(this, r8, r9, r12, r13));
        return;
    L29:
        a(r8, r9, r12, r13);
        return;
    L15:
        if (t.a() == false) goto L18;
        this.b.a("AppLovinAdService", "Tracking VIDEO click on an ad...");
    L18:
        if (r11 != null) goto L20;
    L22:
        boolean r1 = false;
    L23:
        maybeSubmitPersistentPostbacks(r8.a(r10, r1));
        if (this.a.b0() == null) goto L27;
        List r0 = r8.d(r10, true, r1);
        this.a.b0().b(r0, r10);
        goto L27
    L20:
        if (Boolean.parseBoolean(r11.getString("install_click")) == false) goto L22;
        r1 = true;
        goto L23
    L5:
        if (t.a() == false) goto L31;
        this.b.b("AppLovinAdService", "Unable to track video click. No ad specified");
        return;
    }

    public void trackCustomTabsNavigationAborted(com.applovin.impl.sdk.ad.b r4) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Tracking Custom Tabs navigation aborted on ad...");
    L5:
        maybeSubmitPersistentPostbacks(r4.t());
    }

    public void trackCustomTabsNavigationFailed(com.applovin.impl.sdk.ad.b r4) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Tracking Custom Tabs navigation failed on ad...");
    L5:
        maybeSubmitPersistentPostbacks(r4.u());
    }

    public void trackCustomTabsNavigationFinished(com.applovin.impl.sdk.ad.b r4) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Tracking Custom Tabs navigation finished on ad...");
    L5:
        maybeSubmitPersistentPostbacks(r4.v());
    }

    public void trackCustomTabsNavigationStarted(com.applovin.impl.sdk.ad.b r4) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Tracking Custom Tabs navigation started on ad...");
    L5:
        maybeSubmitPersistentPostbacks(r4.w());
    }

    public void trackCustomTabsTabHidden(com.applovin.impl.sdk.ad.b r4) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Tracking Custom Tabs tab hidden on ad...");
    L5:
        maybeSubmitPersistentPostbacks(r4.y());
    }

    public void trackCustomTabsTabShown(com.applovin.impl.sdk.ad.b r4) {
        if (t.a() == false) goto L5;
        this.b.a("AppLovinAdService", "Tracking Custom Tabs tab shown on ad...");
    L5:
        maybeSubmitPersistentPostbacks(r4.z());
    }

    public void trackFullScreenAdClosed(com.applovin.impl.sdk.ad.b r15, long r16, List<Long> r18, long r19, boolean r21, int r22) {
        boolean r0 = t.a();
        if (r15 != null) goto L7;
        if (r0 == false) goto L34;
        this.b.b("AppLovinAdService", "Unable to track ad closed. No ad specified.");
        return;
    L34:
        return;
    L7:
        if (r0 == false) goto L9;
        this.b.a("AppLovinAdService", "Tracking ad closed...");
    L9:
        List r1 = r15.c();
        if (r1 == null) goto L23;
        if (r1.isEmpty() == true) goto L23;
        Iterator r11 = r1.iterator();
    L15:
        if (r11.hasNext() == false) goto L36;
        com.applovin.impl.s r12 = (com.applovin.impl.s) r11.next();
        String r13 = a(r12.c(), r16, r19, r18, r21, r22);
        String r2 = a(r12.a(), r16, r19, r18, r21, r22);
        if (StringUtils.isValidString(r13) == true) goto L18;
        if (t.a() == false) goto L15;
        this.b.b("AppLovinAdService", "Failed to parse url: " + r12.c());
        goto L15
    L18:
        a(new com.applovin.impl.s(r13, r2));
        goto L15
    L36:
        return;
    L23:
        if (t.a() == false) goto L35;
        this.b.k("AppLovinAdService", "Unable to track ad closed for AD #" + r15.getAdIdNumber() + ". Missing ad close tracking URL." + r15.getAdIdNumber());
        return;
    }

    public void trackImpression(com.applovin.impl.sdk.ad.b r4) {
        if (r4 != null) goto L9;
        if (t.a() == false) goto L15;
        this.b.b("AppLovinAdService", "Unable to track impression click. No ad specified");
        return;
    L15:
        return;
    L9:
        if (t.a() == false) goto L11;
        this.b.a("AppLovinAdService", "Tracking impression on ad...");
    L11:
        maybeSubmitPersistentPostbacks(r4.F());
        if (this.a.b0() == null) goto L16;
        this.a.b0().b(r4.getPrivacySandboxImpressionAttributionUrls());
        return;
    }

    public void trackVideoEnd(com.applovin.impl.sdk.ad.b r14, long r15, int r17, boolean r18) {
        boolean r0 = t.a();
        if (r14 != null) goto L7;
        if (r0 == false) goto L44;
        this.b.b("AppLovinAdService", "Unable to track video end. No ad specified");
        return;
    L44:
        return;
    L7:
        if (r0 == false) goto L9;
        this.b.a("AppLovinAdService", "Tracking video end on ad...");
    L9:
        List r1 = r14.n0();
        if (r1 == null) goto L28;
        if (r1.isEmpty() == true) goto L28;
        String r9 = Long.toString(System.currentTimeMillis());
        Iterator r10 = r1.iterator();
    L15:
        if (r10.hasNext() == false) goto L46;
        com.applovin.impl.s r11 = (com.applovin.impl.s) r10.next();
        if (StringUtils.isValidString(r11.c()) == true) goto L18;
        if (t.a() == false) goto L15;
        this.b.k("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
        goto L15
    L18:
        String r12 = a(r11.c(), r15, r17, r9, r18);
        String r2 = a(r11.a(), r15, r17, r9, r18);
        if (r12 != null) goto L20;
        if (t.a() == false) goto L15;
        this.b.b("AppLovinAdService", "Failed to parse url: " + r11.c());
        goto L15
    L20:
        a(new com.applovin.impl.s(r12, r2));
        goto L15
    L46:
        return;
    L28:
        if (t.a() == false) goto L45;
        this.b.k("AppLovinAdService", "Unable to submit persistent postback for AD #" + r14.getAdIdNumber() + ". Missing video end tracking URL.");
        return;
    }
}
