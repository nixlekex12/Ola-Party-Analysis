package com.yy.socialplatform.platform.facebook.ad;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.yy.base.logger.m;
import com.yy.socialplatform.platform.facebook.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
class f implements AudienceNetworkAds.InitListener {
    private static f d;
    private volatile boolean a;
    private volatile boolean b;
    private final List<a> c;

    interface a {
        void a();

        void b(String r1);
    }

    private f() {
        this.c = new CopyOnWriteArrayList();
        h.a();
    }

    static f a() {
        if (d != null) goto L6;
        d = new f();
    L6:
        return d;
    }

    void b(Context r3, String r4, a r5) {
        ArrayList<String> r0 = new ArrayList(1);
        r0.add(r4);
        a().c(r3, r0, r5);
    }

    void c(Context r2, ArrayList<String> r3, a r4) {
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
        AudienceNetworkAds.buildInitSettings(r2).withPlacementIds(r3).withInitListener(this).initialize();
    }

    @Override // com.facebook.ads.AudienceNetworkAds.InitListener
    public void onInitialized(AudienceNetworkAds.InitResult r4) {
        this.a = false;
        this.b = r4.isSuccess();
        m.l("FacebookInitializer", "onInitialized %b, %s", new Object[]{Boolean.valueOf(this.b), r4.getMessage()});
        Iterator<a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        a r1 = r0.next();
        if (r4.isSuccess() == true) goto L7;
        r1.b(r4.getMessage());
        goto L4
    L7:
        r1.a();
        goto L4
    L9:
        this.c.clear();
    }
}
