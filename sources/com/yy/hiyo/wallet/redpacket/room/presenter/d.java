package com.yy.hiyo.wallet.redpacket.room.presenter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class d implements c {
    private final Map<Class<? extends c>, c> a;

    public d() {
        this.a = new ConcurrentHashMap();
        d();
    }

    private synchronized void d() {
        monitor-enter(this);
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.entrance.a.class, new com.yy.hiyo.wallet.redpacket.room.presenter.entrance.a());     // Catch: Throwable -> L6
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.chat.a.class, new com.yy.hiyo.wallet.redpacket.room.presenter.chat.a());     // Catch: Throwable -> L6
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.guide.a.class, new com.yy.hiyo.wallet.redpacket.room.presenter.guide.a());     // Catch: Throwable -> L6
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.send.c.class, new com.yy.hiyo.wallet.redpacket.room.presenter.send.c());     // Catch: Throwable -> L6
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b.class, new com.yy.hiyo.wallet.redpacket.room.presenter.foreshow.b());     // Catch: Throwable -> L6
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.flow.a.class, new com.yy.hiyo.wallet.redpacket.room.presenter.flow.a());     // Catch: Throwable -> L6
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.result.a.class, new com.yy.hiyo.wallet.redpacket.room.presenter.result.a());     // Catch: Throwable -> L6
        this.a.put(com.yy.hiyo.wallet.redpacket.room.presenter.grab.a.class, new com.yy.hiyo.wallet.redpacket.room.presenter.grab.a());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized <P extends c> P a(@NonNull Class<P> r4) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (r.g(this.a) == false) goto L6;
        d();     // Catch: Throwable -> L13
    L6:
        c r0 = this.a.get(r4);     // Catch: Throwable -> L13
        if (r4.isInstance(r0) == false) goto L12;
        P r1 = (P) r0;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r1;
    L12:
        throw new IllegalStateException("you must init presenter before use " + r4);     // Catch: Throwable -> L13
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void b(Object r3) {
        Iterator<c> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b(r3);
        goto L4
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d r3) {
        Iterator<c> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().c(r3);
        goto L4
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onDestroy() {
        Iterator<c> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        r0.next().onDestroy();     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("PacketPresenterManager", e);
        goto L4
    L10:
        this.a.clear();
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onPause() {
        Iterator<c> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onPause();
        goto L4
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void t(ViewGroup r3) {
        Iterator<c> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().t(r3);
        goto L4
    }
}
