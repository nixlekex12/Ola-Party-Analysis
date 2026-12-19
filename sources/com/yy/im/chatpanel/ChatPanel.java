package com.yy.im.chatpanel;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.ui.q;
import com.yy.hiyo.im.s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatPanel extends l {

    @Nullable
    private DefaultWindow a;

    @Nullable
    private c b;
    private int c;

    @NotNull
    private final a d;

    public static final class a implements DefaultWindow.a {
        final /* synthetic */ ChatPanel a;

        a(ChatPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@Nullable DefaultWindow r2) {
            q.i(this, r2);
            if (Intrinsics.c(ChatPanel.V(this.a), r2) == false) goto L6;
            ChatPanel.Z(this.a);
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void f(@Nullable DefaultWindow r2) {
            q.f(this, r2);
            if (Intrinsics.c(ChatPanel.V(this.a), r2) == false) goto L6;
            ChatPanel.Y(this.a);
            return;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(@Nullable DefaultWindow r2) {
            q.d(this, r2);
            if (Intrinsics.c(ChatPanel.V(this.a), r2) == false) goto L6;
            ChatPanel.X(this.a);
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    public ChatPanel(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.c = -1;
        dimBackground(true);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        this.d = new a(this);
    }

    public static /* synthetic */ void U(View r0) {
        j0(r0);
    }

    public static final /* synthetic */ DefaultWindow V(ChatPanel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void W(ChatPanel r0) {
        r0.b0();
    }

    public static final /* synthetic */ void X(ChatPanel r0) {
        r0.c0();
    }

    public static final /* synthetic */ void Y(ChatPanel r0) {
        r0.d0();
    }

    public static final /* synthetic */ void Z(ChatPanel r0) {
        r0.f0();
    }

    private final void b0() {
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(this, false);
        return;
    L9:
        return;
    }

    private final void c0() {
        c r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDetach();
    L5:
        this.a = null;
        DefaultWindow.removeGlobalMonitor(this.d);
    }

    private final void d0() {
        c r0 = this.b;
        if (r0 == null) goto L6;
        r0.onHide();
        return;
    }

    private final void f0() {
        c r0 = this.b;
        if (r0 == null) goto L6;
        r0.onShow();
        return;
    }

    private final void g0() {
        if (this.c == (-1)) goto L12;
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L7;
        Activity r1 = (Activity) r0;
    L8:
        if (r1 == null) goto L12;
        Window r2 = r1.getWindow();
        if (r2 == null) goto L12;
        r2.setSoftInputMode(this.c);
        goto L12
    L7:
        r1 = null;
    L12:
        a0.b(getContext(), this);
    }

    private final void h0() {
        Context r0 = getContext();
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r1 = (Activity) r0;
    L6:
        if (r1 == null) goto L11;
        Window r2 = r1.getWindow();
        if (r2 == null) goto L12;
        this.c = r2.getAttributes().softInputMode;
        r2.setSoftInputMode(32);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void j0(View r0) {
    }

    @Override // com.yy.framework.core.ui.l
    public boolean canKeyback() {
        c r0 = this.b;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.Y6());
    L7:
        return !com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void i0(@NotNull s r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        AbstractWindow r0 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        if (r1 == null) goto L12;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, CommonExtensionsKt.d(400).intValue());
        r2.addRule(12);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        c r4 = new c(r3, r6);
        this.b = r4;
        Intrinsics.e(r4);
        r4.setOnClickListener(new com.yy.im.chatpanel.a());
        c r5 = this.b;
        Intrinsics.e(r5);
        r5.setDismissOperate(new ChatPanel$showPanel$1$2(this));
        setContent(this.b, r2);
        this.a = r1;
        e0 r7 = r1.getPanelLayer();
        if (r7 == null) goto L10;
        r7.xc(this, false);
    L10:
        DefaultWindow.addGlobalMonitor(this.d);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.i2(r6.b());
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        g0();
        c0();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        c r0 = this.b;
        if (r0 == null) goto L5;
        r0.onShow();
    L5:
        h0();
    }
}
