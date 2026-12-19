package com.yy.hiyo.channel.module.recommend.v4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.channel.module.recommend.databinding.b2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelMoreListPage extends CommonStatusLayout implements com.yy.appbase.common.event.b {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.q a;

    @NotNull
    private final b2 b;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.d> c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final kotlin.j f;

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

    public ChannelMoreListPage(@NotNull Context r4, @NotNull com.yy.hiyo.channel.module.recommend.base.q r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callBack");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        b2 r7 = b2.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ListPageBinding::inflate)");
        this.b = r7;
        ArrayList r8 = new ArrayList();
        this.c = r8;
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(r8);
        this.d = r0;
        this.f = kotlin.k.b(new ChannelMoreListPage$thisEventHandlerProvider$2(this));
        mc();
        r0.w(com.yy.appbase.recommend.bean.d.class, com.yy.hiyo.channel.base.viewholder.e.g.a(getThisEventHandlerProvider()));
        r7.c.setAdapter(r0);
        r7.d.R(new n(this));
        ChannelCreatorControllerEnter.a.f();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = b2.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(View r0) {
        qc(r0);
    }

    private final ChannelMoreListPage$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (ChannelMoreListPage$thisEventHandlerProvider$2.a) this.f.getValue();
    }

    public static /* synthetic */ void hc(ChannelMoreListPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void jc(ChannelMoreListPage r0, View r1) {
        pc(r0, r1);
    }

    private static final void lc(ChannelMoreListPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.h();
    }

    private final void mc() {
        this.b.f.setNavigationOnClickListener(new o(this));
        this.b.b.setOnClickListener(new p());
    }

    private static final void pc(ChannelMoreListPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void qc(View r3) {
        com.yy.hiyo.channel.base.bean.create.a r4 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.f);
        r4.t = 1;
        Intrinsics.checkNotNullExpressionValue(r4, "params");
        ChannelCreatorControllerEnter.e(r4, false, 2, null);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r5, @Nullable Map<String, ? extends Object> r6) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if ((r5 instanceof com.yy.appbase.recommend.common.c) == false) goto L14;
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
        this.a.P1(((com.yy.appbase.recommend.common.c) r5).a(), r2);
        return;
    L7:
        if (r6.containsKey("enter_channel_and_join") != true) goto L9;
    }

    public final void onShown() {
        this.a.u0();
    }

    public final void setData(@NotNull List<? extends com.yy.appbase.recommend.bean.d> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        if (r2.isEmpty() == false) goto L5;
        showNoData();
        return;
    L5:
        this.c.clear();
        this.c.addAll(r2);
        this.d.notifyDataSetChanged();
    }

    public final void uc(@NotNull List<? extends com.yy.appbase.recommend.bean.d> r3) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        if ((!r3.isEmpty()) == false) goto L5;
        this.c.addAll(r3);
        this.d.notifyItemInserted(this.c.size() - r3.size());
        this.b.d.r();
        return;
    L5:
        this.b.d.v();
    }

    public final void wc(@Nullable String r6, boolean r7) {
        if (r6 == null) goto L13;
        int r1 = 0;
        Iterator<T> r0 = this.c.iterator();
    L5:
        if (r0.hasNext() == false) goto L17;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        kotlin.collections.r.v();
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

    public final void xc() {
        Iterator<T> r0 = this.c.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L15;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if (((com.yy.appbase.recommend.bean.d) r3).getTagId().length() <= 0) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L14;
        this.d.notifyItemChanged(r2, "updateTagInfo");
    L14:
        r2 = r4;
        goto L4
    L11:
        r5 = false;
        goto L12
    }
}
