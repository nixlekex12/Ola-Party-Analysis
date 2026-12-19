package com.yy.hiyo.channel.module.recommend.v4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DiscoveryChannelTabPage extends YYLinearLayout implements com.yy.hiyo.channel.module.recommend.base.widget.c {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.c a;

    @NotNull
    private final DiscoveryChannelTabContext b;

    @NotNull
    private final DiscoveryChannelParams c;

    @Nullable
    private androidx.lifecycle.m d;

    public static final class DiscoveryChannelTabContext extends PageMvpContext {
        public DiscoveryChannelTabContext(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            super(r3, null, 2, null);
        }
    }

    public DiscoveryChannelTabPage(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r1 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.module.recommend.databinding.c r0 = com.yy.hiyo.channel.module.recommend.databinding.c.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Cha…yTabPageBinding::inflate)");
        this.a = r0;
        this.b = new DiscoveryChannelTabContext(r5);
        this.c = new DiscoveryChannelParams(DiscoveryChannelParams.From.IM_TAB);
        setOrientation(1);
        r0.b.J3(new int[]{R.drawable.main_btn_search, R.drawable.icon_main_create_channel}, new w(this));
        r0.b.w3();
        TextView r6 = r0.b.getLeftTextView();
        Intrinsics.checkNotNullExpressionValue(r6, "binding.toolBar.getLeftTextView()");
        r6.setTextSize(2, 24.0f);
        ViewGroup.LayoutParams r3 = r6.getLayoutParams();
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L10;
        ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) r3;
        r4.setMarginStart(com.scwang.smartrefresh.layout.util.b.b(5.0f));
        r4.leftMargin = com.scwang.smartrefresh.layout.util.b.b(5.0f);
        r4.bottomMargin = 0;
        r4.topMargin = 0;
        r6.setLayoutParams(r3);
    L10:
        com.yy.appbase.service.c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L17;
        com.yy.hiyo.channel.module.recommend.base.n r8 = (com.yy.hiyo.channel.module.recommend.base.n) r7.U(com.yy.hiyo.channel.module.recommend.base.n.class);
        if (r8 == null) goto L17;
        LiveData<com.yy.hiyo.channel.module.recommend.base.widget.a> r9 = r8.db();
        if (r9 == null) goto L17;
        com.yy.hiyo.channel.module.recommend.base.widget.a r10 = r9.f();
    L18:
        C(r10);
        return;
    L17:
        r10 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r11 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r0 = com.yy.hiyo.channel.module.recommend.databinding.c.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void A(DiscoveryChannelTabPage r0, View r1) {
        B(r0, r1);
    }

    private static final void B(DiscoveryChannelTabPage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Object r5 = r4.getTag();
        if (Intrinsics.c(r5, 0) == false) goto L6;
        com.yy.framework.core.v.r().a(com.yy.hiyo.channel.b.i);
        return;
    L6:
        if (Intrinsics.c(r5, 1) == false) goto L10;
        com.yy.hiyo.channel.base.bean.create.a r6 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.k);
        r6.t = 10;
        r6.f927J = "3";
        Intrinsics.checkNotNullExpressionValue(r6, "params");
        ChannelCreatorControllerEnter.e(r6, false, 2, null);
        RoomTrack.INSTANCE.createGroupClick(String.valueOf(r3.c.a().getIndex()));
        return;
    }

    private final void C(com.yy.hiyo.channel.module.recommend.base.widget.a r6) {
        if (r6 == null) goto L7;
        List<com.yy.appbase.recommend.bean.c> r1 = r6.a();
        if (r1 == null) goto L7;
        int r2 = r1.size();
    L9:
        if (r2 > 3) goto L11;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        final DiscoveryChannelWindowPage r7 = new DiscoveryChannelWindowPage(r3);
        addView(r7, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        final b0 r0 = new b0();
        r0.Ze().j(this.b.G2(), new x(r7));
        r7.setRequestCallback(new y(r0));
        r0.Ye().j(this.b.G2(), new z(r7, this));
        r0.Xe().j(this.b.G2(), new a0(r7));
        this.d = r7;
        return;
    L11:
        RecommendChannelPage r4 = new RecommendChannelPage(this.b);
        addView(r4, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        r4.C(r6);
        this.b.getLifecycle().a(r4);
        this.d = r4;
        return;
    L7:
        r2 = 0;
        goto L9
    }

    private static final void D(DiscoveryChannelWindowPage r1, DiscoveryChannelWindow.State r2) {
        Intrinsics.checkNotNullParameter(r1, "$discoveryChannelTabPage");
        r1.Bc(r2);
    }

    private static final void E(b0 r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "$vm");
        if (r2 != 1) goto L6;
        r1.bf();
        return;
    }

    private static final void F(DiscoveryChannelWindowPage r1, DiscoveryChannelTabPage r2, List r3) {
        Intrinsics.checkNotNullParameter(r1, "$discoveryChannelTabPage");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "groupChatTabs");
        r1.Ac(r3, r2.b, r2.c);
    }

    private static final void H(DiscoveryChannelWindowPage r1, com.yy.appbase.recommend.bean.b r2) {
        Intrinsics.checkNotNullParameter(r1, "$discoveryChannelTabPage");
        r1.wc(r2);
    }

    public static /* synthetic */ void r(DiscoveryChannelWindowPage r0, DiscoveryChannelTabPage r1, List r2) {
        F(r0, r1, r2);
    }

    public static /* synthetic */ void s(b0 r0, int r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void u(DiscoveryChannelWindowPage r0, com.yy.appbase.recommend.bean.b r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void z(DiscoveryChannelWindowPage r0, DiscoveryChannelWindow.State r1) {
        D(r0, r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.c
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.c
    public void onDestroy() {
        this.b.E0(Lifecycle.Event.ON_DESTROY);
        androidx.lifecycle.m r0 = this.d;
        if (r0 == null) goto L6;
        this.b.getLifecycle().c(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.c
    public void onHide() {
        this.b.E0(Lifecycle.Event.ON_PAUSE);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.widget.c
    public void onShow() {
        this.b.E0(Lifecycle.Event.ON_RESUME);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_show").p("discoverd_group_source", String.valueOf(DiscoveryChannelParams.From.IM_TAB.getIndex())));
    }
}
