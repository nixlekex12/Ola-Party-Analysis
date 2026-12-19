package com.applovin.impl;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class v implements AppLovinCommunicatorSubscriber {
    private final com.applovin.impl.sdk.k a;
    private final Object b;
    private final LinkedHashMap c;
    private final Set d;

    class a extends LinkedHashMap {
        final /* synthetic */ v a;

        a(v r1) {
            this.a = r1;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry r2) {
            if (size() <= 16) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface b {
        void onCreativeIdGenerated(String r1, String r2);
    }

    public v(com.applovin.impl.sdk.k r2) {
        this.b = new Object();
        this.c = new a(this);
        this.d = Collections.synchronizedSet(new HashSet());
        this.a = r2;
        if (StringUtils.isValidString(b()) == false) goto L6;
        AppLovinCommunicator.getInstance(com.applovin.impl.sdk.k.k()).subscribe(this, "safedk_ad_info");
        return;
    }

    public static String a() {
        return b("getSdkKey");
    }

    private /* synthetic */ void a(b r4, String r5, String r6) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("AdReviewManager", "Notifying Ad Review creative id generated for listener: " + r4);
    L5:
        r4.onCreativeIdGenerated(r5, r6);
    }

    public static /* synthetic */ void a(v r0, b r1, String r2, String r3) {
        r0.a(r1, r2, r3);
    }

    public static String b() {
        return b("getVersion");
    }

    private static String b(String r3) {
        Class<?> r0 = Class.forName("com.applovin.quality.AppLovinQualityService");     // Catch: Throwable -> L4
    L5:
        return (String) r0.getMethod(r3, new Class[0]).invoke(null, new Object[0]);
    L4:
        r0 = Class.forName("com.safedk.android.SafeDK");     // Catch: Throwable -> L7
    L7:
        return "";
    }

    public Bundle a(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return null;
    L6:
        Object r0 = this.b;
        monitor-enter(r0);
        Bundle r1 = (Bundle) this.c.get(r5);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.a.L().a("AdReviewManager", "Retrieved ad info (" + r1 + ") for serve id: " + r5);
    L13:
        return r1;
    L14:
        th = move-exception;
        throw th;
    }

    public void a(b r2) {
        this.d.add(r2);
    }

    public void b(b r2) {
        this.d.remove(r2);
    }

    public void c(String r4) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.a.L().a("AdReviewManager", "Removing ad info for serve id: " + r4);
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return;
    L8:
        Object r0 = this.b;
        monitor-enter(r0);
        this.c.remove(r4);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return v.class.getSimpleName();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r8) {
        if ("safedk_ad_info".equals(r8.getTopic()) == false) goto L52;
        Bundle r0 = r8.getMessageData().getBundle("public");
        if (r0 != null) goto L10;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L56;
        this.a.L().k("AdReviewManager", "Received SafeDK ad info without public data");
        return;
    L56:
        return;
    L10:
        Bundle r9 = r8.getMessageData().getBundle("private");
        if (r9 != null) goto L17;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L57;
        this.a.L().k("AdReviewManager", "Received SafeDK ad info without private data");
        return;
    L57:
        return;
    L17:
        if (MaxAdFormat.formatFromString(r9.getString("ad_format")) != null) goto L22;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L58;
        this.a.L().k("AdReviewManager", "Received SafeDK ad info without ad format");
        return;
    L58:
        return;
    L22:
        final String r10 = r9.getString("id");
        if (TextUtils.isEmpty(r10) == false) goto L28;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L59;
        this.a.L().k("AdReviewManager", "Received SafeDK ad info without serve id");
        return;
    L59:
        return;
    L28:
        Object r1 = this.b;
        monitor-enter(r1);
        this.a.L();     // Catch: Throwable -> L49
        if (com.applovin.impl.sdk.t.a() == false) goto L33;
        this.a.L().a("AdReviewManager", "Storing current SafeDK ad info for serve id: " + r10 + ", public data: " + r0);     // Catch: Throwable -> L49
    L33:
        this.c.put(r10, r0);     // Catch: Throwable -> L49
        monitor-exit(r1);     // Catch: Throwable -> L49
        final String r2 = r0.getString("ad_review_creative_id");
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L39;
        this.a.L().a("AdReviewManager", "Received SafeDK ad info with Ad Review creative id: " + r2);
    L39:
        if (StringUtils.isValidString(r2) == true) goto L41;
        return;
    L41:
        if (this.d.isEmpty() == true) goto L61;
        HashSet r3 = new HashSet(this.d);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L45;
        this.a.L().a("AdReviewManager", "Notifying listeners: " + this.d);
    L45:
        Iterator r4 = r3.iterator();
    L47:
        if (r4.hasNext() == false) goto L62;
        final b r5 = (b) r4.next();
        this.a.l0().a(new kn(this.a, "creativeIdGenerated", new c80(this, r5, r10, r2)), sm.b.f);
        goto L47
    L62:
        return;
    L61:
        return;
    L49:
        th = move-exception;
        throw th;
    }
}
