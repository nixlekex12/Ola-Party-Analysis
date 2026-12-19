package com.google.ads.mediation.vungle;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.c1;
import com.vungle.ads.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class c implements e0 {
    private static final c c = null;
    private final AtomicBoolean a;
    private final ArrayList<a> b;

    public interface a {
        void a();

        void b(AdError r1);
    }

    static {
        c = new c();
    }

    private c() {
        this.a = new AtomicBoolean(false);
        this.b = new ArrayList();
        VungleAds.setIntegrationName(VungleAds.WrapperFramework.admob, "7.4.0.0".replace('.', '_'));
    }

    @NonNull
    public static c a() {
        return c;
    }

    public void b(@NonNull String r3, @NonNull Context r4, @NonNull a r5) {
        if (d.b.isInitialized() == false) goto L7;
        r5.a();
        return;
    L7:
        if (this.a.getAndSet(true) == false) goto L10;
    L8:
        this.b.add(r5);
        return;
    L10:
        c(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment());
        d.b.b(r4, r3, this);
        goto L8
    }

    public void c(int r2) {
        if (r2 != 0) goto L4;
        c1.setCOPPAStatus(false);
        return;
    L4:
        if (r2 != 1) goto L10;
        c1.setCOPPAStatus(true);
        return;
    }

    @Override // com.vungle.ads.e0
    public void onError(@NonNull VungleError r3) {
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Iterator<a> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b(r4);
        goto L4
    L6:
        this.b.clear();
        this.a.set(false);
    }

    @Override // com.vungle.ads.e0
    public void onSuccess() {
        Iterator<a> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a();
        goto L4
    L6:
        this.b.clear();
        this.a.set(false);
    }
}
