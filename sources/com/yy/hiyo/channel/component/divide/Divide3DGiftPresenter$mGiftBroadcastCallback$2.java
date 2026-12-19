package com.yy.hiyo.channel.component.divide;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class Divide3DGiftPresenter$mGiftBroadcastCallback$2 extends Lambda implements Function0<f> {
    final /* synthetic */ Divide3DGiftPresenter this$0;

    Divide3DGiftPresenter$mGiftBroadcastCallback$2(Divide3DGiftPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(Divide3DGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        invoke$lambda$1(r0, r1);
    }

    private static final void invoke$lambda$1(Divide3DGiftPresenter r5, com.yy.hiyo.wallet.base.revenue.gift.bean.d r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.getChannel().R2().yf().isParty3D() == true) goto L10;
        StringBuilder r7 = new StringBuilder();
        r7.append("return giftInfo = ");
        GiftItemInfo r8 = r6.p();
        if (r8 == null) goto L7;
        String r9 = r8.getName();
    L8:
        r7.append(r9);
        m.l("Divide3DGiftPresenter", r7.toString(), new Object[0]);
        return;
    L7:
        r9 = null;
        goto L8
    L10:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r0 = r6.e();
        long r1 = 0;
        if (r0 == null) goto L13;
        long r3 = r0.K;
    L15:
        if (r3 <= 0) goto L25;
        u.Z(Divide3DGiftPresenter.lf(r5));
        u.X(Divide3DGiftPresenter.lf(r5), 2000);
        com.yy.hiyo.wallet.base.revenue.gift.param.c r2 = ((BottomPresenter) r5.getPresenter(BottomPresenter.class)).og();
        if (r2 != null) goto L19;
        return;
    L19:
        if (Divide3DGiftPresenter.mf(r5) == true) goto L27;
        Divide3DGiftPresenter.nf(r5, true);
        d r10 = Divide3DGiftPresenter.kf(r5);
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r11 = r6.e();
        if (r11 == null) goto L23;
        r1 = r11.K;
    L23:
        r10.B3(r2, (int) r1);
        return;
    L27:
        return;
    L25:
        return;
    L13:
        r3 = 0;
        goto L15
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final f invoke() {
        final Divide3DGiftPresenter r0 = this.this$0;
        return new b(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ f invoke() {
        return invoke();
    }
}
