package com.yy.hiyo.wallet.module.recharge.panel;

import android.content.Context;
import android.view.KeyEvent;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RechargeWebWindow extends DefaultWindow {

    @NotNull
    private final a a;

    @NotNull
    private final RechargeWebPage b;

    @NotNull
    private final j c;

    public RechargeWebWindow(@NotNull final Context r2, @NotNull g0 r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBacks");
        Intrinsics.checkNotNullParameter(r4, "rechargeWebCallback");
        super(r2, r3, "RechargeWebWindow");
        this.a = r4;
        RechargeWebPage r5 = new RechargeWebPage(r2, r4);
        this.b = r5;
        this.c = k.b(new RechargeWebWindow$screenHeight$2(r2));
        setTransparent(true);
        setSingleTop(false);
        getBaseLayer().addView(r5);
    }

    private final int getScreenHeight() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void checkHideNavBar(boolean r2) {
        this.mWindowInfo.Z(r2);
    }

    @NotNull
    public final a getRechargeWebCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(16);
    }

    public final boolean uc(int r4, @Nullable KeyEvent r5) {
        this.b.getWebPanelManager().canWebBack();
        if (this.b.getWebPanelManager().canWebBack() == true) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L10;
        return true;
    L10:
        return false;
    L5:
        if (this.b.getWebPanelManager().onKeyEvent(r4, r5) == false) goto L7;
        r6 = true;
        goto L8
    }
}
