package com.yy.hiyo.channel.component.channellist;

import com.yy.base.utils.d1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelDrawerViewModel$showDrawerGuide$2$1$2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ChannelDrawerViewModel this$0;

    ChannelDrawerViewModel$showDrawerGuide$2$1$2(ChannelDrawerViewModel r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
        invoke(r1.intValue());
        return Unit.a;
    }

    public final void invoke(int r2) {
        ChannelDrawerViewModel.hf(this.this$0);
        if (this.this$0.getMvpContext().l() == false) goto L5;
        String r3 = "key_channel_drawer_swipe_guide_is_shown1";
    L6:
        d1.u(r3, true);
        return;
    L5:
        r3 = "key_drawer_swipe_guide_is_shown";
        goto L6
    }
}
