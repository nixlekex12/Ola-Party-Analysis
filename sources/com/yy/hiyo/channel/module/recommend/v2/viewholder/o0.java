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
public final class o0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.q> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final b i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.n d;

    @NotNull
    private final List<Object> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ o0 c;

        a(o0 r1) {
            this.c = r1;
            this.a = com.yy.base.utils.w0.d(10.0f);
            this.b = com.yy.base.utils.w0.d(15.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            Object r7 = o0.C(this.c).get(r6);
            if (com.yy.base.utils.e0.i() == false) goto L16;
            if (r6 != 0) goto L7;
            int r8 = this.a;
            int r9 = this.b;
        L18:
            r2.set(r8, 0, r9, 0);
            return;
        L7:
            if (r6 != kotlin.collections.r.o(o0.C(this.c))) goto L12;
            if ((r7 instanceof com.yy.hiyo.channel.module.recommend.base.bean.p) == false) goto L12;
        L23:
            r2.set(0, 0, 0, 0);
            return;
        L12:
            if (r6 != kotlin.collections.r.o(o0.C(this.c))) goto L14;
            int r10 = this.b;
        L15:
            r2.set(r10, 0, 0, 0);
            return;
        L14:
            r10 = this.a;
            goto L15
        L16:
            if (r6 != 0) goto L20;
            r8 = this.b;
            r9 = this.a;
            goto L18
        L20:
            if (r6 != kotlin.collections.r.o(o0.C(this.c))) goto L25;
            if ((r7 instanceof com.yy.hiyo.channel.module.recommend.base.bean.p) == true) goto L23;
        L25:
            if (r6 != kotlin.collections.r.o(o0.C(this.c))) goto L27;
            int r11 = this.b;
        L28:
            r2.set(0, 0, r11, 0);
            return;
        L27:
            r11 = this.a;
            goto L28
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.q, o0> {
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
            protected o0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.n r8 = com.yy.hiyo.channel.module.recommend.databinding.n.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                o0 r9 = new o0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.n.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.q, o0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    static {
        i = new b(null);
    }

    public o0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.n r7) {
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
        r2.w(com.yy.appbase.recommend.bean.d.class, e0.n.a(u()));
        r2.w(com.yy.appbase.recommend.bean.g.class, g0.l.a(u()));
        r2.w(com.yy.hiyo.channel.module.recommend.base.bean.p.class, i0.d.a(u()));
        r7.f.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        r7.f.setAdapter(r2);
        r7.f.addItemDecoration(new a(this));
        r7.d.setOnClickListener(new l0(this));
        r7.c.setOnClickListener(new m0(this));
        r7.g.setOnClickListener(new n0(this));
        r3.d(this);
        YYRecyclerView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.rvList");
        r3.m(r8);
    }

    private static final void A(o0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.q r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    private static final void B(o0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.q r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ List C(o0 r0) {
        return r0.f;
    }

    public static /* synthetic */ void w(o0 r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(o0 r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void y(o0 r0, View r1) {
        A(r0, r1);
    }

    private static final void z(o0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.q r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    public void D(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.q r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.clear();
        this.d.g.setText(r3.d());
        if ((!kotlin.text.h.C(r3.q())) == false) goto L5;
        com.yy.base.imageloader.g.Q(this.d.c, r3.q() + com.yy.base.utils.x1.s(75));
    L6:
        this.f.addAll(r3.a());
        this.g.notifyDataSetChanged();
        return;
    L5:
        this.d.c.setImageDrawable(null);
        goto L6
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= this.f.size()) goto L16;
        Object r5 = this.f.get(r3);
        if ((r5 instanceof com.yy.appbase.recommend.bean.c) == false) goto L14;
        com.yy.appbase.common.event.b r0 = t();
        if (r0 == null) goto L15;
        com.yy.hiyo.channel.module.recommend.v2.common.n r1 = new com.yy.hiyo.channel.module.recommend.v2.common.n((com.yy.appbase.recommend.bean.c) r5);
        r1.d(getData());
        r1.e(r4);
        com.yy.appbase.common.event.b.a.a(r0, r1, null, 2, null);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.v2.common.m) == false) goto L9;
        com.yy.appbase.common.event.b r7 = t();
        if (r7 == null) goto L7;
        ((com.yy.hiyo.channel.module.recommend.v2.common.m) r5).c(getData());
        com.yy.appbase.common.event.b.a.a(r7, r5, null, 2, null);
    L7:
        return true;
    L9:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.v2.common.q) == false) goto L14;
        com.yy.appbase.common.event.b r8 = t();
        if (r8 == null) goto L13;
        com.yy.hiyo.channel.module.recommend.base.bean.q r2 = getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        r8.ne(new com.yy.hiyo.channel.module.recommend.v2.common.r(r2), r6);
    L13:
        return true;
    L14:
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
        D((com.yy.hiyo.channel.module.recommend.base.bean.q) r1);
    }
}
