package com.yy.hiyo.wallet.module.recharge.dialog;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends m {

    @NotNull
    private final com.yy.base.event.kvo.helper.a q;

    public b(@NotNull Context r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2, r3, 1826);
        com.yy.base.event.kvo.helper.a r4 = new com.yy.base.event.kvo.helper.a(this);
        this.q = r4;
        this.j.setImageResource(R.drawable.icon_crystal);
        r4.d(((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf());
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.m
    public void destroy() {
        super.destroy();
        this.q.a();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.m, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_crystal_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBalance(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "datas");
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo");
        long r0 = ((BalanceKvoInfo) r7).getCrystalAmount();
        YYTextView r8 = this.i;
        if (r0 >= 0) goto L5;
        String r1 = "--";
    L6:
        r8.setText(r1);
        return;
    L5:
        r1 = r0 + "";
        goto L6
    }
}
