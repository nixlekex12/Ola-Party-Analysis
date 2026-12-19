package com.yy.hiyo.channel.creator.widget;

import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
/* synthetic */ class JoinChannelDialog$initListView$1$onCreateViewHolder$1 extends FunctionReferenceImpl implements Function1<MyJoinChannelItem, Unit> {
    JoinChannelDialog$initListView$1$onCreateViewHolder$1(Object r8) {
        super(1, r8, JoinChannelDialog.class, "onItemClick", "onItemClick(Lcom/yy/hiyo/channel/base/bean/MyJoinChannelItem;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MyJoinChannelItem r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull MyJoinChannelItem r2) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        JoinChannelDialog.r((JoinChannelDialog) this.receiver, r2);
    }
}
