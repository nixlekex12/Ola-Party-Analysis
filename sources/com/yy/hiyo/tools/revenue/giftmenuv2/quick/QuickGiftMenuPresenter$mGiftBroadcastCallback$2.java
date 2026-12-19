package com.yy.hiyo.tools.revenue.giftmenuv2.quick;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.channel.gift.GiftProgressItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class QuickGiftMenuPresenter$mGiftBroadcastCallback$2 extends Lambda implements Function0<f> {
    final /* synthetic */ QuickGiftMenuPresenter this$0;

    QuickGiftMenuPresenter$mGiftBroadcastCallback$2(QuickGiftMenuPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(QuickGiftMenuPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(QuickGiftMenuPresenter r10, com.yy.hiyo.wallet.base.revenue.gift.bean.d r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        GiftItemInfo r0 = r11.p();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L41;
        com.yy.hiyo.channel.gift.a r3 = ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).dt();
        GiftItemInfo r4 = r11.p();
        Intrinsics.e(r4);
        GiftProgressItemInfo r5 = r3.a(r4);
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r6 = r11.e();
        if (r6 == null) goto L12;
        int r7 = r6.Q;
    L13:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r8 = r11.e();
        if (r8 == null) goto L16;
        int r9 = r8.R;
    L18:
        if (r11.h().j() != com.yy.appbase.account.b.n()) goto L27;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r12 = r11.e();
        if (r12 != null) goto L22;
    L24:
        boolean r13 = false;
    L25:
        if (r13 == false) goto L27;
    L28:
        r5.updateProgressData(r7, r9, r1);
        GiftItemInfo r14 = r11.p();
        Integer r15 = null;
        if (r14 == null) goto L31;
        Integer r16 = Integer.valueOf(r14.getPropsId());
    L32:
        GiftProgressItemInfo r17 = QuickGiftMenuPresenter.kf(r10);
        if (r17 == null) goto L38;
        GiftItemInfo r18 = r17.getGiftItemInfo();
        if (r18 == null) goto L38;
        r15 = Integer.valueOf(r18.getPropsId());
    L38:
        if (Intrinsics.c(r16, r15) == false) goto L42;
        QuickGiftMenuPresenter.qf(r10).start();
        return;
    L42:
        return;
    L31:
        r16 = null;
        goto L32
    L22:
        if (r12.F != 30) goto L24;
        r13 = true;
    L27:
        r1 = false;
        goto L28
    L16:
        r9 = 0;
        goto L18
    L12:
        r7 = 0;
        goto L13
    L41:
        return;
    L5:
        if (r0.getType() != 31) goto L7;
        r2 = true;
        goto L8
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final f invoke() {
        final QuickGiftMenuPresenter r0 = this.this$0;
        return new c(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ f invoke() {
        return invoke();
    }
}
