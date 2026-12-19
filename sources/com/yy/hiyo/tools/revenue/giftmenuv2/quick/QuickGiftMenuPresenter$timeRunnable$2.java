package com.yy.hiyo.tools.revenue.giftmenuv2.quick;

import android.os.SystemClock;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.gift.GiftProgressItemInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class QuickGiftMenuPresenter$timeRunnable$2 extends Lambda implements Function0<i> {
    final /* synthetic */ QuickGiftMenuPresenter this$0;

    QuickGiftMenuPresenter$timeRunnable$2(QuickGiftMenuPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(QuickGiftMenuPresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(QuickGiftMenuPresenter r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (QuickGiftMenuPresenter.kf(r6) == null) goto L9;
        GiftProgressItemInfo r0 = QuickGiftMenuPresenter.kf(r6);
        Intrinsics.e(r0);
        long r1 = r0.getCountDown();
        long r2 = SystemClock.elapsedRealtime();
        GiftProgressItemInfo r4 = QuickGiftMenuPresenter.kf(r6);
        Intrinsics.e(r4);
        if ((r1 - ((r2 - r4.getElapsedRealtime()) / ((long) 1000))) > 0) goto L11;
        GiftProgressItemInfo r3 = QuickGiftMenuPresenter.kf(r6);
        if (r3 == null) goto L9;
        r3.resetProgress();
        goto L9
    L11:
        return;
    L9:
        QuickGiftMenuPresenter.wf(r6);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final i invoke() {
        final QuickGiftMenuPresenter r0 = this.this$0;
        return u.j(new d(r0), 990, true);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ i invoke() {
        return invoke();
    }
}
