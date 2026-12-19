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
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends BaseVH<com.yy.hiyo.bbs.bussiness.tag.bean.e> implements n2 {

    @NotNull
    public static final b j = null;

    @NotNull
    private final List<BasePostInfo> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final RecyclerView g;

    @NotNull
    private final YYConstraintLayout h;
    private LinearLayoutManager i;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ o c;

        a(o r1) {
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
            int r6 = o.z(this.c).getChildAdapterPosition(r3);
            if (com.yy.base.utils.e0.i() == false) goto L11;
            if (r6 != 0) goto L7;
            int r7 = this.a;
            int r8 = this.b;
        L13:
            r2.set(r7, 0, r8, 0);
            return;
        L7:
            if (r6 != kotlin.collections.r.o(o.y(this.c))) goto L9;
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
            if (r6 != kotlin.collections.r.o(o.y(this.c))) goto L17;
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

        public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.e, o> {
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
            protected o q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_bbs_hago_tv_module, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                o r6 = new o(r5);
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
        public final BaseItemBinder<com.yy.hiyo.bbs.bussiness.tag.bean.e, o> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new a(r2);
        }
    }

    static {
        j = new b(null);
    }

    public o(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7, null, 2, null);
        ArrayList r0 = new ArrayList();
        this.d = r0;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f(r0);
        this.f = r1;
        View r2 = r7.findViewById(R.id.square_hago_tv_list_view);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.…square_hago_tv_list_view)");
        RecyclerView r3 = (RecyclerView) r2;
        this.g = r3;
        View r4 = r7.findViewById(R.id.more_content);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.more_content)");
        YYConstraintLayout r5 = (YYConstraintLayout) r4;
        this.h = r5;
        r1.w(BasePostInfo.class, m.m.a(u(), this));
        r3.addItemDecoration(new a(this));
        LinearLayoutManager r6 = new LinearLayoutManager(r7.getContext(), 0, false);
        this.i = r6;
        r3.setLayoutManager(r6);
        r3.setAdapter(r1);
        r5.setOnClickListener(new n(this));
    }

    public static /* synthetic */ void w(o r0, View r1) {
        x(r0, r1);
    }

    private static final void x(o r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.d.size() <= 0) goto L9;
        com.yy.appbase.common.event.b r6 = r4.t();
        if (r6 == null) goto L7;
        com.yy.appbase.common.event.b.a.a(r6, new com.yy.hiyo.bbs.bussiness.tag.event.b(r4.d.get(0)), null, 2, null);
    L7:
        com.yy.hiyo.bbs.b1.a.q1(r4.d.get(0), 0);
        return;
    }

    public static final /* synthetic */ List y(o r0) {
        return r0.d;
    }

    public static final /* synthetic */ RecyclerView z(o r0) {
        return r0.g;
    }

    public void A(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.clear();
        this.d.addAll(r2.a());
        this.f.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.vh.n2
    public int o(@NotNull com.yy.hiyo.bbs.base.bean.e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "itemData");
        return kotlin.collections.r.m0(this.d, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.bbs.bussiness.tag.bean.e) r1);
    }
}
