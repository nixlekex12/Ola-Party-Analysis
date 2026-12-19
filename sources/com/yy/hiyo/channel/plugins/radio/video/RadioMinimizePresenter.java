package com.yy.hiyo.channel.plugins.radio.video;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.module.mini.MiniView;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter;
import com.yy.hiyo.channel.v2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioMinimizePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {

    @NotNull
    public static final a i = null;
    private boolean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public RadioMinimizePresenter() {
    }

    private final RadioPage jf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        return (RadioPage) r0;
    }

    private final boolean kf() {
        Object r0 = v.r().i(com.yy.hiyo.channel.b.t);
        if ((r0 instanceof Boolean) == false) goto L5;
        Boolean r1 = (Boolean) r0;
    L7:
        return Intrinsics.c(r1, Boolean.TRUE);
    L5:
        r1 = null;
        goto L7
    }

    private final void lf() {
        boolean r0 = getChannel().R2().yf().isVideoMode();
        if (this.h == false) goto L65;
        com.yy.base.logger.m.l("RadioMinimizePresenter", "recoverFromMinimizing", new Object[0]);
        Object r2 = bf();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.live.IRadioPlayView");
        ViewGroup r3 = ((com.yy.hiyo.channel.cbase.module.radio.live.a) r2).Q();
        if (r3 == null) goto L49;
        if (Intrinsics.c(r3.getParent(), jf().e1()) == true) goto L49;
        ViewParent r4 = r3.getParent();
        MiniView r6 = null;
        if ((r4 instanceof ViewGroup) == false) goto L11;
        ViewGroup r5 = (ViewGroup) r4;
    L13:
        if (r3.getParent() != null) goto L15;
    L23:
        if (r5 != null) goto L63;
    L29:
        MiniView r7 = null;
    L31:
        if ((r7 instanceof MiniView) == false) goto L34;
        r6 = r7;
    L34:
        if (r6 != null) goto L36;
    L38:
        boolean r8 = false;
    L39:
        if (r8 == true) goto L45;
        if (r6 == null) goto L45;
        r6.setVisibility(8);     // Catch: Exception -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
    L45:
        ViewGroup.LayoutParams r9 = new ViewGroup.LayoutParams(-1, -1);
        YYLinearLayout r10 = jf().e1();
        if (r10 == null) goto L49;
        r10.addView(r3, r9);
        goto L49
    L36:
        if (r6.getVisibility() != 8) goto L38;
        r8 = true;
        goto L39
    L63:
        View r11 = r5.getRootView();     // Catch: Exception -> L27
        if (r11 == null) goto L29;
        r7 = (MiniView) r11.findViewWithTag("FTVoice RoomMiniView");     // Catch: Exception -> L27
        goto L31
    L15:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L23;
        ViewParent r12 = r3.getParent();     // Catch: Exception -> L18
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r12).removeView(r3);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L23;
        throw e;
    L11:
        r5 = null;
    L49:
        if (((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).pf() == false) goto L51;
    L52:
        Object r13 = bf();
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.live.IRadioPlayView");
        com.yy.weight.extensions.k.Y(((com.yy.hiyo.channel.cbase.module.radio.live.a) r13).s());
    L54:
        if (getChannel().t().baseInfo.isLoopMicRoom() == true) goto L56;
    L58:
        jf().N0(r0);
    L59:
        this.h = false;
        return;
    L56:
        if (getChannel().T2().T9() == true) goto L58;
        jf().N0(false);
        goto L59
    L51:
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).ng() == false) goto L54;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L6;
        lf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        z.i().p(v2.c, this);
        z.i().p(a0.Q, this);
        if (kf() == true) goto L5;
        return;
    L5:
        if (getChannel().R2().yf().isVideoMode() == false) goto L9;
        this.h = true;
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        Boolean r0 = null;
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.a);
    L6:
        int r1 = v2.c;
        if (r5 != null) goto L10;
    L20:
        int r2 = a0.Q;
        if (r5 != null) goto L24;
        return;
    L24:
        if (r5.intValue() == r2) goto L26;
        return;
    L26:
        if (getChannel().R2().yf().isVideoMode() == true) goto L28;
        return;
    L28:
        if (jf().t() == true) goto L30;
        return;
    L30:
        if (this.h == false) goto L38;
    L19:
        lf();
        return;
    L38:
        return;
    L10:
        if (r5.intValue() != r1) goto L20;
        Object r6 = v.r().i(com.yy.hiyo.channel.b.t);
        if ((r6 instanceof Boolean) == false) goto L15;
        r0 = (Boolean) r6;
    L15:
        if (com.yy.appbase.extension.a.a(r0) == false) goto L19;
        this.h = true;
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).ng() == false) goto L32;
        Object r7 = bf();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.live.IRadioPlayView");
        com.yy.weight.extensions.k.E(((com.yy.hiyo.channel.cbase.module.radio.live.a) r7).s());
        return;
    L32:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("RadioMinimizePresenter", "onDestroy", new Object[0]);
        if (this.h == false) goto L23;
        Object r1 = bf();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.radio.live.IRadioPlayView");
        ViewGroup r2 = ((com.yy.hiyo.channel.cbase.module.radio.live.a) r1).Q();
        if (r2 != null) goto L7;
    L22:
        this.h = false;
        goto L23
    L7:
        if (Intrinsics.c(r2.getParent(), jf().e1()) == true) goto L22;
        if (r2.getParent() != null) goto L11;
    L19:
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams(-1, -1);
        YYLinearLayout r4 = jf().e1();
        if (r4 == null) goto L22;
        r4.addView(r2, r3);
        goto L22
    L11:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r5 = r2.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r5).removeView(r2);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L19;
        throw e;
    L23:
        z.i().t(v2.c, this);
        z.i().t(a0.Q, this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
