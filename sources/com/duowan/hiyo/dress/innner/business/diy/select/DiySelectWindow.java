package com.duowan.hiyo.dress.innner.business.diy.select;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class DiySelectWindow extends DefaultWindow {

    @NotNull
    private final j a;

    public DiySelectWindow(@NotNull final Context r2, @NotNull final com.duowan.hiyo.dress.innner.business.diy.callback.d r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBacks");
        super(r2, r3, "DiySelectWindow");
        this.a = k.b(new DiySelectWindow$mPanel$2(r2, r3));
        setTransparent(true);
        setSingleTop(false);
    }

    private final DiySelectPanel getMPanel() {
        return (DiySelectPanel) this.a.getValue();
    }

    public final void cb() {
        getMPanel().x(this);
    }

    public final void checkHideNavBar(boolean r2) {
        this.mWindowInfo.Z(r2);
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
}
