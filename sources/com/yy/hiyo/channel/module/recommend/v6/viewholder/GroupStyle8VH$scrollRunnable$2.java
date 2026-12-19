package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import com.yy.hiyo.channel.module.recommend.v6.widget.NoTouchMaxHeightRecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class GroupStyle8VH$scrollRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ GroupStyle8VH this$0;

    GroupStyle8VH$scrollRunnable$2(GroupStyle8VH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(GroupStyle8VH r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(GroupStyle8VH r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (GroupStyle8VH.A(r3) == true) goto L5;
        return;
    L5:
        if (r3.E().d == null) goto L8;
        NoTouchMaxHeightRecyclerView r0 = r3.E().d;
        int r1 = GroupStyle8VH.B(r3);
        GroupStyle8VH.D(r3, r1 + 1);
        r0.smoothScrollToPosition(r1);
    L8:
        if (GroupStyle8VH.B(r3) >= Integer.MAX_VALUE) goto L12;
        com.yy.base.taskexecutor.u.X(GroupStyle8VH.C(r3), 2500);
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
        final GroupStyle8VH r0 = this.this$0;
        return new n0(r0);
    }
}
