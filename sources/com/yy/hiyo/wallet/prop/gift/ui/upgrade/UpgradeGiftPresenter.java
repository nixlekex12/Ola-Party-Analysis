package com.yy.hiyo.wallet.prop.gift.ui.upgrade;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.i;
import com.yy.hiyo.wallet.base.revenue.gift.d;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class UpgradeGiftPresenter implements com.yy.hiyo.wallet.prop.gift.ui.upgrade.a {

    @NotNull
    public static final a m = null;

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final d b;

    @NotNull
    private final LinkedHashMap<String, Queue<com.yy.hiyo.wallet.prop.gift.ui.upgrade.b>> c;
    private boolean d;
    private boolean e;
    private int f;

    @NotNull
    private String g;

    @Nullable
    private com.yy.appbase.push.pushhiido.a<Boolean> h;
    private boolean i;

    @NotNull
    private final j j;

    @NotNull
    private final com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> k;

    @NotNull
    private final Runnable l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.degrade.c<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ UpgradeGiftPresenter a;

        b(UpgradeGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.c
        public void a() {
            UpgradeGiftPresenter.g(this.a, true);
            UpgradeGiftPresenter.f(this.a);
        }

        @Override // com.yy.appbase.degrade.c
        public void b() {
            UpgradeGiftPresenter.g(this.a, false);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ DiscardResult c(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, float r2, int r3, int r4) {
            return j(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        @Nullable
        public List<com.yy.hiyo.wallet.base.revenue.gift.bean.d> d(@NotNull List<? extends com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2, float r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "items");
            return com.yy.hiyo.wallet.base.revenue.gift.c.f(r2, r3, r4, r5);
        }

        @Override // com.yy.appbase.degrade.c
        public boolean e() {
            return false;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            return h(r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            i(r1);
        }

        public boolean h(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            return r2.y();
        }

        public void i(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            UpgradeGiftPresenter.e(this.a, r2);
        }

        @NotNull
        public DiscardResult j(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, float r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "item");
            return DiscardResult.DISCARD_ADD_NEW;
        }
    }

    static {
        m = new a(null);
    }

    public UpgradeGiftPresenter(@NotNull ViewGroup r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r3, "layer");
        Intrinsics.checkNotNullParameter(r4, "giftHandler");
        this.a = r3;
        this.b = r4;
        this.c = new LinkedHashMap();
        this.d = true;
        this.e = true;
        this.g = "";
        this.j = k.b(new UpgradeGiftPresenter$container$2(this));
        this.k = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("gift_upgrade", new b(this));
        this.l = new c(this);
        r3.addView(l(), -1, -1);
    }

    public static /* synthetic */ void d(UpgradeGiftPresenter r0) {
        j(r0);
    }

    public static final /* synthetic */ void e(UpgradeGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ void f(UpgradeGiftPresenter r0) {
        r0.o();
    }

    public static final /* synthetic */ void g(UpgradeGiftPresenter r0, boolean r1) {
        r0.d = r1;
    }

    private final void i(com.yy.hiyo.wallet.base.revenue.gift.bean.d r6) {
        Object[] r0 = new Object[4];
        int r2 = 0;
        r0[0] = Integer.valueOf(r6.h().e());
        r0[1] = Integer.valueOf(r6.h().h().size());
        r0[2] = Integer.valueOf(r6.h().c());
        GiftItemInfo r1 = r6.p();
        if (r1 == null) goto L5;
        Integer r3 = Integer.valueOf(r1.showTimes());
    L6:
        r0[3] = r3;
        m.b("UpGradeGiftPresenter", "addGiftEffect id: %d, revUserInfos: %d, propsCount: %d showTimes:%s", r0);
        int r4 = r6.h().h().size() * r6.h().c();
        i r5 = r6.o();
        if (r5 == null) goto L9;
        long r7 = r5.e();
    L10:
        com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r8 = new com.yy.hiyo.wallet.prop.gift.ui.upgrade.b(r6, r7);
        Queue<com.yy.hiyo.wallet.prop.gift.ui.upgrade.b> r9 = this.c.get(r8.c());
        if (r9 != null) goto L13;
        r9 = new PriorityBlockingQueue();
    L13:
        if (r2 >= r4) goto L15;
        r9.offer(r8);
        r2 = r2 + 1;
        goto L13
    L15:
        this.c.put(r8.c(), r9);
        o();
        l().D3(r8, r4);
        return;
    L9:
        r7 = r6.h().l();
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private static final void j(UpgradeGiftPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.o();
    }

    private final com.yy.hiyo.wallet.prop.gift.ui.upgrade.ui.a l() {
        return (com.yy.hiyo.wallet.prop.gift.ui.upgrade.ui.a) this.j.getValue();
    }

    private final Queue<com.yy.hiyo.wallet.prop.gift.ui.upgrade.b> m() {
        boolean r1 = true;
        if (this.g.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L11;
        Set<Map.Entry<String, Queue<com.yy.hiyo.wallet.prop.gift.ui.upgrade.b>>> r2 = this.c.entrySet();
        Intrinsics.checkNotNullExpressionValue(r2, "propIdInfoMap.entries");
        Map.Entry r3 = (Map.Entry) r.i0(r2);
        if (r3 == null) goto L11;
        Object r4 = r3.getKey();
        Intrinsics.checkNotNullExpressionValue(r4, "it.key");
        this.g = (String) r4;
    L11:
        if (this.g.length() > 0) goto L14;
        r1 = false;
    L14:
        if (r1 == true) goto L16;
        return null;
    L16:
        return this.c.get(this.g);
    L5:
        r0 = false;
        goto L6
    }

    private final void o() {
        if (this.d == true) goto L7;
        m.l("UpGradeGiftPresenter", "next return canAnimate:" + this.d, new Object[0]);
        return;
    L7:
        if (this.h == null) goto L11;
        m.l("UpGradeGiftPresenter", "next return animCallback != null ", new Object[0]);
        return;
    L11:
        if (l().getSvgaCount() <= 0) goto L13;
        return;
    L13:
        Queue<com.yy.hiyo.wallet.prop.gift.ui.upgrade.b> r0 = m();
        if (r0 != null) goto L16;
    L19:
        boolean r3 = true;
    L20:
        if (r3 == false) goto L23;
        this.c.remove(this.g);
        this.g = "";
        this.f = 0;
        return;
    L23:
        com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r4 = r0.peek();
        int r5 = r0.size();
        com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r6 = null;
        if (r4 == null) goto L26;
        Pair<Integer, String> r7 = r4.d(r5, this.f);
    L27:
        if (r7 == null) goto L34;
        int r8 = r7.getFirst().intValue();
        int r9 = 0;
    L29:
        if (r9 >= r8) goto L34;
        if ((!r0.isEmpty()) == false) goto L33;
        r6 = r0.poll();
        this.f = r9 + 1;
    L33:
        r9 = r9 + 1;
    L34:
        if (r6 == null) goto L41;
        if (r7 == null) goto L42;
        this.g = r6.c();
        this.e = false;
        l().v3(r6, r7.getSecond(), r7.getFirst().intValue());
        return;
    L42:
        return;
    L41:
        return;
    L26:
        r7 = null;
        goto L27
    L16:
        if (r0.isEmpty() == true) goto L19;
        r3 = false;
        goto L20
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.upgrade.a
    public void a(@NotNull com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "svgaUrl");
        this.e = true;
        l().B3(r3);
        o();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.upgrade.a
    public void b(@NotNull com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "svgaUrl");
        this.e = r4;
        if (r4 == false) goto L5;
        l().B3(r3);
    L5:
        boolean r5 = this.i;
        com.yy.appbase.push.pushhiido.a<Boolean> r6 = this.h;
        if (r6 == null) goto L8;
        r6.onSuccess(Boolean.FALSE);
    L8:
        if (r5 == false) goto L10;
        this.h = null;
        this.i = false;
    L10:
        o();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.upgrade.a
    public void c(@NotNull com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r1, @NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "info");
        Intrinsics.checkNotNullParameter(r2, "svgaUrl");
        o();
    }

    public void h(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
        Intrinsics.checkNotNullParameter(r3, "result");
        if (r3.p() != null) goto L6;
        m.d("UpGradeGiftPresenter", "addGiftEffect result.giftInfo is null", new Object[0]);
        return;
    L6:
        this.k.b(r3);
    }

    public void k() {
        this.k.destroy();
        this.c.clear();
        this.h = null;
        com.yy.hiyo.wallet.prop.gift.ui.upgrade.ui.a r0 = l();
        if (r0.getParent() != null) goto L5;
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    @NotNull
    public final ViewGroup n() {
        return this.a;
    }

    public final void p(boolean r3, @NotNull GiftItemInfo r4, @NotNull com.yy.appbase.push.pushhiido.a<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r4, "giftInfo");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.h = r5;
        this.i = r3;
        if (r3 == false) goto L5;
        long r0 = r4.getAmbienceInfo().a();
    L6:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r6 = com.yy.hiyo.wallet.base.revenue.prop.bean.c.a().K((int) r0).B();
        com.yy.hiyo.wallet.base.revenue.gift.bean.g r1 = com.yy.hiyo.wallet.base.revenue.gift.bean.g.n().k(1).m(r4.getPropsId()).i();
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r7 = com.yy.hiyo.wallet.base.revenue.gift.bean.d.B().q(r4).n(r1).m(r6).k();
        Intrinsics.checkNotNullExpressionValue(r7, "builder");
        com.yy.hiyo.wallet.prop.gift.ui.upgrade.b r8 = new com.yy.hiyo.wallet.prop.gift.ui.upgrade.b(r7, 0);
        if (r3 == false) goto L9;
        int r9 = 9999;
    L10:
        Pair<Integer, String> r10 = r8.d(r9, r9);
        l().v3(r8, r10.getSecond(), r10.getFirst().intValue());
        return;
    L9:
        r9 = 0;
        goto L10
    L5:
        r0 = 1;
        goto L6
    }
}
