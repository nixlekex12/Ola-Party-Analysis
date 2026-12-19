package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class y0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.u> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final b i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.r d;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ y0 a;

        a(y0 r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 != 0) goto L8;
            int r7 = com.yy.base.utils.a1.f().b(15);
        L5:
            int r8 = com.yy.base.utils.a1.f().a(4.0f);
        L6:
            r2.set(r7, 0, r8, 0);
            return;
        L8:
            if (r6 != kotlin.collections.r.o(y0.y(this.a))) goto L10;
            r7 = com.yy.base.utils.a1.f().a(4.0f);
            r8 = com.yy.base.utils.a1.f().a(15.0f);
            goto L6
        L10:
            r7 = com.yy.base.utils.a1.f().a(4.0f);
            goto L5
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.u, y0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            a(com.yy.appbase.common.event.c r1) {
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
            protected y0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.r r8 = com.yy.hiyo.channel.module.recommend.databinding.r.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                y0 r9 = new y0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.r.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.u, y0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    static {
        i = new b(null);
    }

    public y0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.r r7) {
        Intrinsics.checkNotNullParameter(r7, "binding");
        YYConstraintLayout r0 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r7;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.g = r2;
        com.yy.appbase.common.helper.f r3 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.h = r3;
        r2.w(com.yy.hiyo.channel.module.recommend.base.bean.y0.class, g2.f.a(u()));
        r7.f.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        r7.f.setAdapter(r2);
        r7.f.addItemDecoration(new a(this));
        r7.d.setOnClickListener(new x0(this));
        r3.d(this);
        YYRecyclerView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.rvList");
        r3.m(r8);
    }

    public static /* synthetic */ void w(y0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(y0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.u r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ List y(y0 r0) {
        return r0.f;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.appbase.recommend.bean.c r5 = this.f.get(r3);
        com.yy.appbase.common.event.b r1 = t();
        if (r1 == null) goto L13;
        com.yy.hiyo.channel.module.recommend.v2.common.n r2 = new com.yy.hiyo.channel.module.recommend.v2.common.n(r5);
        r2.d(getData());
        r2.e(r4);
        com.yy.appbase.common.event.b.a.a(r1, r2, null, 2, null);
        return;
    L13:
        return;
    L5:
        if (r3 > kotlin.collections.r.o(this.f)) goto L7;
        r0 = true;
        goto L7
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
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.channel.module.recommend.base.bean.u) r1);
    }

    public void z(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.u r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.clear();
        this.f.addAll(r3.a());
        this.g.notifyDataSetChanged();
        this.d.g.setText(r3.d());
    }
}
