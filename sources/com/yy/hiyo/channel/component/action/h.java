package com.yy.hiyo.channel.component.action;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.ActionItemData;
import com.yy.hiyo.channel.databinding.z4;
import com.yy.hiyo.wallet.base.revenue.ad.Motion3dExpandData;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h extends l {

    @NotNull
    private final c a;

    @Nullable
    private DefaultWindow b;

    @NotNull
    private me.drakeet.multitype.f c;

    @Nullable
    private com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> d;

    @NotNull
    private final z4 f;

    @Nullable
    private com.yy.base.taskexecutor.i g;

    @Nullable
    private List<ActionItemData> h;

    public static final class a extends GridLayoutManager.b {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            List r0 = h.X(this.a);
            if (r0 == null) goto L5;
            int r1 = r0.size();
        L6:
            if (r2 != r1) goto L9;
            return 4;
        L9:
            return 1;
        L5:
            r1 = -1;
            goto L6
        }
    }

    public h(@Nullable Context r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        super(r4);
        this.a = r5;
        this.c = new me.drakeet.multitype.f();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        z4 r7 = z4.c(r1, this, false);     // Catch: Exception -> L5
    L7:
        this.f = r7;
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(12);
        setContent(r7.b(), r8);
        r7.g.setOnClickListener(new g(this));
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = z4.c(r9, this, false);
        goto L7
    }

    public static /* synthetic */ void U(h r0) {
        c0(r0);
    }

    public static /* synthetic */ void V(h r0, View r1) {
        W(r0, r1);
    }

    private static final void W(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.loadAd();
    }

    public static final /* synthetic */ List X(h r0) {
        return r0.h;
    }

    private final void Y() {
        YYView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bgBtn");
        k.E(r0);
        YYView r1 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.adBtnShadow");
        k.E(r1);
        YYImageView r2 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.adImage");
        k.E(r2);
        YYTextView r3 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.okBtn");
        k.E(r3);
        YYImageView r4 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.adLabelImg");
        k.E(r4);
    }

    private final void Z() {
        YYView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bgBtn");
        k.Y(r0);
        YYView r1 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.adBtnShadow");
        k.Y(r1);
        YYImageView r2 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.adImage");
        k.Y(r2);
        YYTextView r3 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.okBtn");
        k.Y(r3);
        YYImageView r4 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.adLabelImg");
        k.Y(r4);
    }

    private static final void c0(h r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f0();
    }

    private final void f0() {
        int r0 = (int) ((SystemClock.elapsedRealtime() - ((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).getData().getUpdateTimeMillis()) * 0.001d);
        List<ActionItemData> r1 = this.h;
        if (r1 == null) goto L17;
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L25;
        ActionItemData r3 = (ActionItemData) r2.next();
        Motion3dExpandData r4 = r3.getMotionAdExpand();
        if (r4 == null) goto L10;
        long r6 = r4.getCountTimeSecond();
    L12:
        if (r6 <= 0) goto L6;
        long r5 = Math.max(r6 - ((long) r0), 0);
        Motion3dExpandData r7 = r3.getMotionAdExpand();
        if (r7 == null) goto L6;
        r7.setCountDownSec(r5);
        goto L6
    L10:
        r6 = 0;
        goto L12
    L25:
        return;
    }

    public final void b0(@NotNull DefaultWindow r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.b = r2;
        this.d = r3;
        r2.getPanelLayer().xc(this, true);
        if (this.g != null) goto L9;
        com.yy.base.taskexecutor.i r4 = u.j(new f(this), 1000, true);
        this.g = r4;
        if (r4 == null) goto L7;
        r4.start();
    L7:
        f0();
        return;
    }

    public final void d0(@Nullable ActionItemData r2) {
        if (this.a.m1(r2) == false) goto L5;
        Z();
        return;
    L5:
        Y();
    }

    @NotNull
    public final c getListener() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void initView() {
        this.c.w(ActionItemData.class, b.m.a(this.a));
        this.c.w(com.yy.hiyo.channel.base.bean.b.class, e.f.a(this.a));
        this.f.b.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        YYRecyclerView r0 = this.f.b;
        if (r0 == null) goto L5;
        RecyclerView.m r1 = r0.getLayoutManager();
    L6:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r1).t(new a(this));
        this.f.b.setAdapter(this.c);
        Y();
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        m.l("VirtualGameActionPanel", "onHidden", new Object[0]);
        this.a.s4();
        com.yy.base.taskexecutor.i r0 = this.g;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.g = null;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        com.yy.hiyo.channel.cbase.channelhiido.a.a.i4();
    }

    public final void setListData(@NotNull List<ActionItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.h = r2;
        ArrayList r0 = new ArrayList();
        r0.addAll(r2);
        r0.add(new com.yy.hiyo.channel.base.bean.b());
        this.c.y(r0);
        this.c.notifyDataSetChanged();
        d0(this.a.Ec());
    }
}
