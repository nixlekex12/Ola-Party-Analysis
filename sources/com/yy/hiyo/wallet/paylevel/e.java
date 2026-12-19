package com.yy.hiyo.wallet.paylevel;

import android.os.SystemClock;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.charm.RetCode;
import net.ihago.money.api.paylevel.GetPayLevelSimpleByUidReq;
import net.ihago.money.api.paylevel.GetPayLevelSimpleByUidRes;
import net.ihago.money.api.rechargepage.GetUserRechargeURLReq;
import net.ihago.money.api.rechargepage.GetUserRechargeURLRes;
import net.ihago.money.api.rechargepage.RechargeScene;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    public static final e a = null;
    private static long b;
    private static long c;

    @Nullable
    private static GetUserRechargeURLRes d;

    public static final class a extends com.yy.hiyo.proto.callback.d<GetUserRechargeURLRes> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.b d;
        final /* synthetic */ long f;

        a(com.yy.hiyo.wallet.base.revenue.b r1, long r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(com.yy.hiyo.wallet.base.revenue.b r0) {
            q(r0);
        }

        public static /* synthetic */ void n(com.yy.hiyo.wallet.base.revenue.b r0, int r1, String r2) {
            p(r0, r1, r2);
        }

        private static final void p(com.yy.hiyo.wallet.base.revenue.b r2, int r3, String r4) {
            Intrinsics.checkNotNullParameter(r2, "$callback");
            Intrinsics.checkNotNullParameter(r4, "$reason");
            r2.b(r3, r4);
        }

        private static final void q(com.yy.hiyo.wallet.base.revenue.b r3) {
            Intrinsics.checkNotNullParameter(r3, "$callback");
            r3.b(-1, "timeout");
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @NotNull final String r3, final int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            final com.yy.hiyo.wallet.base.revenue.b r5 = this.d;
            u.W(new c(r5, r4, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            final com.yy.hiyo.wallet.base.revenue.b r3 = this.d;
            u.W(new d(r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetUserRechargeURLRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull GetUserRechargeURLRes r10, long r11, @NotNull String r13) {
            Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.MSG);
            super.l(r10, r11, r13);
            if (r11 != RetCode.kRetCodeOk.getValue()) goto L12;
            com.yy.hiyo.wallet.base.revenue.b r3 = this.d;
            Boolean r12 = r10.is_white;
            Intrinsics.checkNotNullExpressionValue(r12, "message.is_white");
            boolean r4 = r12.booleanValue();
            String r5 = r10.diamon_url;
            Intrinsics.checkNotNullExpressionValue(r5, "message.diamon_url");
            String r6 = r10.crystal_url;
            Intrinsics.checkNotNullExpressionValue(r6, "message.crystal_url");
            Long r14 = r10.refresh_cache_seconds;
            Intrinsics.checkNotNullExpressionValue(r14, "message.refresh_cache_seconds");
            r3.a(r4, r5, r6, r14.longValue());
            long r15 = this.f;
            monitor-enter(h.class);
            e r0 = e.a;     // Catch: Throwable -> L9
            e.d(SystemClock.elapsedRealtime());     // Catch: Throwable -> L9
            e.c(r10);     // Catch: Throwable -> L9
            e.e(r15);     // Catch: Throwable -> L9
            Unit r16 = Unit.a;     // Catch: Throwable -> L9
            monitor-exit(h.class);
            return;
        L9:
            th = move-exception;
            throw th;
        L12:
            this.d.b(r11, r13);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetPayLevelSimpleByUidRes> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.a d;

        b(com.yy.hiyo.wallet.base.revenue.a r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(com.yy.hiyo.wallet.base.revenue.a r0, int r1, String r2) {
            p(r0, r1, r2);
        }

        public static /* synthetic */ void n(com.yy.hiyo.wallet.base.revenue.a r0) {
            q(r0);
        }

        private static final void p(com.yy.hiyo.wallet.base.revenue.a r2, int r3, String r4) {
            Intrinsics.checkNotNullParameter(r2, "$callback");
            Intrinsics.checkNotNullParameter(r4, "$reason");
            r2.b(r3, r4);
        }

        private static final void q(com.yy.hiyo.wallet.base.revenue.a r3) {
            Intrinsics.checkNotNullParameter(r3, "$callback");
            r3.b(-1, "timeout");
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @NotNull final String r3, final int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            final com.yy.hiyo.wallet.base.revenue.a r5 = this.d;
            u.W(new f(r5, r4, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            final com.yy.hiyo.wallet.base.revenue.a r3 = this.d;
            u.W(new g(r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetPayLevelSimpleByUidRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull GetPayLevelSimpleByUidRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.l(r4, r5, r7);
            if (r5 != RetCode.kRetCodeOk.getValue()) goto L5;
            com.yy.hiyo.wallet.base.revenue.a r6 = this.d;
            Integer r8 = r4.level;
            Intrinsics.checkNotNullExpressionValue(r8, "message.level");
            r6.onSuccess(r8.intValue());
            return;
        L5:
            this.d.b(r5, r7);
        }
    }

    static {
        a = new e();
    }

    private e() {
    }

    public static /* synthetic */ void a(com.yy.hiyo.wallet.base.revenue.b r0, GetUserRechargeURLRes r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.b r0) {
        g(r0);
    }

    public static final /* synthetic */ void c(GetUserRechargeURLRes r0) {
        d = r0;
    }

    public static final /* synthetic */ void d(long r0) {
        b = r0;
    }

    public static final /* synthetic */ void e(long r0) {
        c = r0;
    }

    private static final void g(com.yy.hiyo.wallet.base.revenue.b r3) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        r3.b(-1, "no login");
    }

    private static final void h(com.yy.hiyo.wallet.base.revenue.b r8, GetUserRechargeURLRes r9) {
        Intrinsics.checkNotNullParameter(r8, "$callback");
        Intrinsics.checkNotNullParameter(r9, "$message");
        Boolean r0 = r9.is_white;
        Intrinsics.checkNotNullExpressionValue(r0, "message.is_white");
        boolean r3 = r0.booleanValue();
        String r4 = r9.diamon_url;
        Intrinsics.checkNotNullExpressionValue(r4, "message.diamon_url");
        String r5 = r9.crystal_url;
        Intrinsics.checkNotNullExpressionValue(r5, "message.crystal_url");
        Long r10 = r9.refresh_cache_seconds;
        Intrinsics.checkNotNullExpressionValue(r10, "message.refresh_cache_seconds");
        r8.a(r3, r4, r5, r10.longValue());
    }

    public final void f(@NotNull RechargeScene r7, @NotNull final com.yy.hiyo.wallet.base.revenue.b r8) {
        Intrinsics.checkNotNullParameter(r7, UserInfoKS.kvo_scene);
        Intrinsics.checkNotNullParameter(r8, "callback");
        if (com.yy.appbase.account.b.n() > 0) goto L7;
        u.W(new com.yy.hiyo.wallet.paylevel.a(r8));
        return;
    L7:
        monitor-enter(h.class);
    L21:
        th = move-exception;
        throw th;
    L9:
        if (com.yy.appbase.account.b.n() == c) goto L11;
    L17:
        Unit r1 = Unit.a;     // Catch: Throwable -> L21
        monitor-exit(h.class);
        long r0 = com.yy.appbase.account.b.n();
        GetUserRechargeURLReq r9 = new GetUserRechargeURLReq.Builder().scene(Integer.valueOf(r7.getValue())).build();
        r.o().H(r9, new a(r8, r0));
        return;
    L11:
        if (d == null) goto L17;
        if ((SystemClock.elapsedRealtime() - b) >= 3000) goto L17;
        final GetUserRechargeURLRes r10 = d;     // Catch: Throwable -> L21
        Intrinsics.e(r10);     // Catch: Throwable -> L21
        u.W(new com.yy.hiyo.wallet.paylevel.b(r8, r10));     // Catch: Throwable -> L21
        monitor-exit(h.class);
    }

    public final void i(long r2, @NotNull com.yy.hiyo.wallet.base.revenue.a r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetPayLevelSimpleByUidReq r3 = new GetPayLevelSimpleByUidReq.Builder().uid(Long.valueOf(r2)).build();
        r.o().M(r3, new b(r4));
    }
}
