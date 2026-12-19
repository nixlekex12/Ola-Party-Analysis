package com.yy.hiyo.search.ui.page;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.search.ui.viewholder.NewChannelSearchListVH;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RecommendChannelView extends YYConstraintLayout {

    @NotNull
    private final List<com.yy.appbase.recommend.bean.d> d;

    @NotNull
    private final f f;

    @NotNull
    private final j g;

    @NotNull
    private final com.yy.hiyo.search.databinding.d h;

    public RecommendChannelView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        ArrayList r5 = new ArrayList();
        this.d = r5;
        this.f = new f(r5);
        this.g = k.b(new RecommendChannelView$mBinder$2(this));
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.search.databinding.d r7 = com.yy.hiyo.search.databinding.d.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…cChannelBinding::inflate)");
        this.h = r7;
        this.f.w(com.yy.appbase.recommend.bean.d.class, NewChannelSearchListVH.j.a());
        r7.c.setAdapter(this.f);
        r7.b.setOnClickListener(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.search.databinding.d.b(r8, this);
        goto L7
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.g.getValue();
    }

    public static /* synthetic */ void r3(RecommendChannelView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(RecommendChannelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t3();
    }

    private final void t3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.g;
        r0.obj = new DiscoveryChannelParams(DiscoveryChannelParams.From.CHANNEL_SEARCH);
        v.r().v(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMBinder().d(((com.yy.hiyo.search.base.a) ServiceManagerProxy.getService(com.yy.hiyo.search.base.a.class)).a());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMBinder().a();
    }

    public final void setData(@NotNull List<? extends com.yy.appbase.recommend.bean.d> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        this.d.clear();
        this.d.addAll(r2);
        this.f.notifyDataSetChanged();
    }

    public final void u3(int r2, boolean r3) {
        if (this.d.size() <= r2) goto L6;
        this.d.get(r2).setJoined(r3);
        this.f.notifyItemChanged(r2);
        return;
    }
}
