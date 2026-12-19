package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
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
public final class w0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.t> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final b i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.q d;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ w0 a;

        a(w0 r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            int r7 = r5.getChildAdapterPosition(r4);
            if (r7 != 0) goto L9;
            if (com.yy.base.utils.e0.i() == false) goto L7;
        L6:
            int r8 = com.yy.base.utils.a1.f().a(4.0f);
            int r9 = com.yy.base.utils.a1.f().a(13.0f);
        L15:
            r3.set(r8, 0, r9, 0);
            return;
        L7:
            r8 = com.yy.base.utils.a1.f().b(13);
        L14:
            r9 = com.yy.base.utils.a1.f().a(4.0f);
            goto L15
        L9:
            if (r7 == kotlin.collections.r.o(w0.y(this.a))) goto L11;
            r8 = com.yy.base.utils.a1.f().a(4.0f);
            goto L14
        L11:
            if (com.yy.base.utils.e0.i() == false) goto L6;
            r8 = com.yy.base.utils.a1.f().a(13.0f);
            goto L14
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.t, w0> {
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
            protected w0 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.q r8 = com.yy.hiyo.channel.module.recommend.databinding.q.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                w0 r9 = new w0(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.q.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.t, w0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    static {
        i = new b(null);
    }

    public w0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.q r7) {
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
        r2.w(com.yy.appbase.recommend.bean.c.class, u0.f.a(u()));
        r7.g.setAdapter(r2);
        r7.g.addItemDecoration(new a(this));
        r7.f.setOnClickListener(new v0(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_distribute_banner_show"));
        r3.d(this);
        YYRecyclerView r8 = r7.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.recyclerView");
        r3.m(r8);
    }

    public static /* synthetic */ void w(w0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(w0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.t r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    public static final /* synthetic */ List y(w0 r0) {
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
        z((com.yy.hiyo.channel.module.recommend.base.bean.t) r1);
    }

    public void z(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.t r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.f.clear();
        this.f.addAll(r3.a());
        this.g.notifyDataSetChanged();
        this.d.h.setText(r3.s());
        if (r3.b().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.d.b.setText(r3.b());
    L8:
        com.yy.base.imageloader.g.K(this.d.c, r3.q(), R.drawable.tag_detail_default_bg);
        return;
    L5:
        r0 = false;
        goto L6
    }
}
