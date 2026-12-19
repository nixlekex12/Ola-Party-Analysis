package com.yy.im.recharge.tab;

import android.content.Context;
import com.yy.base.taskexecutor.u;
import com.yy.im.recharge.RechargeAccountPage;
import com.yy.im.recharge.RechargeAccountWindow;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends com.yy.im.recharge.base.a {

    @Nullable
    private final RechargeAccountWindow h;

    @Nullable
    private com.yy.im.recharge.tab.a i;

    @Nullable
    private com.yy.im.recharge.tab.view.c j;

    public static final class a implements com.yy.appbase.callback.b<List<? extends com.yy.im.recharge.tab.entity.a>> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends com.yy.im.recharge.tab.entity.a> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<com.yy.im.recharge.tab.entity.a> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            this.a.m(r2);
            return;
        }
    }

    public c(@NotNull Context r2, @Nullable YYPlaceHolderView r3, @NotNull com.yy.im.recharge.base.c r4, @Nullable RechargeAccountWindow r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "dispatcher");
        super(r2, r3, r4);
        this.h = r5;
        this.i = new com.yy.im.recharge.tab.a();
        l();
    }

    public static /* synthetic */ void k(c r0) {
        n(r0);
    }

    private final void l() {
        com.yy.im.recharge.tab.a r0 = this.i;
        if (r0 == null) goto L6;
        r0.a(new a(this));
        return;
    }

    private static final void n(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        RechargeAccountWindow r2 = r1.h;
        if (r2 == null) goto L8;
        RechargeAccountPage r3 = r2.getPager();
        if (r3 == null) goto L9;
        r3.wc();
        return;
    L9:
        return;
    }

    public final void m(@NotNull List<com.yy.im.recharge.tab.entity.a> r5) {
        Intrinsics.checkNotNullParameter(r5, "datas");
        if (f() == false) goto L6;
        return;
    L6:
        if (this.j != null) goto L10;
        YYPlaceHolderView r0 = e();
        if (r0 == null) goto L10;
        com.yy.im.recharge.tab.view.c r1 = new com.yy.im.recharge.tab.view.c(d(), this.h);
        this.j = r1;
        Intrinsics.e(r1);
        r0.c(r1);
    L10:
        com.yy.im.recharge.tab.view.c r2 = this.j;
        if (r2 == null) goto L13;
        r2.setData(r5);
    L13:
        u.X(new b(this), 200);
    }
}
