package com.yy.hiyo.gamelist.statistics;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.gamelist.home.statistics.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends RecyclerView.q {

    @NotNull
    private final RecyclerView a;

    @NotNull
    private final Runnable b;

    public g(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        this.a = r2;
        this.b = new f(this);
    }

    public static /* synthetic */ void d(g r0) {
        e(r0);
    }

    private static final void e(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        h.f.D(r1.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        super.onScrollStateChanged(r3, r4);
        u.Z(this.b);
        if (r4 != 0) goto L6;
        u.X(this.b, 1000);
        return;
    }
}
