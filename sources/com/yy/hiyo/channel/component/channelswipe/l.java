package com.yy.hiyo.channel.component.channelswipe;

import android.graphics.drawable.Drawable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.module.main.enter.p;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    @NotNull
    public static final l a = null;

    @NotNull
    private static final ConcurrentHashMap<String, WeakReference<com.yy.hiyo.channel.cbase.module.radio.a>> b = null;

    @NotNull
    private static final Queue<com.yy.hiyo.channel.cbase.module.radio.a> c = null;

    @Nullable
    private static Runnable d;

    static {
        a = new l();
        b = new ConcurrentHashMap();
        c = new LinkedList();
    }

    private l() {
    }

    public static /* synthetic */ String a(String r0) {
        return k(r0);
    }

    public static /* synthetic */ void b() {
        d();
    }

    private final void c() {
        Runnable r0 = d;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        Runnable r1 = new k();
        d = r1;
        u.r(r1, 100000);
    }

    private static final void d() {
        a.i();
        d = null;
    }

    private final void i() {
        Queue<com.yy.hiyo.channel.cbase.module.radio.a> r0 = c;
        monitor-enter(r0);
        com.yy.base.logger.m.l("ReusedPage", "clearPageCache", new Object[0]);     // Catch: Throwable -> L16
        if (r0.size() <= 0) goto L13;
        Iterator<com.yy.hiyo.channel.cbase.module.radio.a> r1 = r0.iterator();     // Catch: Throwable -> L16
    L8:
        if (r1.hasNext() == false) goto L12;
        com.yy.hiyo.channel.cbase.module.radio.a r2 = r1.next();     // Catch: Throwable -> L16
        if (r2 == null) goto L8;
        r2.release();     // Catch: Throwable -> L16
        goto L8
    L12:
        c.clear();     // Catch: Throwable -> L16
    L13:
        Unit r3 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r0);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private static final String k(String r1) {
        Intrinsics.checkNotNullParameter(r1, "$cid");
        return r1;
    }

    public final void e() {
        Runnable r0 = d;
        if (r0 == null) goto L5;
        u.Z(r0);
        d = null;
    L5:
        i();
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        WeakReference<com.yy.hiyo.channel.cbase.module.radio.a> r3 = b.remove(r2);
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    @Nullable
    public final com.yy.hiyo.channel.cbase.module.radio.a g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        WeakReference<com.yy.hiyo.channel.cbase.module.radio.a> r3 = b.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.get();
    }

    @Nullable
    public final com.yy.hiyo.channel.cbase.module.radio.a h() {
        com.yy.hiyo.channel.cbase.module.radio.a r2 = null;
        if (((com.yy.hiyo.channel.service.radio.a) ServiceManagerProxy.c().U(com.yy.hiyo.channel.service.radio.a.class)).QJ() == true) goto L6;
        com.yy.base.logger.m.l("ReusedPage", "isSupportPageReuse == false", new Object[0]);
        i();
        return null;
    L6:
        Runnable r0 = d;
        if (r0 == null) goto L9;
        u.Z(r0);
        d = null;
    L9:
        Queue<com.yy.hiyo.channel.cbase.module.radio.a> r1 = c;
        monitor-enter(r1);
    L24:
        th = move-exception;
        throw th;
    L12:
        if (r1.size() <= 0) goto L21;
        com.yy.hiyo.channel.cbase.module.radio.a r3 = r1.poll();     // Catch: Throwable -> L24
        if (r3 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r3, "page");     // Catch: Throwable -> L24
        if (r3.a() == true) goto L18;
        com.yy.base.logger.m.l("ReusedPage", "getReuseCacheRadioPage success! size: " + r1.size(), new Object[0]);     // Catch: Throwable -> L24
        r2 = r3;
    L19:
        monitor-exit(r1);
        return r2;
    L18:
        r1.offer(r3);     // Catch: Throwable -> L24
        com.yy.base.logger.m.l("ReusedPage", "ReuseCacheRadioPage offer size: " + r1.size(), new Object[0]);     // Catch: Throwable -> L24
    L21:
        Unit r4 = Unit.a;     // Catch: Throwable -> L24
        monitor-exit(r1);
        return null;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.module.radio.a j(@NotNull final String r3, @NotNull ChannelWindow r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "window");
        com.yy.hiyo.channel.cbase.module.radio.a r0 = h();
        if (r0 == null) goto L5;
        r0.c(r4, new j(r3));
    L6:
        b.put(r3, new WeakReference(r0));
        return r0;
    L5:
        r0 = ((com.yy.hiyo.channel.service.radio.a) ServiceManagerProxy.c().U(com.yy.hiyo.channel.service.radio.a.class)).Ga(r3, r4);
        goto L6
    }

    public final void l(@NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "cid");
        Intrinsics.checkNotNullParameter(r8, "coverUrl");
        com.yy.base.logger.m.l("FTChannelChannelSwipeManager", "registerOnVideoSizeChange cid:" + r7, new Object[0]);
        WeakReference<com.yy.hiyo.channel.cbase.module.radio.a> r9 = b.get(r7);
        if (r9 == null) goto L12;
        com.yy.hiyo.channel.cbase.module.radio.a r0 = r9.get();
        if (r0 == null) goto L13;
        Drawable r1 = p.b(r8);
        if (r1 != null) goto L10;
        r1 = x0.e(p.c());
    L10:
        com.yy.hiyo.channel.cbase.module.radio.a.C1232a.a(r0, r1, false, false, 6, null);
        return;
    L13:
        return;
    }

    public final void m(@NotNull com.yy.hiyo.channel.cbase.module.radio.a r4) {
        Intrinsics.checkNotNullParameter(r4, "page");
        if (((com.yy.hiyo.channel.service.radio.a) ServiceManagerProxy.c().U(com.yy.hiyo.channel.service.radio.a.class)).QJ() == true) goto L5;
        return;
    L5:
        Queue<com.yy.hiyo.channel.cbase.module.radio.a> r0 = c;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (r0.size() >= 3) goto L10;
        r0.offer(r4);     // Catch: Throwable -> L14
    L10:
        Unit r5 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        c();
    }
}
