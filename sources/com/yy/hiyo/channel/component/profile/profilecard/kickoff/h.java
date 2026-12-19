package com.yy.hiyo.channel.component.profile.profilecard.kickoff;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.databinding.t3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.KickOffType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h extends com.yy.framework.core.ui.l {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.component.profile.profilecard.kickoff.a a;

    @Nullable
    private DefaultWindow b;

    @NotNull
    private final t3 c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public h(@Nullable Context r4, @NotNull com.yy.hiyo.channel.component.profile.profilecard.kickoff.a r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t3 r7 = t3.c(r1, this, false);     // Catch: Exception -> L5
    L7:
        this.c = r7;
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(12);
        setContent(r7.b(), r8);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = t3.c(r9, this, false);
        goto L7
    }

    public static /* synthetic */ void U(h r0, View r1) {
        f0(r0, r1);
    }

    public static /* synthetic */ void V(h r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void W(h r0, View r1) {
        d0(r0, r1);
    }

    public static /* synthetic */ void X(h r0, View r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void Y(h r0, View r1) {
        h0(r0, r1);
    }

    private final void Z() {
        com.yy.base.logger.m.l("KickOffReasonPanel", "clickCancel", new Object[0]);
        this.a.cancel();
        c0();
    }

    private final void b0(int r4) {
        com.yy.base.logger.m.l("KickOffReasonPanel", "clickReason reason:" + r4, new Object[0]);
        this.a.a(r4);
        c0();
    }

    private static final void d0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b0(KickOffType.KOT_UNFRIENDLY.getValue());
    }

    private static final void f0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b0(KickOffType.KOT_NON_INTERACTION.getValue());
    }

    private static final void g0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b0(KickOffType.KOT_STRANGER.getValue());
    }

    private static final void h0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b0(KickOffType.KOT_GROUNDLESS.getValue());
    }

    private static final void i0(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Z();
    }

    private final void initView() {
        this.c.h.setOnClickListener(new c(this));
        this.c.d.setOnClickListener(new d(this));
        this.c.g.setOnClickListener(new e(this));
        this.c.f.setOnClickListener(new f(this));
        this.c.b.setOnClickListener(new g(this));
    }

    public final void c0() {
        DefaultWindow r0 = this.b;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this, true);
    L7:
        this.b = null;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.profile.profilecard.kickoff.a getCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void j0(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.b = r2;
        r2.getPanelLayer().xc(this, true);
        showBlackMask(true);
    }
}
