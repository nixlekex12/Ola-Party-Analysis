package com.yy.hiyo.tools.revenue.actweb.actrecharge.ui;

import android.content.Context;
import android.view.KeyEvent;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.data.o;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.tools.revenue.actweb.c;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ActRevenueWebWindow extends DefaultWindow implements com.yy.hiyo.channel.cbase.module.ktv.base.a {

    @NotNull
    private final j a;

    public ActRevenueWebWindow(@NotNull final Context r8, @NotNull g0 r9, @NotNull final c r10, @NotNull final ViewPager.OnPageChangeListener r11, @NotNull final l.f r12) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "callBacks");
        Intrinsics.checkNotNullParameter(r10, "callback");
        Intrinsics.checkNotNullParameter(r11, "onPageChangeListener");
        Intrinsics.checkNotNullParameter(r12, "listener");
        super(r8, r9, "ActRevenueWebWindow");
        this.a = k.b(new ActRevenueWebWindow$mPanel$2(r8, r10, r11, r12, this));
        setTransparent(true);
        setSingleTop(false);
    }

    private final a getMPanel() {
        return (a) this.a.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.a
    public boolean B1() {
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.a
    public void V3(@Nullable List<? extends o> r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "webId");
        getMPanel().C3(r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.a
    public void cb() {
        getMPanel().x(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.a
    public void checkHideNavBar(boolean r2) {
        this.mWindowInfo.Z(r2);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.a
    public boolean onKeyEvent(int r2, @Nullable KeyEvent r3) {
        return getMPanel().z3(r2, r3);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(16);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.a
    public void setInterceptorBackKeyEventCallback(@NotNull l.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        getMPanel().setInterceptorBackKeyEventCallback(r2);
    }
}
