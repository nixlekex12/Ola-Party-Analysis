package com.yy.hiyo.channel.plugins.radio.fansclub;

import android.util.Log;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.fans_club.LvConfigRsp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class FansClubGuidePresenter$mPayCallback$2 extends Lambda implements Function0<com.yy.hiyo.wallet.base.revenue.pay.c> {
    final /* synthetic */ FansClubGuidePresenter this$0;

    FansClubGuidePresenter$mPayCallback$2(FansClubGuidePresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(FansClubGuidePresenter r0, com.yy.hiyo.wallet.base.pay.bean.c r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(final FansClubGuidePresenter r4, com.yy.hiyo.wallet.base.pay.bean.c r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
    L14:
        e = move-exception;
        m.d("FansClubGuidePresenter", "mPayCallback error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L4:
        if (((com.yy.hiyo.channel.cbase.context.c) r4.getMvpContext()).isDestroy() == false) goto L6;
    L17:
        return;
    L6:
        if (((FansClubPresenter) r4.getPresenter(FansClubPresenter.class)).uf() == false) goto L17;
        if (((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).ko() == false) goto L17;
        final LvConfigRsp.JoinCondition r6 = ((FansClubPresenter) r4.getPresenter(FansClubPresenter.class)).tf();     // Catch: Exception -> L14
        if (r6 == null) goto L12;
        Float r2 = r6.price;     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r2, "condition.price");     // Catch: Exception -> L14
        FansClubGuidePresenter.jf(r4, r2.floatValue(), new FansClubGuidePresenter$mPayCallback$2$1$1(r4, r6));     // Catch: Exception -> L14
        goto L17
    L12:
        m.d("FansClubGuidePresenter", "not find gift info!", new Object[0]);     // Catch: Exception -> L14
        goto L17
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.wallet.base.revenue.pay.c invoke() {
        final FansClubGuidePresenter r0 = this.this$0;
        return new h(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.wallet.base.revenue.pay.c invoke() {
        return invoke();
    }
}
