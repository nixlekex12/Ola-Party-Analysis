package com.yy.framework.service;

import android.app.Application;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.hgrouter.HgRouter;
import com.hgrouter.service.i;
import com.yy.framework.core.j;
import com.yy.framework.core.p;
import com.yy.framework.core.r;
import com.yy.framework.core.ui.t;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements e, r.a {

    @NotNull
    public static final a h = null;

    @Nullable
    private com.yy.framework.core.h a;

    @Nullable
    private Application b;

    @Nullable
    private h c;

    @Nullable
    private com.yy.framework.core.ui.b d;

    @Nullable
    private r.a f;

    @NotNull
    private final C0861b g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.framework.service.b$b, reason: collision with other inner class name */
    public static final class C0861b implements i.b {
        C0861b() {
        }

        @Override // com.hgrouter.service.i.b
        @Nullable
        public <T extends com.hgrouter.service.b> T a(@NotNull Class<T> r7) {
            Intrinsics.checkNotNullParameter(r7, "tClass");
            com.yy.base.a.c("ControllerService", "service is not register in time， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            com.hgrouter.lifecycle.f r2 = com.hgrouter.lifecycle.f.a;     // Catch: Exception -> L34
            r2.i();     // Catch: Exception -> L34
            if (com.yy.base.a.d == false) goto L7;
            com.yy.base.a.q("ControllerService", Log.getStackTraceString(new IllegalStateException("service is not register in time， service::" + r7)), new Object[0]);     // Catch: Exception -> L34
        L7:
            if (HgRouter.h().m(r7) == false) goto L10;
            com.yy.base.a.q("ControllerService", "service is register success in onAppCreate， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            return (T) HgRouter.g(r7);
        L10:
            r2.t();     // Catch: Exception -> L34
            if (HgRouter.h().m(r7) == false) goto L14;
            com.yy.base.a.q("ControllerService", "service is register success in onMainActivityCreate， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            return (T) HgRouter.g(r7);
        L14:
            r2.l();     // Catch: Exception -> L34
            if (HgRouter.h().m(r7) == false) goto L18;
            com.yy.base.a.q("ControllerService", "service is register success in onAppStartup， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            return (T) HgRouter.g(r7);
        L18:
            r2.o();     // Catch: Exception -> L34
            if (HgRouter.h().m(r7) == false) goto L22;
            com.yy.base.a.q("ControllerService", "service is register success in AfterOneSecond， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            return (T) HgRouter.g(r7);
        L22:
            r2.p();     // Catch: Exception -> L34
            if (HgRouter.h().m(r7) == false) goto L26;
            com.yy.base.a.q("ControllerService", "service is register success in AfterThreeSecond， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            return (T) HgRouter.g(r7);
        L26:
            r2.q();     // Catch: Exception -> L34
            if (HgRouter.h().m(r7) == false) goto L30;
            com.yy.base.a.q("ControllerService", "service is register success in AfterFiveSecond， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            return (T) HgRouter.g(r7);
        L30:
            r2.n();     // Catch: Exception -> L34
            if (HgRouter.h().m(r7) == false) goto L39;
            com.yy.base.a.q("ControllerService", "service is register success in AfterTenSecond， service::" + r7, new Object[0]);     // Catch: Exception -> L34
            return (T) HgRouter.g(r7);
        L39:
            return null;
        L34:
            e = move-exception;
            com.yy.base.a.h("ControllerService", e);
            return null;
        }
    }

    static {
        h = new a(null);
    }

    public b() {
        this.g = new C0861b();
    }

    @Override // com.yy.framework.service.e
    @NotNull
    public h Cp() {
        h r0 = this.c;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.framework.service.e
    public <T extends com.yy.framework.core.b> void I(@NotNull List<Class<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "controllerClassList");
        com.yy.framework.core.h r0 = this.a;
        Intrinsics.e(r0);
        r0.I(r2);
    }

    @Override // com.yy.framework.service.e
    public void Nx(@NotNull FragmentActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        h r0 = this.c;
        Intrinsics.e(r0);
        r0.c(r2);
        com.yy.framework.core.ui.b r1 = this.d;
        Intrinsics.e(r1);
        r1.H(r2);
        h r3 = this.c;
        Intrinsics.e(r3);
        r3.n0().F(r2);
    }

    @Override // com.yy.framework.service.e
    @Nullable
    public h Pu(@NotNull Application r4) {
        Intrinsics.checkNotNullParameter(r4, "application");
        com.hgrouter.stat.a.b("ControllerService.initEnv");
        h r1 = this.c;
        if (r1 == null) goto L5;
        return r1;
    L5:
        this.b = r4;
        this.c = new h(r4);
        this.d = new com.yy.framework.core.ui.b();
        h r2 = this.c;
        Intrinsics.e(r2);
        r2.a(new t(r4));
        h r3 = this.c;
        Intrinsics.e(r3);
        r3.b(this.d);
        com.yy.framework.core.ui.b r5 = this.d;
        Intrinsics.e(r5);
        r5.w(r4);
        com.yy.framework.core.h r6 = new com.yy.framework.core.h(this.c, new j());
        this.a = r6;
        Intrinsics.e(r6);
        r6.p(this);
        HgRouter.h().v(this.g);
        com.yy.framework.core.h r7 = this.a;
        v.t(r7, r7);
        z.i().s(this.a);
        com.hgrouter.stat.a.a("ControllerService.initEnv");
        return this.c;
    }

    @Override // com.yy.framework.service.e
    public <T extends com.yy.framework.core.b> void a0(@Nullable int[] r2, @Nullable int[] r3, @NotNull Class<T> r4, @Nullable p<T> r5) {
        Intrinsics.checkNotNullParameter(r4, "controllerClass");
        com.yy.framework.core.h r0 = this.a;
        Intrinsics.e(r0);
        r0.a0(r2, r3, r4, r5);
    }

    @Override // com.yy.framework.service.e
    public void cg(int r1) {
        onMsgHanderNotFind(r1);
    }

    @Override // com.yy.framework.service.e
    @NotNull
    public r et() {
        com.yy.framework.core.h r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.framework.core.r.a
    public void onMsgHanderNotFind(int r6) {
        if (r6 > 0) goto L8;
        com.yy.base.a.f("ControllerService", "msgId is not valid");     // Catch: Exception -> L41
        return;
    L8:
        if (com.yy.base.a.d == false) goto L10;
        com.yy.base.a.q("ControllerService", Log.getStackTraceString(new IllegalStateException("msgId is not register in time， msgId::" + r6)), new Object[0]);     // Catch: Exception -> L41
    L10:
        com.yy.base.a.c("ControllerService", "msgId is not register in time， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        r.a r1 = this.f;     // Catch: Exception -> L41
        if (r1 == null) goto L13;
        Intrinsics.e(r1);     // Catch: Exception -> L41
        r1.onMsgHanderNotFind(r6);     // Catch: Exception -> L41
    L13:
        com.hgrouter.lifecycle.f r2 = com.hgrouter.lifecycle.f.a;     // Catch: Exception -> L41
        r2.i();     // Catch: Exception -> L41
        if (r2(r6) == false) goto L17;
        com.yy.base.a.q("ControllerService", "msgId is register success in onAppCreate， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        return;
    L17:
        r2.t();     // Catch: Exception -> L41
        if (r2(r6) == false) goto L21;
        com.yy.base.a.q("ControllerService", "msgId is register success in onMainActivityCreate， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        return;
    L21:
        r2.l();     // Catch: Exception -> L41
        if (r2(r6) == false) goto L25;
        com.yy.base.a.q("ControllerService", "msgId is register success in onAppStartup， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        return;
    L25:
        r2.o();     // Catch: Exception -> L41
        if (r2(r6) == false) goto L29;
        com.yy.base.a.q("ControllerService", "msgId is register success in AfterOneSecond， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        return;
    L29:
        r2.p();     // Catch: Exception -> L41
        if (r2(r6) == false) goto L33;
        com.yy.base.a.q("ControllerService", "msgId is register success in AfterThreeSecond， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        return;
    L33:
        r2.q();     // Catch: Exception -> L41
        if (r2(r6) == false) goto L37;
        com.yy.base.a.q("ControllerService", "msgId is register success in AfterFiveSecond， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        return;
    L37:
        r2.n();     // Catch: Exception -> L41
        if (r2(r6) == false) goto L45;
        com.yy.base.a.q("ControllerService", "msgId is register success in AfterTenSecond， msgId::" + r6, new Object[0]);     // Catch: Exception -> L41
        return;
    L45:
        return;
    L41:
        e = move-exception;
        com.yy.base.a.h("ControllerService", e);
    }

    @Override // com.yy.framework.service.e
    public boolean r2(int r2) {
        com.yy.framework.core.h r0 = this.a;
        Intrinsics.e(r0);
        return r0.j(r2);
    }
}
