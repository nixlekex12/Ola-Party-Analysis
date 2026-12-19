package com.iab.omid.library.bytedance2.adsession;

import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes4.dex */
public final class AdEvents {
    private final a adSession;

    private AdEvents(a r1) {
        this.adSession = r1;
    }

    public static AdEvents createAdEvents(AdSession r2) {
        a r0 = (a) r2;
        g.a(r2, "AdSession is null");
        g.g(r0);
        g.b(r0);
        AdEvents r3 = new AdEvents(r0);
        r0.getAdSessionStatePublisher().a(r3);
        return r3;
    }

    public void impressionOccurred() {
        g.b(this.adSession);
        g.e(this.adSession);
        if (this.adSession.f() == true) goto L8;
        this.adSession.start();     // Catch: Exception -> L6
    L8:
        if (this.adSession.f() == false) goto L13;
        this.adSession.k();
        return;
    }

    public void loaded() {
        g.a(this.adSession);
        g.e(this.adSession);
        this.adSession.l();
    }

    public void loaded(@NonNull VastProperties r2) {
        g.a(r2, "VastProperties is null");
        g.a(this.adSession);
        g.e(this.adSession);
        this.adSession.a(r2.a());
    }
}
