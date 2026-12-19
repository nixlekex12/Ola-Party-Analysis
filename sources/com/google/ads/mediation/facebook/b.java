package com.google.ads.mediation.facebook;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class b implements AudienceNetworkAds.InitListener {
    private static b d;
    private boolean a;
    private boolean b;
    private final ArrayList<a> c;

    interface a {
        void a();

        void b(AdError r1);
    }

    private b() {
        this.c = new ArrayList();
    }

    static b a() {
        if (d != null) goto L6;
        d = new b();
    L6:
        return d;
    }

    void b(Context r2, ArrayList<String> r3, a r4) {
        if (this.a == false) goto L7;
        this.c.add(r4);
        return;
    L7:
        if (this.b == false) goto L10;
        r4.a();
        return;
    L10:
        this.a = true;
        a().c.add(r4);
        AudienceNetworkAds.buildInitSettings(r2).withMediationService("GOOGLE:6.17.0.0").withPlacementIds(r3).withInitListener(this).initialize();
    }

    @Override // com.facebook.ads.AudienceNetworkAds.InitListener
    public void onInitialized(AudienceNetworkAds.InitResult r7) {
        this.a = false;
        this.b = r7.isSuccess();
        Iterator<a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        a r1 = r0.next();
        if (r7.isSuccess() == true) goto L7;
        r1.b(new AdError(LocationRequest.PRIORITY_LOW_POWER, r7.getMessage(), "com.google.ads.mediation.facebook"));
        goto L4
    L7:
        r1.a();
        goto L4
    L9:
        this.c.clear();
    }
}
