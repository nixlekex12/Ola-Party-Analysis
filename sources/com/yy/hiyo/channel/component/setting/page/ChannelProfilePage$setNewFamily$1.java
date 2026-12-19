package com.yy.hiyo.channel.component.setting.page;

import android.view.View;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.family.GetDisbandInfoRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelProfilePage$setNewFamily$1 extends Lambda implements Function1<GetDisbandInfoRes, Unit> {
    final /* synthetic */ ChannelProfilePage this$0;

    ChannelProfilePage$setNewFamily$1(ChannelProfilePage r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(ChannelProfilePage r0, View r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(ChannelProfilePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ChannelProfilePage.qd(r0).QF();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetDisbandInfoRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetDisbandInfoRes r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        Boolean r4 = r3.open_disband;
        Intrinsics.checkNotNullExpressionValue(r4, "it.open_disband");
        if (r4.booleanValue() == false) goto L6;
        YYRelativeLayout r5 = ChannelProfilePage.pd(this.this$0).f946J;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.familyDisuse");
        com.yy.weight.extensions.k.Y(r5);
        YYRelativeLayout r6 = ChannelProfilePage.pd(this.this$0).f946J;
        final ChannelProfilePage r0 = this.this$0;
        r6.setOnClickListener(new m1(r0));
        return;
    }
}
