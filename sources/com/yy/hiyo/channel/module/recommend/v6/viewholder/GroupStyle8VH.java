package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.module.recommend.v6.widget.NoTouchMaxHeightRecyclerView;
import com.yy.hiyo.channel.module.recommend.v6.widget.ScrollControlLinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GroupStyle8VH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.w> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.t0 d;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> f;

    @NotNull
    private final i0 g;

    @NotNull
    private final kotlin.j h;
    private int i;
    private boolean j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.GroupStyle8VH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1507a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.w, GroupStyle8VH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1507a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected GroupStyle8VH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.t0 r8 = com.yy.hiyo.channel.module.recommend.databinding.t0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                GroupStyle8VH r9 = new GroupStyle8VH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.t0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.w, GroupStyle8VH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1507a(r2);
        }
    }

    static {
        k = new a(null);
    }

    public GroupStyle8VH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.t0 r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r5;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        i0 r2 = new i0(u(), r1);
        this.g = r2;
        this.h = kotlin.k.b(new GroupStyle8VH$scrollRunnable$2(this));
        this.i = 3;
        r5.d.setAdapter(r2);
        NoTouchMaxHeightRecyclerView r3 = r5.d;
        Context r4 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.context");
        r3.setLayoutManager(new ScrollControlLinearLayoutManager(r4));
        r5.c.setOnClickListener(new l0(this));
        r5.f.setOnClickListener(new m0(this));
    }

    public static final /* synthetic */ boolean A(GroupStyle8VH r0) {
        return r0.j;
    }

    public static final /* synthetic */ int B(GroupStyle8VH r0) {
        return r0.i;
    }

    public static final /* synthetic */ Runnable C(GroupStyle8VH r0) {
        return r0.F();
    }

    public static final /* synthetic */ void D(GroupStyle8VH r0, int r1) {
        r0.i = r1;
    }

    private final Runnable F() {
        return (Runnable) this.h.getValue();
    }

    public static /* synthetic */ void w(GroupStyle8VH r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(GroupStyle8VH r0, View r1) {
        z(r0, r1);
    }

    private static final void y(GroupStyle8VH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.w r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    private static final void z(GroupStyle8VH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.w r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.t0 E() {
        return this.d;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= this.f.size()) goto L16;
        com.yy.appbase.recommend.bean.c r5 = this.f.get(r3);
        if ((r5 instanceof com.yy.appbase.recommend.bean.c) == false) goto L14;
        com.yy.appbase.common.event.b r0 = t();
        if (r0 == null) goto L15;
        com.yy.hiyo.channel.module.recommend.v2.common.n r1 = new com.yy.hiyo.channel.module.recommend.v2.common.n(r5);
        r1.d(getData());
        r1.e(r4);
        com.yy.appbase.common.event.b.a.a(r0, r1, null, 2, null);
        return;
    L15:
        return;
    L14:
        return;
    }

    public void G(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.w r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.clear();
        this.f.addAll(r3.a());
        this.g.notifyDataSetChanged();
        this.d.f.setText(r3.d());
        if (r3.a().size() <= 3) goto L5;
        this.j = true;
        this.i = 3;
        this.d.d.scrollToPosition(0);
        return;
    L5:
        this.j = false;
        this.i = Integer.MAX_VALUE;
        com.yy.base.taskexecutor.u.Y(F());
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r3, @Nullable Map<String, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if ((r3 instanceof com.yy.hiyo.channel.module.recommend.v2.common.m) == false) goto L9;
        com.yy.appbase.common.event.b r5 = t();
        if (r5 == null) goto L11;
        ((com.yy.hiyo.channel.module.recommend.v2.common.m) r3).c(getData());
        com.yy.appbase.common.event.b.a.a(r5, r3, null, 2, null);
        return true;
    L11:
        return true;
    L9:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.base.taskexecutor.u.X(F(), 5000);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.base.taskexecutor.u.Y(F());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        G((com.yy.hiyo.channel.module.recommend.base.bean.w) r1);
    }
}
