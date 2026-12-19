package com.yy.webservice.webwindow;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.g0;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.databinding.LayoutWebDialogStyleBinding;
import com.yy.webservice.webwindow.webview.base.YYWebView;
import com.yy.weight.rclayout.RCRelativeLayout;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class WebDialogStyleWindow extends DefaultWindow implements IWebUi {

    @NotNull
    private final j animationListener$delegate;

    @Nullable
    private View.OnClickListener backListener;

    @NotNull
    private final LayoutWebDialogStyleBinding binding;

    @NotNull
    private final WebDialogStyleParam dialogStyle;

    @Nullable
    private AnimatorSet hideAnimation;

    @NotNull
    private final ConstraintLayout rootView;

    @Nullable
    private AnimatorSet showAnimation;

    @NotNull
    private final StatusLayout statusLayout;

    @NotNull
    private final WebEnvSettings webSettings;

    @NotNull
    private final IWebDialogCallback webWindowCallback;

    public WebDialogStyleWindow(@NotNull Context r3, @NotNull g0 r4, @NotNull WebEnvSettings r5, @NotNull IWebDialogCallback r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "callBacks");
        Intrinsics.checkNotNullParameter(r5, "webSettings");
        Intrinsics.checkNotNullParameter(r6, "webWindowCallback");
        super(r3, r4, "Web");
        this.webSettings = r5;
        this.webWindowCallback = r6;
        WebDialogStyleParam r7 = r5.dialogStyle;
        Intrinsics.e(r7);
        this.dialogStyle = r7;
        LayoutInflater r8 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        LayoutWebDialogStyleBinding r9 = LayoutWebDialogStyleBinding.inflate(r8, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(context, …logStyleBinding::inflate)");
        this.binding = r9;
        YYConstraintLayout r10 = r9.getRoot();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        this.rootView = r10;
        this.statusLayout = new StatusLayout(r9.statusContainer);
        this.animationListener$delegate = k.b(new WebDialogStyleWindow$animationListener$2(this));
        setScreenOrientationType(this.webSettings.orientation);
        if (this.webSettings.hideLastWindow == true) goto L10;
        setTransparent(true);
        setSingleTop(false);
    L10:
        WebEnvSettings r11 = this.webSettings;
        WebViewStyle r12 = r11.webViewStyle;
        WebViewStyle r13 = WebViewStyle.WEB_DIALOG;
        if (r12 == r13) goto L13;
        r11.webViewStyle = r13;
    L13:
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r14 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r9 = LayoutWebDialogStyleBinding.inflate(r14, null, false);
        goto L7
    }

    public static final /* synthetic */ AnimatorSet access$getHideAnimation$p(WebDialogStyleWindow r0) {
        return r0.hideAnimation;
    }

    public static final /* synthetic */ IWebDialogCallback access$getWebWindowCallback$p(WebDialogStyleWindow r0) {
        return r0.webWindowCallback;
    }

    private final void close(View r1) {
        hideView();
    }

    private final AnimatorSet createBottomHideAnimation() {
        RCRelativeLayout r0 = this.binding.container;
        ObjectAnimator r1 = g.b(r0, "translationY", new float[]{0.0f, r0.getHeight()});
        AnimatorSet r2 = f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.setDuration(300).play(r1);
        r2.addListener(getAnimationListener());
        Intrinsics.checkNotNullExpressionValue(r2, "set");
        return r2;
    }

    private final AnimatorSet createBottomShowAnimation() {
        ObjectAnimator r0 = g.b(this.binding.container, "translationY", new float[]{getWebHeight(), 0.0f});
        AnimatorSet r1 = f.a();
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(300).play(r0);
        r1.addListener(getAnimationListener());
        Intrinsics.checkNotNullExpressionValue(r1, "set");
        return r1;
    }

    private final AnimatorSet createCenterHideAnimation() {
        ObjectAnimator r0 = g.b(this.binding.container, "scaleX", new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = g.b(this.binding.container, "scaleY", new float[]{1.0f, 0.0f});
        AnimatorSet r3 = f.a();
        com.yy.base.ani.a.c(r3, this, "");
        r3.setDuration(300).playTogether(new Animator[]{r0, r2});
        r3.addListener(getAnimationListener());
        Intrinsics.checkNotNullExpressionValue(r3, "set");
        return r3;
    }

    private final AnimatorSet createCenterShowAnimation() {
        ObjectAnimator r0 = g.b(this.binding.container, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = g.b(this.binding.container, "scaleY", new float[]{0.0f, 1.0f});
        AnimatorSet r3 = f.a();
        com.yy.base.ani.a.c(r3, this, "");
        r3.setDuration(300).playTogether(new Animator[]{r0, r2});
        r3.addListener(getAnimationListener());
        Intrinsics.checkNotNullExpressionValue(r3, "set");
        return r3;
    }

    private final WebDialogStyleWindow$animationListener$2.AnonymousClass1 getAnimationListener() {
        return (WebDialogStyleWindow$animationListener$2.AnonymousClass1) this.animationListener$delegate.getValue();
    }

    private final float getWebHeight() {
        return (w0.i() * this.dialogStyle.getWidthPercent()) / this.dialogStyle.getWiHeRatio();
    }

    private final void initView() {
        this.rootView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        getBaseLayer().addView(this.rootView);
        this.rootView.setBackgroundColor(this.webSettings.webViewBackgroundColor);
        this.binding.webview.setBackgroundColor(this.dialogStyle.getWebViewBackground());
        float r1 = 1.0f;
        if (this.dialogStyle.getWidthPercent() > 0.0f) goto L5;
    L8:
        ViewGroup.LayoutParams r0 = this.binding.container.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r0;
        r2.O = r1;
        r2.B = this.dialogStyle.getWiHeRatio() + ":1";
        if (this.dialogStyle.getStyle() != WebDialogStyleParam.Style.CENTER) goto L15;
        r2.q = 0;
        r2.s = 0;
        r2.h = 0;
        r2.k = 0;
        this.binding.container.setRadius(this.dialogStyle.getRadius());
        if (this.dialogStyle.getShowAnimate() == false) goto L19;
        AnimatorSet r3 = createCenterShowAnimation();
    L13:
        this.showAnimation = r3;
    L19:
        this.binding.container.setLayoutParams(r2);
        AnimatorSet r4 = this.showAnimation;
        if (r4 == null) goto L23;
        r4.start();
    L23:
        if (isTransParentBackground() == true) goto L25;
        StatusBarManager r5 = StatusBarManager.INSTANCE;
        Context r6 = getContext();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.Activity");
        r5.addTopPadding((Activity) r6, this.rootView, this);
    L25:
        this.rootView.setOnClickListener(new b(this));
        return;
    L15:
        if (this.dialogStyle.getStyle() != WebDialogStyleParam.Style.BOTTOM) goto L19;
        r2.q = 0;
        r2.s = 0;
        r2.h = -1;
        r2.k = 0;
        this.binding.container.setTopLeftRadius(this.dialogStyle.getRadius());
        this.binding.container.setTopRightRadius(this.dialogStyle.getRadius());
        if (this.dialogStyle.getShowAnimate() == false) goto L19;
        r3 = createBottomShowAnimation();
        goto L13
    L5:
        if (this.dialogStyle.getWidthPercent() > 1.0f) goto L8;
        r1 = this.dialogStyle.getWidthPercent();
        goto L8
    }

    private static final void initView$lambda$2(WebDialogStyleWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.dialogStyle.getCloseByOutside() == false) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "view");
        r1.close(r2);
        return;
    }

    private final boolean isTransParentBackground() {
        WebEnvSettings r0 = this.webSettings;
        if (r0.hideLastWindow == false) goto L5;
    L7:
        return false;
    L5:
        if (Color.alpha(r0.webViewBackgroundColor) >= 255) goto L7;
        return true;
    }

    public static /* synthetic */ void uc(WebDialogStyleWindow r0, View r1) {
        initView$lambda$2(r0, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void checkHideNavBar(boolean r2) {
        this.mWindowInfo.Z(false);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean disableOpenUrlWhenExit() {
        return IWebUi.DefaultImpls.disableOpenUrlWhenExit(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public FrameLayout getBanner(int r1) {
        return IWebUi.DefaultImpls.getBanner(this, r1);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public StatusLayout getStatusLayout() {
        return this.statusLayout;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public TitleBar getTitleBar() {
        return IWebUi.DefaultImpls.getTitleBar(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public WebEnvSettings getWebEnvSettings() {
        return this.webSettings;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public WebView getWebView() {
        YYWebView r0 = this.binding.webview;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.webview");
        return r0;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public IWebViewWindow getWebViewWindow() {
        return IWebUi.DefaultImpls.getWebViewWindow(this);
    }

    public final void hideView() {
        if (this.dialogStyle.getHideAnimate() == true) goto L5;
        return;
    L5:
        if (this.dialogStyle.getStyle() != WebDialogStyleParam.Style.CENTER) goto L7;
        AnimatorSet r0 = createCenterHideAnimation();
    L8:
        this.hideAnimation = r0;
        Intrinsics.e(r0);
        r0.start();
        return;
    L7:
        r0 = createBottomHideAnimation();
        goto L8
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean interceptorClose() {
        if (this.dialogStyle.getHideAnimate() == false) goto L6;
        hideView();
    L6:
        return this.dialogStyle.getHideAnimate();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setBackListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.backListener = r2;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setWebWindowCallBack(@NotNull IWebWindowCallBack r1) {
        IWebUi.DefaultImpls.setWebWindowCallBack(this, r1);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void showTitleBar(boolean r1) {
        IWebUi.DefaultImpls.showTitleBar(this, r1);
    }
}
