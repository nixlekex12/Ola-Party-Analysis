package com.yy.base.bridge;

import android.app.Activity;
import android.content.Context;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.yy.framework.bridge.a {
    public b() {
    }

    private final void d(Activity r2, t r3, AbstractWindow r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (t.u() == false) goto L7;
        r3.q();
    L7:
        if (r4.isNeedFullScreenCutMode() == false) goto L9;
        r3.y(r2);
    L10:
        r3.p();
        return;
    L9:
        r3.A(r2);
        goto L10
    }

    private final void e(Activity r2, t r3, AbstractWindow r4, int r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (t.u() == true) goto L7;
        r3.D();
        r3.A(r2);
    L7:
        if (r4.isNeedHideNavigationBar() == true) goto L9;
        r3.C(r5);
    L9:
        StatusBarManager r6 = StatusBarManager.INSTANCE;
        if (r6.isSupportStatusBar() == false) goto L14;
        r6.setTransparentState(r2);
        return;
    }

    @Override // com.yy.framework.bridge.a
    @Nullable
    public c a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        FrameworkBridge.b r0 = FrameworkBridge.INSTANCE.getDialogLinkManagerCreator();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.create(r2);
    }

    @Override // com.yy.framework.bridge.a
    public void b(@NotNull Activity r8, @NotNull t r9, @NotNull AbstractWindow r10) {
        Intrinsics.checkNotNullParameter(r8, "activity");
        Intrinsics.checkNotNullParameter(r9, "deviceManager");
        Intrinsics.checkNotNullParameter(r10, "window");
        boolean r0 = r10.isNeedFullScreen();
        StatusBarManager.clearPreviousSetting(r8);
        if (r0 == false) goto L5;
        d(r8, r9, r10);
        return;
    L5:
        e(r8, r9, r10, r10.navBarColor);
        StatusBarManager r1 = StatusBarManager.INSTANCE;
        if (r1.isSupportStatusBar() == true) goto L8;
        return;
    L8:
        if (r1.isTranslucent(r10) == false) goto L11;
        r1.setTranslucent(r8, r10, r10.isDarkMode(), r10.getStatusBarBackgroundColor(), r10.getNeedOffsetView());
        r10.hideNavBar(r8);
        return;
    L11:
        if (r10.isTranslucentBar() == false) goto L16;
        if (r10.isSpecialTranslucentEnable() == false) goto L16;
        r1.setTranslucent(r8, r10.isDarkMode(), r10.getStatusBarBackgroundColor(), r10.getNeedOffsetView(), true);
        return;
    L16:
        if (r10.getStatusBarColor() != (-16777216)) goto L19;
        r1.setTransparentState(r8, false);
        return;
    L19:
        if (r10.getStatusBarColor() != StatusBarManager.COLOR_GREEN) goto L21;
        r1.setTransparentState(r8, false);
    L22:
        r1.setStatusBarColor(r8, r10.getStatusBarColor());
        return;
    L21:
        r1.setTransparentState(r8, true);
        goto L22
    }

    @Override // com.yy.framework.bridge.a
    public boolean c() {
        return StatusBarManager.INSTANCE.isTranslucent();
    }
}
