package com.yy.webservice;

import com.yy.base.bridge.c;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.framework.core.a0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.webservice.webwindow.IWebUi;
import com.yy.webservice.webwindow.WebDialog;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class WebDisplayDialogController extends WebDisplayController {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final m baseEnv;

    @NotNull
    private final j dialog$delegate;

    @NotNull
    private final WebDisplayController.ICallBack mCallBack;
    private final int mIndex;

    @NotNull
    private final WebConfigure mWebConfigure;

    @NotNull
    private final WebEnvSettings mWebEnvSettings;
    private boolean windowDettach;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public WebDisplayDialogController(@NotNull m r2, @NotNull WebEnvSettings r3, @NotNull WebConfigure r4, @NotNull WebDisplayController.ICallBack r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "baseEnv");
        Intrinsics.checkNotNullParameter(r3, "mWebEnvSettings");
        Intrinsics.checkNotNullParameter(r4, "mWebConfigure");
        Intrinsics.checkNotNullParameter(r5, "mCallBack");
        super(r2, r3, r4, r5, r6);
        this.baseEnv = r2;
        this.mWebEnvSettings = r3;
        this.mWebConfigure = r4;
        this.mCallBack = r5;
        this.mIndex = r6;
        this.dialog$delegate = k.b(new WebDisplayDialogController$dialog$2(this));
    }

    private final IWebUi createWindow() {
        return getDialog().getWebUi();
    }

    private final WebDialog getDialog() {
        return (WebDialog) this.dialog$delegate.getValue();
    }

    private final boolean isDelayHideAnimator() {
        return this.mWebEnvSettings.currentCloseIsNoAnimateAndDelayPop;
    }

    private static final void realExit$lambda$0(WebDisplayDialogController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getDialogLinkManager().a();
    }

    public static /* synthetic */ void tO(WebDisplayDialogController r0) {
        realExit$lambda$0(r0);
    }

    private final boolean webViewWindowAboveChannelWindow() {
        return false;
    }

    @Override // com.yy.webservice.WebDisplayController
    protected void closeWeb() {
        getDialogLinkManager().a();
    }

    @Override // com.yy.webservice.WebDisplayController, com.yy.webservice.IWebDisplayController
    public void closeWindow(boolean r1) {
        getDialogLinkManager().a();
    }

    @Override // com.yy.webservice.WebDisplayController, com.yy.webservice.IWebDisplayController
    public void delayShowWebWindow() {
        this.isDelayShowWindow = true;
        fillStartLoadTime();
        if (this.mWebUi != null) goto L5;
        this.mWebUi = createWindow();
    L5:
        loadOriginUrl();
    }

    @NotNull
    public final m getBaseEnv() {
        return this.baseEnv;
    }

    @NotNull
    public final WebDisplayController.ICallBack getMCallBack() {
        return this.mCallBack;
    }

    public final int getMIndex() {
        return this.mIndex;
    }

    @NotNull
    public final WebConfigure getMWebConfigure() {
        return this.mWebConfigure;
    }

    @NotNull
    public final WebEnvSettings getMWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @Override // com.yy.webservice.WebDisplayController, com.yy.webservice.IWebDisplayController
    @NotNull
    public WebEnvSettings getWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @Override // com.yy.webservice.WebDisplayController, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "abstractWindow");
        if (r3 == this.mWindow) goto L6;
        return;
    L6:
        if (canCacheWeb() == true) goto L8;
    L13:
        releaseWeb();
        return;
    L8:
        if (g.e() == false) goto L10;
    L11:
        y r4 = y.a(a0.P);
        r4.b = this.mWebEnvSettings;
        z.i().l(r4);
        this.mCallBack.cachedWhenWindowDetach(this);
        this.windowDettach = true;
        com.yy.base.logger.m.l("WebDisplayDialogController", "cache mWebViewBussiness", new Object[0]);
        return;
    L10:
        if (l.t0 == true) goto L13;
        goto L11
    }

    @Override // com.yy.webservice.WebDisplayController
    protected void realExit() {
        if (webViewWindowAboveChannelWindow() == false) goto L5;
        z.i().l(y.a(a0.Q));
    L5:
        y r0 = y.a(a0.t0);
        r0.b = this.mWebEnvSettings;
        z.i().l(r0);
        if (this.mWindowMgr.f() == this.mWindow) goto L8;
    L10:
        getDialogLinkManager().a();
        return;
    L8:
        if (isDelayHideAnimator() == false) goto L10;
        u.X(new a(this), 300);
    }

    @Override // com.yy.webservice.WebDisplayController, com.yy.webservice.IWebDisplayController
    public void showWebWindow(boolean r2) {
        this.isDelayShowWindow = false;
        fillStartLoadTime();
        if (this.mWebUi != null) goto L5;
        this.mWebUi = createWindow();
    L5:
        c r3 = getDialogLinkManager();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.framework.core.ui.dialog.frame.DialogLinkManager");
        ((h) r3).A(getDialog());
        loadOriginUrl();
    }
}
