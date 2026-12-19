package com.yy.hiyo.wallet.ad;

import android.util.SparseArray;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AdCachePool {

    @NotNull
    public static final AdCachePool a = null;

    @NotNull
    private static final SparseArray<LinkedList<com.yy.socialplatformbase.data.a>> b = null;

    @NotNull
    private static final ConcurrentHashMap<Integer, LinkedList<com.yy.socialplatformbase.data.a>> c = null;

    @NotNull
    private static ConcurrentHashMap<Integer, l1> d;

    @Nullable
    private static a e;

    public interface a {
        void a(@NotNull LinkedList<com.yy.socialplatformbase.data.a> r1, int r2);

        void b(@NotNull List<? extends com.yy.socialplatformbase.data.a> r1);
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ArrayList a;

        public b(ArrayList r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a r0 = AdCachePool.a.g();
            if (r0 == null) goto L6;
            r0.b(this.a);
            return;
        }
    }

    static {
        a = new AdCachePool();
        b = new SparseArray(32);
        c = new ConcurrentHashMap();
        d = new ConcurrentHashMap();
    }

    private AdCachePool() {
    }

    public static final /* synthetic */ void a(AdCachePool r0, int r1) {
        r0.c(r1);
    }

    public static final /* synthetic */ long b(AdCachePool r0, int r1) {
        return r0.f(r1);
    }

    private final void c(int r14) {
        d.remove(Integer.valueOf(r14));
        monitor-enter(this);
        LinkedList<com.yy.socialplatformbase.data.a> r0 = c.get(Integer.valueOf(r14));     // Catch: Throwable -> L28
        com.yy.socialplatformbase.data.a r1 = null;
        if (r0 == null) goto L24;
        long r2 = s1.l();     // Catch: Throwable -> L28
        long r4 = a.f(r14);     // Catch: Throwable -> L28
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L28
        Intrinsics.checkNotNullExpressionValue(r0, "list");     // Catch: Throwable -> L28
        Iterator<T> r3 = r0.iterator();     // Catch: Throwable -> L28
    L7:
        long r8 = 0;
        if (r3.hasNext() == false) goto L17;
        com.yy.socialplatformbase.data.a r7 = (com.yy.socialplatformbase.data.a) r3.next();     // Catch: Throwable -> L28
        if ((r2 - r7.e()) > r4) goto L11;
        if (r1 == null) goto L15;
        r8 = r1.e();     // Catch: Throwable -> L28
    L15:
        if (r8 >= r7.e()) goto L7;
        r1 = r7;
        goto L7
    L11:
        r6.add(r7);     // Catch: Throwable -> L28
        goto L7
    L17:
        com.yy.base.logger.m.l("FTAdv.AdCachePool", "handle ad expired platform:" + r14 + " expiredSize:" + r6.size(), new Object[0]);     // Catch: Throwable -> L28
        if ((!r6.isEmpty()) == false) goto L24;
        Iterator r15 = r6.iterator();     // Catch: Throwable -> L28
    L21:
        if (r15.hasNext() == false) goto L23;
        a.m((com.yy.socialplatformbase.data.a) r15.next());     // Catch: Throwable -> L28
        goto L21
    L23:
        u.T(new b(r6), 0, com.yy.weight.extensions.a.C2724a.b.a());     // Catch: Throwable -> L28
    L24:
        monitor-exit(this);
        if (r1 == null) goto L42;
        p(r1);
        return;
    L42:
        return;
    L28:
        th = move-exception;
        throw th;
    }

    private final long f(int r7) {
        com.yy.appbase.unifyconfig.config.j r8 = com.yy.appbase.unifyconfig.config.g.c.a(r7);
        if (r8 == null) goto L5;
        long r2 = r8.a() * ((long) 60000);
    L7:
        if (r2 > 0) goto L11;
        return 3600000;
    L11:
        return r2;
    L5:
        r2 = 0;
        goto L7
    }

    private final boolean i(int r2, String r3, com.yy.socialplatformbase.data.a r4) {
        com.yy.socialplatformbase.a r5 = com.yy.socialplatformbase.c.c().d(r2);
        if (r5 == null) goto L8;
        if (r4 != null) goto L7;
        r4 = new com.yy.socialplatformbase.data.a(r3, null);
    L7:
        return r5.n(r4);
    L8:
        return false;
    }

    private final synchronized void m(com.yy.socialplatformbase.data.a r3) {
        monitor-enter(this);
        LinkedList<com.yy.socialplatformbase.data.a> r0 = c.get(Integer.valueOf(r3.c()));     // Catch: Throwable -> L11
        if (r0 == null) goto L6;
        r0.remove(r3);     // Catch: Throwable -> L11
    L6:
        LinkedList<com.yy.socialplatformbase.data.a> r1 = b.get(r3.r);     // Catch: Throwable -> L11
        if (r1 == null) goto L9;
        r1.remove(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private final synchronized void n(com.yy.socialplatformbase.data.a r4) {
        monitor-enter(this);
        LinkedList<com.yy.socialplatformbase.data.a> r0 = c.get(Integer.valueOf(r4.c()));     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        r0.remove(r4);     // Catch: Throwable -> L13
        if (r0.isEmpty() == false) goto L11;
        l1 r1 = d.remove(Integer.valueOf(r4.c()));     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r1, "remove(entity.adPlatformId)");     // Catch: Throwable -> L13
        l1.a.a(r1, null, 1, null);     // Catch: Throwable -> L13
    L10:
        com.yy.base.logger.m.l("FTAdv.AdCachePool", "ad refresh job cancel platformId " + r4.c(), new Object[0]);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private final void p(com.yy.socialplatformbase.data.a r8) {
        int r9 = r8.c();
        if (d.get(Integer.valueOf(r9)) != null) goto L6;
        l1 r0 = kotlinx.coroutines.g.d(com.yy.base.coroutine.c.a.a(), null, null, new AdCachePool$startCountdownTimer$1$job$1(this, r9, null), 3, null);
        Integer r10 = Integer.valueOf(r9);
        d.put(r10, r0);
        return;
    }

    @Nullable
    public final synchronized com.yy.socialplatformbase.data.a d(int r2) {
        monitor-enter(this);
        LinkedList<com.yy.socialplatformbase.data.a> r3 = b.get(r2);     // Catch: Throwable -> L10
        if (r3 == null) goto L7;
        com.yy.socialplatformbase.data.a r4 = (com.yy.socialplatformbase.data.a) r.j0(r3);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return r4;
    L7:
        r4 = null;
    L10:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized List<com.yy.socialplatformbase.data.a> e(int r2) {
        monitor-enter(this);
        LinkedList<com.yy.socialplatformbase.data.a> r3 = b.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final a g() {
        return e;
    }

    public final synchronized boolean h(int r7) {
        monitor-enter(this);
        LinkedList<com.yy.socialplatformbase.data.a> r8 = b.get(r7);     // Catch: Throwable -> L21
        if (r8 == null) goto L19;
        Iterator<T> r9 = r8.iterator();     // Catch: Throwable -> L21
    L7:
        if (r9.hasNext() == false) goto L19;
        com.yy.socialplatformbase.data.a r0 = (com.yy.socialplatformbase.data.a) r9.next();     // Catch: Throwable -> L21
        if (r0.c() != 6) goto L16;
        if (r0.b() != AdvertiseType.motivation.getValue()) goto L16;
        AdCachePool r1 = a;     // Catch: Throwable -> L21
        int r2 = r0.c();     // Catch: Throwable -> L21
        String r4 = r0.g();     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r4, "entity.placementId");     // Catch: Throwable -> L21
        if (r1.i(r2, r4, r0) == false) goto L7;
        monitor-exit(this);
        return true;
    L16:
        monitor-exit(this);
        return true;
    L19:
        monitor-exit(this);
        return false;
    L21:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized com.yy.socialplatformbase.data.a j(int r6) {
        monitor-enter(this);
        SparseArray<LinkedList<com.yy.socialplatformbase.data.a>> r0 = b;     // Catch: Throwable -> L23
        LinkedList<com.yy.socialplatformbase.data.a> r1 = r0.get(r6);     // Catch: Throwable -> L23
        if (r1 == null) goto L15;
        com.yy.socialplatformbase.data.a r2 = r1.poll();     // Catch: Throwable -> L23
        if (r1.isEmpty() == false) goto L8;
        r0.remove(r6);     // Catch: Throwable -> L23
    L8:
        if (r2 == null) goto L10;
        a.n(r2);     // Catch: Throwable -> L23
    L10:
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L23
        r3.append("get ad cache ");     // Catch: Throwable -> L23
        r3.append(r6);     // Catch: Throwable -> L23
        r3.append(' ');     // Catch: Throwable -> L23
        if (r2 == null) goto L13;
        boolean r4 = true;
    L14:
        r3.append(r4);     // Catch: Throwable -> L23
        com.yy.base.logger.m.l("FTAdv.AdCachePool", r3.toString(), new Object[0]);     // Catch: Throwable -> L23
    L16:
        String r7 = "hitAdCache/" + r6;     // Catch: Throwable -> L23
        if (r2 == null) goto L19;
        String r5 = "0";
    L20:
        com.yy.yylite.commonbase.hiido.i.I(r7, 0, r5);     // Catch: Throwable -> L23
        monitor-exit(this);
        return r2;
    L19:
        r5 = "1";
        goto L20
    L13:
        r4 = false;
        goto L14
    L15:
        r2 = null;
    L23:
        th = move-exception;
        throw th;
    }

    public final void k(int r5, @NotNull com.yy.socialplatformbase.data.a r6) {
        Intrinsics.checkNotNullParameter(r6, "adEntity");
        r6.r = r5;
        monitor-enter(this);
        SparseArray<LinkedList<com.yy.socialplatformbase.data.a>> r0 = b;     // Catch: Throwable -> L17
        LinkedList<com.yy.socialplatformbase.data.a> r1 = r0.get(r5);     // Catch: Throwable -> L17
        if (r1 != null) goto L7;
        r1 = new LinkedList();     // Catch: Throwable -> L17
        r0.put(r5, r1);     // Catch: Throwable -> L17
    L7:
        r1.addLast(r6);     // Catch: Throwable -> L17
        a r2 = e;     // Catch: Throwable -> L17
        if (r2 == null) goto L10;
        r2.a(r1, r5);     // Catch: Throwable -> L17
    L10:
        ConcurrentHashMap<Integer, LinkedList<com.yy.socialplatformbase.data.a>> r3 = c;     // Catch: Throwable -> L17
        LinkedList<com.yy.socialplatformbase.data.a> r4 = r3.get(Integer.valueOf(r6.c()));     // Catch: Throwable -> L17
        if (r4 != null) goto L13;
        r4 = new LinkedList();     // Catch: Throwable -> L17
        r3.put(Integer.valueOf(r6.c()), r4);     // Catch: Throwable -> L17
    L13:
        Intrinsics.checkNotNullExpressionValue(r4, "platformAdCache[adEntity…    newList\n            }");     // Catch: Throwable -> L17
        r4.addLast(r6);     // Catch: Throwable -> L17
        com.yy.base.logger.m.l("FTAdv.AdCachePool", "put ad cache " + r5 + ' ' + r1.size(), new Object[0]);     // Catch: Throwable -> L17
        Unit r7 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(this);
        p(r6);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public final synchronized void l(int r4) {
        monitor-enter(this);
        LinkedList<com.yy.socialplatformbase.data.a> r0 = b.get(r4);     // Catch: Throwable -> L12
        if (r0 == null) goto L9;
        Iterator<T> r1 = r0.iterator();     // Catch: Throwable -> L12
    L7:
        if (r1.hasNext() == false) goto L9;
        com.yy.socialplatformbase.data.a r2 = (com.yy.socialplatformbase.data.a) r1.next();     // Catch: Throwable -> L12
        a.n(r2);     // Catch: Throwable -> L12
    L9:
        b.remove(r4);     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public final void o(@Nullable a r1) {
        e = r1;
    }
}
