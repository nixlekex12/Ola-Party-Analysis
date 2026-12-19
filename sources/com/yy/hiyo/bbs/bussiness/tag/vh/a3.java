package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.DataStatus;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.bbs.bussiness.tag.bean.ChannelsModuleBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a3 extends BaseVH<ChannelsModuleBean> {

    @NotNull
    public static final b i = null;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.y0 d;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.tag.bean.i> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @Nullable
    private com.yy.hiyo.mvp.base.w h;

    public static final class a extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ a3 c;

        a(a3 r1) {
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
            int r6 = this.c.A().f.getChildAdapterPosition(r3);
            if (r6 != 0) goto L6;
            r2.set(this.b, 0, this.a, 0);
            return;
        L6:
            if (r6 != kotlin.collections.r.o(a3.z(this.c))) goto L8;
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
        public static final class a extends BaseItemBinder<ChannelsModuleBean, a3> {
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
            protected a3 q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.bbs.databinding.y0 r8 = com.yy.hiyo.bbs.databinding.y0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                a3 r9 = new a3(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.bbs.databinding.y0.c(r10, r6, false);
                goto L7
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ChannelsModuleBean, a3> a(@NotNull com.yy.appbase.common.event.c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new a(r2);
        }
    }

    static {
        i = new b(null);
    }

    public a3(@NotNull com.yy.hiyo.bbs.databinding.y0 r6) {
        Intrinsics.checkNotNullParameter(r6, "binding");
        YYConstraintLayout r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r6;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.g = r2;
        r2.w(com.yy.hiyo.bbs.bussiness.tag.bean.i.class, x2.f.a(u()));
        r6.f.addItemDecoration(new a(this));
        r6.f.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        r6.f.setAdapter(r2);
        r6.d.setOnClickListener(new z2(this));
    }

    private static final void B(a3 r1, DataStatus r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != DataStatus.READY) goto L6;
        r1.f.clear();
        r1.f.addAll(r1.getData().b());
        r1.g.notifyDataSetChanged();
        return;
    }

    public static /* synthetic */ void w(a3 r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(a3 r0, DataStatus r1) {
        B(r0, r1);
    }

    private static final void y(a3 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.bbs.bussiness.tag.event.j(r2.getData().f()), null, 2, null);
        return;
    }

    public static final /* synthetic */ List z(a3 r0) {
        return r0.f;
    }

    @NotNull
    public final com.yy.hiyo.bbs.databinding.y0 A() {
        return this.d;
    }

    public void C(@NotNull ChannelsModuleBean r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        com.yy.base.imageloader.g.S(this.d.c, r5.c() + com.yy.base.utils.x1.s(75), 0, R.drawable.ic_tag_channels_module_default);
        this.d.g.setText(com.yy.base.utils.x0.k(R.string.title_ktv_tag_page_channel));
        this.f.clear();
        this.f.addAll(r5.b());
        Iterator<T> r6 = this.f.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        com.yy.hiyo.bbs.bussiness.tag.bean.i r0 = (com.yy.hiyo.bbs.bussiness.tag.bean.i) r6.next();
        r0.f(this.f.indexOf(r0));
        goto L4
    L6:
        this.g.notifyDataSetChanged();
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r2, @Nullable Map<String, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if ((r2 instanceof com.yy.hiyo.bbs.bussiness.tag.event.h) == false) goto L7;
        ((com.yy.hiyo.bbs.bussiness.tag.event.h) r2).c(getData());
        return false;
    L7:
        if ((r2 instanceof com.yy.hiyo.bbs.bussiness.tag.event.i) == false) goto L9;
        ((com.yy.hiyo.bbs.bussiness.tag.event.i) r2).c(getData());
    L9:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.hiyo.mvp.base.w r0 = this.h;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        com.yy.hiyo.mvp.base.w r1 = new com.yy.hiyo.mvp.base.w();
        this.h = r1;
        r1.c();
        com.yy.hiyo.mvp.base.w r2 = this.h;
        if (r2 == null) goto L15;
        ChannelsModuleBean r3 = getData();
        if (r3 == null) goto L16;
        com.yy.appbase.common.p<Boolean> r4 = r3.h();
        if (r4 == null) goto L17;
        LiveData<DataStatus> r5 = r4.a();
        if (r5 == null) goto L18;
        r5.j(r2.b(), new y2(this));
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.hiyo.mvp.base.w r0 = this.h;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        com.yy.hiyo.mvp.base.w r1 = this.h;
        if (r1 == null) goto L8;
        r1.a();
    L8:
        this.h = null;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((ChannelsModuleBean) r1);
    }
}
