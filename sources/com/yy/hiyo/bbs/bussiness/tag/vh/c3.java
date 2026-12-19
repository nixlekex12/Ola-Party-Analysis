package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.widget.ticker.strategy.Direction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c3 extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.r> {

    @NotNull
    public static final b h = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.d1 d;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.q> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ c3 c;

        a(c3 r1) {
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
            int r6 = this.c.z().f.getChildAdapterPosition(r3);
            if (r6 != 0) goto L6;
            r2.set(this.b, 0, this.a, 0);
            return;
        L6:
            if (r6 != kotlin.collections.r.o(c3.x(this.c))) goto L8;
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
        public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.r, c3> {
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
            protected c3 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.d1 r8 = com.yy.hiyo.bbs.databinding.d1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                c3 r9 = new c3(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.d1.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.r, c3> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new a(r2);
        }
    }

    static {
        h = new b(null);
    }

    public c3(@NotNull com.yy.hiyo.bbs.databinding.d1 r6) {
        Intrinsics.checkNotNullParameter(r6, "binding");
        YYConstraintLayout r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r6;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.g = r2;
        r2.w(com.yy.hiyo.bbs.bussiness.tag.bean.q.class, e3.f.a(u()));
        r6.f.addItemDecoration(new a(this));
        r6.f.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        r6.f.setAdapter(r2);
    }

    private static final void B(c3 r1, com.yy.hiyo.bbs.bussiness.tag.bean.r r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        com.yy.appbase.common.event.b r4 = r1.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.bbs.bussiness.tag.event.o(r2.a(), r2.e()), null, 2, null);
        return;
    }

    public static /* synthetic */ void w(c3 r0, com.yy.hiyo.bbs.bussiness.tag.bean.r r1, View r2) {
        B(r0, r1, r2);
    }

    public static final /* synthetic */ List x(c3 r0) {
        return r0.f;
    }

    private final String y(long r6) {
        if (r6 < 1000000) goto L8;
        long r1 = 1000000;
        long r3 = r6 / r1;
        long r7 = (r6 % r1) / ((long) 100000);
        StringBuilder r2 = new StringBuilder();
        r2.append(r3);
        r2.append('.');
        r2.append(r7);
        char r8 = 'm';
    L5:
        r2.append(r8);
        return r2.toString();
    L8:
        if (r6 < 1000) goto L11;
        long r4 = 1000;
        long r5 = r6 / r4;
        long r9 = (r6 % r4) / ((long) 100);
        r2 = new StringBuilder();
        r2.append(r5);
        r2.append('.');
        r2.append(r9);
        r8 = 'k';
        goto L5
    L11:
        if (r6 >= 0) goto L13;
        return "0";
    L13:
        return String.valueOf(r6);
    }

    public void A(@NotNull final com.yy.hiyo.bbs.bussiness.tag.bean.r r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.d.f.setItemAnimator(new com.yy.appbase.ui.animator.c());
        int r1 = 0;
        if (r6.b() == false) goto L5;
        YYTextView r0 = this.d.g;
        String r2 = com.yy.base.utils.x0.l(R.string.title_tag_city, new Object[]{r6.a()});
    L6:
        r0.setText(r2);
        this.d.b.setAnimationDuration(2000);
        this.d.b.setCharStrategy(com.yy.hiyo.bbs.widget.ticker.strategy.e.c(Direction.SCROLL_UP));
        this.d.b.e("0123456789");
        this.d.b.setAnimationInterpolator(new AccelerateDecelerateInterpolator());
        this.d.b.n('+' + y(r6.c()), r6.f());
        this.d.c.setOnClickListener(new b3(this, r6));
        this.f.clear();
        this.g.notifyDataSetChanged();
        Iterator<T> r7 = r6.d().iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        Object r3 = r7.next();
        int r4 = r1 + 1;
        if (r1 >= 0) goto L12;
        kotlin.collections.r.v();
    L12:
        this.f.add((com.yy.hiyo.bbs.bussiness.tag.bean.q) r3);
        this.g.notifyItemInserted(r1);
        r1 = r4;
        goto L8
    L13:
        return;
    L5:
        r0 = this.d.g;
        r2 = com.yy.base.utils.x0.k(R.string.title_tag_city_no_permission);
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.bbs.bussiness.tag.bean.r) r1);
    }

    @NotNull
    public final com.yy.hiyo.bbs.databinding.d1 z() {
        return this.d;
    }
}
