package com.yy.hiyo.channel.growth;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.module.recommend.base.widget.IFollowFloatView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FollowerChannelOnlineExperiment$handleScroll$1 extends RecyclerView.q {
    private boolean a;
    private boolean b;

    @Nullable
    private Runnable c;
    final /* synthetic */ FollowerChannelOnlineExperiment d;

    FollowerChannelOnlineExperiment$handleScroll$1(FollowerChannelOnlineExperiment r1) {
        this.d = r1;
    }

    public static /* synthetic */ void d(FollowerChannelOnlineExperiment$handleScroll$1 r0, FollowerChannelOnlineExperiment r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ void e(FollowerChannelOnlineExperiment$handleScroll$1 r0, boolean r1) {
        r0.b = r1;
    }

    private final void f() {
        if (this.a == false) goto L5;
        return;
    L5:
        Runnable r0 = this.c;
        if (r0 == null) goto L8;
        u.Y(r0);
        this.c = null;
    L8:
        this.a = true;
        WeakReference r1 = FollowerChannelOnlineExperiment.U(this.d);
        if (r1 == null) goto L14;
        IFollowFloatView r2 = (IFollowFloatView) r1.get();
        if (r2 == null) goto L15;
        FollowerChannelOnlineExperiment.W(this.d, r2, new FollowerChannelOnlineExperiment$handleScroll$1$handleHide$2$1(this));
        return;
    L15:
        return;
    }

    private final void g() {
        if (this.a == true) goto L5;
        return;
    L5:
        this.a = false;
        final FollowerChannelOnlineExperiment r0 = this.d;
        Runnable r1 = new c(this, r0);
        this.c = r1;
        u.X(r1, 800);
    }

    private static final void h(final FollowerChannelOnlineExperiment$handleScroll$1 r2, FollowerChannelOnlineExperiment r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "this$1");
        r2.c = null;
        WeakReference r0 = FollowerChannelOnlineExperiment.U(r3);
        if (r0 == null) goto L12;
        IFollowFloatView r1 = (IFollowFloatView) r0.get();
        if (r1 != null) goto L7;
        return;
    L7:
        if (r2.a == false) goto L9;
        return;
    L9:
        if (r2.b == false) goto L15;
        FollowerChannelOnlineExperiment.X(r3, r1, new FollowerChannelOnlineExperiment$handleScroll$1$handleShow$1$1$1(r2));
        return;
    L15:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        if (r4 == 1) goto L8;
        if (r4 == 2) goto L8;
        g();
        return;
    L8:
        if (r3.canScrollVertically(1) == false) goto L12;
        f();
        return;
    }
}
