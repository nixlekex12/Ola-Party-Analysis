package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.os.SystemClock;
import com.yy.hiyo.channel.gift.GiftProgressItemInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class GiftUpgradeDecsView$timeRunnable$2 extends Lambda implements Function0<com.yy.base.taskexecutor.i> {
    final /* synthetic */ GiftUpgradeDecsView this$0;

    GiftUpgradeDecsView$timeRunnable$2(GiftUpgradeDecsView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GiftUpgradeDecsView r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(GiftUpgradeDecsView r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        GiftProgressItemInfo r0 = GiftUpgradeDecsView.w3(r7);
        if (r0 == null) goto L9;
        long r1 = ((long) r0.getCountDown()) - ((SystemClock.elapsedRealtime() - r0.getElapsedRealtime()) / ((long) 1000));
        if (r1 < 0) goto L7;
        GiftUpgradeDecsView.u3(r7).i.setText(GiftUpgradeDecsView.t3(r7, r1));
        return;
    L7:
        GiftUpgradeDecsView.y3(r7);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final com.yy.base.taskexecutor.i invoke() {
        final GiftUpgradeDecsView r0 = this.this$0;
        return com.yy.base.taskexecutor.u.j(new r(r0), 990, true);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.base.taskexecutor.i invoke() {
        return invoke();
    }
}
