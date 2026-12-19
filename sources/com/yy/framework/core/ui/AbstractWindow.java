package com.yy.framework.core.ui;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.hgrouter.HgRouter;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractWindow extends YYFrameLayout implements com.yy.framework.core.t {
    public static final int COLOR_WHITE = 0;
    public static final boolean DEBUG_MEASURE_LAYOUT_EFFICIENCY = false;
    public static final FrameLayout.LayoutParams WINDOW_LP = null;
    private static int colorPicker;
    private static final int[] colors = null;
    public static h0 mWindowConfigure;
    private static List<Object> sBlurWindows;
    private static boolean sIsHaveKeyDownEvent;
    private static boolean sNeedDrawFakeStatusBarBgOnWindow;
    static int sWindowHeight;
    static int sWindowWidth;
    private RelativeLayout mBarLayer;
    private ViewGroup mBaseLayer;
    private RelativeLayout mBtnLayer;
    protected g0 mCallBacks;
    private RelativeLayout mExtLayer;
    private String mLastRequestLayoutStack;
    private String mName;
    private int mPushAnimationType;
    protected Paint mStatusBarPaint;
    private WindowSwipeHelper mSwipeHelper;
    protected e mWindowInfo;
    protected Rect mWindowRect;
    protected int mWindowStatusBarType;
    public int navBarColor;

    public static final enum WindowLayerType extends Enum<WindowLayerType> {
        private static final /* synthetic */ WindowLayerType[] $VALUES = null;
        public static final WindowLayerType ONLY_USE_BASE_LAYER = null;
        public static final WindowLayerType USE_ALL_LAYER = null;
        public static final WindowLayerType USE_BASE_AND_BAR_LAYER = null;

        static {
            WindowLayerType r0 = new WindowLayerType("ONLY_USE_BASE_LAYER", 0);
            ONLY_USE_BASE_LAYER = r0;
            WindowLayerType r1 = new WindowLayerType("USE_BASE_AND_BAR_LAYER", 1);
            USE_BASE_AND_BAR_LAYER = r1;
            WindowLayerType r3 = new WindowLayerType("USE_ALL_LAYER", 2);
            USE_ALL_LAYER = r3;
            $VALUES = new WindowLayerType[]{r0, r1, r3};
        }

        private WindowLayerType(String r1, int r2) {
            super(r1, r2);
        }

        public static WindowLayerType valueOf(String r1) {
            return (WindowLayerType) Enum.valueOf(WindowLayerType.class, r1);
        }

        public static WindowLayerType[] values() {
            return (WindowLayerType[]) $VALUES.clone();
        }
    }

    static {
        DEBUG_MEASURE_LAYOUT_EFFICIENCY = com.yy.base.a.b;
        COLOR_WHITE = Color.parseColor("#FFFFFF");
        WINDOW_LP = new FrameLayout.LayoutParams(-1, -1);
        colors = new int[]{Color.argb(64, 255, 0, 0), Color.argb(64, 0, 255, 0), Color.argb(64, 0, 0, 255)};
        sWindowWidth = -1;
        sWindowHeight = -1;
        sIsHaveKeyDownEvent = false;
        sBlurWindows = new ArrayList();
        sNeedDrawFakeStatusBarBgOnWindow = true;
        colorPicker = 0;
        mWindowConfigure = new h0();
    }

    public AbstractWindow() {
        this(com.yy.base.g.c);
    }

    private AbstractWindow(Context r3) {
        super(r3);
        this.navBarColor = -2;
        this.mPushAnimationType = -1;
        this.mWindowStatusBarType = 2;
        this.mStatusBarPaint = new Paint();
        this.mWindowInfo = new e();
        setWillNotDraw(false);
        ViewGroup r0 = onCreateBaseLayer();
        this.mBaseLayer = r0;
        addViewInLayout(r0, 0, WINDOW_LP);
    }

    public AbstractWindow(Context r1, g0 r2, WindowLayerType r3, String r4) {
        this(r1);
        init(r1, r2, r3, r4);
    }

    public AbstractWindow(Context r2, g0 r3, String r4) {
        this(r2, r3, WindowLayerType.USE_BASE_AND_BAR_LAYER, r4);
    }

    public static void cleanUpOnExit() {
        sBlurWindows.clear();
    }

    private void disableWallPaperOnFirstTouchEvent(MotionEvent r2) {
        if (r2.getAction() == 0) goto L5;
        return;
    L5:
        if (this.mWindowInfo.p() == false) goto L9;
        this.mWindowInfo.F(false);
        return;
    }

    private void drawWindowStatusBarBackground(Canvas r8) {
        if (SystemUtils.h() == true) goto L6;
        return;
    L6:
        if ((this.mWindowStatusBarType & 1) <= 0) goto L9;
        return;
    L9:
        if (SystemUtils.f() == false) goto L12;
        r8.drawRect(getLeft(), getTop(), getRight(), SystemUtils.d(getContext()), this.mStatusBarPaint);
    L12:
        if ((this.mWindowStatusBarType & 4) == 0) goto L14;
    L16:
        r8.drawRect(getLeft(), getTop(), getRight(), SystemUtils.d(getContext()), this.mStatusBarPaint);
        return;
    L14:
        if (SystemUtils.f() == false) goto L16;
    }

    private static int getFakeRamdomColor() {
        int[] r0 = colors;
        int r1 = colorPicker;
        colorPicker = r1 + 1;
        return r0[r1 % r0.length];
    }

    public static int getWindowHeight() {
        return sWindowHeight;
    }

    public static int getWindowWidth() {
        return sWindowWidth;
    }

    private void initNavBarColor(Context r2) {
        if ((r2 instanceof Activity) == false) goto L8;
        int r3 = ((Activity) r2).getWindow().getNavigationBarColor();
        if (r3 == 0) goto L9;
        this.navBarColor = r3;
        return;
    L9:
        return;
    }

    public static boolean isHaveKeyDownEvent() {
        return sIsHaveKeyDownEvent;
    }

    private static boolean needDrawFakeStatusBarBgOnWindow() {
        return sNeedDrawFakeStatusBarBgOnWindow;
    }

    private void printStackTrace(String r5, Long r6) {
        if (TextUtils.isEmpty(this.mLastRequestLayoutStack) == true) goto L5;
        com.yy.base.a.c("AbstractWindow", r5 + "耗时超过: " + r6 + "ms，调用堆栈如下：\n" + this.mLastRequestLayoutStack, new Object[0]);
        return;
    L5:
        com.yy.base.a.b("AbstractWindow", Log.getStackTraceString(new Throwable(r5 + "耗时超过：" + r6 + "ms")), new Object[0]);
    }

    private String resolveLayerName(int r4) {
        if (r4 != 0) goto L4;
        return "BaseLayer";
    L4:
        if (r4 != 1) goto L6;
        return "BtnLayer";
    L6:
        if (r4 != 2) goto L8;
        return "ExtLayer";
    L8:
        if (r4 != 3) goto L12;
        return "BarLayer";
    L12:
        throw new IllegalStateException("AbstractWindow state illegal:" + r4);
    }

    private static void setNeedDrawFakeStatusBarBgOnWindow(boolean r0) {
        sNeedDrawFakeStatusBarBgOnWindow = r0;
    }

    public boolean actAsAndroidWindow() {
        return this.mWindowInfo.a();
    }

    @Override // android.view.ViewGroup
    public void addView(View r2) {
        throw new UnsupportedOperationException("Cannot add view from outside.");
    }

    @Override // android.view.ViewGroup
    public void addView(View r1, int r2) {
        throw new UnsupportedOperationException("Cannot add view from outside.");
    }

    @Override // android.view.ViewGroup
    public void addView(View r1, int r2, int r3) {
        throw new UnsupportedOperationException("Cannot add view from outside.");
    }

    @Override // android.view.ViewGroup
    public void addView(View r1, int r2, ViewGroup.LayoutParams r3) {
        throw new UnsupportedOperationException("Cannot add view from outside.");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View r1, ViewGroup.LayoutParams r2) {
        throw new UnsupportedOperationException("Cannot add view from outside.");
    }

    public void adjustStatusBar(Activity r1, t r2) {
        com.yy.framework.bridge.b.a(r1, r2, this);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View r2) {
        throw new UnsupportedOperationException("Cannot adjust layer index.");
    }

    protected void clearWindowStatusBarFlag() {
        this.mWindowStatusBarType = 0;
        invalidateWindowStatusBar();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (isAnimating() == false) goto L5;
    L8:
        super.computeScroll();
        return;
    L5:
        if (isEnableSwipeGesture() == false) goto L8;
        this.mSwipeHelper.f();
    }

    protected i createDefaultBaseLayer() {
        return new i(getContext());
    }

    protected RelativeLayout createDefaultLayer() {
        return new YYRelativeLayout(getContext());
    }

    protected FrameLayout createDefaultStatusLayer() {
        return new YYFrameLayout(getContext());
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r4) {
        super.dispatchDraw(r4);     // Catch: Throwable -> L4
        drawWindowStatusBarBackground(r4);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.base.a.g("AbstractWindow", "com.yy.framework.core.ui.AbstractWindow#dispatchDraw", th, new Object[0]);
        throw th;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r9) {
    L19:
        th = move-exception;
        com.yy.base.a.d("AbstractWindow", th);
        throw th;
    L4:
        if (r9.getAction() != 0) goto L6;
        sIsHaveKeyDownEvent = true;     // Catch: Throwable -> L19
    L6:
        boolean r1 = this.mCallBacks.onWindowKeyEvent(r9.getKeyCode(), r9);     // Catch: Throwable -> L19
        if (r1 == true) goto L12;
        r1 = super.dispatchKeyEvent(r9);     // Catch: Throwable -> L19
        if (r1 == false) goto L11;
        com.yy.base.a.l("AbstractWindow", "super.dispatchKeyEvent:%b, %d, %s", new Object[]{Boolean.valueOf(r1), Integer.valueOf(r9.getAction()), this});     // Catch: Throwable -> L19
    L16:
        if (r9.getAction() != 1) goto L18;
        sIsHaveKeyDownEvent = false;     // Catch: Throwable -> L19
    L18:
        return r1;
    L11:
        com.yy.base.a.l("AbstractWindow", "super.dispatchKeyEvent:%b, %d", new Object[]{Boolean.valueOf(r1), Integer.valueOf(r9.getAction())});     // Catch: Throwable -> L19
        goto L16
    L12:
        if (r1 == false) goto L14;
        com.yy.base.a.l("AbstractWindow", "mCallBacks dispatchKeyEvent:%b, %d, %s", new Object[]{Boolean.valueOf(r1), Integer.valueOf(r9.getAction()), this.mCallBacks});     // Catch: Throwable -> L19
        goto L16
    L14:
        com.yy.base.a.l("AbstractWindow", "mCallBacks dispatchKeyEvent:%b, %d", new Object[]{Boolean.valueOf(r1), Integer.valueOf(r9.getAction())});     // Catch: Throwable -> L19
        goto L16
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r1) {
        disableWallPaperOnFirstTouchEvent(r1);
        return super.dispatchTouchEvent(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void draw(Canvas r4) {
        super.draw(r4);     // Catch: Throwable -> L4
        getDrawingRect(this.mWindowRect);     // Catch: Throwable -> L4
        this.mSwipeHelper.g(r4, this.mWindowRect);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.base.a.g("AbstractWindow", "com.yy.framework.core.ui.AbstractWindow#draw", th, new Object[0]);
        throw th;
    }

    public d getAcrossAnimateHandler() {
        this.mWindowInfo.b();
        return null;
    }

    public int getAndroidWindowAnimation() {
        return this.mWindowInfo.c();
    }

    public RelativeLayout getBarLayer() {
        return this.mBarLayer;
    }

    public ViewGroup getBaseLayer() {
        return this.mBaseLayer;
    }

    protected i.a getBaseLayerLP() {
        return new i.a(-1, -1);
    }

    public RelativeLayout getBtnLayer() {
        return this.mBtnLayer;
    }

    public RelativeLayout getExtLayer() {
        return this.mExtLayer;
    }

    public String getName() {
        String r0 = this.mName;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Nullable
    public View getNeedOffsetView() {
        return null;
    }

    public Animation getPopAnimation() {
        return this.mWindowInfo.f();
    }

    public int getPushAniLength() {
        return this.mWindowInfo.e();
    }

    public Animation getPushAnimation() {
        return this.mWindowInfo.g();
    }

    public int getPushAnimationType() {
        return this.mPushAnimationType;
    }

    public AnimatorSet getPushAnimator(AbstractWindow r1) {
        return null;
    }

    public int getScreenOrientationType() {
        return this.mWindowInfo.h();
    }

    public int getStatusBarBackgroundColor() {
        return 0;
    }

    @Deprecated
    public int getStatusBarColor() {
        return COLOR_WHITE;
    }

    public boolean getTransparentStatusBarFontLight() {
        return false;
    }

    protected g0 getUICallbacks() {
        return this.mCallBacks;
    }

    public Animation getUnderPopAnimation() {
        return this.mWindowInfo.i();
    }

    public Animation getUnderPushAnimation() {
        return this.mWindowInfo.j();
    }

    public boolean getUseContextMenu() {
        return this.mWindowInfo.k();
    }

    public WindowLayerType getUseLayerType() {
        return this.mWindowInfo.l();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public int getWindowType() {
        return this.mWindowInfo.m();
    }

    public void hideNavBar(Activity r2) {
        if (isNeedHideNavigationBar() == false) goto L6;
        Window r3 = r2.getWindow();
        r3.addFlags(Integer.MIN_VALUE);
        r3.setNavigationBarColor(0);
        int r0 = r3.getDecorView().getSystemUiVisibility() | 5890;
        r3.getDecorView().setSystemUiVisibility(r0);
        return;
    }

    public void init(Context r2, g0 r3, WindowLayerType r4, String r5) {
        this.mCallBacks = r3;
        this.mWindowRect = new Rect();
        this.mWindowInfo.W(r4);
        this.mSwipeHelper = new WindowSwipeHelper(this, r3);
        this.mName = r5;
        initLayer();
        initialWindowStatusBar();
        if (TextUtils.isEmpty(r5) == true) goto L5;
    L7:
        initNavBarColor(r2);
        setClickable(true);
        setFocusable(true);
        com.yy.base.a.b("AbstractWindow", "current window: %s", new Object[]{getName()});
        return;
    L5:
        if (com.yy.base.a.b == false) goto L7;
        Toast.makeText(HgRouter.g, "debug!! window name 为空！！，请检查当前window", 0);
        goto L7
    }

    protected void initLayer() {
        if (WindowLayerType.USE_ALL_LAYER != this.mWindowInfo.l()) goto L7;
        RelativeLayout r0 = onCreateExtLayer();
        this.mExtLayer = r0;
        FrameLayout.LayoutParams r1 = WINDOW_LP;
        addViewInLayout(r0, -1, r1);
        RelativeLayout r2 = onCreateButtonLayer();
        this.mBtnLayer = r2;
        addViewInLayout(r2, -1, r1);
        RelativeLayout r3 = onCreateBarLayer();
        this.mBarLayer = r3;
    L5:
        addViewInLayout(r3, -1, r1);
        return;
    L7:
        if (WindowLayerType.USE_BASE_AND_BAR_LAYER != this.mWindowInfo.l()) goto L10;
        r3 = onCreateBarLayer();
        this.mBarLayer = r3;
        r1 = WINDOW_LP;
        goto L5
    }

    protected void initialWindowStatusBar() {
    }

    public void invalidateWindowStatusBar() {
    }

    public boolean isAnimating() {
        return this.mWindowInfo.n();
    }

    public boolean isCanPopByBackKey() {
        return this.mWindowInfo.o();
    }

    public boolean isDarkMode() {
        return false;
    }

    public boolean isEnableBackground() {
        return this.mWindowInfo.p();
    }

    public boolean isEnableBlurBackground() {
        return this.mWindowInfo.q();
    }

    public boolean isEnableHardwareAcceleration() {
        return this.mWindowInfo.r();
    }

    public boolean isEnableSwipeGesture() {
        if (mWindowConfigure.a() == true) goto L7;
        return false;
    L7:
        return this.mWindowInfo.s();
    }

    public boolean isNeedFullScreen() {
        return this.mWindowInfo.t();
    }

    public boolean isNeedFullScreenCutMode() {
        return this.mWindowInfo.u();
    }

    public boolean isNeedHideNavigationBar() {
        return this.mWindowInfo.A();
    }

    public boolean isSingleTop() {
        return this.mWindowInfo.v();
    }

    public boolean isSpecialTranslucentEnable() {
        return false;
    }

    public boolean isSupportHardwareAni() {
        return this.mWindowInfo.w();
    }

    public boolean isSwipeLeftGesture() {
        return this.mWindowInfo.x();
    }

    public boolean isTranslucentBar() {
        return false;
    }

    public boolean isTransparent() {
        return this.mWindowInfo.y();
    }

    public boolean isWindowTransparent() {
        return this.mWindowInfo.z();
    }

    public void notify(com.yy.framework.core.y r1) {
    }

    public void notifyGetEditorContent() {
    }

    protected RelativeLayout onCreateBarLayer() {
        return createDefaultLayer();
    }

    protected ViewGroup onCreateBaseLayer() {
        return createDefaultBaseLayer();
    }

    protected RelativeLayout onCreateButtonLayer() {
        return createDefaultLayer();
    }

    protected RelativeLayout onCreateExtLayer() {
        return createDefaultLayer();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r2) {
        if (isAnimating() == true) goto L10;
        if (isEnableSwipeGesture() == false) goto L10;
        return this.mSwipeHelper.o(r2);
    L10:
        return super.onInterceptTouchEvent(r2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
    L14:
        th = move-exception;
        com.yy.base.a.g("AbstractWindow", "com.yy.framework.core.ui.AbstractWindow#onLayout", th, new Object[0]);
        throw th;
    L4:
        if (DEBUG_MEASURE_LAYOUT_EFFICIENCY == false) goto L10;
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L14
        super.onLayout(r5, r6, r7, r8, r9);     // Catch: Throwable -> L14
        long r10 = System.currentTimeMillis() - r2;     // Catch: Throwable -> L14
        if (com.yy.base.a.b == false) goto L8;
    L11:
        if (r5 == false) goto L19;
        printWindowInfo();     // Catch: Throwable -> L14
        return;
    L19:
        return;
    L8:
        if (r10 < 32) goto L11;
        com.yy.base.a.b("AbstractWindow", "onLayout in : " + this + " Consumes : " + r10, new Object[0]);     // Catch: Throwable -> L14
        printStackTrace("onLayout", Long.valueOf(r10));     // Catch: Throwable -> L14
        goto L11
    L10:
        super.onLayout(r5, r6, r7, r8, r9);     // Catch: Throwable -> L14
        goto L11
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r6, int r7) {
    L12:
        th = move-exception;
        com.yy.base.a.g("AbstractWindow", "com.yy.framework.core.ui.AbstractWindow#onMeasure", th, new Object[0]);
        throw th;
    L4:
        if (DEBUG_MEASURE_LAYOUT_EFFICIENCY == false) goto L10;
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L12
        super.onMeasure(r6, r7);     // Catch: Throwable -> L12
        long r8 = System.currentTimeMillis() - r2;     // Catch: Throwable -> L12
        if (com.yy.base.a.b == false) goto L8;
        return;
    L8:
        if (r8 < 16) goto L17;
        com.yy.base.a.b("AbstractWindow", "onMeasure in : " + this + " Consumes : " + r8, new Object[0]);     // Catch: Throwable -> L12
        printStackTrace("onMeasure", Long.valueOf(r8));     // Catch: Throwable -> L12
        return;
    L17:
        return;
    L10:
        super.onMeasure(r6, r7);     // Catch: Throwable -> L12
    }

    @Override // android.view.View
    protected void onScrollChanged(int r2, int r3, int r4, int r5) {
        if (isAnimating() == false) goto L5;
    L8:
        super.onScrollChanged(r2, r3, r4, r5);
        return;
    L5:
        if (isEnableSwipeGesture() == false) goto L8;
        this.mSwipeHelper.p(r2, r3, r4, r5);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        if (isAnimating() == false) goto L5;
    L8:
        super.onSizeChanged(r2, r3, r4, r5);
        return;
    L5:
        if (isEnableSwipeGesture() == false) goto L8;
        this.mSwipeHelper.q(r2, r3, r4, r5);
    }

    protected void onThemeChange() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (isAnimating() == true) goto L10;
        if (isEnableSwipeGesture() == false) goto L10;
        return this.mSwipeHelper.r(r2);
    L10:
        return super.onTouchEvent(r2);
    }

    protected void onWallpaperChange() {
        invalidate();
    }

    protected void onWindowStateChange(byte r7) {
        if (r7 == 0) goto L5;
        if (r7 == 3) goto L5;
    L7:
        if (r7 == 0) goto L9;
        if (r7 == 2) goto L9;
    L11:
        if (r7 == 1) goto L13;
        if (r7 == 4) goto L13;
    L15:
        if (r7 == 5) goto L30;
        if (r7 == 4) goto L30;
        if (r7 == 2) goto L25;
        if (r7 == 1) goto L25;
        if (r7 == 7) goto L25;
        if (r7 == 8) goto L25;
    L32:
        if (r7 == 3) goto L34;
        if (r7 == 5) goto L34;
    L35:
        if (r7 == 0) goto L37;
        if (r7 == 2) goto L37;
        return;
    L37:
        invalidateWindowStatusBar();
        return;
    L34:
        t.n(getContext(), this);
    L25:
        if (isEnableBlurBackground() == false) goto L32;
        if (sBlurWindows.contains(this) == true) goto L32;
        sBlurWindows.add(this);
    L30:
        if (isEnableBlurBackground() == false) goto L32;
        sBlurWindows.remove(this);
    L13:
        this.mWindowInfo.K(false);
    L9:
        scrollTo(0, 0);
    L5:
        this.mWindowInfo.K(true);
        this.mWindowInfo.F(true);
        invalidate();
        goto L7
    }

    public void onXDrag(int r2) {
        this.mSwipeHelper.s(r2);
    }

    public void printWindowInfo() {
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        boolean r0 = DEBUG_MEASURE_LAYOUT_EFFICIENCY;
        if (r0 == true) goto L5;
    L7:
        super.requestLayout();
        if (r0 == true) goto L10;
        return;
    L10:
        if (com.yy.base.a.b == true) goto L14;
        this.mLastRequestLayoutStack = Log.getStackTraceString(new Throwable());
        System.currentTimeMillis();
        return;
    L14:
        return;
    L5:
        if (com.yy.base.a.b == true) goto L7;
        System.currentTimeMillis();
        goto L7
    }

    public void setAcrossAnimateHandler(int r2) {
        if (isAnimating() == false) goto L5;
        this.mWindowInfo.b();
    L5:
        e r0 = this.mWindowInfo;
        h.a(r2);
        r0.B(null);
    }

    public void setActAsAndroidWindow(boolean r2) {
        this.mWindowInfo.C(r2);
    }

    public void setAndroidWindowAnimation(int r2) {
        this.mWindowInfo.D(r2);
    }

    public void setEnableBackground(boolean r2) {
        this.mWindowInfo.F(r2);
    }

    public void setEnableBlurBackground(boolean r2) {
        this.mWindowInfo.G(r2);
    }

    public void setEnableHardwareAcceleration(boolean r2) {
        this.mWindowInfo.H(r2);
    }

    public void setEnableSwipeGesture(boolean r2) {
        if (mWindowConfigure.a() == true) goto L5;
        return;
    L5:
        this.mWindowInfo.I(r2);
    }

    public void setNeedFullScreen(boolean r2) {
        setNeedFullScreen(r2, false);
    }

    public void setNeedFullScreen(boolean r2, boolean r3) {
        this.mWindowInfo.L(r2);
        this.mWindowInfo.M(r3);
    }

    public void setPopAnimation(int r3) {
        this.mWindowInfo.N(AnimationUtils.loadAnimation(getContext(), r3));
    }

    public void setPopAnimation(Animation r2) {
        this.mWindowInfo.N(r2);
    }

    public void setPushAnimation(int r3) {
        this.mWindowInfo.O(AnimationUtils.loadAnimation(getContext(), r3));
    }

    public void setPushAnimation(Animation r2) {
        this.mWindowInfo.O(r2);
    }

    public void setPushAnimationType(int r1) {
        this.mPushAnimationType = r1;
    }

    public void setScreenOrientationType(int r2) {
        this.mWindowInfo.P(r2);
    }

    public void setSingleTop(boolean r2) {
        this.mWindowInfo.Q(r2);
    }

    public void setSwipeLeftGesture(boolean r2) {
        this.mWindowInfo.R(r2);
        this.mSwipeHelper.t(r2);
    }

    public void setTransparent(boolean r2) {
        this.mWindowInfo.S(r2);
    }

    public void setUnderPopAnimation(int r3) {
        this.mWindowInfo.T(AnimationUtils.loadAnimation(getContext(), r3));
    }

    public void setUnderPushAnimation(int r3) {
        this.mWindowInfo.U(AnimationUtils.loadAnimation(getContext(), r3));
    }

    public void setUseContextMenu(boolean r2) {
        this.mWindowInfo.V(r2);
    }

    protected void setWindowStatusBarFlag(int r1) {
        this.mWindowStatusBarType = r1;
        invalidateWindowStatusBar();
    }

    public void setWindowTransparent(boolean r2) {
        this.mWindowInfo.X(r2);
    }

    public void setWindowType(int r2) {
        this.mWindowInfo.Y(r2);
    }

    public void snapToDestinationForLeftScrollWindow(float r2, int r3) {
        this.mSwipeHelper.u(r2, r3);
    }

    public Bitmap toSnapShot(Bitmap r2, boolean r3) {
        return toSnapShot(new Canvas(), r2, r3);
    }

    public Bitmap toSnapShot(Canvas r4, Bitmap r5, boolean r6) {
        if (r5 != null) goto L10;
        int r7 = getWidth();
        int r0 = getHeight();
        if (r7 <= 0) goto L9;
        if (r0 <= 0) goto L9;
        r5 = Bitmap.createBitmap(r7, r0, Bitmap.Config.ARGB_8888);
        if (r5 != null) goto L10;
    L9:
        return null;
    L10:
        boolean r1 = isEnableBackground();
        setEnableBackground(r6);
        r4.setBitmap(r5);
        draw(r4);
        setEnableBackground(r1);
        return r5;
    }
}
