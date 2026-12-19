package com.yy.hiyo.mixmodule.degraded;

import android.os.SystemClock;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.appbase.unifyconfig.config.sa;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SceneOptLimiter<T> implements com.yy.appbase.degrade.b<T> {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.appbase.degrade.c<T> b;

    @NotNull
    private final com.yy.hiyo.mixmodule.degraded.a c;

    @NotNull
    private final String d;

    @NotNull
    private final j e;

    @Nullable
    private Runnable f;
    private boolean g;

    @NotNull
    private final j h;

    @Nullable
    private Runnable i;

    @Nullable
    private Runnable j;
    private int k;
    private boolean l;

    private static final class a<T> {
        private T a;
        private final long b;
        private final long c;

        public a(T r1, long r2) {
            this.a = r1;
            this.b = r2;
            this.c = SystemClock.elapsedRealtime();
        }

        public final long a() {
            return this.b;
        }

        public final T b() {
            return this.a;
        }

        public final long c() {
            return this.c;
        }
    }

    public SceneOptLimiter(@NotNull String r2, @NotNull com.yy.appbase.degrade.c<T> r3, @NotNull com.yy.hiyo.mixmodule.degraded.a r4) {
        Intrinsics.checkNotNullParameter(r2, "sceneName");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "createCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = "FTScDOL " + r2;
        this.e = k.b(SceneOptLimiter$delayItemList$2.INSTANCE);
        this.h = k.b(SceneOptLimiter$frequencyIntervalItemList$2.INSTANCE);
    }

    private final boolean B() {
        SceneOptConfigItem r0 = sa.c(this.a);
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.stopAllWhenDelay;
    }

    private static final void C(SceneOptLimiter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.a();
    }

    public static /* synthetic */ void c(SceneOptLimiter r0) {
        o(r0);
    }

    public static /* synthetic */ void d(SceneOptLimiter r0) {
        k(r0);
    }

    public static /* synthetic */ void e(SceneOptLimiter r0) {
        C(r0);
    }

    public static /* synthetic */ void f(SceneOptLimiter r0) {
        p(r0);
    }

    public static final /* synthetic */ void g(SceneOptLimiter r0, Object r1) {
        r0.n(r1);
    }

    private final void h(SceneOptConfigItem r11) {
        PriorityBlockingQueue<a<T>> r0 = t();
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(((a) r2.next()).b());
        goto L4
    L6:
        CopyOnWriteArrayList<a<T>> r3 = r();
        ArrayList r4 = new ArrayList(r.w(r3, 10));
        Iterator<T> r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r4.add(((a) r5.next()).b());
        goto L8
    L10:
        List<? extends T> r6 = r.A0(r1, r4);
        List<T> r12 = this.b.d(r6, r11.discardRatio, r11.discardMinRemain, r11.forceClearThreshold);
        if (r12 == null) goto L21;
        m.l(this.d, "checkListWhenDiscard list: %d removeList: %s, delayItemList.size: %d, frequencyIntervalItemList: %d", new Object[]{Integer.valueOf(r6.size()), Integer.valueOf(r12.size()), Integer.valueOf(r().size()), Integer.valueOf(t().size())});
        Iterator<T> r7 = r12.iterator();
    L14:
        if (r7.hasNext() == false) goto L16;
        final T r8 = r7.next();
        r.F(t(), new SceneOptLimiter$checkListWhenDiscard$1$1$1(r8));
        r.H(r(), new SceneOptLimiter$checkListWhenDiscard$1$1$2(r8));
        goto L14
    L16:
        m.b(this.d, "checkListWhenDiscard after list: %d, removeList: %s, delayItemList.size: %d, frequencyIntervalItemList: %d", new Object[]{Integer.valueOf(r6.size()), Integer.valueOf(r12.size()), Integer.valueOf(r().size()), Integer.valueOf(t().size())});
        return;
    }

    private final void i() {
        Runnable r0 = this.f;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        this.f = null;
        r().clear();
        Runnable r1 = this.i;
        if (r1 == null) goto L8;
        u.Z(r1);
    L8:
        this.i = null;
        t().clear();
        Runnable r2 = this.j;
        if (r2 == null) goto L11;
        u.Z(r2);
    L11:
        this.j = null;
    }

    private final void j(T r5) {
        long r0 = v();
        r().add(new a(r5, r0));
        if (r0 > 0) goto L5;
        return;
    L5:
        if (this.f != null) goto L9;
        Runnable r6 = new c(this);
        this.f = r6;
        u.X(r6, r0);
        return;
    }

    private static final void k(final SceneOptLimiter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Runnable r0 = r5.f;
        if (r0 == null) goto L8;
        r5.z(r5.r(), r0, new SceneOptLimiter$delayLimit$1$1$1(r5));
        if (r5.s() <= 0) goto L9;
        r5.m();
        return;
    L9:
        return;
    }

    private final DiscardResult l(T r7, SceneOptConfigItem r8, int r9) {
        int r0 = r8.discardThreshold;
        int r1 = Integer.MAX_VALUE;
        if (r0 > 5) goto L6;
        r0 = Integer.MAX_VALUE;
    L6:
        int r2 = r8.thresholdControlTimes;
        if (r2 >= 1) goto L10;
        r2 = Integer.MAX_VALUE;
    L10:
        int r4 = r8.forceClearThreshold;
        if (r4 <= 20) goto L13;
        r1 = r4;
    L13:
        boolean r5 = this.l;
        if (r5 == false) goto L17;
        if (r9 > r0) goto L17;
    L16:
        int r6 = this.k + 1;
    L21:
        this.k = r6;
        if (this.k < r2) goto L24;
        this.l = !r5;
        this.k = 0;
    L24:
        if (r9 <= r0) goto L31;
        if (this.l == true) goto L28;
        if (r9 <= r1) goto L31;
    L28:
        h(r8);
        return this.b.c(r7, r8.discardRatio, r8.discardMinRemain, r8.forceClearThreshold);
    L31:
        return DiscardResult.NONE;
    L17:
        if (r5 == true) goto L20;
        if (r9 > r0) goto L16;
    L20:
        r6 = this.k - 1;
        goto L21
    }

    private final void m() {
        Runnable r0 = this.j;
        if (r0 == null) goto L6;
        u.Z(r0);
        r0.run();
        return;
    }

    private final void n(T r7) {
        long r0 = s();
        com.yy.appbase.degrade.c<T> r1 = this.b;
        if (r0 > 0) goto L7;
        r1.g(r7);
        return;
    L7:
        if (r1.e() == true) goto L9;
    L11:
        t().offer(new a(r7, s()));
        long r2 = v();
        if (r2 <= 0) goto L17;
        if (this.j != null) goto L17;
        Runnable r8 = new d(this);
        this.j = r8;
        u.X(r8, r2);
    L17:
        if (this.i != null) goto L20;
        Runnable r9 = new e(this);
        this.i = r9;
        Intrinsics.e(r9);
        r9.run();
        return;
    L20:
        return;
    L9:
        if ((!t().isEmpty()) == false) goto L11;
        t().clear();
        goto L11
    }

    private static final void o(final SceneOptLimiter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Runnable r0 = r3.j;
        if (r0 == null) goto L6;
        r3.z(r3.t(), r0, new SceneOptLimiter$frequencyIntervalLimit$1$1$1(r3));
        return;
    }

    private static final void p(SceneOptLimiter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.x();
    }

    private final CopyOnWriteArrayList<a<T>> r() {
        return (CopyOnWriteArrayList) this.e.getValue();
    }

    private final long s() {
        SceneOptConfigItem r0 = sa.c(this.a);
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.frequencyInterval;
    }

    private final PriorityBlockingQueue<a<T>> t() {
        return (PriorityBlockingQueue) this.h.getValue();
    }

    private final long v() {
        SceneOptConfigItem r0 = sa.c(this.a);
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.maxDelayTime;
    }

    private final boolean w() {
        if (this.g == false) goto L11;
        SceneOptConfigItem r0 = sa.c(this.a);
        if (r0 == null) goto L7;
        boolean r1 = r0.needDelay;
    L8:
        if (r1 == false) goto L12;
        return true;
    L12:
        return false;
    L7:
        r1 = false;
        goto L8
    L11:
        return false;
    }

    private final void x() {
        if (t().isEmpty() == false) goto L5;
    L16:
        this.i = null;
        return;
    L5:
        if (w() == true) goto L16;
        a<T> r0 = t().poll();
        this.b.g(r0.b());
        long r2 = s();
        if (r2 <= 0) goto L10;
        u.Z(this.i);
        u.X(this.i, r2);
        return;
    L10:
        u.Z(this.i);
        this.i = null;
        Iterator<T> r1 = t().iterator();
    L12:
        if (r1.hasNext() == false) goto L14;
        a r3 = (a) r1.next();
        this.b.g((T) r3.b());
        goto L12
    L14:
        t().clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void y() {
        m.l(this.d, "onRecover delay size: %d", new Object[]{Integer.valueOf(r().size())});
        u.Z(this.f);
        this.f = null;
        Iterator<T> r0 = r().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        n(((a) r0.next()).b());
        goto L4
    L6:
        r().clear();
        Runnable r1 = this.i;
        if (r1 == null) goto L11;
        u.Z(r1);
        r1.run();
        return;
    }

    private final void z(Collection<a<T>> r16, Runnable r17, Function1<? super T, Unit> r18) {
        m.l(this.d, "onTimeoutCheck list size: %d", new Object[]{Integer.valueOf(r16.size())});
        if (r16.isEmpty() == false) goto L6;
        u.Z(r17);
        return;
    L6:
        Iterator<a<T>> r1 = r16.iterator();
        ArrayList r3 = new ArrayList();
        long r6 = SystemClock.elapsedRealtime();
    L8:
        if (r1.hasNext() == false) goto L13;
        a<T> r4 = r1.next();
        long r8 = r6 - r4.c();
        if (Math.abs(r8 - r4.a()) <= 200) goto L12;
        r3.add(r4);
        r18.invoke((Object) r4.b());
        goto L8
    L12:
        u.Z(r17);
        u.X(r17, r8);
    L13:
        r16.removeAll(r3);
        m.l(this.d, "onTimeoutCheck remove.size: %d, list.size: %d", new Object[]{Integer.valueOf(r3.size()), Integer.valueOf(r16.size())});
    }

    public final void A() {
        m.l(this.d, "startDelay highPrefNeedDelay: %b", new Object[]{Boolean.valueOf(this.g)});
        this.g = true;
        if (w() == true) goto L5;
        return;
    L5:
        if (B() == false) goto L9;
        m.l(this.d, "onStopAnimate", new Object[0]);
        this.b.b();
        return;
    }

    public final void D() {
        m.l(this.d, "stopDelay highPrefNeedDelay: %b", new Object[]{Boolean.valueOf(this.g)});
        if (w() == true) goto L5;
    L7:
        this.g = false;
        y();
        return;
    L5:
        if (B() == false) goto L7;
        this.g = false;
        y();
        m.l(this.d, "onRecoverAnimate", new Object[0]);
        u.W(new f(this));
    }

    @Override // com.yy.appbase.degrade.b
    public void a(T r5, int r6) {
        if (this.b.f(r5) == false) goto L6;
    L4:
        this.b.g(r5);
        return;
    L6:
        SceneOptConfigItem r0 = sa.c(this.a);
        if (r0 == null) goto L4;
        DiscardResult r1 = DiscardResult.NONE;
        if (r0.discardSwitch == false) goto L13;
        r1 = l(r5, r0, (r6 + r().size()) + t().size());
    L13:
        if (r1 != DiscardResult.DISCARD_ALSO_NEW) goto L15;
        return;
    L15:
        if (w() == false) goto L21;
        Runnable r7 = this.i;
        if (r7 == null) goto L19;
        u.Z(r7);
    L19:
        j(r5);
        return;
    L21:
        if (r0.frequencyInterval <= 0) goto L23;
        n(r5);
        return;
    L23:
        this.b.g(r5);
    }

    @Override // com.yy.appbase.degrade.b
    public void b(T r2) {
        a(r2, 0);
    }

    @Override // com.yy.appbase.degrade.b
    public void destroy() {
        m.l(this.d, "destroy ", new Object[0]);
        i();
        this.c.a(this);
    }

    @NotNull
    public final com.yy.appbase.degrade.c<T> q() {
        return this.b;
    }

    @NotNull
    public final String u() {
        return this.a;
    }
}
