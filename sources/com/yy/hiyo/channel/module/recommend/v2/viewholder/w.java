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
import com.yy.base.memoryrecycle.views.YYImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.h> implements com.yy.appbase.common.helper.c {

    @NotNull
    public static final b j = null;

    @NotNull
    private YYImageView d;

    @NotNull
    private RecyclerView f;

    @NotNull
    private me.drakeet.multitype.f g;

    @NotNull
    private List<Object> h;

    @NotNull
    private final com.yy.appbase.common.helper.f i;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ w c;

        a(w r1) {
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
            if (com.yy.base.utils.e0.i() == false) goto L11;
            if (r6 != 0) goto L7;
            int r7 = this.a;
            int r8 = this.b;
        L13:
            r2.set(r7, 0, r8, 0);
            return;
        L7:
            if (r6 != kotlin.collections.r.o(w.y(this.c))) goto L9;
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
            if (r6 != kotlin.collections.r.o(w.y(this.c))) goto L17;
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

        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.h, w> {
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
            protected w q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_follow_reminder, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                w r6 = new w(r5);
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
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.h, w> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    public static final class c implements com.yy.appbase.common.event.c {
        final /* synthetic */ w a;

        c(w r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.event.c
        @Nullable
        public com.yy.appbase.common.event.b getEventHandler() {
            return w.z(this.a);
        }
    }

    static {
        j = new b(null);
    }

    public w(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6, null, 2, null);
        View r1 = r6.findViewById(R.id.iv_more);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.iv_more)");
        this.d = (YYImageView) r1;
        View r2 = r6.findViewById(R.id.rv_reminder_list);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.rv_reminder_list)");
        this.f = (RecyclerView) r2;
        this.h = new ArrayList();
        com.yy.appbase.common.helper.f r3 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.i = r3;
        LinearLayoutManager r0 = new LinearLayoutManager(r6.getContext());
        r0.setOrientation(0);
        this.f.setHasFixedSize(true);
        this.f.setLayoutManager(r0);
        this.f.addItemDecoration(new a(this));
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f();
        this.g = r7;
        r7.y(this.h);
        c r8 = new c(this);
        this.g.w(com.yy.hiyo.channel.module.recommend.base.bean.i.class, u.h.a(r8));
        this.f.setAdapter(this.g);
        this.d.setOnClickListener(new v(this));
        r3.d(this);
        r3.m(this.f);
    }

    public static /* synthetic */ void w(w r0, View r1) {
        x(r0, r1);
    }

    private static final void x(w r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, com.yy.hiyo.channel.module.recommend.v2.common.k.a, null, 2, null);
        return;
    }

    public static final /* synthetic */ List y(w r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b z(w r0) {
        return r0.t();
    }

    public void A(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.h r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        if (r4.a().isEmpty() == false) goto L5;
        this.itemView.getLayoutParams().height = 0;
    L7:
        if (r4.a().size() > 8) goto L9;
        this.d.setVisibility(8);
    L10:
        this.h.clear();
        this.h.addAll(kotlin.collections.r.N0(r4.a(), 8));
        this.g.notifyDataSetChanged();
        return;
    L9:
        this.d.setVisibility(0);
        goto L10
    L5:
        ViewGroup.LayoutParams r0 = this.itemView.getLayoutParams();
        r0.height = com.yy.base.utils.w0.d(95.0f);
        goto L7
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r3, @NotNull com.yy.appbase.common.helper.i r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r3 >= this.h.size()) goto L16;
        Object r5 = this.h.get(r3);
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.i) == false) goto L14;
        com.yy.appbase.common.event.b r6 = t();
        if (r6 == null) goto L15;
        com.yy.hiyo.channel.module.recommend.v2.common.j r0 = new com.yy.hiyo.channel.module.recommend.v2.common.j((com.yy.hiyo.channel.module.recommend.base.bean.i) r5);
        r0.b(getData());
        com.yy.appbase.common.event.b.a.a(r6, r0, null, 2, null);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r3, @Nullable Map<String, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if ((r3 instanceof com.yy.hiyo.channel.module.recommend.v2.common.i) == false) goto L9;
        ((com.yy.hiyo.channel.module.recommend.v2.common.i) r3).c(getData());
        com.yy.appbase.common.event.b r0 = t();
        if (r0 == null) goto L11;
        r0.ne(r3, r4);
        return true;
    L11:
        return true;
    L9:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.i.t();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.i.u();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((com.yy.hiyo.channel.module.recommend.base.bean.h) r1);
    }
}
