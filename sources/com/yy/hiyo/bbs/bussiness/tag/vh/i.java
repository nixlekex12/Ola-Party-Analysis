package com.yy.hiyo.bbs.bussiness.tag.vh;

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
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends BaseVH<com.yy.hiyo.bbs.base.bean.f> {

    @NotNull
    public static final b k = null;

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.e> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final RecyclerView g;

    @NotNull
    private final YYImageView h;

    @NotNull
    private final YYTextView i;
    private LinearLayoutManager j;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ i c;

        a(i r1) {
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
            int r6 = i.z(this.c).getChildAdapterPosition(r3);
            if (com.yy.base.utils.e0.i() == false) goto L11;
            if (r6 != 0) goto L7;
            int r7 = this.a;
            int r8 = this.b;
        L13:
            r2.set(r7, 0, r8, 0);
            return;
        L7:
            if (r6 != kotlin.collections.r.o(i.y(this.c))) goto L9;
            int r9 = this.b;
        L10:
            r2.set(r9, 0, 0, 0);
            return;
        L9:
            r9 = this.a;
            goto L10
        L11:
            if (r6 != 0) goto L15;
            r7 = this.b;
            r8 = this.a;
            goto L13
        L15:
            if (r6 != kotlin.collections.r.o(i.y(this.c))) goto L17;
            int r10 = this.b;
        L18:
            r2.set(0, 0, r10, 0);
            return;
        L17:
            r10 = this.a;
            goto L18
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.base.bean.f, i> {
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
                r((i) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void p(BaseItemBinder.ViewHolder r1) {
                r((i) r1);
            }

            @NotNull
            protected i q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_bbs_discover_people_module, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                i r6 = new i(r5);
                r6.v(this.b);
                return r6;
            }

            protected void r(@NotNull i r2) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                super.p(r2);
                r2.A();
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bbs.base.bean.f, i> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new a(r2);
        }
    }

    static {
        k = new b(null);
    }

    public i(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7, null, 2, null);
        ArrayList r0 = new ArrayList();
        this.d = r0;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f(r0);
        this.f = r1;
        View r2 = r7.findViewById(R.id.rvList);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.rvList)");
        RecyclerView r3 = (RecyclerView) r2;
        this.g = r3;
        View r4 = r7.findViewById(R.id.ivMore);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ivMore)");
        YYImageView r5 = (YYImageView) r4;
        this.h = r5;
        View r6 = r7.findViewById(R.id.tvName);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tvName)");
        this.i = (YYTextView) r6;
        r1.w(com.yy.hiyo.bbs.base.bean.e.class, g.l.a(u()));
        r3.addItemDecoration(new a(this));
        LinearLayoutManager r8 = new LinearLayoutManager(r7.getContext(), 0, false);
        this.j = r8;
        r3.setLayoutManager(r8);
        r3.setAdapter(r1);
        r5.setOnClickListener(new h(this));
    }

    public static /* synthetic */ void w(i r0, View r1) {
        x(r0, r1);
    }

    private static final void x(i r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.getData() == null) goto L9;
        com.yy.appbase.common.event.b r5 = r3.t();
        if (r5 == null) goto L7;
        com.yy.appbase.common.event.b.a.a(r5, com.yy.hiyo.bbs.bussiness.tag.event.a.a, null, 2, null);
    L7:
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.q(r3.getData().f(), r3.getData().a());
        return;
    }

    public static final /* synthetic */ List y(i r0) {
        return r0.d;
    }

    public static final /* synthetic */ RecyclerView z(i r0) {
        return r0.g;
    }

    public final void A() {
        LinearLayoutManager r0 = this.j;
        LinearLayoutManager r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("mLayoutManager");
        r0 = null;
    L5:
        int r2 = r0.findFirstVisibleItemPosition();
        LinearLayoutManager r3 = this.j;
        if (r3 != null) goto L8;
        Intrinsics.x("mLayoutManager");
    L9:
        int r4 = r1.findLastVisibleItemPosition();
        if (r2 >= 0) goto L12;
        return;
    L12:
        if (r4 >= this.d.size()) goto L19;
        if (r2 > r4) goto L20;
    L14:
        com.yy.hiyo.bbs.base.bean.e r5 = this.d.get(r2);
        int r9 = r2 + 1;
        com.yy.hiyo.bbs.bussiness.tag.square.g1.a.o(r5.d(), r5.b(), r9, r5.g());
        if (r2 == r4) goto L21;
        r2 = r9;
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

    public void B(@NotNull com.yy.hiyo.bbs.base.bean.f r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.i.setText(r3.f());
        YYImageView r0 = this.h;
        if (r3.d() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.d.clear();
        this.d.addAll(r3.g());
        this.f.notifyDataSetChanged();
        return;
    L5:
        r1 = 8;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.hiyo.bbs.base.bean.f) r1);
    }
}
