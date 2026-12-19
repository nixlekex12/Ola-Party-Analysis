package com.google.ads.mediation.pangle;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class b implements PAGSdk.PAGInitCallback {
    private static b f;
    private boolean a;
    private boolean b;
    private final ArrayList<a> c;
    private final e d;
    private final com.google.ads.mediation.pangle.a e;

    public interface a {
        void a();

        void b(@NonNull AdError r1);
    }

    private b() {
        this.c = new ArrayList();
        this.d = new e();
        this.e = new com.google.ads.mediation.pangle.a();
    }

    @NonNull
    public static b a() {
        if (f != null) goto L6;
        f = new b();
    L6:
        return f;
    }

    public void b(@NonNull Context r3, @NonNull String r4, @NonNull a r5) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        AdError r6 = PangleConstants.a(101, "Failed to initialize Pangle SDK. Missing or invalid App ID.");
        Log.w(PangleMediationAdapter.TAG, r6.toString());
        r5.b(r6);
        return;
    L7:
        if (this.a == false) goto L11;
        this.c.add(r5);
        return;
    L11:
        if (this.b == false) goto L14;
        r5.a();
        return;
    L14:
        this.a = true;
        this.c.add(r5);
        this.d.c(r3, this.e.a().appId(r4).setChildDirected(c.a()).setGDPRConsent(PangleMediationAdapter.getGDPRConsent()).setDoNotSell(PangleMediationAdapter.getDoNotSell()).setUserData(String.format("[{\"name\":\"mediation\",\"value\":\"google\"},{\"name\":\"adapter_version\",\"value\":\"%s\"}]", new Object[]{"6.1.0.9.0"})).build(), this);
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void fail(int r2, @NonNull String r3) {
        this.a = false;
        this.b = false;
        AdError r4 = PangleConstants.b(r2, r3);
        Iterator<a> r5 = this.c.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().b(r4);
        goto L4
    L6:
        this.c.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void success() {
        this.a = false;
        this.b = true;
        Iterator<a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a();
        goto L4
    L6:
        this.c.clear();
    }
}
