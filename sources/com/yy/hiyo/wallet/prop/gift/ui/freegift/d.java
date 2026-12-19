package com.yy.hiyo.wallet.prop.gift.ui.freegift;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import java.util.LinkedList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements l {

    @NotNull
    public static final a k = null;
    private boolean a;

    @NotNull
    private final LinkedList<com.yy.hiyo.wallet.base.revenue.gift.bean.a> b;

    @Nullable
    private ViewGroup c;

    @NotNull
    private final e d;

    @Nullable
    private final GiftHandlerParam f;
    private int g;

    @Nullable
    private ViewGroup h;
    private boolean i;

    @Nullable
    private com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.a> j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.degrade.d<com.yy.hiyo.wallet.base.revenue.gift.bean.a> {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void a() {
            d.d(this.a, true);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void b() {
            d.d(this.a, false);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            h((com.yy.hiyo.wallet.base.revenue.gift.bean.a) r1);
        }

        public void h(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.a r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            GiftHandlerParam r0 = d.c(this.a);
            if (r0 == null) goto L12;
            com.yy.hiyo.wallet.base.revenue.gift.event.d r1 = r0.getBehavior();
            if (r1 == null) goto L13;
            com.yy.hiyo.wallet.base.revenue.gift.param.c r2 = r1.getGiftButtonParam();
            if (r2 == null) goto L14;
            d r3 = this.a;
            d.a(r3, r2, r4, d.c(r3));
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    static {
        k = new a(null);
    }

    public d(@NotNull e r2, @Nullable GiftHandlerParam r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = true;
        this.b = new LinkedList();
        this.d = r2;
        this.f = r3;
    }

    public static final /* synthetic */ void a(d r0, com.yy.hiyo.wallet.base.revenue.gift.param.c r1, com.yy.hiyo.wallet.base.revenue.gift.bean.a r2, GiftHandlerParam r3) {
        r0.e(r1, r2, r3);
    }

    public static final /* synthetic */ GiftHandlerParam c(d r0) {
        return r0.f;
    }

    public static final /* synthetic */ void d(d r0, boolean r1) {
        r0.a = r1;
    }

    private final void e(com.yy.hiyo.wallet.base.revenue.gift.param.c r3, com.yy.hiyo.wallet.base.revenue.gift.bean.a r4, GiftHandlerParam r5) {
        if (this.a == true) goto L5;
        return;
    L5:
        ViewGroup r0 = this.c;
        if (r0 == null) goto L15;
        Context r1 = r0.getContext();
        if (r1 == null) goto L16;
        c r2 = new c(r1, this, r3);
        r2.setGiftInfo(r4);
        r2.t6(this.c);
        String r6 = "1";
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r5.getRoomId()).p("function_id", "act_gift_show").p("result_type", "1").p("active_id", String.valueOf(r4.d()));
        if (com.yy.base.env.l.v0() == true) goto L13;
        r6 = "2";
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("mode_key", r6));
        return;
    L16:
        return;
    }

    private final void f() {
        i();
        ViewGroup r0 = this.c;
        if (r0 == null) goto L7;
        ViewGroup r1 = this.h;
        if (r1 == null) goto L7;
        r1.removeView(r0);
    L7:
        this.b.clear();
        this.c = null;
    }

    private final com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.a> g() {
        if (this.j != null) goto L5;
        this.j = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("float_property", new b(this));
    L5:
        com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.a> r0 = this.j;
        Intrinsics.e(r0);
        return r0;
    }

    private final void h() {
        if (this.b.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.i == false) goto L8;
        return;
    L8:
        j(this.b.poll());
    }

    private final void i() {
        m.l("FloatingGroupPresenter", "onFinish", new Object[0]);
        ViewGroup r1 = this.c;
        if (r1 == null) goto L5;
        r1.removeAllViews();
    L5:
        this.i = false;
        this.g = 0;
        h();
    }

    private final void j(com.yy.hiyo.wallet.base.revenue.gift.bean.a r4) {
        if (r4 == null) goto L14;
        this.i = true;
        ViewGroup r0 = this.c;
        int r1 = 0;
        if (r0 == null) goto L6;
        int r2 = r0.getChildCount();
    L7:
        if (r2 <= 0) goto L11;
        ViewGroup r3 = this.c;
        if (r3 == null) goto L11;
        r3.removeAllViews();
    L11:
        int r5 = r1 + 1;
        if (r1 >= r4.b()) goto L17;
        g().b(r4);
        r1 = r5;
        goto L11
    L17:
        return;
    L6:
        r2 = 0;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.l
    public void C7() {
        i();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.e
    public void Cd(@Nullable f r2) {
        ViewGroup r3 = this.c;
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        i();
        return;
    L10:
        return;
    L5:
        if (r3.getChildCount() != 0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.l
    public void U2(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.a r2) {
        this.g++;
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.g < r2.a()) goto L9;
        i();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.e
    public void c9(@Nullable f r2, @Nullable k.c r3) {
        this.d.c9(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.l
    public void n4(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        if (this.c != null) goto L5;
        return;
    L5:
        this.b.offer(r2);
        h();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.l
    public void onDestroy() {
        f();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.freegift.l
    public void t(@NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r3, "giftLayer");
        if (this.c != null) goto L10;
        this.h = r3;
        ViewGroup r1 = this.h;
        if (r1 == null) goto L7;
        Context r2 = r1.getContext();
    L8:
        this.c = new YYFrameLayout(r2);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        r3.addView(this.c, r0);
        return;
    L7:
        r2 = null;
        goto L8
    }
}
