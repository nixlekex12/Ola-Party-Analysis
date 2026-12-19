package com.yy.webservice.webwindow;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.b0;
import com.yy.framework.core.ui.e;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.ui.t;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class WebWindowNew extends DefaultWindow implements b0 {

    @NotNull
    private final g0 callBacks;

    @NotNull
    private final WebEnvSettings mWebEnvSettings;

    @NotNull
    private final j page$delegate;

    public WebWindowNew(@NotNull final Context r2, @NotNull g0 r3, @NotNull WebEnvSettings r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBacks");
        Intrinsics.checkNotNullParameter(r4, "mWebEnvSettings");
        super(r2, r3, "Web");
        this.callBacks = r3;
        this.mWebEnvSettings = r4;
        this.page$delegate = k.b(new WebWindowNew$page$2(r2, this));
        setScreenOrientationType(r4.orientation);
        if (r4.hideLastWindow == true) goto L5;
        setTransparent(true);
        setSingleTop(false);
    L5:
        WebViewStyle r5 = r4.webViewStyle;
        WebViewStyle r0 = WebViewStyle.FULL_WINDOW;
        if (r5 == r0) goto L9;
        r4.webViewStyle = r0;
    L9:
        if (r4.isShowNavigationBar == true) goto L11;
        setNeedFullScreen(true);
    L11:
        getBaseLayer().addView(getPage());
        if (isTransParentBackground() == true) goto L15;
        StatusBarManager r6 = StatusBarManager.INSTANCE;
        Context r7 = getContext();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.app.Activity");
        r6.addTopPadding((Activity) r7, getPage(), this);
        return;
    }

    public static final /* synthetic */ e access$getMWindowInfo$p$s1245296316(WebWindowNew r0) {
        return r0.mWindowInfo;
    }

    private final WebPage getPage() {
        return (WebPage) this.page$delegate.getValue();
    }

    private final boolean isTransParentBackground() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0.isExpandTopNotch == false) goto L5;
    L10:
        return true;
    L5:
        if (r0.hideLastWindow == false) goto L7;
    L9:
        return false;
    L7:
        if (Color.alpha(r0.webViewBackgroundColor) >= 255) goto L9;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @NotNull
    public final g0 getCallBacks() {
        return this.callBacks;
    }

    @NotNull
    public final WebEnvSettings getMWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @NotNull
    public final IWebUi getWebUi() {
        return getPage();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return isTranslucentBar();
    }

    @Override // com.yy.framework.core.ui.b0
    public boolean isHidePushToast() {
        return this.mWebEnvSettings.hidePushToast;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return this.mWebEnvSettings.enableTranslucent;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isTransparent() {
        return isTransParentBackground();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        com.yy.base.memoryrecycle.views.e.c(this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(16);
        getPage().onShown();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }

    public final void updateFullScreen(@NotNull FragmentActivity r2, @NotNull t r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "deviceMgr");
        setNeedFullScreen(!this.mWebEnvSettings.isShowNavigationBar);
        adjustStatusBar(r2, r3);
    }

    public final void updateTopPadding(boolean r3) {
        if (r3 == true) goto L5;
        StatusBarManager r4 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r4.addTopPadding((Activity) r1, getPage(), this);
        return;
    L5:
        StatusBarManager r5 = StatusBarManager.INSTANCE;
        Context r2 = getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        r5.removeTopPadding((Activity) r2, getPage(), this);
    }
}
