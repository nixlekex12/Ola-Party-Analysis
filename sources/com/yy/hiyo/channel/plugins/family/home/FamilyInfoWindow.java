package com.yy.hiyo.channel.plugins.family.home;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.architecture.LifecycleWindow2;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.plugins.family.base.s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class FamilyInfoWindow extends LifecycleWindow2 {

    @NotNull
    private final s f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.base.component.c g;

    @NotNull
    private final FamilyInfoPage h;

    public FamilyInfoWindow(@NotNull s r3, @NotNull Context r4, @NotNull com.yy.hiyo.channel.plugins.family.base.component.c r5, @NotNull g0 r6) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callBacks");
        Intrinsics.checkNotNullParameter(r6, "windowCallback");
        super(r4, r6, AbstractWindow.WindowLayerType.USE_ALL_LAYER, "FamilyInfoWindow");
        this.f = r3;
        this.g = r5;
        FamilyInfoPage r7 = new FamilyInfoPage(r4, r3, r5, this);
        this.h = r7;
        getBaseLayer().addView(r7, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this.h.getToolBar();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public boolean resizeKeyboardOut() {
        return false;
    }
}
