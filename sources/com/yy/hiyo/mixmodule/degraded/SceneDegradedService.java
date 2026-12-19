package com.yy.hiyo.mixmodule.degraded;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.appbase.unifyconfig.config.sa;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SceneDegradedService implements com.yy.appbase.degrade.a {

    @NotNull
    public static final a i = null;

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;
    private boolean f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Runnable {

        @NotNull
        private final SceneDegradedService a;

        @NotNull
        private final String b;

        public b(@NotNull SceneDegradedService r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "service");
            Intrinsics.checkNotNullParameter(r3, "sceneName");
            this.a = r2;
            this.b = r3;
            u.X(this, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        public final void b() {
            u.Z(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.l(this);
        }
    }

    static {
        i = new a(null);
    }

    public SceneDegradedService() {
        this.a = "FTScDService";
        this.b = k.b(SceneDegradedService$limiterList$2.INSTANCE);
        this.c = k.b(SceneDegradedService$disableHighPerfSceneDelay$2.INSTANCE);
        this.d = k.b(SceneDegradedService$highPerfSceneList$2.INSTANCE);
        this.g = k.b(new SceneDegradedService$createCallback$2(this));
        this.h = k.b(new SceneDegradedService$limiterStopDelayTask$2(this));
    }

    public static final /* synthetic */ List b(SceneDegradedService r0) {
        return r0.h();
    }

    public static final /* synthetic */ void c(SceneDegradedService r0) {
        r0.q();
    }

    private final SceneDegradedService$createCallback$2.AnonymousClass1 d() {
        return (SceneDegradedService$createCallback$2.AnonymousClass1) this.g.getValue();
    }

    private final boolean e() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    private final List<b> f() {
        return (List) this.d.getValue();
    }

    private final List<WeakReference<SceneOptLimiter<?>>> h() {
        return (List) this.b.getValue();
    }

    private final Runnable i() {
        return (Runnable) this.h.getValue();
    }

    private final void n(String r4) {
        Iterator<b> r0 = f().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        b r1 = r0.next();
        if (Intrinsics.c(r1.a(), r4) == false) goto L4;
        r1.b();
        r0.remove();
        goto L4
    }

    private final void p() {
        this.f = true;
        Iterator<T> r0 = h().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        SceneOptLimiter r1 = (SceneOptLimiter) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.A();
        goto L4
    }

    private final void q() {
        this.f = false;
        Iterator<T> r0 = h().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        SceneOptLimiter r1 = (SceneOptLimiter) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.D();
        goto L4
    }

    @Override // com.yy.appbase.degrade.a
    @Nullable
    public SceneOptConfigItem PA(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sceneName");
        return sa.c(r2);
    }

    @Override // com.yy.appbase.degrade.a
    public void d5(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sceneName");
        if (e() == false) goto L6;
        return;
    L6:
        if (f().isEmpty() == false) goto L8;
        u.Z(i());
        p();
    L9:
        f().add(new b(this, r3));
        return;
    L8:
        n(r3);
        goto L9
    }

    @Override // com.yy.appbase.degrade.a
    public boolean j5() {
        return this.f;
    }

    public final void l(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "task");
        f().remove(r3);
        if (f().isEmpty() == false) goto L6;
        m.l(this.a, "onHighPerfSceneTimeout", new Object[0]);
        u.Z(i());
        q();
        return;
    }

    @Override // com.yy.appbase.degrade.a
    public void nB(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sceneName");
        if (e() == false) goto L5;
        return;
    L5:
        n(r3);
        if (f().isEmpty() == false) goto L9;
        u.Z(i());
        u.X(i(), 200);
        return;
    }

    @Override // com.yy.appbase.degrade.a
    @Nullable
    public <T> List<T> nF(@NotNull Collection<? extends T> r4, float r5, int r6, int r7, @NotNull Comparator<T> r8) {
        Intrinsics.checkNotNullParameter(r4, "itemList");
        Intrinsics.checkNotNullParameter(r8, "discardComparator");
        if (r6 <= r7) goto L5;
        r6 = 0;
    L5:
        int r1 = r4.size();
        if (r1 >= r6) goto L10;
        if (r1 >= r7) goto L10;
        return null;
    L10:
        PriorityQueue r2 = new PriorityQueue(r1, r8);
        r2.addAll(r4);
        if (r5 > 0.0f) goto L13;
    L15:
        int r9 = 0;
    L16:
        boolean r10 = true;
        if (1 > r6) goto L20;
        if (r6 >= r1) goto L20;
    L21:
        if (r10 == true) goto L23;
    L25:
        if (r7 <= 0) goto L30;
        if ((r1 - r9) <= r7) goto L30;
        r9 = r1 - r7;
    L30:
        if (r9 <= r2.size()) goto L33;
        r9 = r2.size();
    L33:
        return r.U0(r2).subList(0, r9);
    L23:
        if ((r1 - r9) >= r6) goto L25;
        r9 = r1 - r6;
    L20:
        r10 = false;
        goto L21
    L13:
        if (r5 > 1.0f) goto L15;
        r9 = (int) (r1 * r5);
        goto L16
    }

    @Override // com.yy.appbase.degrade.a
    @NotNull
    public <T> com.yy.appbase.degrade.b<T> pd(@NotNull String r5, @NotNull com.yy.appbase.degrade.c<T> r6) {
        Intrinsics.checkNotNullParameter(r5, "sceneName");
        Intrinsics.checkNotNullParameter(r6, "callback");
        Iterator<T> r0 = h().iterator();
    L3:
        SceneOptLimiter r2 = null;
        if (r0.hasNext() == false) goto L12;
        T r1 = r0.next();
        SceneOptLimiter r3 = (SceneOptLimiter) ((WeakReference) r1).get();
        if (r3 == null) goto L8;
        String r4 = r3.u();
    L10:
        if (Intrinsics.c(r4, r5) == false) goto L3;
    L13:
        WeakReference r7 = r1;
        if (r7 == null) goto L16;
        r2 = (SceneOptLimiter) r7.get();
    L16:
        if (r2 != null) goto L18;
    L20:
        if (r2 != null) goto L22;
    L24:
        SceneOptLimiter r8 = new SceneOptLimiter(r5, r6, d());
        h().add(new WeakReference(r8));
        return r8;
    L22:
        if (Intrinsics.c(r6, r2.q()) == true) goto L24;
        m.d(this.a, "重复调用创建，或者是否上一个没有调destroy销毁 " + r5 + ", " + r6, new Object[0]);
        goto L24
    L18:
        if (Intrinsics.c(r6, r2.q()) == false) goto L20;
        return r2;
    L8:
        r4 = null;
        goto L10
    L12:
        r1 = (T) null;
        goto L13
    }
}
