package com.google.android.material.snackbar;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    private static final int[] SNACKBAR_STYLE_ATTR = null;
    private static final String TAG = null;
    private static final boolean USE_OFFSET_API = false;

    @NonNull
    static final Handler handler = null;

    @Nullable
    private final AccessibilityManager accessibilityManager;

    @Nullable
    private View anchorView;
    private final ViewTreeObserver.OnGlobalLayoutListener anchorViewLayoutListener;
    private boolean anchorViewLayoutListenerEnabled;
    private Behavior behavior;

    @RequiresApi
    private final Runnable bottomMarginGestureInsetRunnable;
    private List<BaseCallback<B>> callbacks;

    @NonNull
    private final com.google.android.material.snackbar.ContentViewCallback contentViewCallback;
    private final Context context;
    private int duration;
    private int extraBottomMarginAnchorView;
    private int extraBottomMarginGestureInset;
    private int extraBottomMarginWindowInset;
    private int extraLeftMarginWindowInset;
    private int extraRightMarginWindowInset;
    private boolean gestureInsetBottomIgnored;

    @NonNull
    SnackbarManager.Callback managerCallback;

    @Nullable
    private Rect originalMargins;

    @NonNull
    private final ViewGroup targetParent;

    @NonNull
    protected final SnackbarBaseLayout view;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AnimationMode {
    }

    public static abstract class BaseCallback<B> {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface DismissEvent {
        }

        public BaseCallback() {
        }

        public void onDismissed(B r1, int r2) {
        }

        public void onShown(B r1) {
        }
    }

    public static class Behavior extends SwipeDismissBehavior<View> {

        @NonNull
        private final BehaviorDelegate delegate;

        public Behavior() {
            this.delegate = new BehaviorDelegate(this);
        }

        static /* synthetic */ void access$1300(Behavior r0, BaseTransientBottomBar r1) {
            r0.setBaseTransientBottomBar(r1);
        }

        private void setBaseTransientBottomBar(@NonNull BaseTransientBottomBar<?> r2) {
            this.delegate.setBaseTransientBottomBar(r2);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean canSwipeDismissView(View r2) {
            return this.delegate.canSwipeDismissView(r2);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout r2, @NonNull View r3, @NonNull MotionEvent r4) {
            this.delegate.onInterceptTouchEvent(r2, r3, r4);
            return super.onInterceptTouchEvent(r2, r3, r4);
        }
    }

    @RestrictTo
    public static class BehaviorDelegate {
        private SnackbarManager.Callback managerCallback;

        public BehaviorDelegate(@NonNull SwipeDismissBehavior<?> r2) {
            r2.setStartAlphaSwipeDistance(0.1f);
            r2.setEndAlphaSwipeDistance(0.6f);
            r2.setSwipeDirection(0);
        }

        public boolean canSwipeDismissView(View r1) {
            return r1 instanceof SnackbarBaseLayout;
        }

        public void onInterceptTouchEvent(@NonNull CoordinatorLayout r2, @NonNull View r3, @NonNull MotionEvent r4) {
            int r0 = r4.getActionMasked();
            if (r0 == 0) goto L11;
            if (r0 != 1) goto L7;
        L9:
            SnackbarManager.getInstance().restoreTimeoutIfPaused(this.managerCallback);
            return;
        L7:
            if (r0 == 3) goto L9;
            return;
        L11:
            if (r2.isPointInChildBounds(r3, (int) r4.getX(), (int) r4.getY()) == false) goto L15;
            SnackbarManager.getInstance().pauseTimeout(this.managerCallback);
            return;
        }

        public void setBaseTransientBottomBar(@NonNull BaseTransientBottomBar<?> r1) {
            this.managerCallback = r1.managerCallback;
        }
    }

    @Deprecated
    public interface ContentViewCallback extends com.google.android.material.snackbar.ContentViewCallback {
    }

    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Duration {
    }

    @RestrictTo
    protected interface OnAttachStateChangeListener {
        void onViewAttachedToWindow(View r1);

        void onViewDetachedFromWindow(View r1);
    }

    @RestrictTo
    protected interface OnLayoutChangeListener {
        void onLayoutChange(View r1, int r2, int r3, int r4, int r5);
    }

    @RestrictTo
    protected static class SnackbarBaseLayout extends FrameLayout {
        private static final View.OnTouchListener consumeAllTouchListener = null;
        private final float actionTextColorAlpha;
        private int animationMode;
        private final float backgroundOverlayColorAlpha;
        private ColorStateList backgroundTint;
        private PorterDuff.Mode backgroundTintMode;
        private OnAttachStateChangeListener onAttachStateChangeListener;
        private OnLayoutChangeListener onLayoutChangeListener;

        static {
            consumeAllTouchListener = new AnonymousClass1();
        }

        protected SnackbarBaseLayout(@NonNull Context r2) {
            this(r2, null);
        }

        protected SnackbarBaseLayout(@NonNull Context r4, AttributeSet r5) {
            super(MaterialThemeOverlay.wrap(r4, r5, 0, 0), r5);
            Context r6 = getContext();
            TypedArray r7 = r6.obtainStyledAttributes(r5, new int[]{R.attr.maxWidth, com.live.party.R.attr.actionTextColorAlpha, com.live.party.R.attr.animationMode, com.live.party.R.attr.backgroundOverlayColorAlpha, com.live.party.R.attr.backgroundTint, com.live.party.R.attr.backgroundTintMode, com.live.party.R.attr.elevation, com.live.party.R.attr.maxActionInlineWidth});
            if (r7.hasValue(6) == false) goto L5;
            ViewCompat.G0(this, r7.getDimensionPixelSize(6, 0));
        L5:
            this.animationMode = r7.getInt(2, 0);
            this.backgroundOverlayColorAlpha = r7.getFloat(3, 1.0f);
            setBackgroundTintList(MaterialResources.getColorStateList(r6, r7, 4));
            setBackgroundTintMode(ViewUtils.parseTintMode(r7.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.actionTextColorAlpha = r7.getFloat(1, 1.0f);
            r7.recycle();
            setOnTouchListener(consumeAllTouchListener);
            setFocusable(true);
            if (getBackground() != null) goto L9;
            ViewCompat.C0(this, createThemedBackground());
            return;
        }

        @NonNull
        private Drawable createThemedBackground() {
            float r0 = getResources().getDimension(com.live.party.R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable r1 = new GradientDrawable();
            r1.setShape(0);
            r1.setCornerRadius(r0);
            r1.setColor(MaterialColors.layer(this, com.live.party.R.attr.colorSurface, com.live.party.R.attr.colorOnSurface, getBackgroundOverlayColorAlpha()));
            if (this.backgroundTint == null) goto L7;
            Drawable r2 = androidx.core.graphics.drawable.a.r(r1);
            androidx.core.graphics.drawable.a.o(r2, this.backgroundTint);
            return r2;
        L7:
            return androidx.core.graphics.drawable.a.r(r1);
        }

        float getActionTextColorAlpha() {
            return this.actionTextColorAlpha;
        }

        int getAnimationMode() {
            return this.animationMode;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.backgroundOverlayColorAlpha;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            OnAttachStateChangeListener r0 = this.onAttachStateChangeListener;
            if (r0 == null) goto L5;
            r0.onViewAttachedToWindow(this);
        L5:
            ViewCompat.u0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            OnAttachStateChangeListener r0 = this.onAttachStateChangeListener;
            if (r0 == null) goto L6;
            r0.onViewDetachedFromWindow(this);
            return;
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
            super.onLayout(r7, r8, r9, r10, r11);
            OnLayoutChangeListener r0 = this.onLayoutChangeListener;
            if (r0 == null) goto L6;
            r0.onLayoutChange(this, r8, r9, r10, r11);
            return;
        }

        void setAnimationMode(int r1) {
            this.animationMode = r1;
        }

        @Override // android.view.View
        public void setBackground(@Nullable Drawable r1) {
            setBackgroundDrawable(r1);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@Nullable Drawable r2) {
            if (r2 != null) goto L4;
        L6:
            super.setBackgroundDrawable(r2);
            return;
        L4:
            if (this.backgroundTint == null) goto L6;
            r2 = androidx.core.graphics.drawable.a.r(r2.mutate());
            androidx.core.graphics.drawable.a.o(r2, this.backgroundTint);
            androidx.core.graphics.drawable.a.p(r2, this.backgroundTintMode);
            goto L6
        }

        @Override // android.view.View
        public void setBackgroundTintList(@Nullable ColorStateList r2) {
            this.backgroundTint = r2;
            if (getBackground() == null) goto L8;
            Drawable r0 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
            androidx.core.graphics.drawable.a.o(r0, r2);
            androidx.core.graphics.drawable.a.p(r0, this.backgroundTintMode);
            if (r0 == getBackground()) goto L9;
            super.setBackgroundDrawable(r0);
            return;
        L9:
            return;
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
            this.backgroundTintMode = r2;
            if (getBackground() == null) goto L8;
            Drawable r0 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
            androidx.core.graphics.drawable.a.p(r0, r2);
            if (r0 == getBackground()) goto L9;
            super.setBackgroundDrawable(r0);
            return;
        L9:
            return;
        }

        void setOnAttachStateChangeListener(OnAttachStateChangeListener r1) {
            this.onAttachStateChangeListener = r1;
        }

        @Override // android.view.View
        public void setOnClickListener(@Nullable View.OnClickListener r2) {
            if (r2 == null) goto L4;
            View.OnTouchListener r0 = null;
        L5:
            setOnTouchListener(r0);
            super.setOnClickListener(r2);
            return;
        L4:
            r0 = consumeAllTouchListener;
            goto L5
        }

        void setOnLayoutChangeListener(OnLayoutChangeListener r1) {
            this.onLayoutChangeListener = r1;
        }
    }

    static {
        USE_OFFSET_API = false;
        SNACKBAR_STYLE_ATTR = new int[]{com.live.party.R.attr.snackbarStyle};
        TAG = BaseTransientBottomBar.class.getSimpleName();
        handler = new Handler(Looper.getMainLooper(), new AnonymousClass1());
    }

    protected BaseTransientBottomBar(@NonNull Context r4, @NonNull ViewGroup r5, @NonNull View r6, @NonNull com.google.android.material.snackbar.ContentViewCallback r7) {
        this.anchorViewLayoutListener = new AnonymousClass2(this);
        this.bottomMarginGestureInsetRunnable = new AnonymousClass3(this);
        this.managerCallback = new AnonymousClass6(this);
        if (r5 == null) goto L19;
        if (r6 == null) goto L17;
        if (r7 == null) goto L15;
        this.targetParent = r5;
        this.contentViewCallback = r7;
        this.context = r4;
        ThemeEnforcement.checkAppCompatTheme(r4);
        SnackbarBaseLayout r8 = (SnackbarBaseLayout) LayoutInflater.from(r4).inflate(getSnackbarBaseLayoutResId(), r5, false);
        this.view = r8;
        if ((r6 instanceof SnackbarContentLayout) == false) goto L9;
        ((SnackbarContentLayout) r6).updateActionTextColorAlphaIfNeeded(r8.getActionTextColorAlpha());
    L9:
        r8.addView(r6);
        ViewGroup.LayoutParams r9 = r8.getLayoutParams();
        if ((r9 instanceof ViewGroup.MarginLayoutParams) == false) goto L12;
        ViewGroup.MarginLayoutParams r10 = (ViewGroup.MarginLayoutParams) r9;
        this.originalMargins = new Rect(r10.leftMargin, r10.topMargin, r10.rightMargin, r10.bottomMargin);
    L12:
        ViewCompat.z0(r8, 1);
        ViewCompat.J0(r8, 1);
        ViewCompat.H0(r8, true);
        ViewCompat.M0(r8, new AnonymousClass4(this));
        ViewCompat.x0(r8, new AnonymousClass5(this));
        this.accessibilityManager = (AccessibilityManager) r4.getSystemService("accessibility");
        return;
    L15:
        throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
    L17:
        throw new IllegalArgumentException("Transient bottom bar must have non-null content");
    L19:
        throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
    }

    protected BaseTransientBottomBar(@NonNull ViewGroup r2, @NonNull View r3, @NonNull com.google.android.material.snackbar.ContentViewCallback r4) {
        this(r2.getContext(), r2, r3, r4);
    }

    static /* synthetic */ boolean access$000(BaseTransientBottomBar r0) {
        return r0.anchorViewLayoutListenerEnabled;
    }

    static /* synthetic */ int access$1002(BaseTransientBottomBar r0, int r1) {
        r0.extraLeftMarginWindowInset = r1;
        return r1;
    }

    static /* synthetic */ int access$102(BaseTransientBottomBar r0, int r1) {
        r0.extraBottomMarginAnchorView = r1;
        return r1;
    }

    static /* synthetic */ int access$1102(BaseTransientBottomBar r0, int r1) {
        r0.extraRightMarginWindowInset = r1;
        return r1;
    }

    static /* synthetic */ void access$1200(BaseTransientBottomBar r0) {
        r0.showViewImpl();
    }

    static /* synthetic */ void access$1400(BaseTransientBottomBar r0) {
        r0.startFadeInAnimation();
    }

    static /* synthetic */ void access$1500(BaseTransientBottomBar r0) {
        r0.startSlideInAnimation();
    }

    static /* synthetic */ com.google.android.material.snackbar.ContentViewCallback access$1600(BaseTransientBottomBar r0) {
        return r0.contentViewCallback;
    }

    static /* synthetic */ boolean access$1700() {
        return USE_OFFSET_API;
    }

    static /* synthetic */ int access$200(BaseTransientBottomBar r0) {
        return r0.calculateBottomMarginForAnchorView();
    }

    static /* synthetic */ void access$300(BaseTransientBottomBar r0) {
        r0.updateMargins();
    }

    static /* synthetic */ Context access$400(BaseTransientBottomBar r0) {
        return r0.context;
    }

    static /* synthetic */ int access$500(BaseTransientBottomBar r0) {
        return r0.getScreenHeight();
    }

    static /* synthetic */ int access$600(BaseTransientBottomBar r0) {
        return r0.getViewAbsoluteBottom();
    }

    static /* synthetic */ int access$700(BaseTransientBottomBar r0) {
        return r0.extraBottomMarginGestureInset;
    }

    static /* synthetic */ int access$702(BaseTransientBottomBar r0, int r1) {
        r0.extraBottomMarginGestureInset = r1;
        return r1;
    }

    static /* synthetic */ String access$800() {
        return TAG;
    }

    static /* synthetic */ int access$902(BaseTransientBottomBar r0, int r1) {
        r0.extraBottomMarginWindowInset = r1;
        return r1;
    }

    private void animateViewOut(int r3) {
        if (this.view.getAnimationMode() != 1) goto L5;
        startFadeOutAnimation(r3);
        return;
    L5:
        startSlideOutAnimation(r3);
    }

    private int calculateBottomMarginForAnchorView() {
        View r0 = this.anchorView;
        if (r0 != null) goto L6;
        return 0;
    L6:
        int[] r2 = new int[2];
        r0.getLocationOnScreen(r2);
        int r3 = r2[1];
        int[] r1 = new int[2];
        this.targetParent.getLocationOnScreen(r1);
        return (r1[1] + this.targetParent.getHeight()) - r3;
    }

    private ValueAnimator getAlphaAnimator(float... r2) {
        ValueAnimator r3 = ValueAnimator.ofFloat(r2);
        r3.setInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
        r3.addUpdateListener(new AnonymousClass13(this));
        return r3;
    }

    private ValueAnimator getScaleAnimator(float... r2) {
        ValueAnimator r3 = ValueAnimator.ofFloat(r2);
        r3.setInterpolator(AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
        r3.addUpdateListener(new AnonymousClass14(this));
        return r3;
    }

    @RequiresApi
    private int getScreenHeight() {
        WindowManager r0 = (WindowManager) this.context.getSystemService("window");
        DisplayMetrics r1 = new DisplayMetrics();
        r0.getDefaultDisplay().getRealMetrics(r1);
        return r1.heightPixels;
    }

    private int getTranslationYBottom() {
        int r0 = this.view.getHeight();
        ViewGroup.LayoutParams r1 = this.view.getLayoutParams();
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return r0;
    L5:
        return r0 + ((ViewGroup.MarginLayoutParams) r1).bottomMargin;
    }

    private int getViewAbsoluteBottom() {
        int[] r0 = new int[2];
        this.view.getLocationOnScreen(r0);
        return r0[1] + this.view.getHeight();
    }

    private boolean isSwipeDismissable() {
        ViewGroup.LayoutParams r0 = this.view.getLayoutParams();
        if ((r0 instanceof CoordinatorLayout.d) == true) goto L5;
    L7:
        return false;
    L5:
        if ((((CoordinatorLayout.d) r0).f() instanceof SwipeDismissBehavior) == false) goto L7;
        return true;
    }

    private void setUpBehavior(CoordinatorLayout.d r3) {
        SwipeDismissBehavior<? extends View> r0 = this.behavior;
        if (r0 != null) goto L6;
        r0 = getNewBehavior();
    L6:
        if ((r0 instanceof Behavior) == false) goto L8;
        Behavior.access$1300((Behavior) r0, this);
    L8:
        r0.setListener(new AnonymousClass9(this));
        r3.o(r0);
        if (this.anchorView != null) goto L12;
        r3.g = 80;
        return;
    }

    private boolean shouldUpdateGestureInset() {
        if (this.extraBottomMarginGestureInset > 0) goto L5;
    L9:
        return false;
    L5:
        if (this.gestureInsetBottomIgnored == true) goto L9;
        if (isSwipeDismissable() == false) goto L9;
        return true;
    }

    private void showViewImpl() {
        if (shouldAnimate() == false) goto L6;
        animateViewIn();
        return;
    L6:
        if (this.view.getParent() == null) goto L8;
        this.view.setVisibility(0);
    L8:
        onViewShown();
    }

    private void startFadeInAnimation() {
        ValueAnimator r1 = getAlphaAnimator(new float[]{0.0f, 1.0f});
        ValueAnimator r2 = getScaleAnimator(new float[]{0.8f, 1.0f});
        AnimatorSet r3 = new AnimatorSet();
        r3.playTogether(new Animator[]{r1, r2});
        r3.setDuration(150);
        r3.addListener(new AnonymousClass11(this));
        r3.start();
    }

    private void startFadeOutAnimation(final int r4) {
        ValueAnimator r0 = getAlphaAnimator(new float[]{1.0f, 0.0f});
        r0.setDuration(75);
        r0.addListener(new AnonymousClass12(this, r4));
        r0.start();
    }

    private void startSlideInAnimation() {
        final int r0 = getTranslationYBottom();
        if (USE_OFFSET_API == false) goto L5;
        ViewCompat.i0(this.view, r0);
    L6:
        ValueAnimator r1 = new ValueAnimator();
        r1.setIntValues(new int[]{r0, 0});
        r1.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
        r1.setDuration(250);
        r1.addListener(new AnonymousClass15(this));
        r1.addUpdateListener(new AnonymousClass16(this, r0));
        r1.start();
        return;
    L5:
        this.view.setTranslationY(r0);
        goto L6
    }

    private void startSlideOutAnimation(final int r5) {
        ValueAnimator r0 = new ValueAnimator();
        r0.setIntValues(new int[]{0, getTranslationYBottom()});
        r0.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
        r0.setDuration(250);
        r0.addListener(new AnonymousClass17(this, r5));
        r0.addUpdateListener(new AnonymousClass18(this));
        r0.start();
    }

    private void updateMargins() {
        ViewGroup.LayoutParams r0 = this.view.getLayoutParams();
        if ((r0 instanceof ViewGroup.MarginLayoutParams) == false) goto L17;
        Rect r1 = this.originalMargins;
        if (r1 == null) goto L17;
        if (this.anchorView == null) goto L10;
        int r2 = this.extraBottomMarginAnchorView;
    L11:
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r0;
        r3.bottomMargin = r1.bottom + r2;
        r3.leftMargin = r1.left + this.extraLeftMarginWindowInset;
        r3.rightMargin = r1.right + this.extraRightMarginWindowInset;
        this.view.requestLayout();
        if (Build.VERSION.SDK_INT >= 29) goto L14;
        return;
    L14:
        if (shouldUpdateGestureInset() == false) goto L20;
        this.view.removeCallbacks(this.bottomMarginGestureInsetRunnable);
        this.view.post(this.bottomMarginGestureInsetRunnable);
        return;
    L20:
        return;
    L10:
        r2 = this.extraBottomMarginWindowInset;
    L17:
        Log.w(TAG, "Unable to update margins because layout params are not MarginLayoutParams");
    }

    @NonNull
    public B addCallback(@Nullable BaseCallback<B> r2) {
        if (r2 != null) goto L5;
        return this;
    L5:
        if (this.callbacks != null) goto L7;
        this.callbacks = new ArrayList();
    L7:
        this.callbacks.add(r2);
        return this;
    }

    void animateViewIn() {
        this.view.post(new AnonymousClass10(this));
    }

    public void dismiss() {
        dispatchDismiss(3);
    }

    protected void dispatchDismiss(int r3) {
        SnackbarManager.getInstance().dismiss(this.managerCallback, r3);
    }

    @Nullable
    public View getAnchorView() {
        return this.anchorView;
    }

    public int getAnimationMode() {
        return this.view.getAnimationMode();
    }

    public Behavior getBehavior() {
        return this.behavior;
    }

    @NonNull
    public Context getContext() {
        return this.context;
    }

    public int getDuration() {
        return this.duration;
    }

    @NonNull
    protected SwipeDismissBehavior<? extends View> getNewBehavior() {
        return new Behavior();
    }

    @LayoutRes
    protected int getSnackbarBaseLayoutResId() {
        if (hasSnackbarStyleAttr() == false) goto L5;
        return com.live.party.R.layout.mtrl_layout_snackbar;
    L5:
        return com.live.party.R.layout.design_layout_snackbar;
    }

    @NonNull
    public View getView() {
        return this.view;
    }

    protected boolean hasSnackbarStyleAttr() {
        TypedArray r0 = this.context.obtainStyledAttributes(SNACKBAR_STYLE_ATTR);
        int r3 = r0.getResourceId(0, -1);
        r0.recycle();
        if (r3 == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    final void hideView(int r2) {
        if (shouldAnimate() == true) goto L5;
    L7:
        onViewHidden(r2);
        return;
    L5:
        if (this.view.getVisibility() != 0) goto L7;
        animateViewOut(r2);
    }

    public boolean isAnchorViewLayoutListenerEnabled() {
        return this.anchorViewLayoutListenerEnabled;
    }

    public boolean isGestureInsetBottomIgnored() {
        return this.gestureInsetBottomIgnored;
    }

    public boolean isShown() {
        return SnackbarManager.getInstance().isCurrent(this.managerCallback);
    }

    public boolean isShownOrQueued() {
        return SnackbarManager.getInstance().isCurrentOrNext(this.managerCallback);
    }

    void onViewHidden(int r3) {
        SnackbarManager.getInstance().onDismissed(this.managerCallback);
        List<BaseCallback<B>> r0 = this.callbacks;
        if (r0 == null) goto L7;
        int r1 = r0.size() - 1;
    L5:
        if (r1 < 0) goto L7;
        this.callbacks.get(r1).onDismissed(this, r3);
        r1 = r1 - 1;
    L7:
        ViewParent r4 = this.view.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L12;
        ((ViewGroup) r4).removeView(this.view);
        return;
    }

    void onViewShown() {
        SnackbarManager.getInstance().onShown(this.managerCallback);
        List<BaseCallback<B>> r0 = this.callbacks;
        if (r0 == null) goto L7;
        int r1 = r0.size() - 1;
    L5:
        if (r1 < 0) goto L9;
        this.callbacks.get(r1).onShown(this);
        r1 = r1 - 1;
        goto L5
    L9:
        return;
    }

    @NonNull
    public B removeCallback(@Nullable BaseCallback<B> r2) {
        if (r2 != null) goto L4;
        return this;
    L4:
        List<BaseCallback<B>> r0 = this.callbacks;
        if (r0 != null) goto L7;
        return this;
    L7:
        r0.remove(r2);
        return this;
    }

    @NonNull
    public B setAnchorView(@IdRes int r4) {
        View r0 = this.targetParent.findViewById(r4);
        if (r0 == null) goto L7;
        return (B) setAnchorView(r0);
    L7:
        throw new IllegalArgumentException("Unable to find anchor view with id: " + r4);
    }

    @NonNull
    public B setAnchorView(@Nullable View r3) {
        ViewUtils.removeOnGlobalLayoutListener(this.anchorView, this.anchorViewLayoutListener);
        this.anchorView = r3;
        ViewUtils.addOnGlobalLayoutListener(r3, this.anchorViewLayoutListener);
        return this;
    }

    public void setAnchorViewLayoutListenerEnabled(boolean r1) {
        this.anchorViewLayoutListenerEnabled = r1;
    }

    @NonNull
    public B setAnimationMode(int r2) {
        this.view.setAnimationMode(r2);
        return this;
    }

    @NonNull
    public B setBehavior(Behavior r1) {
        this.behavior = r1;
        return this;
    }

    @NonNull
    public B setDuration(int r1) {
        this.duration = r1;
        return this;
    }

    @NonNull
    public B setGestureInsetBottomIgnored(boolean r1) {
        this.gestureInsetBottomIgnored = r1;
        return this;
    }

    boolean shouldAnimate() {
        AccessibilityManager r0 = this.accessibilityManager;
        if (r0 != null) goto L5;
        return true;
    L5:
        List<AccessibilityServiceInfo> r1 = r0.getEnabledAccessibilityServiceList(1);
        if (r1 != null) goto L8;
    L10:
        return false;
    L8:
        if (r1.isEmpty() == false) goto L10;
        return true;
    }

    public void show() {
        SnackbarManager.getInstance().show(getDuration(), this.managerCallback);
    }

    final void showView() {
        this.view.setOnAttachStateChangeListener(new AnonymousClass7(this));
        if (this.view.getParent() != null) goto L9;
        ViewGroup.LayoutParams r0 = this.view.getLayoutParams();
        if ((r0 instanceof CoordinatorLayout.d) == false) goto L7;
        setUpBehavior((CoordinatorLayout.d) r0);
    L7:
        this.extraBottomMarginAnchorView = calculateBottomMarginForAnchorView();
        updateMargins();
        this.view.setVisibility(4);
        this.targetParent.addView(this.view);
    L9:
        if (ViewCompat.b0(this.view) == false) goto L12;
        showViewImpl();
        return;
    L12:
        this.view.setOnLayoutChangeListener(new AnonymousClass8(this));
    }
}
