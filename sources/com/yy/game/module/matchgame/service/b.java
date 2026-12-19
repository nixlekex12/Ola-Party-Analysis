package com.yy.game.module.matchgame.service;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.v;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.pkgameactivity.CardInfo;
import net.ihago.ymicro.api.pkgameactivity.DanInfo;
import net.ihago.ymicro.api.pkgameactivity.GetMatchPageInfoReq;
import net.ihago.ymicro.api.pkgameactivity.GetMatchPageInfoRes;
import net.ihago.ymicro.api.pkgameactivity.GetUserActivityInfoReq;
import net.ihago.ymicro.api.pkgameactivity.GetUserActivityInfoRes;
import net.ihago.ymicro.api.pkgameactivity.GetUserDanInfoReq;
import net.ihago.ymicro.api.pkgameactivity.GetUserDanInfoRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final com.yy.hiyo.game.framework.match.d a;

    @NotNull
    private final net.ihago.ymicro.api.pkgameactivity.a b;
    private int c;
    private int d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ String b;

        public a(b r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GetUserActivityInfoRes r0 = (GetUserActivityInfoRes) b.a(this.a).d(new GetUserActivityInfoReq()).e().getRes();
            if (r0 == null) goto L6;
            com.yy.game.module.matchgame.service.a r1 = com.yy.game.module.matchgame.service.a.a;
            r1.i(this.b);
            r1.h(String.valueOf(r0.activity_id));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.module.matchgame.service.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC0984b implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ Function1 b;

        public RunnableC0984b(b r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GetUserDanInfoRes r0 = (GetUserDanInfoRes) b.a(this.a).e(new GetUserDanInfoReq()).e().getRes();
            if (r0 == null) goto L5;
            DanInfo r1 = r0.dan;
        L6:
            if (r1 == null) goto L10;
            b r2 = this.a;
            Integer r3 = r1.value;
            Intrinsics.checkNotNullExpressionValue(r3, "level.value");
            b.b(r2, r3.intValue());
            m.l("PkEventMatchService", "requestMyLevel level = " + r1 + ", " + com.yy.game.module.matchgame.service.c.a(r1), new Object[0]);
            u.X(new c(this.b, r1), 0);
            return;
        L10:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ DanInfo b;

        public c(Function1 r1, DanInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ Function1 b;

        public d(b r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GetMatchPageInfoRes r0 = (GetMatchPageInfoRes) b.a(this.a).c(new GetMatchPageInfoReq()).e().getRes();
            if (r0 == null) goto L5;
            CardInfo r1 = r0.card;
        L6:
            if (r1 == null) goto L10;
            u.X(new e(this.b, r1), 0);
            return;
        L10:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ CardInfo b;

        public e(Function1 r1, CardInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    public b(@NotNull com.yy.hiyo.game.framework.match.d r2) {
        Intrinsics.checkNotNullParameter(r2, "matcher");
        this.a = r2;
        p0.a r3 = p0.a;
        Object r4 = net.ihago.ymicro.api.pkgameactivity.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        this.b = (net.ihago.ymicro.api.pkgameactivity.a) ((l) r4);
    }

    public static final /* synthetic */ net.ihago.ymicro.api.pkgameactivity.a a(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ void b(b r0, int r1) {
        r0.d = r1;
    }

    public final void c(int r2) {
        this.a.q7(r2);
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.c;
    }

    public boolean f(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "matchContext");
        return ((v) ServiceManagerProxy.getService(v.class)).gf(r2);
    }

    public final void g(@NotNull String r4, @NotNull i r5) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Intrinsics.checkNotNullParameter(r5, "matchContext");
        com.yy.weight.extensions.a.C2724a r6 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this, r4), 0, r6.a());
    }

    public final void h(@NotNull Function1<? super DanInfo, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "onSuccess");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new RunnableC0984b(this, r5), 0, r0.a());
    }

    public final void i(long r4, @NotNull Function1<? super DanInfo, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "next");
        StringBuilder r1 = new StringBuilder();
        r1.append("requestOtherLevel uid ");
        r1.append(r4);
        r1.append(", otherLevel = ");
        r1.append(this.c);
        r1.append(", ");
        DanInfo r5 = ((v) ServiceManagerProxy.getService(v.class)).M().getLevels().get(Integer.valueOf(this.c));
        if (r5 == null) goto L5;
        String r7 = com.yy.game.module.matchgame.service.c.a(r5);
    L6:
        r1.append(r7);
        m.l("PkEventMatchService", r1.toString(), new Object[0]);
        DanInfo r8 = ((v) ServiceManagerProxy.getService(v.class)).M().getLevels().get(Integer.valueOf(this.c));
        if (r8 == null) goto L10;
        r6.invoke(r8);
        return;
    L10:
        return;
    L5:
        r7 = null;
        goto L6
    }

    public final void j(long r3, @NotNull Function1<? super CardInfo, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "next");
        com.yy.weight.extensions.a.C2724a r4 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(this, r5), 0, r4.a());
    }

    public final void k(int r3) {
        this.c = r3;
        m.l("PkEventMatchService", "otherLevel = " + r3, new Object[0]);
    }
}
