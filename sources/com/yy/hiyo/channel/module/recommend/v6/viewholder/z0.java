package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.l0> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.a1 d;

    @NotNull
    private final List<Object> f;

    @NotNull
    private final me.drakeet.multitype.f g;
    private boolean h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.z0$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1525a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.l0, z0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1525a(com.yy.appbase.common.event.c r1) {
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
                com.yy.hiyo.channel.module.recommend.databinding.a1 r8 = com.yy.hiyo.channel.module.recommend.databinding.a1.c(r2, r6, false);     // Catch: Exception -> L5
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
                r8 = com.yy.hiyo.channel.module.recommend.databinding.a1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.l0, z0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1525a(r2);
        }
    }

    static {
        i = new a(null);
    }

    public z0(@NotNull com.yy.hiyo.channel.module.recommend.databinding.a1 r8) {
        Intrinsics.checkNotNullParameter(r8, "binding");
        YYRecyclerView r0 = r8.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r8;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        me.drakeet.multitype.f r2 = new me.drakeet.multitype.f(r1);
        this.g = r2;
        r2.w(com.yy.hiyo.channel.module.recommend.base.bean.k0.class, b1.f.a(u()));
        r8.b.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), 4, 1, false));
        r8.b.setAdapter(r2);
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r3, @Nullable Map<String, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if ((r3 instanceof com.yy.hiyo.channel.module.recommend.v2.common.c0) == false) goto L10;
        this.f.clear();
        if (this.h == false) goto L7;
        this.h = false;
        this.f.addAll(kotlin.collections.r.A0(kotlin.collections.r.N0(getData().a(), 7), kotlin.collections.r.O0(getData().a(), 1)));
        RoomTrack.INSTANCE.reportNationMoreCloseClick();
    L8:
        this.g.notifyDataSetChanged();
        return true;
    L7:
        this.h = true;
        this.f.addAll(getData().a());
        RoomTrack.INSTANCE.reportNationMoreOpenClick();
        goto L8
    L10:
        return false;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.channel.module.recommend.base.bean.l0) r1);
    }

    public void w(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.l0 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.f.clear();
        if (r4.a().size() > 8) goto L7;
    L4:
        List<Object> r0 = this.f;
        List<com.yy.hiyo.channel.module.recommend.base.bean.k0> r5 = r4.a();
    L5:
        r0.addAll(r5);
        this.g.notifyDataSetChanged();
        return;
    L7:
        if (this.h == true) goto L4;
        r0 = this.f;
        r5 = kotlin.collections.r.A0(kotlin.collections.r.N0(r4.a(), 7), kotlin.collections.r.O0(r4.a(), 1));
        goto L5
    }
}
