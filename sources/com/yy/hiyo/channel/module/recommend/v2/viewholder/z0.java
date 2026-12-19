package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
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
@SourceDebugExtension
public final class z0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.v> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final b i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.k d;

    @NotNull
    private final List<Object> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;

        a() {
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
            boolean r7 = com.yy.base.utils.e0.i();
            RecyclerView.Adapter r8 = r4.getAdapter();
            if (r8 == null) goto L5;
            int r9 = r8.getItemCount();
        L6:
            if (r6 != 0) goto L11;
            if (r7 == false) goto L9;
            int r10 = this.a;
            int r11 = this.b;
        L20:
            r2.set(r10, 0, r11, 0);
            return;
        L9:
            r10 = this.b;
            r11 = this.a;
            goto L20
        L11:
            if (r6 != (r9 - 1)) goto L15;
            if (r7 == false) goto L14;
            r10 = this.b;
        L17:
            r11 = 0;
            goto L20
        L14:
            r11 = this.b;
        L19:
            r10 = 0;
            goto L20
        L15:
            if (r7 == false) goto L18;
            r10 = this.a;
            goto L17
        L18:
            r11 = this.a;
            goto L19
        L5:
            r9 = 0;
            goto L6
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.v, z0> {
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
            protected z0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.k r8 = com.yy.hiyo.channel.module.recommend.databinding.k.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                z0 r9 = new z0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.k.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.v, z0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    static {
        i = new b(null);
    }

    public z0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.k r7) {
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
        r2.w(com.yy.appbase.recommend.bean.l.class, k0.g.a(u()));
        r2.w(com.yy.appbase.recommend.bean.g.class, com.yy.hiyo.channel.module.recommend.v6.viewholder.k.i.a(u(), true));
        r7.f.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        r7.f.setAdapter(r2);
        r7.f.addItemDecoration(new a());
        r3.d(this);
        YYRecyclerView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.rvList");
        r3.m(r8);
    }

    private final void w(com.yy.hiyo.channel.module.recommend.base.bean.v r5) {
        ViewGroup.LayoutParams r0 = this.d.f.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        if (r5.r() == false) goto L12;
        RecycleImageView r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.ivGroupIcon");
        if (r6.getVisibility() != 0) goto L7;
        boolean r7 = true;
    L8:
        if (r7 == true) goto L10;
        ViewGroup.LayoutParams r8 = this.d.g.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r8).setMarginStart(com.yy.appbase.f.r);
    L11:
        this.d.b().setBackgroundResource(R.drawable.bg_ruby_game);
        r1.B = "w,44:77";
        return;
    L10:
        ViewGroup.LayoutParams r9 = this.d.g.getLayoutParams();
        Intrinsics.f(r9, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r9).setMarginStart(0);
        goto L11
    L7:
        r7 = false;
        goto L8
    L12:
        ViewGroup.LayoutParams r10 = this.d.g.getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r10).setMarginStart(0);
        r1.B = "w,1:2";
        this.d.b().setBackground(null);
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
        com.yy.hiyo.channel.module.recommend.base.bean.v r2 = getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        r8.ne(new com.yy.hiyo.channel.module.recommend.v2.common.r(r2), r6);
    L13:
        return true;
    L14:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.channel.module.recommend.base.bean.v) r1);
    }

    public void x(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.v r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.f.clear();
        this.d.g.setText(r5.d());
        int r1 = 0;
        if ((!kotlin.text.h.C(r5.q())) == false) goto L5;
        com.yy.base.imageloader.g.Q(this.d.c, r5.q() + com.yy.base.utils.x1.s(75));
        this.d.c.setVisibility(0);
    L7:
        if (r5.a().size() <= 4) goto L10;
    L8:
        if (r1 >= 4) goto L11;
        this.f.add(r5.a().get(r1));
        r1 = r1 + 1;
    L11:
        this.g.notifyDataSetChanged();
        w(r5);
        return;
    L10:
        this.f.addAll(r5.a());
        goto L11
    L5:
        this.d.c.setImageDrawable(null);
        this.d.c.setVisibility(8);
        goto L7
    }
}
