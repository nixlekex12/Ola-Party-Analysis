package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import com.yy.hiyo.channel.base.bean.f1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
/* synthetic */ class ImChannelPartyViewB$initPartyListView$1$onCreateViewHolder$2 extends FunctionReferenceImpl implements Function1<f1, Unit> {
    ImChannelPartyViewB$initPartyListView$1$onCreateViewHolder$2(Object r8) {
        super(1, r8, ImChannelPartyViewB.class, "partyItemOnLongClicked", "partyItemOnLongClicked(Lcom/yy/hiyo/channel/base/bean/PartyRoomBean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(f1 r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull f1 r2) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        ImChannelPartyViewB.q((ImChannelPartyViewB) this.receiver, r2);
    }
}
