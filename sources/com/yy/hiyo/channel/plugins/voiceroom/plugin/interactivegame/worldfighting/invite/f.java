package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite;

import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.RoomState;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends l {

    @NotNull
    private final com.yy.hiyo.channel.plugins.game.databinding.f a;

    public static final class a implements com.yy.appbase.widget.d.b {
        final /* synthetic */ f a;
        final /* synthetic */ Function0<Unit> b;

        a(f r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.widget.d.b
        public void a() {
            m.l("ReceiveInvitePanel", "倒计时结束", new Object[0]);
            this.a.b0();
            this.b.invoke();
        }

        @Override // com.yy.appbase.widget.d.b
        public void b(int r4) {
            f.Z(this.a).b.setText(x0.k(R.string.accept) + '(' + r4 + "s)");
        }
    }

    @SourceDebugExtension
    public static final class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ com.yy.appbase.widget.d b;

        public b(View r1, com.yy.appbase.widget.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a.removeOnAttachStateChangeListener(this);
            this.b.a();
        }
    }

    public f(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.game.databinding.f r7 = com.yy.hiyo.channel.plugins.game.databinding.f.c(r2, this, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, fal…itePanelBinding::inflate)");
        this.a = r7;
        dimBackground(true);
        setCanHideOutside(false);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        r7.f.setOnClickListener(new d());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.game.databinding.f.c(r8, this, false);
        goto L7
    }

    public static /* synthetic */ void U(f r0, com.yy.appbase.widget.d r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void V(f r0, Function0 r1, View r2) {
        d0(r0, r1, r2);
    }

    public static /* synthetic */ void W(View r0) {
        Y(r0);
    }

    public static /* synthetic */ void X(f r0, Function0 r1, View r2) {
        f0(r0, r1, r2);
    }

    private static final void Y(View r0) {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.game.databinding.f Z(f r0) {
        return r0.a;
    }

    private static final void d0(f r0, Function0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$onAccept");
        r0.b0();
        r1.invoke();
    }

    private static final void f0(f r0, Function0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$onReject");
        r0.b0();
        r1.invoke();
    }

    private final void g0(int r2, Function0<Unit> r3) {
        if (r2 > 0) goto L4;
        return;
    L4:
        final com.yy.appbase.widget.d r0 = new com.yy.appbase.widget.d(r2);
        r0.d(new a(this, r3));
        r0.e();
        post(new e(this, r0));
    }

    private static final void h0(f r1, com.yy.appbase.widget.d r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$task");
        if (ViewCompat.a0(r1) == true) goto L5;
        r2.a();
        return;
    L5:
        r1.addOnAttachStateChangeListener(new b(r1, r2));
    }

    private final void setData(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite.a r7) {
        m.l("ReceiveInvitePanel", "setData: " + r7, new Object[0]);
        CircleImageView r0 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarMe");
        k.q(r0, r7.d(), 70, 70);
        CircleImageView r1 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.avatarInviter");
        k.q(r1, r7.b(), 70, 70);
        this.a.j.setText(r7.c());
        YYTextView r2 = this.a.i;
        IChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.k(R.string.invites_you_to_join_game)).d();
        String r8 = r7.a();
        TextAppearanceSpan r4 = com.yy.weight.span.f.d().c(-16126).e(18).b();
        Intrinsics.checkNotNullExpressionValue(r4, "of().color(0xffFFC102.toInt()).size(18).build()");
        r2.setText(r3.w(r8, new Object[]{r4}).l());
    }

    public final void b0() {
        AbstractWindow r0 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        r1.getPanelLayer().jc(this, true);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void c0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite.a r5, @NotNull final Function0<Unit> r6, @NotNull final Function0<Unit> r7, @NotNull Function0<Unit> r8) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r6, "onAccept");
        Intrinsics.checkNotNullParameter(r7, "onReject");
        Intrinsics.checkNotNullParameter(r8, "onTimeOut");
        AbstractWindow r0 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        e0 r2 = r1.getPanelLayer();
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(12);
        setContent(this.a.b(), r3);
        setData(r5);
        this.a.b.setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite.b(this, r6));
        this.a.g.setOnClickListener(new c(this, r7));
        Integer r9 = r5.e().invite_seconds;
        Intrinsics.checkNotNullExpressionValue(r9, "data.notify.invite_seconds");
        g0(r9.intValue(), r8);
        r2.Ac(this, true);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_WorldFightingStateChange, thread = 1)
    public final void onGameStateChanged(@NotNull com.yy.base.event.core.d r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        RoomState r5 = (RoomState) r4.b();
        m.l("ReceiveInvitePanel", "onGameStateChanged state: " + r5, new Object[0]);
        if (r5 != RoomState.Ready) goto L5;
    L6:
        b0();
        return;
    L5:
        if (r5 == RoomState.Playing) goto L6;
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        com.yy.base.event.fw.b.c(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        com.yy.base.event.fw.b.b(this);
    }
}
