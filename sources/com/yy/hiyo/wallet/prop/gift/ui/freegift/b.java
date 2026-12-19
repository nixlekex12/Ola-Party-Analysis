package com.yy.hiyo.wallet.prop.gift.ui.freegift;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private final com.yy.appbase.degrade.b<GiftItemInfo> a;

    @NotNull
    private final String b;
    private final long c;

    @Nullable
    private GiftItemInfo d;

    @NotNull
    private final Runnable e;

    public static final class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        public void a(@Nullable GiftItemInfo r2) {
            b.e(this.a, r2);
            b.c(this.a);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
            b.c(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.freegift.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C2529b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> {
        final /* synthetic */ b a;

        C2529b(b r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.k r2) {
            if (r2 == null) goto L7;
            GiftItemInfo r3 = (GiftItemInfo) r.j0(r2.b());
            if (r3 == null) goto L8;
            b r0 = this.a;
            b.e(r0, r3);
            GiftItemInfo r4 = b.b(r0);
            Intrinsics.e(r4);
            b.d(r0, r4);
            return;
        L8:
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.gift.bean.k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public b(@NotNull com.yy.appbase.degrade.b<GiftItemInfo> r2, @NotNull String r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "limiter");
        Intrinsics.checkNotNullParameter(r3, "roomId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.e = new com.yy.hiyo.wallet.prop.gift.ui.freegift.a(this);
    }

    public static /* synthetic */ void a(b r0) {
        j(r0);
    }

    public static final /* synthetic */ GiftItemInfo b(b r0) {
        return r0.d;
    }

    public static final /* synthetic */ void c(b r0) {
        r0.h();
    }

    public static final /* synthetic */ void d(b r0, GiftItemInfo r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ void e(b r0, GiftItemInfo r1) {
        r0.d = r1;
    }

    private final void g() {
        GiftItemInfo r0 = this.d;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        i(r0);
        return;
    L6:
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).K6(18020017, new a(this));
    }

    private final void h() {
        GiftItemInfo r0 = this.d;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        i(r0);
        return;
    L6:
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).KH(this.b, this.c, GiftChannel.USER_ALL_CHANNEL.getChannel(), null, false, new C2529b(this));
    }

    private final void i(GiftItemInfo r3) {
        this.a.b(r3);
        u.X(this.e, 1000);
    }

    private static final void j(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g();
    }

    public final void f() {
        u.Z(this.e);
    }

    public final void k() {
        u.X(this.e, 10000);
    }
}
