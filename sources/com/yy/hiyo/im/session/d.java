package com.yy.hiyo.im.session;

import com.yy.appbase.ui.panel.IPanelView;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements com.yy.hiyo.im.session.base.a {

    @Nullable
    private IHomeTabModule a;

    public d() {
    }

    @Override // com.yy.hiyo.im.session.base.a
    @NotNull
    public IPanelView c0(@NotNull com.yy.appbase.ui.panel.b r3) {
        Intrinsics.checkNotNullParameter(r3, "controller");
        Object r0 = com.yy.framework.core.v.r().i(com.yy.hiyo.im.m.f);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.im.session.base.interfaces.IChatSessionController");
        IPanelView r4 = ((com.yy.hiyo.im.session.base.interfaces.a) r0).c0(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "MsgDispatcher.getInstanc…tSessionPanel(controller)");
        return r4;
    }

    @Override // com.yy.hiyo.im.session.base.a
    @NotNull
    public IHomeTabModule k() {
        if (this.a != null) goto L5;
        this.a = new ChatModule();
    L5:
        IHomeTabModule r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    }
}
