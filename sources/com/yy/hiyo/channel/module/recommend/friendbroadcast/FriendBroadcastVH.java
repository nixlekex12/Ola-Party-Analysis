package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.module.recommend.databinding.s0;
import com.yy.hiyo.channel.module.recommend.v6.widget.ScrollControlLinearLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FriendBroadcastVH extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.j> {

    @NotNull
    public static final a n = null;

    @NotNull
    private final s0 d;

    @NotNull
    private final List<PublishedItem> f;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.friendbroadcast.a g;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a h;

    @NotNull
    private final ScrollControlLinearLayoutManager i;
    private int j;
    private boolean k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.friendbroadcast.FriendBroadcastVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1435a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.j, FriendBroadcastVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1435a(com.yy.appbase.common.event.c r1) {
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
            protected FriendBroadcastVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                s0 r8 = s0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …                        )");
                FriendBroadcastVH r9 = new FriendBroadcastVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = s0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.j, FriendBroadcastVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1435a(r2);
        }
    }

    static {
        n = new a(null);
    }

    public FriendBroadcastVH(@NotNull s0 r5) {
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r5;
        ArrayList r1 = new ArrayList();
        this.f = r1;
        com.yy.hiyo.channel.module.recommend.friendbroadcast.a r2 = new com.yy.hiyo.channel.module.recommend.friendbroadcast.a(u(), r1);
        this.g = r2;
        this.h = new com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a();
        Context r3 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.context");
        ScrollControlLinearLayoutManager r4 = new ScrollControlLinearLayoutManager(r3);
        this.i = r4;
        this.j = 3;
        r5.c.setAdapter(r2);
        r5.c.setLayoutManager(r4);
        r5.b.setOnClickListener(new d0(this));
        r5.d.setOnClickListener(new e0(this));
        this.l = kotlin.k.b(new FriendBroadcastVH$refreshRunnable$2(this));
        this.m = kotlin.k.b(new FriendBroadcastVH$scrollRunnable$2(this));
    }

    public static final /* synthetic */ void A(FriendBroadcastVH r0, List r1, List r2) {
        r0.K(r1, r2);
    }

    public static final /* synthetic */ boolean B(FriendBroadcastVH r0) {
        return r0.k;
    }

    public static final /* synthetic */ ScrollControlLinearLayoutManager C(FriendBroadcastVH r0) {
        return r0.i;
    }

    public static final /* synthetic */ List D(FriendBroadcastVH r0) {
        return r0.f;
    }

    public static final /* synthetic */ int E(FriendBroadcastVH r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.friendbroadcast.data.a F(FriendBroadcastVH r0) {
        return r0.h;
    }

    public static final /* synthetic */ Runnable G(FriendBroadcastVH r0) {
        return r0.N();
    }

    public static final /* synthetic */ void H(FriendBroadcastVH r0, List r1) {
        r0.O(r1);
    }

    public static final /* synthetic */ void I(FriendBroadcastVH r0) {
        r0.P();
    }

    public static final /* synthetic */ void J(FriendBroadcastVH r0, int r1) {
        r0.j = r1;
    }

    private final void K(List<PublishedItem> r4, List<PublishedItem> r5) {
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        PublishedItem r0 = (PublishedItem) r6.next();
        if (r5.contains(r0) == false) goto L7;
        com.yy.base.logger.m.l("FriendBroadcastVH", "contains uid = " + r0.publish_id, new Object[0]);
        goto L4
    L7:
        r5.add(r0);
        goto L4
    }

    private final Runnable M() {
        return (Runnable) this.l.getValue();
    }

    private final Runnable N() {
        return (Runnable) this.m.getValue();
    }

    private final void O(List<PublishedItem> r3) {
        this.f.clear();
        this.f.addAll(r3);
        this.g.notifyDataSetChanged();
        if (this.f.size() <= 3) goto L5;
        this.k = true;
        this.j = 3;
        this.d.c.scrollToPosition(0);
        return;
    L5:
        this.k = false;
        this.j = Integer.MAX_VALUE;
        com.yy.base.taskexecutor.u.Y(N());
    }

    private final void P() {
        com.yy.base.taskexecutor.u.Z(M());
        if (isViewHide() == true) goto L6;
        com.yy.base.taskexecutor.u.r(M(), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        return;
    }

    public static /* synthetic */ void w(FriendBroadcastVH r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(FriendBroadcastVH r0, View r1) {
        z(r0, r1);
    }

    private static final void y(FriendBroadcastVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.j r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    private static final void z(FriendBroadcastVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.j r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.channel.module.recommend.v2.common.r(r5), null, 2, null);
        return;
    }

    @NotNull
    public final s0 L() {
        return this.d;
    }

    public void Q(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.j r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.d.d.setText(r3.d());
        O(r3.q());
    }

    @Override // com.yy.appbase.common.vh.BaseVH, com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r3, @Nullable Map<String, ? extends Object> r4) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if ((r3 instanceof com.yy.hiyo.channel.module.recommend.v2.common.o) == false) goto L9;
        com.yy.appbase.common.event.b r5 = t();
        if (r5 == null) goto L11;
        ((com.yy.hiyo.channel.module.recommend.v2.common.o) r3).d(getData());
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
        c0.b(c0.a, "reco_page_tracing_broadcast_show", null, 2, null);
        com.yy.base.taskexecutor.u.X(N(), 5000);
        P();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.base.taskexecutor.u.Y(N());
        com.yy.base.taskexecutor.u.Z(M());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        Q((com.yy.hiyo.channel.module.recommend.base.bean.j) r1);
    }
}
