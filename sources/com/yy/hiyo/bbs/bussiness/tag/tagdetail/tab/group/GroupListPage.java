package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group;

import android.content.Context;
import android.view.LayoutInflater;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.databinding.v0;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GroupListPage extends CommonStatusLayout implements com.yy.appbase.common.event.b, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b {

    @NotNull
    public static final a g = null;

    @Nullable
    private g a;

    @NotNull
    private final v0 b;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.d> c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public GroupListPage(@NotNull Context r4, @Nullable g r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        v0 r7 = v0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…roupListBinding::inflate)");
        this.b = r7;
        ArrayList r8 = new ArrayList();
        this.c = r8;
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(r8);
        this.d = r0;
        this.f = k.b(new GroupListPage$thisEventHandlerProvider$2(this));
        r0.w(com.yy.appbase.recommend.bean.d.class, com.yy.hiyo.channel.base.viewholder.e.g.a(getThisEventHandlerProvider()));
        r7.b.setAdapter(r0);
        r7.c.R(new b(this));
        ChannelCreatorControllerEnter.a.f();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = v0.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(GroupListPage r0, i r1) {
        hc(r0, r1);
    }

    private final GroupListPage$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (GroupListPage$thisEventHandlerProvider$2.a) this.f.getValue();
    }

    private static final void hc(GroupListPage r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        g r3 = r1.a;
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b
    public void Ra() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b
    public void Sb() {
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(@NotNull List<? extends e0> r3) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        if ((!r3.isEmpty()) == false) goto L5;
        this.c.addAll(com.yy.hiyo.bbs.bussiness.tag.tagdetail.k.a.e(r3));
        this.d.notifyItemInserted(this.c.size() - r3.size());
        this.b.c.r();
        return;
    L5:
        this.b.c.v();
        m.l("GroupListPage", "loadMore finishLoadMoreWithNoMoreData", new Object[0]);
    }

    public final void lc(@Nullable String r6, boolean r7) {
        if (r6 == null) goto L13;
        int r1 = 0;
        Iterator<T> r0 = this.c.iterator();
    L5:
        if (r0.hasNext() == false) goto L17;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        r.v();
    L9:
        com.yy.appbase.recommend.bean.d r4 = (com.yy.appbase.recommend.bean.d) r2;
        if (Intrinsics.c(r4.getId(), r6) == false) goto L12;
        r4.setJoined(r7);
        this.d.notifyItemChanged(r1);
    L12:
        r1 = r3;
        goto L5
    L17:
        return;
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if ((r5 instanceof com.yy.appbase.recommend.common.c) == false) goto L16;
        boolean r0 = true;
        boolean r2 = false;
        if (r6 != null) goto L7;
    L9:
        r0 = false;
    L10:
        if (r0 == false) goto L12;
        Object r7 = r6.get("enter_channel_and_join");
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Boolean");
        r2 = ((Boolean) r7).booleanValue();
    L12:
        g r8 = this.a;
        if (r8 == null) goto L17;
        r8.P1(((com.yy.appbase.recommend.common.c) r5).a(), r2);
        return;
    L17:
        return;
    L7:
        if (r6.containsKey("enter_channel_and_join") != true) goto L9;
    }

    public final void onShown() {
        g r0 = this.a;
        if (r0 == null) goto L6;
        r0.u0();
        return;
    }

    public final void setData(@NotNull List<? extends e0> r3) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        if (r3.isEmpty() == false) goto L5;
        showNoData();
        return;
    L5:
        this.c.clear();
        this.c.addAll(com.yy.hiyo.bbs.bussiness.tag.tagdetail.k.a.e(r3));
        this.d.notifyDataSetChanged();
    }
}
