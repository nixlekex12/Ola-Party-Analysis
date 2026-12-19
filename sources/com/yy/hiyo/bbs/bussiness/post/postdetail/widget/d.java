package com.yy.hiyo.bbs.bussiness.post.postdetail.widget;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends RecyclerView.q {
    final /* synthetic */ ParentRecyclerView a;

    d(ParentRecyclerView r1) {
        this.a = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        super.onScrollStateChanged(r2, r3);
        if (r3 != 0) goto L6;
        ParentRecyclerView.c(this.a);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        super.onScrolled(r2, r3, r4);
        if (this.a.m() == false) goto L5;
        this.a.setTotalDy(0);
        this.a.setStartFling(false);
    L5:
        ParentRecyclerView r5 = this.a;
        r5.setTotalDy(r5.getTotalDy() + r4);
        ParentRecyclerView r6 = this.a;
        ParentRecyclerView.f(r6, ParentRecyclerView.e(r6) + r4);
        ParentRecyclerView.a r7 = this.a.getMOnScrollListen();
        if (r7 == null) goto L9;
        r7.a(ParentRecyclerView.e(this.a));
        return;
    }
}
