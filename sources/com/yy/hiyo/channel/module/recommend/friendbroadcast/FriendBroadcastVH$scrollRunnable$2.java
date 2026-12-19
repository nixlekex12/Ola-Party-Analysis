package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import com.yy.hiyo.channel.module.recommend.v6.widget.NoTouchMaxHeightRecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class FriendBroadcastVH$scrollRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ FriendBroadcastVH this$0;

    FriendBroadcastVH$scrollRunnable$2(FriendBroadcastVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(FriendBroadcastVH r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(FriendBroadcastVH r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (FriendBroadcastVH.B(r3) == false) goto L8;
        NoTouchMaxHeightRecyclerView r0 = r3.L().c;
        int r1 = FriendBroadcastVH.E(r3);
        FriendBroadcastVH.J(r3, r1 + 1);
        r0.smoothScrollToPosition(r1);
        if (FriendBroadcastVH.E(r3) >= Integer.MAX_VALUE) goto L9;
        com.yy.base.taskexecutor.u.X(FriendBroadcastVH.G(r3), 2500);
        return;
    L9:
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final FriendBroadcastVH r0 = this.this$0;
        return new g0(r0);
    }
}
