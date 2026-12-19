package com.yy.hiyo.gamelist.home.adapter.item;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.m;
import com.yy.hiyo.bbs.base.bean.y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class DiscoverPeopleCompatProvider implements y, m {
    private com.yy.hiyo.gamelist.home.adapter.item.discovery.e a;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onStartAnim() {
        y.a.a(this);
        com.yy.hiyo.gamelist.home.adapter.item.discovery.e r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("holder");
        r0 = null;
    L5:
        r0.F();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onStopAnim() {
        y.a.b(this);
        com.yy.hiyo.gamelist.home.adapter.item.discovery.e r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("holder");
        r0 = null;
    L5:
        r0.G(1);
    }
}
