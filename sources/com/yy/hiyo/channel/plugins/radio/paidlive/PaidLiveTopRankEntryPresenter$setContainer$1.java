package com.yy.hiyo.channel.plugins.radio.paidlive;

import android.content.Context;
import android.view.View;
import com.yy.base.logger.m;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class PaidLiveTopRankEntryPresenter$setContainer$1 extends Lambda implements Function2<String, Boolean, Unit> {
    final /* synthetic */ View $container;
    final /* synthetic */ PaidLiveTopRankEntryPresenter this$0;

    PaidLiveTopRankEntryPresenter$setContainer$1(View r1, PaidLiveTopRankEntryPresenter r2) {
        this.$container = r1;
        this.this$0 = r2;
        super(2);
    }

    public static /* synthetic */ void a(PaidLiveTopRankEntryPresenter r0, View r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(PaidLiveTopRankEntryPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        PaidLiveTopRankEntryPresenter.jf(r0);
        com.yy.hiyo.channel.cbase.channelhiido.d.a.g(r0.e());
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String r1, Boolean r2) {
        invoke(r1, r2.booleanValue());
        return Unit.a;
    }

    public final void invoke(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "<anonymous parameter 0>");
        m.l("PaidLiveTopRankEntryPresenter", "OnPaidLiveChanged isPaidLive: " + r4, new Object[0]);
        View r5 = this.$container;
        if (r4 == true) goto L5;
        com.yy.weight.extensions.k.E(r5);
        return;
    L5:
        if ((r5 instanceof YYPlaceHolderView) == false) goto L7;
        Context r6 = ((YYPlaceHolderView) this.$container).getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "container.context");
        PaidLiveTopRankEntryView r7 = new PaidLiveTopRankEntryView(r6, null, 2, null);
        ((YYPlaceHolderView) this.$container).c(r7);
        final PaidLiveTopRankEntryPresenter r8 = this.this$0;
        r7.setOnClickListener(new f(r8));
    L7:
        com.yy.weight.extensions.k.Y(this.$container);
        com.yy.hiyo.channel.cbase.channelhiido.d.a.h(this.this$0.e());
    }
}
