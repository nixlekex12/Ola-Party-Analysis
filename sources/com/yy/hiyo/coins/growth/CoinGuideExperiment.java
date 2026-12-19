package com.yy.hiyo.coins.growth;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import com.yy.hiyo.coins.base.GameCoinStateData;
import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoinGuideExperiment extends AbsExperiment {
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;

    @Nullable
    private a q;

    @Nullable
    private b r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;

    @Nullable
    private Runnable w;

    @NotNull
    private SparseArray<c> x;

    @NotNull
    private final kotlin.j y;

    @NotNull
    private final kotlin.j z;

    @GrowthExperimentCreator
    public static final class CoinGuideExperimentCreator extends com.yy.appbase.growth.d {
        public CoinGuideExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new CoinGuideExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean w() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private long a;
        private int b;
        private int c;
        private int d;
        private long e;
        private long f;

        public a() {
            this(0, 0, 0, 0, 0, 0, 63, null);
        }

        public a(long r1, int r3, int r4, int r5, long r6, long r8) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r8;
        }

        public /* synthetic */ a(long r11, int r13, int r14, int r15, long r16, long r18, int r20, DefaultConstructorMarker r21) {
            if ((r20 & 1) == 0) goto L5;
            long r0 = 800;
        L7:
            if ((r20 & 2) == 0) goto L9;
            int r2 = 1;
        L11:
            if ((r20 & 4) == 0) goto L13;
            int r3 = 3;
        L15:
            if ((r20 & 8) == 0) goto L17;
            int r4 = 7;
        L18:
            long r6 = 0;
            if ((r20 & 16) == 0) goto L21;
            long r8 = 0;
        L23:
            if ((r20 & 32) != 0) goto L26;
            r6 = r18;
        L26:
            this(r0, r2, r3, r4, r8, r6);
            return;
        L21:
            r8 = r16;
            goto L23
        L17:
            r4 = r15;
            goto L18
        L13:
            r3 = r14;
            goto L15
        L9:
            r2 = r13;
            goto L11
        L5:
            r0 = r11;
            goto L7
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final int c() {
            return this.b;
        }

        public final long d() {
            return this.f;
        }

        public final long e() {
            return this.e;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == true) goto L8;
            return false;
        L8:
            a r9 = (a) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L21;
            return false;
        L21:
            if (this.e == r9.e) goto L24;
            return false;
        L24:
            if (this.f == r9.f) goto L26;
            return false;
        L26:
            return true;
        }

        public final long f() {
            return this.a;
        }

        public final void g(int r1) {
            this.c = r1;
        }

        public final void h(int r1) {
            this.d = r1;
        }

        public int hashCode() {
            return (((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f);
        }

        public final void i(int r1) {
            this.b = r1;
        }

        public final void j(long r1) {
            this.f = r1;
        }

        public final void k(long r1) {
            this.e = r1;
        }

        public final void l(long r1) {
            this.a = r1;
        }

        @NotNull
        public String toString() {
            return "BalanceGuideConfig(threshold=" + this.a + ", dayTimes=" + this.b + ", continueDays=" + this.c + ", coolDays=" + this.d + ", fromStart=" + this.e + ", fromLast=" + this.f + ')';
        }
    }

    public static final class b {
        private boolean a;
        private int b;
        private long c;
        private boolean d;

        public b() {
            this(false, 0, 0, false, 15, null);
        }

        public b(boolean r1, int r2, long r3, boolean r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        public /* synthetic */ b(boolean r5, int r6, long r7, boolean r9, int r10, DefaultConstructorMarker r11) {
            if ((r10 & 1) == 0) goto L5;
            boolean r12 = false;
        L7:
            if ((r10 & 2) == 0) goto L9;
            int r1 = 0;
        L11:
            if ((r10 & 4) == 0) goto L13;
            r7 = 0;
        L13:
            long r2 = r7;
            if ((r10 & 8) == 0) goto L16;
            boolean r13 = false;
        L17:
            this(r12, r1, r2, r13);
            return;
        L16:
            r13 = r9;
            goto L17
        L9:
            r1 = r6;
            goto L11
        L5:
            r12 = r5;
            goto L7
        }

        public final boolean a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final long c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }

        public final void e(boolean r1) {
            this.a = r1;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof b) == true) goto L8;
            return false;
        L8:
            b r9 = (b) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L20;
            return false;
        L20:
            return true;
        }

        public final void f(int r1) {
            this.b = r1;
        }

        public final void g(long r1) {
            this.c = r1;
        }

        public final void h(boolean r1) {
            this.d = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = ((((r2 * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
            boolean r4 = this.d;
            if (r4 == true) goto L10;
            r1 = r4;
        L10:
            return r3 + r1;
        }

        @NotNull
        public String toString() {
            return "BalanceGuideResult(balanceGuide=" + this.a + ", currentTimes=" + this.b + ", noticeStartTime=" + this.c + ", resting=" + this.d + ')';
        }
    }

    public static final class c {

        @NotNull
        private com.yy.hiyo.coins.base.growth.a a;

        @Nullable
        private com.yy.appbase.growth.m b;

        @Nullable
        private Runnable c;

        public c(@NotNull com.yy.hiyo.coins.base.growth.a r2, @Nullable com.yy.appbase.growth.m r3, @Nullable Runnable r4) {
            Intrinsics.checkNotNullParameter(r2, "module");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public final void a() {
            View r0 = this.a.a();
            if (r0 != null) goto L5;
            return;
        L5:
            Runnable r1 = this.c;
            if (r1 == null) goto L9;
            r0.removeCallbacks(r1);
            this.c = null;
            return;
        }

        @Nullable
        public final com.yy.appbase.growth.m b() {
            return this.b;
        }

        @NotNull
        public final com.yy.hiyo.coins.base.growth.a c() {
            return this.a;
        }

        @Nullable
        public final Runnable d() {
            return this.c;
        }

        public final void e(@Nullable com.yy.appbase.growth.m r1) {
            this.b = r1;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public final void f(@NotNull com.yy.hiyo.coins.base.growth.a r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void g(@Nullable Runnable r1) {
            this.c = r1;
        }

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            com.yy.appbase.growth.m r1 = this.b;
            int r2 = 0;
            if (r1 != null) goto L5;
            int r3 = 0;
        L6:
            int r4 = (r0 + r3) * 31;
            Runnable r5 = this.c;
            if (r5 == null) goto L11;
            r2 = r5.hashCode();
        L11:
            return r4 + r2;
        L5:
            r3 = r1.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "PendingData(module=" + this.a + ", callback=" + this.b + ", task=" + this.c + ')';
        }
    }

    public CoinGuideExperiment() {
        this.v = true;
        this.x = new SparseArray();
        this.y = kotlin.k.b(CoinGuideExperiment$mExposurePart$2.INSTANCE);
        this.z = kotlin.k.b(CoinGuideExperiment$mExposureRect$2.INSTANCE);
        m("CoinGuidePresenter");
        com.yy.base.event.kvo.a.a(((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL(), this, "onGameCoinChanged");
        L();
        K0();
    }

    private final void A0() {
        if (this.p == false) goto L7;
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForCoinChanged", new Object[0]);
        this.p = false;
        d1.u("key_coin_wait_award_", false);
        this.s = true;
        d1.u("key_coin_after_play_guide_", true);
        this.o = true;
        c r0 = this.x.get(1);
        if (r0 == null) goto L9;
        G0(r0);
        return;
    L9:
        return;
    L7:
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForCoinChanged ignore", new Object[0]);
    }

    private final void B0(final c r3) {
        if (this.u == false) goto L7;
        View r0 = r3.c().a();
        if (r0 == null) goto L9;
        r0.post(new i(r3, this));
        return;
    L9:
        return;
    L7:
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForMall not mallGuide", new Object[0]);
    }

    private static final void C0(final c r3, final CoinGuideExperiment r4) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final View r0 = r3.c().a();
        if (r0 != null) goto L5;
        return;
    L5:
        final Rect r1 = new Rect();
        r3.a();
        if (r4.v == true) goto L8;
        return;
    L8:
        if (r4.k0(r0, r1, r4.q0()) == false) goto L14;
        r3.g(new e(r3, r4, r0, r1));
        Runnable r5 = r3.d();
        if (r5 == null) goto L15;
        r0.postDelayed(r5, 700);
        return;
    L15:
        return;
    }

    private static final void D0(c r1, CoinGuideExperiment r2, View r3, Rect r4) {
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$target");
        Intrinsics.checkNotNullParameter(r4, "$rect");
        if (r1.d() != null) goto L5;
        return;
    L5:
        if (r2.v == true) goto L7;
        return;
    L7:
        if (r2.k0(r3, r4, r2.q0()) == false) goto L12;
        E0(r2, r1);
        r1.g(null);
        return;
    }

    private static final void E0(CoinGuideExperiment r4, c r5) {
        if (r4.u == false) goto L9;
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForMall onResult", new Object[0]);
        r4.u = false;
        com.yy.appbase.growth.m r6 = r5.b();
        if (r6 == null) goto L7;
        r6.u(r5.c());
    L7:
        r5.a();
        return;
    }

    private final void F0() {
        Integer[] r1 = {0, 1, 2};
        int r5 = 0;
    L3:
        if (r5 >= 3) goto L15;
        int r6 = r1[r5].intValue();
        c r7 = this.x.get(r6);
        if (r7 == null) goto L13;
        if (r6 == 0) goto L12;
        if (r6 == 1) goto L11;
        if (r6 != 2) goto L14;
        v0(r7);
    L14:
        r5 = r5 + 1;
        goto L3
    L11:
        G0(r7);
        goto L14
    L12:
        r0(r7);
        goto L14
    L13:
        com.yy.base.logger.m.l("CoinGuidePresenter", "init finish, not contain: " + r6, new Object[0]);
        goto L14
    }

    private final void G0(final c r3) {
        if (this.o == true) goto L6;
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForPlay not coinPlayGuide", new Object[0]);
        return;
    L6:
        View r0 = r3.c().a();
        if (r0 == null) goto L10;
        r0.post(new com.yy.hiyo.coins.growth.a(r3, this));
        return;
    }

    private static final void H0(final c r3, final CoinGuideExperiment r4) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final View r0 = r3.c().a();
        if (r0 != null) goto L5;
        return;
    L5:
        final Rect r1 = new Rect();
        r3.a();
        if (r4.v == true) goto L8;
        return;
    L8:
        if (r4.k0(r0, r1, r4.q0()) == false) goto L14;
        r3.g(new com.yy.hiyo.coins.growth.b(r3, r4, r0, r1));
        Runnable r5 = r3.d();
        if (r5 == null) goto L15;
        r0.postDelayed(r5, 700);
        return;
    L15:
        return;
    }

    private static final void I0(c r1, CoinGuideExperiment r2, View r3, Rect r4) {
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$target");
        Intrinsics.checkNotNullParameter(r4, "$rect");
        if (r1.d() != null) goto L5;
        return;
    L5:
        if (r2.v == true) goto L7;
        return;
    L7:
        if (r2.k0(r3, r4, r2.q0()) == false) goto L12;
        J0(r2, r1);
        r1.g(null);
        return;
    }

    private static final void J0(CoinGuideExperiment r4, c r5) {
        if (r4.o == false) goto L7;
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForPlay onResult", new Object[0]);
        r4.o = false;
        r4.s = true;
        d1.u("key_coin_wait_award_" + com.yy.appbase.account.b.n(), false);
        d1.u("key_coin_after_play_guide_" + com.yy.appbase.account.b.n(), true);
        com.yy.appbase.growth.m r6 = r5.b();
        if (r6 == null) goto L7;
        r6.u(r5.c());
    L7:
        r5.a();
    }

    private static final void L0(CoinGuideExperiment r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l0();
    }

    private static final void M0(Ref$BooleanRef r5, Ref$BooleanRef r6, Ref$BooleanRef r7, CoinGuideExperiment r8, a r9, b r10) {
        Intrinsics.checkNotNullParameter(r5, "$newUser");
        Intrinsics.checkNotNullParameter(r6, "$waitForAward");
        Intrinsics.checkNotNullParameter(r7, "$preparePlayMallGuide");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$balanceConfig");
        Intrinsics.checkNotNullParameter(r10, "$balanceResult");
        if (com.yy.appbase.account.b.u() == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        r5.element = r0;
        r6.element = d1.g("key_coin_wait_award_" + com.yy.appbase.account.b.n(), true);
        if (r5.element == true) goto L11;
        r6.element = false;
    L11:
        r7.element = d1.g("key_coin_after_play_guide_" + com.yy.appbase.account.b.n(), false);
        h5 r11 = r8.d();
        if (r11 != null) goto L19;
    L17:
        r9.k(d1.n("key_coin_notice_start_" + com.yy.appbase.account.b.n(), System.currentTimeMillis()));
        r9.j(d1.n("key_coin_notice_last_" + com.yy.appbase.account.b.n(), 0));
        r10.f(d1.l("key_coin_notice_day_times_" + com.yy.appbase.account.b.n(), 0));
        r8.i0(r9, r10);
        return;
    L19:
        r9.l(r11.a().e().d());     // Catch: Exception -> L15
        r9.i(r11.a().e().c());     // Catch: Exception -> L15
        r9.g(r11.a().e().a());     // Catch: Exception -> L15
        r9.h(r11.a().e().b());     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.c("CoinGuidePresenter", "getCoinSysGuideConfig error", e, new Object[0]);
        goto L17
    L5:
        if (d1.g("key_coin_new_user_" + com.yy.appbase.account.b.n(), true) == false) goto L7;
        r0 = true;
        goto L8
    }

    private static final void N0(CoinGuideExperiment r2, Ref$BooleanRef r3, Ref$BooleanRef r4, a r5, b r6, Ref$BooleanRef r7) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$newUser");
        Intrinsics.checkNotNullParameter(r4, "$preparePlayMallGuide");
        Intrinsics.checkNotNullParameter(r5, "$balanceConfig");
        Intrinsics.checkNotNullParameter(r6, "$balanceResult");
        Intrinsics.checkNotNullParameter(r7, "$waitForAward");
        if (r3.element == false) goto L5;
    L8:
        boolean r8 = true;
    L9:
        r2.m = r8;
        if (r4.element == false) goto L12;
    L15:
        boolean r9 = true;
    L16:
        r2.s = r9;
        r2.q = r5;
        r2.r = r6;
        if (r7.element == false) goto L19;
    L22:
        boolean r10 = true;
    L23:
        r2.n = r10;
        r2.l = true;
        StringBuilder r11 = new StringBuilder();
        r11.append("init finish, newUser: ");
        r11.append(r2.m);
        r11.append(", preparePlayMallGuide: ");
        r11.append(r2.s);
        r11.append(", balanceThreshold: ");
        a r12 = r2.q;
        Long r13 = null;
        if (r12 == null) goto L26;
        Long r14 = Long.valueOf(r12.f());
    L27:
        r11.append(r14);
        r11.append(", waitForAward: ");
        r11.append(r2.n);
        r11.append(",coinBalanceGuide: ");
        b r15 = r2.r;
        if (r15 == null) goto L30;
        Boolean r16 = Boolean.valueOf(r15.a());
    L31:
        r11.append(r16);
        r11.append(", noticeStartTime: ");
        b r17 = r2.r;
        if (r17 == null) goto L34;
        r13 = Long.valueOf(r17.c());
    L34:
        r11.append(r13);
        com.yy.base.logger.m.l("CoinGuidePresenter", r11.toString(), new Object[0]);
        r2.F0();
        return;
    L30:
        r16 = null;
        goto L31
    L26:
        r14 = null;
        goto L27
    L19:
        if (r2.D() == true) goto L22;
        r10 = false;
        goto L23
    L12:
        if (r2.D() == true) goto L15;
        r9 = false;
        goto L16
    L5:
        if (r2.D() == true) goto L8;
        r8 = false;
        goto L9
    }

    private final void O0(com.yy.hiyo.coins.base.growth.a r6, com.yy.appbase.growth.m r7) {
        c r0 = this.x.get(r6.b());
        if (r0 == null) goto L16;
        View r3 = r0.c().a();
        if (r3 != r6.a()) goto L8;
        com.yy.base.logger.m.l("CoinGuidePresenter", "observeExposure ignore, ===: " + r6.b(), new Object[0]);
        return;
    L8:
        if (r3 != null) goto L10;
    L15:
        r0.a();
        r0.f(r6);
        r0.e(r7);
    L17:
        this.x.put(r6.b(), r0);
        if (this.l == true) goto L21;
        com.yy.base.logger.m.l("CoinGuidePresenter", "observeExposure type: " + r6.b() + " ignore, not init yet", new Object[0]);
        return;
    L21:
        com.yy.base.logger.m.l("CoinGuidePresenter", "observeExposure type: " + r6.b(), new Object[0]);
        int r8 = r6.b();
        if (r8 != 0) goto L24;
        r0(r0);
        return;
    L24:
        if (r8 != 1) goto L26;
        G0(r0);
        return;
    L26:
        if (r8 != 2) goto L34;
        v0(r0);
        return;
    L34:
        return;
    L10:
        if (r3.getParent() == null) goto L15;
        if (r3.getHandler() == null) goto L15;
        com.yy.base.logger.m.l("CoinGuidePresenter", "observeExposure ignore, parent and handler not null: " + r6.b(), new Object[0]);
        return;
    L16:
        r0 = new c(r6, r7, null);
        goto L17
    }

    private final void P0() {
        com.yy.base.logger.m.l("CoinGuidePresenter", "notifyHomeBack playAfterGuide: " + this.t, new Object[0]);
        if (this.t == false) goto L8;
        this.s = false;
        this.t = false;
        d1.u("key_coin_after_play_guide_" + com.yy.appbase.account.b.n(), false);
        this.u = true;
        c r0 = this.x.get(3);
        if (r0 == null) goto L9;
        B0(r0);
        return;
    L9:
        return;
    }

    private final void Q0() {
        com.yy.base.logger.m.l("CoinGuidePresenter", "notifyPlayCoinGame playBeforeGuide: " + this.s, new Object[0]);
        if (this.s == false) goto L6;
        this.t = true;
        return;
    }

    private final void R0(final com.yy.hiyo.coins.base.growth.a r3, final com.yy.appbase.growth.m r4) {
        View r0 = r3.a();
        if (r0 == null) goto L6;
        r0.postDelayed(new p(this, r3, r4), 700);
        return;
    }

    public static /* synthetic */ void S(c r0, CoinGuideExperiment r1, View r2, Rect r3) {
        t0(r0, r1, r2, r3);
    }

    private static final void S0(CoinGuideExperiment r1, com.yy.hiyo.coins.base.growth.a r2, com.yy.appbase.growth.m r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$target");
        r1.O0(r2, r3);
    }

    public static /* synthetic */ void T(c r0, CoinGuideExperiment r1, View r2, Rect r3) {
        I0(r0, r1, r2, r3);
    }

    private static final void T0(CoinGuideExperiment r4, GameCoinStateData r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.n == true) goto L5;
        return;
    L5:
        if (r5.gameCoinCount <= 0) goto L9;
        r4.n = false;
        r4.A0();
        return;
    }

    public static /* synthetic */ void U(c r0, CoinGuideExperiment r1) {
        C0(r0, r1);
    }

    private final void U0(boolean r7) {
        if (this.v == r7) goto L34;
        int r1 = 0;
        com.yy.base.logger.m.l("CoinGuidePresenter", "setObservable: " + r7, new Object[0]);
        this.v = r7;
        if (r7 == false) goto L22;
        Runnable r8 = this.w;
        if (r8 == null) goto L9;
        u.Y(r8);
    L9:
        this.w = null;
        Integer[] r0 = {0, 1, 2};
    L10:
        if (r1 >= 3) goto L36;
        int r4 = r0[r1].intValue();
        c r5 = this.x.get(r4);
        if (r5 == null) goto L20;
        if (r4 == 0) goto L19;
        if (r4 == 1) goto L18;
        if (r4 != 2) goto L20;
        v0(r5);
        goto L20
    L18:
        G0(r5);
        goto L20
    L19:
        r0(r5);
    L20:
        r1 = r1 + 1;
        goto L10
    L36:
        return;
    L22:
        if (this.w != null) goto L24;
        this.w = new o(this);
    L24:
        Runnable r9 = this.w;
        if (r9 == null) goto L35;
        u.X(r9, 10000);
        return;
    L35:
        return;
    }

    public static /* synthetic */ void V(c r0, CoinGuideExperiment r1, View r2, Rect r3) {
        D0(r0, r1, r2, r3);
    }

    private static final void V0(CoinGuideExperiment r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.U0(true);
    }

    public static /* synthetic */ void W(Ref$BooleanRef r0, Ref$BooleanRef r1, Ref$BooleanRef r2, CoinGuideExperiment r3, a r4, b r5) {
        M0(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void X(CoinGuideExperiment r0) {
        L0(r0);
    }

    public static /* synthetic */ void Y(c r0, CoinGuideExperiment r1) {
        H0(r0, r1);
    }

    public static /* synthetic */ void Z(CoinGuideExperiment r0) {
        V0(r0);
    }

    public static /* synthetic */ void a0(CoinGuideExperiment r0) {
        z0(r0);
    }

    public static /* synthetic */ void b0(CoinGuideExperiment r0, c r1) {
        w0(r0, r1);
    }

    public static /* synthetic */ void c0(c r0, CoinGuideExperiment r1) {
        s0(r0, r1);
    }

    public static /* synthetic */ void d0(c r0, CoinGuideExperiment r1, View r2, Rect r3) {
        x0(r0, r1, r2, r3);
    }

    public static /* synthetic */ void e0(CoinGuideExperiment r0, com.yy.hiyo.coins.base.g r1) {
        o0(r0, r1);
    }

    public static /* synthetic */ void f0(CoinGuideExperiment r0, com.yy.hiyo.coins.base.growth.a r1, com.yy.appbase.growth.m r2) {
        S0(r0, r1, r2);
    }

    public static /* synthetic */ void g0(CoinGuideExperiment r0, Ref$BooleanRef r1, Ref$BooleanRef r2, a r3, b r4, Ref$BooleanRef r5) {
        N0(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void h0(CoinGuideExperiment r0, GameCoinStateData r1) {
        T0(r0, r1);
    }

    private final void i0(a r11, b r12) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r11.e());
        r0.set(11, 0);
        r0.set(12, 0);
        r0.set(13, 0);
        r0.set(14, 0);
        Calendar r6 = Calendar.getInstance();
        r6.setTimeInMillis(r11.d());
        r6.set(11, 0);
        r6.set(12, 0);
        r6.set(13, 0);
        r6.set(14, 0);
        Calendar r7 = Calendar.getInstance();
        r7.setTimeInMillis(System.currentTimeMillis());
        r7.set(11, 0);
        r7.set(12, 0);
        r7.set(13, 0);
        r7.set(14, 0);
        r12.e(true);
        r12.g(0);
        if (r7.getTimeInMillis() != r6.getTimeInMillis()) goto L8;
        if (r12.b() < r11.c()) goto L8;
    L9:
        r12.e(false);
        return;
    L8:
        if (r7.getTimeInMillis() < r0.getTimeInMillis()) goto L9;
        r6.add(5, 1);
        if (r6.getTimeInMillis() == r7.getTimeInMillis()) goto L13;
    L15:
        r12.g(r7.getTimeInMillis());
        return;
    L13:
        if ((((r7.getTimeInMillis() - r0.getTimeInMillis()) / ((long) 86400000)) + 1) < r11.a()) goto L18;
        r7.add(5, r11.b());
        goto L15
    }

    private final boolean j0(View r4, Rect r5, int r6) {
        AbstractWindow r0 = s();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L7:
        if (com.yy.appbase.constant.b.c(r1) == true) goto L10;
        return false;
    L10:
        if (r4.getGlobalVisibleRect(r5) == true) goto L12;
    L17:
        boolean r7 = false;
    L18:
        if (r7 == false) goto L25;
        int[] r8 = {-1, -1};
        r4.getLocationOnScreen(r8);
        if (r8[0] < 0) goto L25;
        int r9 = r8[1];
        if (r9 < 0) goto L25;
        if (r9 > r6) goto L25;
        return true;
    L25:
        return false;
    L12:
        if (r4.getHeight() <= 0) goto L17;
        int r10 = r5.top;
        if (r10 < 0) goto L17;
        if (r10 > r6) goto L17;
        r7 = true;
        goto L18
    L5:
        r1 = null;
        goto L7
    }

    private final boolean k0(View r6, Rect r7, Rect r8) {
        AbstractWindow r0 = s();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L7:
        if (com.yy.appbase.constant.b.c(r1) == true) goto L10;
        return false;
    L10:
        if (r6.getGlobalVisibleRect(r7) == true) goto L12;
    L24:
        boolean r9 = false;
    L25:
        if (r9 == false) goto L35;
        int[] r10 = {-1, -1};
        r6.getLocationOnScreen(r10);
        int r2 = r10[0];
        if (r2 < 0) goto L35;
        if ((r2 + r6.getWidth()) >= r8.right) goto L35;
        int r11 = r10[1];
        if (r11 < r8.left) goto L35;
        if ((r11 + r6.getHeight()) >= r8.bottom) goto L35;
        return true;
    L35:
        return false;
    L12:
        if (r6.getHeight() <= 0) goto L24;
        int r3 = r7.top;
        if (r3 < r8.top) goto L24;
        if (r7.bottom < (r3 + r6.getHeight())) goto L24;
        if (r7.left < r8.left) goto L24;
        if (r7.right > r8.right) goto L24;
        if (r7.bottom > r8.bottom) goto L24;
        r9 = true;
        goto L25
    L5:
        r1 = null;
        goto L7
    }

    private final void l0() {
        int r2 = 0;
        Integer[] r1 = {0, 1, 2};
    L3:
        if (r2 >= 3) goto L8;
        c r3 = this.x.get(r1[r2].intValue());
        if (r3 == null) goto L7;
        r3.a();
    L7:
        r2 = r2 + 1;
        goto L3
    }

    private final Animator m0(View r8) {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        ObjectAnimator r1 = com.yy.base.ani.g.a(r8, View.SCALE_X, new float[]{1.0f, 0.9f, 1.1f, 1.0f});
        r1.setDuration(1000);
        r1.setInterpolator(new AccelerateInterpolator());
        r1.setRepeatCount(5);
        AnimatorSet.Builder r2 = r0.play(r1);
        ObjectAnimator r3 = com.yy.base.ani.g.a(r8, View.SCALE_Y, new float[]{1.0f, 0.9f, 1.1f, 1.0f});
        r3.setDuration(1000);
        r3.setInterpolator(new AccelerateInterpolator());
        r3.setRepeatCount(5);
        r2.with(r3);
        com.yy.base.ani.a.c(r0, r8, "");
        Intrinsics.checkNotNullExpressionValue(r0, "obtainAnimatorSet().appl…is, target, \"\")\n        }");
        return r0;
    }

    private final void n0() {
        com.yy.base.logger.m.l("CoinGuidePresenter", "getCoinAward", new Object[0]);
        this.p = true;
        if (com.yy.base.g.f == true) goto L5;
    L7:
        c r2 = this.x.get(0);
        if (r2 == null) goto L12;
        com.yy.appbase.growth.m r3 = r2.b();
        if (r3 == null) goto L12;
        r3.u(r2.c());
    L12:
        final com.yy.hiyo.coins.base.g r4 = (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
        r4.Dj(false, true);
        u.X(new f(this, r4), 1400);
        return;
    L5:
        if (com.yy.appbase.envsetting.a.j().n() == false) goto L7;
        this.n = false;
        goto L7
    }

    private static final void o0(CoinGuideExperiment r4, com.yy.hiyo.coins.base.g r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.p == true) goto L5;
        return;
    L5:
        if (r4.n == false) goto L7;
        return;
    L7:
        if (r5.BA() <= 0) goto L12;
        r4.A0();
        return;
    }

    private final int p0() {
        return ((Number) this.y.getValue()).intValue();
    }

    private final Rect q0() {
        return (Rect) this.z.getValue();
    }

    private final void r0(final c r3) {
        if (this.m == true) goto L6;
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForAward not new user", new Object[0]);
        return;
    L6:
        View r0 = r3.c().a();
        if (r0 == null) goto L10;
        r0.post(new j(r3, this));
        return;
    }

    private static final void s0(final c r3, final CoinGuideExperiment r4) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final View r0 = r3.c().a();
        if (r0 != null) goto L5;
        return;
    L5:
        final Rect r1 = new Rect();
        r3.a();
        if (r4.v == true) goto L8;
        return;
    L8:
        if (r4.j0(r0, r1, r4.p0()) == false) goto L14;
        r3.g(new d(r3, r4, r0, r1));
        Runnable r5 = r3.d();
        if (r5 == null) goto L15;
        r0.postDelayed(r5, 700);
        return;
    L15:
        return;
    }

    private static final void t0(c r1, CoinGuideExperiment r2, View r3, Rect r4) {
        Intrinsics.checkNotNullParameter(r1, "$data");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$target");
        Intrinsics.checkNotNullParameter(r4, "$rect");
        if (r1.d() != null) goto L5;
        return;
    L5:
        if (r2.v == true) goto L7;
        return;
    L7:
        if (r2.j0(r3, r4, r2.p0()) == false) goto L12;
        u0(r2, r1);
        r1.g(null);
        return;
    }

    private static final void u0(CoinGuideExperiment r4, c r5) {
        if (r4.m == false) goto L5;
        r4.m = false;
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForAward onResult", new Object[0]);
        d1.u("key_coin_new_user_" + com.yy.appbase.account.b.n(), false);
        r4.n0();
    L5:
        r5.a();
    }

    private final void v0(final c r9) {
        b r0 = this.r;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L9:
        if (r1 == false) goto L28;
        com.yy.hiyo.coins.base.g r2 = (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
        if (this.m == true) goto L22;
        long r3 = r2.BA();
        a r5 = this.q;
        if (r5 == null) goto L15;
        long r6 = r5.f();
    L17:
        if (r3 >= r6) goto L22;
        View r4 = r9.c().a();
        if (r4 == null) goto L30;
        r4.post(new n(this, r9));
        return;
    L30:
        return;
    L15:
        r6 = 800;
    L22:
        StringBuilder r10 = new StringBuilder();
        r10.append("handleForBalance ignore, newUserGuide: ");
        r10.append(this.m);
        r10.append(" gameCoins: ");
        r10.append(r2.BA());
        r10.append(", threshold: ");
        a r7 = this.q;
        if (r7 == null) goto L25;
        Long r8 = Long.valueOf(r7.f());
    L26:
        r10.append(r8);
        com.yy.base.logger.m.l("CoinGuidePresenter", r10.toString(), new Object[0]);
        return;
    L25:
        r8 = null;
        goto L26
    L28:
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForBalance not balanceGuide", new Object[0]);
        return;
    L5:
        if (r0.a() != true) goto L7;
        goto L7
    }

    private static final void w0(final CoinGuideExperiment r3, final c r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$data");
        b r0 = r3.r;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        final View r2 = r4.c().a();
        if (r2 != null) goto L13;
        return;
    L13:
        final Rect r5 = new Rect();
        r4.a();
        if (r3.v == true) goto L16;
        return;
    L16:
        if (r3.j0(r2, r5, r3.p0()) == false) goto L22;
        r4.g(new com.yy.hiyo.coins.growth.c(r4, r3, r2, r5));
        Runnable r6 = r4.d();
        if (r6 == null) goto L23;
        r2.postDelayed(r6, 700);
        return;
    L23:
        return;
    L22:
        return;
    L5:
        if (r0.d() != true) goto L7;
        goto L7
    }

    private static final void x0(c r3, CoinGuideExperiment r4, View r5, Rect r6) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$target");
        Intrinsics.checkNotNullParameter(r6, "$rect");
        if (r3.d() == null) goto L17;
        b r0 = r4.r;
        boolean r1 = true;
        if (r0 != null) goto L7;
    L9:
        r1 = false;
    L10:
        if (r1 == false) goto L12;
        return;
    L12:
        if (r4.v == true) goto L14;
        return;
    L14:
        if (r4.j0(r5, r6, r4.p0()) == false) goto L20;
        y0(r4, r3);
        r3.g(null);
        return;
    L20:
        return;
    L7:
        if (r0.d() != true) goto L9;
    }

    private static final void y0(final CoinGuideExperiment r9, c r10) {
        b r0 = r9.r;
        a r1 = r9.q;
        boolean r3 = true;
        if (r1 == null) goto L17;
        if (r0 != null) goto L6;
    L8:
        boolean r5 = false;
    L9:
        if (r5 == false) goto L17;
        r0.h(true);
        r0.f(r0.b() + 1);
        com.yy.base.logger.m.l("CoinGuidePresenter", "handleForBalance onResult", new Object[0]);
        d1.w("key_coin_notice_day_times_" + com.yy.appbase.account.b.n(), r0.b());
        if (r0.c() <= 0) goto L13;
        r1.k(r0.c());
        d1.x("key_coin_notice_start_" + com.yy.appbase.account.b.n(), r1.e());
    L13:
        Calendar r2 = Calendar.getInstance();
        r2.setTimeInMillis(System.currentTimeMillis());
        r2.set(11, 0);
        r2.set(12, 0);
        r2.set(13, 0);
        r2.set(14, 0);
        r1.j(r2.getTimeInMillis());
        d1.x("key_coin_notice_last_" + com.yy.appbase.account.b.n(), r1.d());
        r9.i0(r1, r0);
        com.yy.appbase.growth.m r4 = r10.b();
        if (r4 == null) goto L16;
        r4.u(r10.c());
    L16:
        u.X(new g(r9), 5000);
    L26:
        if (r0 != null) goto L28;
    L30:
        r3 = false;
    L31:
        if (r3 == true) goto L34;
        r10.a();
        return;
    L34:
        return;
    L28:
        if (r0.a() != true) goto L30;
    L6:
        if (r0.a() != true) goto L8;
        r5 = true;
    L17:
        StringBuilder r11 = new StringBuilder();
        r11.append("handleForBalance onResult, config is null: ");
        if (r1 != null) goto L20;
        boolean r6 = true;
    L21:
        r11.append(r6);
        r11.append(", balanceGuide: ");
        if (r0 == null) goto L24;
        Boolean r7 = Boolean.valueOf(r0.a());
    L25:
        r11.append(r7);
        com.yy.base.logger.m.b("CoinGuidePresenter", r11.toString(), new Object[0]);
        goto L26
    L24:
        r7 = null;
        goto L25
    L20:
        r6 = false;
        goto L21
    }

    private static final void z0(CoinGuideExperiment r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r2 = r1.r;
        if (r2 == null) goto L7;
        r2.h(false);
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.growth.l.r) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof Boolean) == false) goto L25;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        U0(((Boolean) r4).booleanValue());
        return;
    L25:
        return;
    L8:
        if (r0 != com.yy.appbase.growth.l.p) goto L19;
        Object r5 = r3.obj;
        if ((r5 instanceof com.yy.appbase.growth.f) == false) goto L27;
        com.yy.appbase.growth.f r6 = (com.yy.appbase.growth.f) r5;
        Object r1 = r6.b();
        if ((r1 instanceof com.yy.hiyo.coins.base.growth.a) == false) goto L14;
        com.yy.hiyo.coins.base.growth.a r2 = (com.yy.hiyo.coins.base.growth.a) r1;
    L15:
        if (r2 != null) goto L17;
        return;
    L17:
        R0(r2, r6.a());
        return;
    L14:
        r2 = null;
        goto L15
    L27:
        return;
    L19:
        if (r0 != com.yy.appbase.growth.l.s) goto L22;
        Q0();
        return;
    L22:
        if (r0 != com.yy.appbase.growth.l.q) goto L30;
        F0();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.appbase.growth.l.t) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof View) == true) goto L7;
        return null;
    L7:
        return m0((View) r4);
    L8:
        return null;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        int r3 = r2.a;
        if (r3 != a0.x) goto L5;
    L6:
        K0();
        return;
    L5:
        if (r3 == a0.T) goto L6;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void H(@Nullable String r1, @Nullable String r2, @Nullable PlayTabType r3, @Nullable PlayTabType r4) {
        super.H(r1, r2, r3, r4);
        if (z() == false) goto L6;
        F0();
        P0();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        if (z() == false) goto L6;
        F0();
        P0();
        return;
    }

    public final void K0() {
        if (u.O() == false) goto L5;
        l0();
    L6:
        final Ref$BooleanRef r0 = new Ref$BooleanRef();
        final Ref$BooleanRef r9 = new Ref$BooleanRef();
        final Ref$BooleanRef r10 = new Ref$BooleanRef();
        final a r23 = new a(0, 0, 0, 0, 0, 0, 63, null);
        final b r11 = new b(false, 0, 0, false, 15, null);
        u.t(new l(r0, r10, r9, this, r23, r11), new m(this, r0, r9, r23, r11, r10));
        return;
    L5:
        u.W(new k(this));
        goto L6
    }

    @Override // com.yy.appbase.growth.e
    public void k(@NotNull h5 r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        K0();
    }

    @KvoMethodAnnotation(name = "gameCoinCount", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onGameCoinChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        com.yy.hiyo.coins.base.g r6 = (com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class);
        final GameCoinStateData r0 = r6.CL();
        com.yy.base.logger.m.l("CoinGuidePresenter", "onGameCoinChanged waitForAward: " + this.n + ", gotLoginAward: " + r6.CL().isGotLoginAward + ", coins: " + r0.gameCoinCount + ", acquire: " + r0.gameCoinAcquire, new Object[0]);
        c r7 = this.x.get(2);
        if (r7 == null) goto L5;
        v0(r7);
    L5:
        u.X(new h(this, r0), 700);
    }
}
