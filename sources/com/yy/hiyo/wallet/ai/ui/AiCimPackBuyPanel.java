package com.yy.hiyo.wallet.ai.ui;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AiCimPackBuyPanel extends com.yy.appbase.ui.panel.a {

    @Nullable
    private DefaultWindow a;

    public AiCimPackBuyPanel(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        setCanHideOutside(true);
        setCanKeyback(true);
        setOutHideAnim(false);
        setKeyBackAnimateEnable(false);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
    }

    public static /* synthetic */ void U(View r0) {
        Y(r0);
    }

    public static final /* synthetic */ void V(AiCimPackBuyPanel r0) {
        r0.W();
    }

    private final void W() {
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(this, false);
        return;
    L9:
        return;
    }

    private static final void Y(View r0) {
    }

    public final void X(@NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r10, "source");
        AbstractWindow r0 = ((h) ServiceManagerProxy.getService(h.class)).mN().k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        if (r1 == null) goto L11;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(12);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        d r3 = new d(r4, r10, r11, new AiCimPackBuyPanel$showPanel$1$view$1(this));
        r3.setOnClickListener(new a());
        setContent(r3, r2);
        this.a = r1;
        e0 r12 = r1.getPanelLayer();
        if (r12 == null) goto L12;
        r12.xc(this, false);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
