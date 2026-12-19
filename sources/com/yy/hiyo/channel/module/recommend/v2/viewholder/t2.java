package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class t2 extends d<com.yy.hiyo.channel.module.recommend.base.bean.d1> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final b j = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.e0 f;

    @NotNull
    private final List<Object> g;

    @NotNull
    private final me.drakeet.multitype.f h;

    @NotNull
    private final com.yy.appbase.common.helper.f i;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ t2 c;

        a(t2 r1) {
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
            Object r7 = t2.F(this.c).get(r6);
            if (com.yy.base.utils.e0.i() == false) goto L16;
            if (r6 != 0) goto L7;
            int r8 = this.a;
            int r9 = this.b;
        L18:
            r2.set(r8, 0, r9, 0);
            return;
        L7:
            if (r6 != kotlin.collections.r.o(t2.F(this.c))) goto L12;
            if ((r7 instanceof com.yy.hiyo.channel.module.recommend.base.bean.p) == false) goto L12;
        L23:
            r2.set(0, 0, 0, 0);
            return;
        L12:
            if (r6 != kotlin.collections.r.o(t2.F(this.c))) goto L14;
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
            if (r6 != kotlin.collections.r.o(t2.F(this.c))) goto L25;
            if ((r7 instanceof com.yy.hiyo.channel.module.recommend.base.bean.p) == true) goto L23;
        L25:
            if (r6 != kotlin.collections.r.o(t2.F(this.c))) goto L27;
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
        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.d1, t2> {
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
            protected t2 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.e0 r8 = com.yy.hiyo.channel.module.recommend.databinding.e0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                t2 r9 = new t2(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.e0.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.d1, t2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    static {
        j = new b(null);
    }

    public t2(@NotNull com.yy.hiyo.channel.module.recommend.databinding.e0 r7) {
        Intrinsics.checkNotNullParameter(r7, "binding");
        YYConstraintLayout r0 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.f = r7;
        ArrayList r1 = new ArrayList();
        this.g = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.h = r2;
        com.yy.appbase.common.helper.f r3 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.i = r3;
        r2.w(com.yy.appbase.recommend.bean.d.class, n2.p.a(u()));
        r2.w(com.yy.appbase.recommend.bean.g.class, o2.n.a(u()));
        r2.w(com.yy.hiyo.channel.module.recommend.base.bean.p.class, i0.d.a(u()));
        r7.g.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        r7.g.setAdapter(r2);
        r7.g.addItemDecoration(new a(this));
        r7.f.setOnClickListener(new p2(this));
        r7.d.setOnClickListener(new q2(this));
        r7.h.setOnClickListener(new r2(this));
        r7.c.b().setOnClickListener(new s2(this));
        r3.d(this);
        YYRecyclerView r8 = r7.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.rvList");
        r3.m(r8);
    }

    public static /* synthetic */ void A(t2 r0, View r1) {
        C(r0, r1);
    }

    private static final void B(t2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.d1 r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    private static final void C(t2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.d1 r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    private static final void D(t2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.d1 r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    private static final void E(t2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.module.recommend.base.bean.n0 r4 = r2.getData().s();
        if (r4 == null) goto L8;
        com.yy.appbase.common.event.b r5 = r2.t();
        if (r5 == null) goto L9;
        com.yy.appbase.common.event.b.a.a(r5, new com.yy.hiyo.channel.module.recommend.v2.common.m(r4), null, 2, null);
        return;
    L9:
        return;
    }

    public static final /* synthetic */ List F(t2 r0) {
        return r0.g;
    }

    private final void I(com.yy.hiyo.channel.module.recommend.base.bean.n0 r4) {
        this.f.c.g.setText(r4.getName());
        this.f.c.h.setText(String.valueOf(r4.getPlayerNum()));
        com.yy.base.imageloader.g.S(this.f.c.b, r4.e() + com.yy.base.utils.x1.s(75), R.drawable.ic_official_channel_default_icon, R.drawable.ic_official_channel_default_icon);
        this.f.c.i.setUrls(kotlin.collections.r.N0(r4.getAvatarList(), 3));
        w();
        com.yy.appbase.recommend.bean.h r5 = r4.getColor();
        if (r5 != null) goto L5;
        r5 = com.yy.appbase.recommend.data.a.a.d(0);
    L5:
        this.f.c.j.setFillColor(r5.a());
        Drawable r0 = this.f.c.d.getBackground();
        if ((r0 instanceof GradientDrawable) == false) goto L8;
        GradientDrawable r1 = (GradientDrawable) r0;
    L9:
        if (r1 == null) goto L12;
        r1.setColor(r5.a());
        return;
    L12:
        return;
    L8:
        r1 = null;
        goto L9
    }

    public static /* synthetic */ void x(t2 r0, View r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void y(t2 r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void z(t2 r0, View r1) {
        B(r0, r1);
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= this.g.size()) goto L16;
        Object r5 = this.g.get(r3);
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

    @NotNull
    public final View G() {
        YYConstraintLayout r0 = this.f.c.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.icOfficial.root");
        return r0;
    }

    public void H(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.d1 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.f.h.setText(r4.d());
        if ((!kotlin.text.h.C(r4.r())) == false) goto L5;
        com.yy.base.imageloader.g.Q(this.f.d, r4.r() + com.yy.base.utils.x1.s(75));
    L5:
        com.yy.hiyo.channel.module.recommend.base.bean.n0 r0 = r4.s();
        if (r0 != null) goto L8;
        this.f.c.b().setVisibility(8);
    L9:
        this.g.clear();
        this.g.addAll(r4.a());
        this.h.notifyDataSetChanged();
        return;
    L8:
        this.f.c.b().setVisibility(0);
        I(r0);
        goto L9
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.v2.common.m) == false) goto L9;
        com.yy.appbase.common.event.b r0 = t();
        if (r0 == null) goto L7;
        ((com.yy.hiyo.channel.module.recommend.v2.common.m) r5).c(getData());
        r0.ne(r5, r6);
    L7:
        return true;
    L9:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.v2.common.q) == false) goto L14;
        com.yy.appbase.common.event.b r7 = t();
        if (r7 == null) goto L13;
        com.yy.hiyo.channel.module.recommend.base.bean.d1 r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r7, new com.yy.hiyo.channel.module.recommend.v2.common.r(r1), null, 2, null);
    L13:
        return true;
    L14:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        H((com.yy.hiyo.channel.module.recommend.base.bean.d1) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.hiyo.channel.module.recommend.base.bean.d1 r1 = getData();
        if (r1 == null) goto L7;
        com.yy.hiyo.channel.module.recommend.base.bean.n0 r2 = r1.s();
        if (r2 == null) goto L7;
        int r3 = r2.getLabel();
    L8:
        String r4 = r0.g(r3);
        com.yy.base.imageloader.g.R(this.f.c.c, r4, -1);
        return;
    L7:
        r3 = -1;
        goto L8
    }
}
