package com.yy.game.gamemodule.pkgame.ad;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.h;
import com.yy.socialplatformbase.callback.c;
import com.yy.socialplatformbase.callback.d;
import java.util.Map;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PkGameAdHelper {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final j<Integer> b = null;

    @NotNull
    private static final j<h> c = null;

    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.ad.PkGameAdHelper$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC0884a implements Runnable {
            public RunnableC0884a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a r0 = PkGameAdHelper.a;
                h r1 = a.b(r0);
                if (r1 == null) goto L6;
                r1.YC(a.c(r0), new b());
                return;
            }
        }

        public static final class b implements c {
            b() {
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void a() {
                com.yy.socialplatformbase.callback.b.i(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
                com.yy.socialplatformbase.callback.b.k(this, r1);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void c(long r1, long r3) {
                com.yy.socialplatformbase.callback.b.d(this, r1, r3);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void d() {
                com.yy.socialplatformbase.callback.b.e(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void e(long r1, long r3) {
                com.yy.socialplatformbase.callback.b.f(this, r1, r3);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void f(long r1, long r3) {
                com.yy.socialplatformbase.callback.b.h(this, r1, r3);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ Map g() {
                return com.yy.socialplatformbase.callback.b.c(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void h() {
                com.yy.socialplatformbase.callback.b.n(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ String i() {
                return com.yy.socialplatformbase.callback.b.b(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void j() {
                com.yy.socialplatformbase.callback.b.o(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
                com.yy.socialplatformbase.callback.b.g(this, r1);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ int l() {
                return com.yy.socialplatformbase.callback.b.a(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void m() {
                com.yy.socialplatformbase.callback.b.m(this);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void n(@Nullable com.yy.socialplatformbase.data.a r3) {
                StringBuilder r0 = new StringBuilder();
                r0.append("onAdLoadSuccess ad:");
                if (r3 == null) goto L5;
                String r4 = r3.g();
            L6:
                r0.append(r4);
                m.b("PkGameAdHelper", r0.toString(), new Object[0]);
                return;
            L5:
                r4 = null;
                goto L6
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onAdClicked() {
                com.yy.socialplatformbase.callback.b.j(this);
            }

            @Override // com.yy.socialplatformbase.callback.e
            public void onError(int r1, @Nullable String r2) {
                d.a(this, r1, r2);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onInterstitialDismissed() {
                com.yy.socialplatformbase.callback.b.l(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onRewardedVideoClosed() {
                com.yy.socialplatformbase.callback.b.p(this);
            }

            @Override // com.yy.socialplatformbase.callback.c
            public /* synthetic */ void onRewardedVideoCompleted() {
                com.yy.socialplatformbase.callback.b.q(this);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0) {
            r0.d();
        }

        public static final /* synthetic */ h b(a r0) {
            return r0.e();
        }

        public static final /* synthetic */ int c(a r0) {
            return r0.f();
        }

        private final void d() {
            if (u.O() == false) goto L5;
            u.S(new RunnableC0884a());
            return;
        L5:
            a r0 = PkGameAdHelper.a;
            h r1 = b(r0);
            if (r1 == null) goto L10;
            r1.YC(c(r0), new b());
            return;
        }

        private final h e() {
            return (h) PkGameAdHelper.a().getValue();
        }

        private final int f() {
            return ((Number) PkGameAdHelper.b().getValue()).intValue();
        }

        public final void g() {
            d();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.socialplatformbase.callback.c {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ Function0<Unit> b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ Function0 a;

            public a(Function0 r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.invoke();
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.ad.PkGameAdHelper$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC0885b implements Runnable {
            final /* synthetic */ Function0 a;

            public RunnableC0885b(Function0 r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.invoke();
            }
        }

        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ Function0 a;

            public c(Function0 r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.invoke();
            }
        }

        b(Ref$BooleanRef r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void a() {
            com.yy.socialplatformbase.callback.b.i(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.k(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void c(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.d(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void d() {
            com.yy.socialplatformbase.callback.b.e(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void e(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.f(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void f(long r1, long r3) {
            com.yy.socialplatformbase.callback.b.h(this, r1, r3);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ Map g() {
            return com.yy.socialplatformbase.callback.b.c(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void h() {
            com.yy.socialplatformbase.callback.b.n(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ String i() {
            return com.yy.socialplatformbase.callback.b.b(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void j() {
            com.yy.socialplatformbase.callback.b.o(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
            com.yy.socialplatformbase.callback.b.g(this, r1);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ int l() {
            return com.yy.socialplatformbase.callback.b.a(this);
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void m() {
            com.yy.socialplatformbase.callback.b.m(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r1) {
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onAdClicked() {
            com.yy.socialplatformbase.callback.b.j(this);
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r1, @Nullable String r2) {
            d.a(this, r1, r2);
            if (this.a.element == true) goto L8;
            Function0<Unit> r3 = this.b;
            if (u.O() == false) goto L7;
            r3.invoke();
            goto L8
        L7:
            u.W(new a(r3));
        L8:
            this.a.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onInterstitialDismissed() {
            com.yy.socialplatformbase.callback.b.l(this);
            if (this.a.element == true) goto L8;
            Function0<Unit> r0 = this.b;
            if (u.O() == false) goto L7;
            r0.invoke();
            goto L8
        L7:
            u.W(new RunnableC0885b(r0));
        L8:
            this.a.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public void onRewardedVideoClosed() {
            com.yy.socialplatformbase.callback.b.p(this);
            if (this.a.element == true) goto L8;
            Function0<Unit> r0 = this.b;
            if (u.O() == false) goto L7;
            r0.invoke();
            goto L8
        L7:
            u.W(new c(r0));
        L8:
            this.a.element = true;
        }

        @Override // com.yy.socialplatformbase.callback.c
        public /* synthetic */ void onRewardedVideoCompleted() {
            com.yy.socialplatformbase.callback.b.q(this);
        }
    }

    static {
        a = new a(null);
        b = k.b(PkGameAdHelper$Companion$locationId$2.INSTANCE);
        c = k.b(PkGameAdHelper$Companion$adService$2.INSTANCE);
    }

    public PkGameAdHelper() {
    }

    public static final /* synthetic */ j a() {
        return c;
    }

    public static final /* synthetic */ j b() {
        return b;
    }

    private final boolean d() {
        a r0 = a;
        h r1 = a.b(r0);
        if (r1 != null) goto L5;
    L7:
        return false;
    L5:
        if (r1.z6(a.c(r0)) != true) goto L7;
        return true;
    }

    private final void e(Function0<Unit> r6) {
        Ref$BooleanRef r0 = new Ref$BooleanRef();
        a r1 = a;
        h r2 = a.b(r1);
        if (r2 == null) goto L6;
        r2.x9(a.c(r1), null, new b(r0, r6));
        return;
    }

    public final void c(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "onContinue");
        if (d() == false) goto L5;
        e(r2);
        return;
    L5:
        r2.invoke();
        a.a(a);
    }
}
