package com.applovin.impl.sdk.network;

import com.applovin.impl.fm;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sm;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PostbackServiceImpl implements AppLovinPostbackService {
    private final k a;

    public PostbackServiceImpl(k r1) {
        this.a = r1;
    }

    private boolean a(e r3) {
        Map r4 = r3.i();
        if (r4 != null) goto L6;
        return false;
    L6:
        Object r0 = r4.get("event");
        if ("postinstall".equals(r0) == false) goto L10;
        r0 = r4.get("sub_event");
    L10:
        return EventServiceImpl.ALLOW_PRE_INIT_EVENT_TYPES.contains(r0);
    }

    @Override // com.applovin.sdk.AppLovinPostbackService
    public void dispatchPostbackAsync(String r2, AppLovinPostbackListener r3) {
        dispatchPostbackRequest(e.b(this.a).f(r2).g(false).b(), r3);
    }

    public void dispatchPostbackRequest(e r3, sm.b r4, AppLovinPostbackListener r5) {
        fm r0 = new fm(r3, r4, this.a, r5);
        r0.a(a(r3));
        this.a.l0().a(r0, r4);
    }

    public void dispatchPostbackRequest(e r2, AppLovinPostbackListener r3) {
        dispatchPostbackRequest(r2, sm.b.f, r3);
    }

    public String toString() {
        return "PostbackService{}";
    }
}
