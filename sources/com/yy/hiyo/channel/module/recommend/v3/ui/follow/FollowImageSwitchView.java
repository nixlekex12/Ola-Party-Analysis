package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FollowImageSwitchView extends YYRecyclerView {

    @NotNull
    private final List<Object> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @Nullable
    private RecyclerView.m h;
    private int i;

    @NotNull
    private final Runnable j;

    @NotNull
    private com.yy.base.taskexecutor.i k;

    @NotNull
    private final Runnable l;

    public FollowImageSwitchView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        ArrayList r5 = new ArrayList();
        this.f = r5;
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f(r5);
        this.g = r6;
        Runnable r7 = new g(this);
        this.j = r7;
        com.yy.base.taskexecutor.i r8 = u.j(r7, 1000, true);
        Intrinsics.checkNotNullExpressionValue(r8, "createAPollExecuter(switchRunnable, 1000, true)");
        this.k = r8;
        this.l = new h(this);
        setFromSource("FollowImageSwitchView");
        RecyclerView.m r0 = new StackLayoutManager(true);
        this.h = r0;
        setLayoutManager(r0);
        r6.w(com.yy.hiyo.channel.module.recommend.base.bean.i.class, j.b.a());
        setAdapter(r6);
        this.k.setTag("FollowImageSwitchView");
        com.yy.base.taskexecutor.i r9 = this.k;
        Intrinsics.f(this, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.IRecycleView");
        r9.c(this);
    }

    public FollowImageSwitchView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        ArrayList r5 = new ArrayList();
        this.f = r5;
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f(r5);
        this.g = r6;
        Runnable r7 = new g(this);
        this.j = r7;
        com.yy.base.taskexecutor.i r8 = u.j(r7, 1000, true);
        Intrinsics.checkNotNullExpressionValue(r8, "createAPollExecuter(switchRunnable, 1000, true)");
        this.k = r8;
        this.l = new h(this);
        setFromSource("FollowImageSwitchView");
        RecyclerView.m r9 = new StackLayoutManager(true);
        this.h = r9;
        setLayoutManager(r9);
        r6.w(com.yy.hiyo.channel.module.recommend.base.bean.i.class, j.b.a());
        setAdapter(r6);
        this.k.setTag("FollowImageSwitchView");
        com.yy.base.taskexecutor.i r10 = this.k;
        Intrinsics.f(this, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.IRecycleView");
        r10.c(this);
    }

    public static /* synthetic */ void b(FollowImageSwitchView r0) {
        f(r0);
    }

    public static /* synthetic */ void c(FollowImageSwitchView r0) {
        h(r0);
    }

    private static final void f(FollowImageSwitchView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e();
    }

    private static final void h(FollowImageSwitchView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.f.size() != 0) goto L5;
        return;
    L5:
        int r0 = r2.i + 1;
        r2.i = r0;
        r2.smoothScrollToPosition(r0);
        if ((r2.i % r2.f.size()) != (r2.f.size() - 1)) goto L9;
        r2.g();
        u.X(r2.l, 4000);
        return;
    }

    public final void d() {
        this.i = 0;
        scrollToPosition(0);
    }

    public final void e() {
        if (this.f.size() == 0) goto L8;
        com.yy.base.taskexecutor.i r0 = this.k;
        if (r0 == null) goto L9;
        r0.start();
        return;
    L9:
        return;
    }

    public final void g() {
        com.yy.base.taskexecutor.i r0 = this.k;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r1) {
        return false;
    }

    public final void setData(@NotNull List<com.yy.hiyo.channel.module.recommend.base.bean.i> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        if (this.i == 0) goto L5;
        d();
    L5:
        this.f.clear();
        this.f.addAll(r3);
        this.g.notifyDataSetChanged();
        g();
        if (r3.size() <= 1) goto L9;
        u.Z(this.l);
        u.X(this.l, 1000);
        return;
    }
}
