package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.os.SystemClock;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.gift.GiftProgressItemInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class NewGiftUpgradeDescView$timeRunnable$2 extends Lambda implements Function0<com.yy.base.taskexecutor.i> {
    final /* synthetic */ NewGiftUpgradeDescView this$0;

    NewGiftUpgradeDescView$timeRunnable$2(NewGiftUpgradeDescView r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(NewGiftUpgradeDescView r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(NewGiftUpgradeDescView r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        GiftProgressItemInfo r0 = NewGiftUpgradeDescView.w3(r7);
        if (r0 == null) goto L9;
        long r1 = ((long) r0.getCountDown()) - ((SystemClock.elapsedRealtime() - r0.getElapsedRealtime()) / ((long) 1000));
        if (r1 < 0) goto L7;
        YYTextView r2 = NewGiftUpgradeDescView.u3(r7).h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.timeDownTv");
        com.yy.weight.extensions.k.Y(r2);
        NewGiftUpgradeDescView.u3(r7).h.setText(NewGiftUpgradeDescView.t3(r7, r1));
        return;
    L7:
        NewGiftUpgradeDescView.y3(r7);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final com.yy.base.taskexecutor.i invoke() {
        final NewGiftUpgradeDescView r0 = this.this$0;
        return com.yy.base.taskexecutor.u.j(new z(r0), 990, true);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.base.taskexecutor.i invoke() {
        return invoke();
    }
}
