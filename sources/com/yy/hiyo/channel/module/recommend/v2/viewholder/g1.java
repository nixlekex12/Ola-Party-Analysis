package com.yy.hiyo.channel.module.recommend.v2.viewholder;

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
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g1 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.d0> {

    @NotNull
    public static final b j = null;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYRecyclerView g;

    @NotNull
    private final List<com.yy.hiyo.channel.module.recommend.base.bean.d0.a> h;

    @NotNull
    private final me.drakeet.multitype.f i;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (com.yy.base.utils.e0.i() == false) goto L5;
            r2.right = com.yy.base.utils.w0.d(15.0f);
            return;
        L5:
            r2.left = com.yy.base.utils.w0.d(15.0f);
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.d0, g1> {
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
            protected g1 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_channel_list_lottery_group, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                g1 r6 = new g1(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.d0, g1> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    static {
        j = new b(null);
    }

    public g1(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7, null, 2, null);
        View r0 = r7.findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_title)");
        this.d = (YYTextView) r0;
        View r1 = r7.findViewById(R.id.tv_btn);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_btn)");
        YYTextView r2 = (YYTextView) r1;
        this.f = r2;
        View r3 = r7.findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.rv_list)");
        YYRecyclerView r4 = (YYRecyclerView) r3;
        this.g = r4;
        ArrayList r5 = new ArrayList();
        this.h = r5;
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f(r5);
        this.i = r6;
        r4.setLayoutManager(new LinearLayoutManager(r7.getContext(), 0, com.yy.base.utils.e0.i()));
        r6.w(com.yy.hiyo.channel.module.recommend.base.bean.d0.a.class, i1.h.a(u()));
        r4.addItemDecoration(new a());
        r4.setAdapter(r6);
        r2.setOnClickListener(new f1(this));
    }

    public static /* synthetic */ void w(g1 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(g1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.v2.common.w r0 = new com.yy.hiyo.channel.module.recommend.v2.common.w(r2.getData().r());
        r0.e(r2.getData());
        com.yy.appbase.common.event.b.a.a(r4, r0, null, 2, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.d0) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.d0 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.d.setText(r4.d());
        this.f.setText(r4.q());
        boolean r2 = true;
        if (r4.t() != 1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        com.yy.weight.extensions.k.Y(this.f);
    L9:
        this.h.clear();
        List<com.yy.hiyo.channel.module.recommend.base.bean.d0.a> r1 = r4.s();
        if (r1 != null) goto L12;
    L14:
        r2 = false;
    L15:
        if (r2 == false) goto L17;
        this.h.addAll(r4.s());
    L17:
        this.i.notifyDataSetChanged();
        this.g.scrollToPosition(0);
        return;
    L12:
        if ((!r1.isEmpty()) != true) goto L14;
    L8:
        com.yy.weight.extensions.k.E(this.f);
        goto L9
    L5:
        r0 = false;
        goto L6
    }
}
