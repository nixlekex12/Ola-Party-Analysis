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
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d2 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.u0> {

    @NotNull
    public static final b h = null;

    @NotNull
    private final RecyclerView d;

    @NotNull
    private final List<com.yy.hiyo.channel.module.recommend.base.bean.v0> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ d2 c;

        a(d2 r1) {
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
            if (r6 != kotlin.collections.r.o(d2.z(this.c))) goto L9;
            int r9 = 15;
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
            if (r6 != kotlin.collections.r.o(d2.z(this.c))) goto L17;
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

        public static final class a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.u0, d2> {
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
            protected d2 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.channel_list_quickjoin, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                d2 r6 = new d2(r5);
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
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.u0, d2> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new a(r2);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.common.e<List<? extends com.yy.hiyo.channel.module.recommend.base.bean.v0>> {
        final /* synthetic */ d2 a;

        c(d2 r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(d2 r0, List r1) {
            c(r0, r1);
        }

        private static final void c(d2 r3, List r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            d2.z(r3).clear();
            if (r4 == null) goto L10;
            Collection r0 = new ArrayList();
            Iterator r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L11;
            Object r1 = r5.next();
            if (d2.x(r3, (com.yy.hiyo.channel.module.recommend.base.bean.v0) r1) == false) goto L6;
            r0.add(r1);
        L11:
            d2.z(r3).addAll(r0);
            d2.y(r3).notifyDataSetChanged();
            return;
        L10:
            r0 = kotlin.collections.r.m();
            goto L11
        }

        public void b(@Nullable final List<com.yy.hiyo.channel.module.recommend.base.bean.v0> r3) {
            final d2 r0 = this.a;
            Runnable r1 = new e2(r0, r3);
            if (d2.A(this.a).isComputingLayout() == false) goto L5;
            d2.A(this.a).post(r1);
            return;
        L5:
            r1.run();
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(List<? extends com.yy.hiyo.channel.module.recommend.base.bean.v0> r1) {
            b(r1);
        }
    }

    static {
        h = new b(null);
    }

    public d2(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5, null, 2, null);
        View r0 = r5.findViewById(R.id.rv_game_list);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.rv_game_list)");
        RecyclerView r1 = (RecyclerView) r0;
        this.d = r1;
        ArrayList r2 = new ArrayList();
        this.f = r2;
        me.drakeet.multitype.f r3 = new me.drakeet.multitype.f(r2);
        this.g = r3;
        LinearLayoutManager r4 = new LinearLayoutManager(r5.getContext());
        r4.setOrientation(0);
        r1.setLayoutManager(r4);
        r1.addItemDecoration(new a(this));
        r3.w(com.yy.hiyo.channel.module.recommend.base.bean.v0.class, b2.f.a(u()));
        r1.setAdapter(r3);
    }

    public static final /* synthetic */ RecyclerView A(d2 r0) {
        return r0.d;
    }

    private final boolean B(com.yy.hiyo.channel.module.recommend.base.bean.v0 r5) {
        if (r5.d() != 1) goto L6;
        return false;
    L6:
        if (r5.d() != 0) goto L16;
        GameInfo r6 = r5.a();
        if (r6 == null) goto L16;
        if (com.yy.base.utils.r.k(r6.gid, "ktv") == false) goto L12;
    L15:
        return false;
    L12:
        if (com.yy.base.utils.r.k(r6.gid, "pickme") == true) goto L15;
        if (com.yy.base.utils.r.k(r6.gid, "radio") == true) goto L15;
    L16:
        return true;
    }

    private final int C(String r5) {
        Iterator<T> r0 = this.f.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L16;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        GameInfo r4 = ((com.yy.hiyo.channel.module.recommend.base.bean.v0) r2).a();
        if (r4 == null) goto L11;
        String r6 = r4.gid;
    L13:
        if (com.yy.base.utils.p1.m(r5, r6) == true) goto L14;
        r1 = r3;
        goto L4
    L14:
        return r1;
    L11:
        r6 = null;
        goto L13
    L16:
        return -1;
    }

    private static final void F(d2 r3, Function2 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$callBack");
        RecyclerView.a0 r0 = r3.d.findViewHolderForAdapterPosition(0);
        if (r0 == null) goto L6;
        View r1 = r0.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "viewHolder.itemView");
        r4.invoke(r1, r3.f.get(0));
        return;
    }

    public static /* synthetic */ void w(d2 r0, Function2 r1) {
        F(r0, r1);
    }

    public static final /* synthetic */ boolean x(d2 r0, com.yy.hiyo.channel.module.recommend.base.bean.v0 r1) {
        return r0.B(r1);
    }

    public static final /* synthetic */ me.drakeet.multitype.f y(d2 r0) {
        return r0.g;
    }

    public static final /* synthetic */ List z(d2 r0) {
        return r0.f;
    }

    public void D(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.u0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        com.yy.hiyo.channel.module.recommend.v2.data.l.a.b(new c(this));
    }

    public final void E(@Nullable String r3, @NotNull final Function2<? super View, ? super com.yy.hiyo.channel.module.recommend.base.bean.v0, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callBack");
        if (r3 == null) goto L10;
        int r5 = C(r3);
        if (r5 == (-1)) goto L11;
        if (r5 == 0) goto L8;
        com.yy.hiyo.channel.module.recommend.base.bean.v0 r6 = this.f.remove(r5);
        this.f.add(0, r6);
        this.g.notifyDataSetChanged();
    L8:
        this.d.post(new c2(this, r4));
        return;
    L11:
        return;
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
        if ((r1 instanceof com.yy.hiyo.channel.module.recommend.v2.common.h0) == false) goto L7;
        ((com.yy.hiyo.channel.module.recommend.v2.common.h0) r1).d(getData());
        return false;
    L7:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((com.yy.hiyo.channel.module.recommend.base.bean.u0) r1);
    }
}
