package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class FriendBroadcastListMoreWindow extends LifecycleWindow {

    @NotNull
    public static final a k = null;

    @NotNull
    private final h0 c;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.e d;

    @NotNull
    private final List<PublishedItem> f;

    @Nullable
    private ObjectAnimator g;

    @NotNull
    private String h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final me.drakeet.multitype.f j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ FriendBroadcastListMoreWindow a;

        b(FriendBroadcastListMoreWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYLinearLayout r3 = FriendBroadcastListMoreWindow.Oc(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.llTipNewPublish");
            com.yy.weight.extensions.k.E(r3);
        }
    }

    static {
        k = new a(null);
    }

    public FriendBroadcastListMoreWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull Bundle r7, @NotNull h0 r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "bundle");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6, r8, "FriendBroadListMoreWindow");
        this.c = r8;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.channel.module.recommend.databinding.e r11 = com.yy.hiyo.channel.module.recommend.databinding.e.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r11;
        ArrayList r12 = new ArrayList();
        this.f = r12;
        this.i = kotlin.k.b(new FriendBroadcastListMoreWindow$thisEventHandlerProvider$2(this));
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(r12);
        this.j = r0;
        setEnableSwipeGesture(true);
        String r13 = r7.getString("source", "");
        Intrinsics.checkNotNullExpressionValue(r13, "bundle.getString(LinkKeyDef.SOURCE, \"\")");
        this.h = r13;
        r11.h.setBackgroundColor(x0.b(R.color.white));
        r11.h.setPadding(0, w0.d(12.0f), 0, w0.d(12.0f));
        r11.g.T(new w(this));
        r11.g.R(new x(this));
        r11.i.setLayoutManager(new LinearLayoutManager(getContext()));
        r0.w(PublishedItem.class, g.f.a(getThisEventHandlerProvider()));
        r11.i.setAdapter(r0);
        r11.b.setOnClickListener(new y());
        r11.j.setText(x0.k(R.string.dating_broadcast_title));
        YYTextView r14 = r11.k;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvTipNewPublish");
        com.yy.weight.extensions.k.Q(r14);
        r11.h.setRequestCallback(new z(this));
        r11.h.setNoDataCallback(new a0(this));
        r11.k.setOnClickListener(new b0(this));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r15 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        if (r9 == null) goto L13;
        boolean r1 = true;
    L14:
        r11 = com.yy.hiyo.channel.module.recommend.databinding.e.c(r15, r9, r1);
        goto L15
    L13:
        r1 = false;
        goto L14
    }

    public static /* synthetic */ void Ac(FriendBroadcastListMoreWindow r0) {
        Mc(r0);
    }

    public static /* synthetic */ void Bc(FriendBroadcastListMoreWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void Cc(FriendBroadcastListMoreWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void Ec(FriendBroadcastListMoreWindow r0, int r1) {
        Kc(r0, r1);
    }

    private static final void Fc(FriendBroadcastListMoreWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Ic(FriendBroadcastListMoreWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private static final void Jc(View r1) {
        com.yy.framework.core.v.r().a(com.yy.appbase.a.l.b);
    }

    private static final void Kc(FriendBroadcastListMoreWindow r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.i();
        r0.d.h.showLoading();
    }

    private static final void Mc(FriendBroadcastListMoreWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
        r1.d.h.showLoading();
    }

    private static final void Nc(FriendBroadcastListMoreWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        c0.a.a("new_broadcast_click", r2.h);
        r2.i();
        r2.d.h.showLoading();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.databinding.e Oc(FriendBroadcastListMoreWindow r0) {
        return r0.d;
    }

    private final void Uc() {
        YYLinearLayout r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.llTipNewPublish");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L11;
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.d.c, "rotation", new float[]{0.0f, 360.0f});
        this.g = r2;
        if (r2 == null) goto L12;
        r2.setDuration(500);
        r2.setInterpolator(new LinearInterpolator());
        r2.addListener(new b(this));
        r2.start();
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void Vc() {
        ObjectAnimator r0 = this.g;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        r0.end();
    L6:
        this.g = null;
        return;
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.i.getValue();
    }

    private final void i() {
        Uc();
        this.c.i();
    }

    public static /* synthetic */ void wc(FriendBroadcastListMoreWindow r0, View r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void xc(View r0) {
        Jc(r0);
    }

    public final void Sc() {
        this.d.g.r();
    }

    public final void Tc() {
        this.d.g.w();
    }

    public final void Yc(@NotNull com.yy.appbase.common.k<PublishedItem> r4) {
        Intrinsics.checkNotNullParameter(r4, "pageData");
        if ((r4 instanceof com.yy.appbase.common.j) == false) goto L8;
        this.f.clear();
        this.f.addAll(r4.a());
        this.j.notifyDataSetChanged();
        if (this.f.isEmpty() == false) goto L11;
        this.d.h.showNoData();
        return;
    L11:
        return;
    L8:
        if ((r4 instanceof com.yy.appbase.common.a) == false) goto L13;
        int r0 = this.f.size();
        this.f.addAll(r4.a());
        this.j.notifyItemRangeInserted(r0, r4.a().size());
        return;
    }

    public final void ad(int r5) {
        YYLinearLayout r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.llTipNewPublish");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L9;
        YYLinearLayout r2 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.llTipNewPublish");
        com.yy.weight.extensions.k.Y(r2);
        this.d.k.setText(x0.l(R.string.tips_find_friend_new_publish, new Object[]{Integer.valueOf(r5)}));
        c0.b(c0.a, "new_broadcast_show", null, 2, null);
        return;
    L9:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @NotNull
    public final h0 getCallback() {
        return this.c;
    }

    public final void h() {
        this.c.h();
    }

    public final void hideAllStatus() {
        this.d.h.hideAllStatus();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        i();
        this.d.h.showLoading();
        c0.a.a("tracing_broadcast_show", this.h);
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        getMvpContext().onDestroy();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        Vc();
    }

    public final void setHasMore(boolean r2) {
        this.d.g.K(r2);
        this.d.g.Q(!r2);
    }
}
