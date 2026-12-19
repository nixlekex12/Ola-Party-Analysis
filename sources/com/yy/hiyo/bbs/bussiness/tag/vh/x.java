package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.f> {

    @NotNull
    public static final b i = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.k0 d;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.k> f;

    @NotNull
    private final me.drakeet.multitype.f g;
    private LinearLayoutManager h;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ x c;

        a(x r1) {
            this.c = r1;
            this.a = com.yy.base.utils.w0.d(5.0f);
            this.b = com.yy.base.utils.w0.d(15.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = this.c.B().f.getChildAdapterPosition(r3);
            if (r6 != 0) goto L6;
            r2.set(this.b, 0, this.a, 0);
            return;
        L6:
            if (r6 != kotlin.collections.r.o(x.A(this.c))) goto L8;
            int r7 = this.b;
        L9:
            r2.set(0, 0, r7, 0);
            return;
        L8:
            r7 = this.a;
            goto L9
        }
    }

    public static final class b {

        @SourceDebugExtension
        public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.f, x> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void i(RecyclerView.a0 r1) {
                r((x) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((x) r1);
            }

            @NotNull
            protected x q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.k0 r8 = com.yy.hiyo.bbs.databinding.k0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                x r9 = new x(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.k0.c(r10, r6, false);
                goto L7
            }

            protected void r(@NotNull x r2) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                super.p(r2);
                r2.C();
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.f, x> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new a(r2);
        }
    }

    static {
        i = new b(null);
    }

    public x(@NotNull com.yy.hiyo.bbs.databinding.k0 r8) {
        Intrinsics.checkNotNullParameter(r8, "binding");
        YYConstraintLayout r0 = r8.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r8;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.g = r2;
        r2.v(com.yy.hiyo.bbs.bussiness.tag.bean.k.class).c(new me.drakeet.multitype.d[]{q.f.a(u()), s.f.a(u()), u.f.a(u())}).a(new v());
        r8.f.addItemDecoration(new a(this));
        LinearLayoutManager r3 = new LinearLayoutManager(this.itemView.getContext(), 0, false);
        this.h = r3;
        r8.f.setLayoutManager(r3);
        r8.f.setAdapter(r2);
        r8.d.setOnClickListener(new w(this));
    }

    public static final /* synthetic */ List A(x r0) {
        return r0.f;
    }

    public static /* synthetic */ void w(x r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ int x(int r0, com.yy.hiyo.bbs.bussiness.tag.bean.k r1) {
        return y(r0, r1);
    }

    private static final int y(int r0, com.yy.hiyo.bbs.bussiness.tag.bean.k r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        int r2 = r1.g();
        int r3 = 1;
        if (r2 == 1) goto L8;
        r3 = 2;
        if (r2 == 2) goto L8;
        return 0;
    L8:
        return r3;
    }

    private static final void z(x r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.getData() == null) goto L9;
        com.yy.appbase.common.event.b r5 = r3.t();
        if (r5 == null) goto L7;
        com.yy.appbase.common.event.b.a.a(r5, new com.yy.hiyo.bbs.bussiness.tag.event.e(r3.getData().b(), r3.getData().a()), null, 2, null);
    L7:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.l(r3.getData().b(), r3.getData().a(), String.valueOf(r3.getData().e()));
        return;
    }

    @NotNull
    public final com.yy.hiyo.bbs.databinding.k0 B() {
        return this.d;
    }

    public final void C() {
        LinearLayoutManager r0 = this.h;
        LinearLayoutManager r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mLayoutManager");
        r0 = null;
    L5:
        int r2 = r0.findFirstVisibleItemPosition();
        LinearLayoutManager r3 = this.h;
        if (r3 != null) goto L8;
        Intrinsics.x("mLayoutManager");
    L9:
        int r4 = r1.findLastVisibleItemPosition();
        if (r2 >= 0) goto L12;
        return;
    L12:
        if (r4 >= this.f.size()) goto L19;
        if (r2 > r4) goto L20;
    L14:
        com.yy.hiyo.bbs.bussiness.tag.bean.k r5 = this.f.get(r2);
        int r10 = r2 + 1;
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.m(r5.c(), r5.b(), r10, r5.h(), String.valueOf(r5.g()));
        if (r2 == r4) goto L21;
        r2 = r10;
        goto L14
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L8:
        r1 = r3;
        goto L9
    }

    public void D(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.f r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "nearby_module_show").p("token", r6.a()));
        super.setData(r6);
        int r1 = 0;
        if (r6.f() == false) goto L5;
        YYTextView r0 = this.d.g;
        String r2 = com.yy.base.utils.x0.l(R.string.title_tag_city, new Object[]{r6.b()});
    L6:
        r0.setText(r2);
        YYImageView r3 = this.d.d;
        if (r6.d() == true) goto L10;
        r1 = 8;
    L10:
        r3.setVisibility(r1);
        this.f.clear();
        this.f.addAll(r6.c());
        this.g.notifyDataSetChanged();
        return;
    L5:
        r0 = this.d.g;
        r2 = com.yy.base.utils.x0.k(R.string.title_tag_city_no_permission);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.bbs.bussiness.tag.bean.f) r1);
    }
}
