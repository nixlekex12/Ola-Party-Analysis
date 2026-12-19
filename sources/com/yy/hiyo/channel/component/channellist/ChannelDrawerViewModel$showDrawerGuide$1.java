package com.yy.hiyo.channel.component.channellist;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelDrawerViewModel$showDrawerGuide$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ com.yy.hiyo.channel.plugins.family.base.e $familyGuideData;

    ChannelDrawerViewModel$showDrawerGuide$1(com.yy.hiyo.channel.plugins.family.base.e r1) {
        this.$familyGuideData = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r2) {
        this.$familyGuideData.c(false);
    }
}
