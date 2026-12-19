package com.yy.hiyo.channel.plugins.radio.fansclub;

import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.fans_club.LvConfigRsp;

/* JADX INFO: loaded from: classes7.dex */
final class FansClubGuidePresenter$test$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ LvConfigRsp.JoinCondition $condition;
    final /* synthetic */ FansClubGuidePresenter this$0;

    FansClubGuidePresenter$test$1(FansClubGuidePresenter r1, LvConfigRsp.JoinCondition r2) {
        this.this$0 = r1;
        this.$condition = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r3) {
        if (r3 == false) goto L4;
        FansClubGuidePresenter.mf(this.this$0, this.$condition);
        return;
    L4:
        m.d("FansClubGuidePresenter", "not sufficient funds!", new Object[0]);
    }
}
