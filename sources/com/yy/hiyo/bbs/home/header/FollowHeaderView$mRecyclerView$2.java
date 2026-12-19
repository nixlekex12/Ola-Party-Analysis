package com.yy.hiyo.bbs.home.header;

import com.yy.base.memoryrecycle.views.YYRecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class FollowHeaderView$mRecyclerView$2 extends Lambda implements Function0<YYRecyclerView> {
    final /* synthetic */ d this$0;

    FollowHeaderView$mRecyclerView$2(d r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final YYRecyclerView invoke() {
        return new YYRecyclerView(this.this$0.getMContext(), "FollowHeaderView");
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ YYRecyclerView invoke() {
        return invoke();
    }
}
