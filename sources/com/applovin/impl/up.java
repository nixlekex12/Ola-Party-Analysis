package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class up {

    class a extends p {
        final /* synthetic */ String a;
        final /* synthetic */ com.applovin.impl.adview.a b;
        final /* synthetic */ com.applovin.impl.sdk.k c;

        a(String r1, com.applovin.impl.adview.a r2, com.applovin.impl.sdk.k r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r2, Bundle r3) {
            if ((r2 instanceof AppLovinWebViewActivity) == false) goto L6;
            ((AppLovinWebViewActivity) r2).loadUrl(this.a, null);
            bc.c(this.b.e(), this.b.i(), this.b.k());
            return;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r3) {
            if ((r3 instanceof AppLovinWebViewActivity) == false) goto L6;
            bc.a(this.b.e(), this.b.i(), this.b.k());
            this.c.e().b(this);
            return;
        }
    }

    public static Bundle a(Uri r4) {
        Bundle r0 = new Bundle();
        Iterator<String> r1 = r4.getQueryParameterNames().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.putString(r2, r4.getQueryParameter(r2));
        goto L4
    L6:
        return r0;
    }

    public static void a(Uri r5, com.applovin.impl.adview.a r6, com.applovin.impl.sdk.k r7) {
        com.applovin.impl.adview.b r0 = r6.g();
        String r1 = r5.getQueryParameter("n");
        if (TextUtils.isEmpty(r1) == false) goto L8;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L44;
        r7.L().b("UriUtils", "Could not find url to load from query in original uri");
        return;
    L44:
        return;
    L8:
        String r2 = r5.getQueryParameter("load_type");
        if ("external".equalsIgnoreCase(r2) == false) goto L16;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        com.applovin.impl.sdk.t r8 = r7.L();
        StringBuilder r3 = new StringBuilder();
        String r4 = "Loading new page externally: ";
    L13:
        r3.append(r4);
        r3.append(r1);
        r8.a("UriUtils", r3.toString());
    L14:
        a(r1, r6, r7);
        return;
    L16:
        if ("internal".equalsIgnoreCase(r2) == false) goto L24;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        r7.L().a("UriUtils", "Loading new page in WebView: " + r1);
    L20:
        r0.loadUrl(r1);
        String r9 = r5.getQueryParameter("bg_color");
        if (StringUtils.isValidString(r9) == false) goto L46;
        r0.setBackgroundColor(Color.parseColor(r9));
        return;
    L46:
        return;
    L24:
        if ("in_app".equalsIgnoreCase(r2) == false) goto L30;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L28;
        r7.L().a("UriUtils", "Loading new page in slide-up webview: " + r1);
    L28:
        r7.e().a(new a(r1, r6, r7));
        Intent r10 = new Intent(com.applovin.impl.sdk.k.k(), AppLovinWebViewActivity.class);
        r10.putExtra("sdk_key", r7.d0());
        r10.setFlags(268435456);
        com.applovin.impl.sdk.k.k().startActivity(r10);
        return;
    L30:
        if ("in_app_v2".equalsIgnoreCase(r2) == false) goto L40;
        androidx.browser.customtabs.m r11 = r6.j();
        r7.L();
        if (r11 == null) goto L38;
        if (com.applovin.impl.sdk.t.a() == false) goto L36;
        r7.L().a("UriUtils", "Loading new page in Custom Tabs: " + r1);
    L36:
        r7.w().a(r1, r6, r7.p0());
        return;
    L38:
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        r8 = r7.L();
        r3 = new StringBuilder();
        r4 = "Custom Tabs not supported, loading new page externally: ";
        goto L13
    L40:
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L50;
        r7.L().b("UriUtils", "Could not find load type in original uri");
        return;
    }

    public static void a(Uri r2, com.applovin.impl.sdk.ad.b r3, com.applovin.impl.sdk.k r4) {
        String r0 = r2.getQueryParameter("n");
        if (URLUtil.isValidUrl(r0) == false) goto L5;
        String r5 = StringUtils.appendQueryParameter(r0, "clcode", r3.getClCode());
        r4.Z().e(com.applovin.impl.sdk.network.d.b().d(r5).a(false).b(Boolean.parseBoolean(r2.getQueryParameter("fire_from_webview"))).a());
        return;
    L5:
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        r4.L().b("UriUtils", "Could not find postback url to fire from query in original uri: " + r2);
        return;
    }

    private static void a(String r1, com.applovin.impl.adview.a r2, com.applovin.impl.sdk.k r3) {
        a(Uri.parse(r1), r2.g().getContext(), r3);
        bc.b(r2.e(), r2.i(), r2.k());
    }

    public static boolean a(Uri r5, Context r6, com.applovin.impl.sdk.k r7) {
        boolean r1 = false;
        if (r5 != null) goto L26;
        return false;
    L26:
        r7.L();     // Catch: Throwable -> L18
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        r7.L().d("UriUtils", "Opening URI: " + r5);     // Catch: Throwable -> L18
    L8:
        Intent r2 = new Intent("android.intent.action.VIEW", r5);     // Catch: Throwable -> L18
        if ((r6 instanceof Activity) == true) goto L12;
        r2.setFlags(268435456);     // Catch: Throwable -> L18
    L12:
        if ("market".equals(r2.getScheme()) == false) goto L14;
    L15:
        r2.setPackage("com.android.vending");     // Catch: Throwable -> L18
    L16:
        r7.f0().pauseForClick();     // Catch: Throwable -> L18
        r6.startActivity(r2);     // Catch: Throwable -> L18
        r1 = true;
    L23:
        if (r1 == true) goto L25;
        r7.f0().resumeForClick();
    L25:
        return r1;
    L14:
        if ("play.google.com".equals(r5.getHost()) == false) goto L16;
    L18:
        th = move-exception;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        r7.L().a("UriUtils", "Unable to open \"" + r5 + "\".", th);
    L22:
        r7.B().a("UriUtils", "openUri", th, CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r5.getHost() + r5.getPath()));
        goto L23
    }

    public static void b(Uri r4, com.applovin.impl.sdk.ad.b r5, com.applovin.impl.sdk.k r6) {
        String r0 = StringUtils.emptyIfNull(r4.getQueryParameter("error"));
        String r1 = StringUtils.emptyIfNull(r4.getQueryParameter("exception"));
        String r7 = StringUtils.emptyIfNull(r4.getQueryParameter("details"));
        HashMap<String, String> r2 = CollectionUtils.hashMap("source", r0);
        CollectionUtils.putStringIfValid("top_main_method", r1, r2);
        CollectionUtils.putStringIfValid("details", r7, r2);
        if (r5 == null) goto L5;
        CollectionUtils.putStringIfValid("ad_size", r5.getSize().toString(), r2);
        CollectionUtils.putStringIfValid("ad_id", String.valueOf(r5.getAdIdNumber()), r2);
        CollectionUtils.putStringIfValid("dsp_name", r5.getDspName(), r2);
    L5:
        r6.B().a(com.applovin.impl.sdk.o.b.r, r2);
    }

    public static boolean b(Uri r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ("applovin".equalsIgnoreCase(r3.getScheme()) == true) goto L8;
        return false;
    L8:
        if ("com.applovin.sdk".equalsIgnoreCase(r3.getHost()) == true) goto L10;
        return false;
    L10:
        if ("/adservice/deeplink".equals(r3.getPath()) == false) goto L15;
        return true;
    L15:
        return false;
    }
}
