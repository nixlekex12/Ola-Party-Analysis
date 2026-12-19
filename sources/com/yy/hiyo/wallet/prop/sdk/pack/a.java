package com.yy.hiyo.wallet.prop.sdk.pack;

import com.hiyo.grace.g;
import com.huawei.hms.actions.SearchIntents;
import com.yy.appbase.data.f;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import com.yy.hiyo.wallet.prop.data.param.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.sdk.pack.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC2539a implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ c b;
        final /* synthetic */ e c;

        public RunnableC2539a(a r1, c r2, e r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.b(this.a, this.b, this.c);
        }
    }

    public static final class b extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ e<List<PropsItem>> c;
        final /* synthetic */ String d;
        final /* synthetic */ a e;

        b(e<List<PropsItem>> r1, String r2, a r3) {
            this.c = r1;
            this.d = r2;
            this.e = r3;
        }

        public static /* synthetic */ void c(a r0, RevenueProtoRes r1, e r2) {
            e(r0, r1, r2);
        }

        private static final void e(a r1, RevenueProtoRes r2, e r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$response");
            a.a(r1, r2, r3);
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(@NotNull g<?> r2, @NotNull Exception r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "call");
            Intrinsics.checkNotNullParameter(r3, "e");
            m.c("PackageGiftRequest", "requestAsync onError", r3, new Object[0]);
            String r5 = r3.getMessage();
            int r6 = com.yy.base.utils.network.g.s(r3);
            com.yy.hiyo.wallet.base.revenue.gift.c.b(this.c, 10002, r5);
            com.yy.hiyo.wallet.prop.gift.statis.b.f(this.d, String.valueOf(r6));
            com.yy.hiyo.wallet.prop.gift.statis.b.i(this.d, r6, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            d((RevenueProtoRes) r1, r2);
        }

        public void d(@NotNull final RevenueProtoRes r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "response");
            com.yy.hiyo.wallet.prop.gift.statis.b.f(this.d, "0");
            com.yy.hiyo.wallet.prop.gift.statis.b.i(this.d, 1, "success");
            if (u.O() == false) goto L5;
            final a r5 = this.e;
            final e<List<PropsItem>> r0 = this.c;
            u.q(new com.yy.hiyo.wallet.prop.sdk.pack.b(r5, r3, r0));
            return;
        L5:
            a.a(this.e, r3, this.c);
        }
    }

    public a() {
    }

    public static final /* synthetic */ void a(a r0, RevenueProtoRes r1, e r2) {
        r0.c(r1, r2);
    }

    public static final /* synthetic */ void b(a r0, c r1, e r2) {
        r0.e(r1, r2);
    }

    private final void c(RevenueProtoRes r3, e<List<PropsItem>> r4) {
        PackageGiftRes r5 = (PackageGiftRes) com.yy.base.utils.json.a.j(r3.jsonMsg, PackageGiftRes.class);
        if (r5 != null) goto L6;
        m.d("PackageGiftRequest", "parse jsonMsg is null", new Object[0]);
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r4, 10003, "parse jsonMsg is null");
        return;
    L6:
        List<PropsItem> r6 = r5.getPropsList();
        if (r6 != null) goto L9;
        r6 = new ArrayList();
    L9:
        com.yy.hiyo.wallet.base.revenue.gift.c.c(r4, r6);
    }

    private final void e(c r8, e<List<PropsItem>> r9) {
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r0 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r0.i(1802);
        r0.n(0);
        r0.k(1076);
        r0.l(com.yy.appbase.account.b.v());
        String r3 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        f r4 = com.yy.hiyo.wallet.base.revenue.proto.a.b();
        r4.f("cmd", 1076);
        r4.f("seq", r3);
        r4.f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r4.f("appId", 1802);
        r4.f("usedChannel", Integer.valueOf(r8.a));
        r4.f("currencyType", Integer.valueOf(r8.b));
        r0.m(r4.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r1 = r0.j();
        String r2 = com.yy.hiyo.wallet.base.revenue.proto.a.d(SearchIntents.EXTRA_QUERY, r1.d());
        com.yy.hiyo.wallet.prop.gift.statis.b.h(r3, 1076, r8.a, 0);
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r2, r1, new b(r9, r3, this));
    }

    public final void d(@NotNull c r2, @Nullable e<List<PropsItem>> r3) {
        Intrinsics.checkNotNullParameter(r2, "argv");
        if (u.O() == false) goto L5;
        u.S(new RunnableC2539a(this, r2, r3));
        return;
    L5:
        b(this, r2, r3);
    }
}
