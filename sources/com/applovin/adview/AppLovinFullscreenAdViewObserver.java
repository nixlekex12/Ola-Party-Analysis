package com.applovin.adview;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import com.applovin.impl.n9;
import com.applovin.impl.ob;
import com.applovin.impl.sdk.k;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinFullscreenAdViewObserver implements m {
    private final k a;
    private final AtomicBoolean b;
    private n9 c;
    private ob d;

    public AppLovinFullscreenAdViewObserver(Lifecycle r3, ob r4, k r5) {
        this.b = new AtomicBoolean(true);
        this.d = r4;
        this.a = r5;
        r3.a(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        ob r0 = this.d;
        if (r0 == null) goto L5;
        r0.a();
        this.d = null;
    L5:
        n9 r1 = this.c;
        if (r1 == null) goto L9;
        r1.f();
        this.c.v();
        this.c = null;
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        n9 r0 = this.c;
        if (r0 == null) goto L6;
        r0.w();
        this.c.z();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.b.getAndSet(false) == false) goto L5;
        return;
    L5:
        n9 r0 = this.c;
        if (r0 == null) goto L9;
        r0.x();
        this.c.a(0);
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        n9 r0 = this.c;
        if (r0 == null) goto L6;
        r0.y();
        return;
    }

    public void setPresenter(n9 r1) {
        this.c = r1;
    }
}
