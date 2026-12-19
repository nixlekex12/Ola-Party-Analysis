package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.k;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.a;
import androidx.core.util.h;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.TransformationCallback;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.expandable.ExpandableTransformationWidget;
import com.google.android.material.expandable.ExpandableWidgetHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.stateful.ExtendableSavedState;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements ExpandableTransformationWidget, Shapeable, CoordinatorLayout.b {
    private static final int DEF_STYLE_RES = 2131952380;

    @Nullable
    private ColorStateList backgroundTint;

    @Nullable
    private PorterDuff.Mode backgroundTintMode;
    private int borderWidth;
    boolean compatPadding;
    private int customSize;

    @NonNull
    private final ExpandableWidgetHelper expandableWidgetHelper;

    @NonNull
    private final k imageHelper;

    @Nullable
    private PorterDuff.Mode imageMode;
    private int imagePadding;

    @Nullable
    private ColorStateList imageTint;
    private FloatingActionButtonImpl impl;
    private int maxImageSize;

    @Nullable
    private ColorStateList rippleColor;
    final Rect shadowPadding;
    private int size;
    private final Rect touchArea;

    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {
        private boolean autoHideEnabled;
        private OnVisibilityChangedListener internalAutoHideListener;
        private Rect tmpRect;

        public BaseBehavior() {
            this.autoHideEnabled = true;
        }

        public BaseBehavior(Context r5, AttributeSet r6) {
            super(r5, r6);
            TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.behavior_autoHide});
            this.autoHideEnabled = r7.getBoolean(0, true);
            r7.recycle();
        }

        private static boolean isBottomSheet(@NonNull View r1) {
            ViewGroup.LayoutParams r2 = r1.getLayoutParams();
            if ((r2 instanceof CoordinatorLayout.d) == true) goto L5;
            return false;
        L5:
            return ((CoordinatorLayout.d) r2).f() instanceof BottomSheetBehavior;
        }

        private void offsetIfNeeded(@NonNull CoordinatorLayout r7, @NonNull FloatingActionButton r8) {
            Rect r0 = r8.shadowPadding;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.centerX() > 0) goto L7;
            return;
        L7:
            if (r0.centerY() <= 0) goto L28;
            CoordinatorLayout.d r1 = (CoordinatorLayout.d) r8.getLayoutParams();
            int r4 = 0;
            if (r8.getRight() < (r7.getWidth() - ((ViewGroup.MarginLayoutParams) r1).rightMargin)) goto L12;
            int r2 = r0.right;
        L16:
            if (r8.getBottom() < (r7.getHeight() - ((ViewGroup.MarginLayoutParams) r1).bottomMargin)) goto L19;
            r4 = r0.bottom;
        L21:
            if (r4 == 0) goto L23;
            ViewCompat.i0(r8, r4);
        L23:
            if (r2 == 0) goto L29;
            ViewCompat.h0(r8, r2);
            return;
        L29:
            return;
        L19:
            if (r8.getTop() > ((ViewGroup.MarginLayoutParams) r1).topMargin) goto L21;
            r4 = -r0.top;
            goto L21
        L12:
            if (r8.getLeft() > ((ViewGroup.MarginLayoutParams) r1).leftMargin) goto L14;
            r2 = -r0.left;
            goto L16
        L14:
            r2 = 0;
            goto L16
        }

        private boolean shouldUpdateVisibility(@NonNull View r4, @NonNull FloatingActionButton r5) {
            CoordinatorLayout.d r0 = (CoordinatorLayout.d) r5.getLayoutParams();
            if (this.autoHideEnabled == true) goto L6;
            return false;
        L6:
            if (r0.e() == r4.getId()) goto L9;
            return false;
        L9:
            if (r5.getUserSetVisibility() == 0) goto L11;
            return false;
        L11:
            return true;
        }

        private boolean updateFabVisibilityForAppBarLayout(CoordinatorLayout r3, @NonNull AppBarLayout r4, @NonNull FloatingActionButton r5) {
            if (shouldUpdateVisibility(r4, r5) == true) goto L6;
            return false;
        L6:
            if (this.tmpRect != null) goto L8;
            this.tmpRect = new Rect();
        L8:
            Rect r0 = this.tmpRect;
            DescendantOffsetUtils.getDescendantRect(r3, r4, r0);
            if (r0.bottom > r4.getMinimumHeightForVisibleOverlappingContent()) goto L11;
            r5.hide(this.internalAutoHideListener, false);
            return true;
        L11:
            r5.show(this.internalAutoHideListener, false);
            return true;
        }

        private boolean updateFabVisibilityForBottomSheet(@NonNull View r4, @NonNull FloatingActionButton r5) {
            if (shouldUpdateVisibility(r4, r5) == true) goto L5;
            return false;
        L5:
            CoordinatorLayout.d r0 = (CoordinatorLayout.d) r5.getLayoutParams();
            if (r4.getTop() >= ((r5.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) r0).topMargin)) goto L8;
            r5.hide(this.internalAutoHideListener, false);
            return true;
        L8:
            r5.show(this.internalAutoHideListener, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean getInsetDodgeRect(@NonNull CoordinatorLayout r1, @NonNull View r2, @NonNull Rect r3) {
            return getInsetDodgeRect(r1, (FloatingActionButton) r2, r3);
        }

        public boolean getInsetDodgeRect(@NonNull CoordinatorLayout r5, @NonNull FloatingActionButton r6, @NonNull Rect r7) {
            Rect r8 = r6.shadowPadding;
            r7.set(r6.getLeft() + r8.left, r6.getTop() + r8.top, r6.getRight() - r8.right, r6.getBottom() - r8.bottom);
            return true;
        }

        public boolean isAutoHideEnabled() {
            return this.autoHideEnabled;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.d r2) {
            if (r2.h != 0) goto L6;
            r2.h = 80;
            return;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onDependentViewChanged(CoordinatorLayout r1, @NonNull View r2, View r3) {
            return onDependentViewChanged(r1, (FloatingActionButton) r2, r3);
        }

        public boolean onDependentViewChanged(CoordinatorLayout r2, @NonNull FloatingActionButton r3, View r4) {
            if ((r4 instanceof AppBarLayout) == false) goto L6;
            updateFabVisibilityForAppBarLayout(r2, (AppBarLayout) r4, r3);
            return false;
        L6:
            if (isBottomSheet(r4) == false) goto L11;
            updateFabVisibilityForBottomSheet(r4, r3);
            return false;
        L11:
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@NonNull CoordinatorLayout r1, @NonNull View r2, int r3) {
            return onLayoutChild(r1, (FloatingActionButton) r2, r3);
        }

        public boolean onLayoutChild(@NonNull CoordinatorLayout r6, @NonNull FloatingActionButton r7, int r8) {
            List<View> r0 = r6.getDependencies(r7);
            int r1 = r0.size();
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L15;
            View r3 = r0.get(r2);
            if ((r3 instanceof AppBarLayout) == false) goto L10;
            if (updateFabVisibilityForAppBarLayout(r6, (AppBarLayout) r3, r7) == true) goto L15;
        L14:
            r2 = r2 + 1;
            goto L3
        L10:
            if (isBottomSheet(r3) == false) goto L14;
            if (updateFabVisibilityForBottomSheet(r3, r7) == false) goto L14;
        L15:
            r6.onLayoutChild(r7, r8);
            offsetIfNeeded(r6, r7);
            return true;
        }

        public void setAutoHideEnabled(boolean r1) {
            this.autoHideEnabled = r1;
        }

        @VisibleForTesting
        public void setInternalAutoHideListener(OnVisibilityChangedListener r1) {
            this.internalAutoHideListener = r1;
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context r1, AttributeSet r2) {
            super(r1, r2);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean getInsetDodgeRect(@NonNull CoordinatorLayout r1, @NonNull FloatingActionButton r2, @NonNull Rect r3) {
            return super.getInsetDodgeRect(r1, r2, r3);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean isAutoHideEnabled() {
            return super.isAutoHideEnabled();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ void onAttachedToLayoutParams(@NonNull CoordinatorLayout.d r1) {
            super.onAttachedToLayoutParams(r1);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onDependentViewChanged(CoordinatorLayout r1, @NonNull FloatingActionButton r2, View r3) {
            return super.onDependentViewChanged(r1, r2, r3);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@NonNull CoordinatorLayout r1, @NonNull FloatingActionButton r2, int r3) {
            return super.onLayoutChild(r1, r2, r3);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ void setAutoHideEnabled(boolean r1) {
            super.setAutoHideEnabled(r1);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        @VisibleForTesting
        public /* bridge */ /* synthetic */ void setInternalAutoHideListener(OnVisibilityChangedListener r1) {
            super.setInternalAutoHideListener(r1);
        }
    }

    public static abstract class OnVisibilityChangedListener {
        public OnVisibilityChangedListener() {
        }

        public void onHidden(FloatingActionButton r1) {
        }

        public void onShown(FloatingActionButton r1) {
        }
    }

    private class ShadowDelegateImpl implements ShadowViewDelegate {
        final /* synthetic */ FloatingActionButton this$0;

        ShadowDelegateImpl(FloatingActionButton r1) {
            this.this$0 = r1;
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        public float getRadius() {
            return this.this$0.getSizeDimension() / 2.0f;
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        public boolean isCompatPaddingEnabled() {
            return this.this$0.compatPadding;
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        public void setBackgroundDrawable(@Nullable Drawable r2) {
            if (r2 == null) goto L5;
            FloatingActionButton.access$101(this.this$0, r2);
            return;
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        public void setShadowPadding(int r3, int r4, int r5, int r6) {
            this.this$0.shadowPadding.set(r3, r4, r5, r6);
            FloatingActionButton r0 = this.this$0;
            r0.setPadding(r3 + FloatingActionButton.access$000(r0), r4 + FloatingActionButton.access$000(this.this$0), r5 + FloatingActionButton.access$000(this.this$0), r6 + FloatingActionButton.access$000(this.this$0));
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Size {
    }

    class TransformationCallbackWrapper<T extends FloatingActionButton> implements FloatingActionButtonImpl.InternalTransformationCallback {

        @NonNull
        private final TransformationCallback<T> listener;
        final /* synthetic */ FloatingActionButton this$0;

        TransformationCallbackWrapper(@NonNull FloatingActionButton r1, TransformationCallback<T> r2) {
            this.this$0 = r1;
            this.listener = r2;
        }

        public boolean equals(@Nullable Object r2) {
            if ((r2 instanceof TransformationCallbackWrapper) == true) goto L5;
        L7:
            return false;
        L5:
            if (((TransformationCallbackWrapper) r2).listener.equals(this.listener) == false) goto L7;
            return true;
        }

        public int hashCode() {
            return this.listener.hashCode();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalTransformationCallback
        public void onScaleChanged() {
            this.listener.onScaleChanged(this.this$0);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalTransformationCallback
        public void onTranslationChanged() {
            this.listener.onTranslationChanged(this.this$0);
        }
    }

    static {
    }

    public FloatingActionButton(@NonNull Context r2) {
        this(r2, null);
    }

    public FloatingActionButton(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.floatingActionButtonStyle);
    }

    public FloatingActionButton(@NonNull Context r12, @Nullable AttributeSet r13, int r14) {
        int r6 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(r12, r13, r14, r6), r13, r14);
        this.shadowPadding = new Rect();
        this.touchArea = new Rect();
        Context r15 = getContext();
        TypedArray r0 = ThemeEnforcement.obtainStyledAttributes(r15, r13, new int[]{android.R.attr.enabled, R.attr.backgroundTint, R.attr.backgroundTintMode, R.attr.borderWidth, R.attr.elevation, R.attr.ensureMinTouchTargetSize, R.attr.fabCustomSize, R.attr.fabSize, R.attr.hideMotionSpec, R.attr.hoveredFocusedTranslationZ, R.attr.maxImageSize, R.attr.pressedTranslationZ, R.attr.rippleColor, R.attr.shapeAppearance, R.attr.shapeAppearanceOverlay, R.attr.showMotionSpec, R.attr.useCompatPadding}, r14, r6, new int[0]);
        this.backgroundTint = MaterialResources.getColorStateList(r15, r0, 1);
        this.backgroundTintMode = ViewUtils.parseTintMode(r0.getInt(2, -1), null);
        this.rippleColor = MaterialResources.getColorStateList(r15, r0, 12);
        this.size = r0.getInt(7, -1);
        this.customSize = r0.getDimensionPixelSize(6, 0);
        this.borderWidth = r0.getDimensionPixelSize(3, 0);
        float r2 = r0.getDimension(4, 0.0f);
        float r4 = r0.getDimension(9, 0.0f);
        float r3 = r0.getDimension(11, 0.0f);
        this.compatPadding = r0.getBoolean(16, false);
        int r5 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        this.maxImageSize = r0.getDimensionPixelSize(10, 0);
        MotionSpec r8 = MotionSpec.createFromAttribute(r15, r0, 15);
        MotionSpec r9 = MotionSpec.createFromAttribute(r15, r0, 8);
        ShapeAppearanceModel r16 = ShapeAppearanceModel.builder(r15, r13, r14, r6, ShapeAppearanceModel.PILL).build();
        boolean r7 = r0.getBoolean(5, false);
        setEnabled(r0.getBoolean(0, true));
        r0.recycle();
        k r1 = new k(this);
        this.imageHelper = r1;
        r1.g(r13, r14);
        this.expandableWidgetHelper = new ExpandableWidgetHelper(this);
        getImpl().setShapeAppearance(r16);
        getImpl().initializeBackgroundDrawable(this.backgroundTint, this.backgroundTintMode, this.rippleColor, this.borderWidth);
        getImpl().setMinTouchTargetSize(r5);
        getImpl().setElevation(r2);
        getImpl().setHoveredFocusedTranslationZ(r4);
        getImpl().setPressedTranslationZ(r3);
        getImpl().setMaxImageSize(this.maxImageSize);
        getImpl().setShowMotionSpec(r8);
        getImpl().setHideMotionSpec(r9);
        getImpl().setEnsureMinTouchTargetSize(r7);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    static /* synthetic */ int access$000(FloatingActionButton r0) {
        return r0.imagePadding;
    }

    static /* synthetic */ void access$101(FloatingActionButton r0, Drawable r1) {
        super.setBackgroundDrawable(r1);
    }

    @NonNull
    private FloatingActionButtonImpl createImpl() {
        return new FloatingActionButtonImplLollipop(this, new ShadowDelegateImpl(this));
    }

    private FloatingActionButtonImpl getImpl() {
        if (this.impl != null) goto L6;
        this.impl = createImpl();
    L6:
        return this.impl;
    }

    private int getSizeDimension(int r4) {
        int r0 = this.customSize;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        Resources r1 = getResources();
        if (r4 == (-1)) goto L13;
        if (r4 == 1) goto L11;
        int r5 = R.dimen.design_fab_size_normal;
    L10:
        return r1.getDimensionPixelSize(r5);
    L11:
        r5 = R.dimen.design_fab_size_mini;
        goto L10
    L13:
        if (Math.max(r1.getConfiguration().screenWidthDp, r1.getConfiguration().screenHeightDp) >= 470) goto L16;
        return getSizeDimension(1);
    L16:
        return getSizeDimension(0);
    }

    private void offsetRectWithShadow(@NonNull Rect r4) {
        int r0 = r4.left;
        Rect r1 = this.shadowPadding;
        r4.left = r0 + r1.left;
        r4.top += r1.top;
        r4.right -= r1.right;
        r4.bottom -= r1.bottom;
    }

    private void onApplySupportImageTint() {
        Drawable r0 = getDrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        ColorStateList r1 = this.imageTint;
        if (r1 != null) goto L9;
        a.c(r0);
        return;
    L9:
        int r2 = r1.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode r3 = this.imageMode;
        if (r3 != null) goto L12;
        r3 = PorterDuff.Mode.SRC_IN;
    L12:
        r0.mutate().setColorFilter(g.e(r2, r3));
    }

    private static int resolveAdjustedSize(int r2, int r3) {
        int r0 = View.MeasureSpec.getMode(r3);
        int r4 = View.MeasureSpec.getSize(r3);
        if (r0 == Integer.MIN_VALUE) goto L11;
        if (r0 != 0) goto L6;
        return r2;
    L6:
        if (r0 != 1073741824) goto L9;
        return r4;
    L9:
        throw new IllegalArgumentException();
    L11:
        return Math.min(r2, r4);
    }

    @Nullable
    private FloatingActionButtonImpl.InternalVisibilityChangedListener wrapOnVisibilityChangedListener(@Nullable final OnVisibilityChangedListener r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return new AnonymousClass1(this, r2);
    }

    public void addOnHideAnimationListener(@NonNull Animator.AnimatorListener r2) {
        getImpl().addOnHideAnimationListener(r2);
    }

    public void addOnShowAnimationListener(@NonNull Animator.AnimatorListener r2) {
        getImpl().addOnShowAnimationListener(r2);
    }

    public void addTransformationCallback(@NonNull TransformationCallback<? extends FloatingActionButton> r3) {
        getImpl().addTransformationCallback(new TransformationCallbackWrapper(this, r3));
    }

    public void clearCustomSize() {
        setCustomSize(0);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().onDrawableStateChanged(getDrawableState());
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.backgroundTint;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.backgroundTintMode;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().getHoveredFocusedTranslationZ();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().getPressedTranslationZ();
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().getContentBackground();
    }

    @Deprecated
    public boolean getContentRect(@NonNull Rect r4) {
        if (ViewCompat.b0(this) == false) goto L6;
        r4.set(0, 0, getWidth(), getHeight());
        offsetRectWithShadow(r4);
        return true;
    L6:
        return false;
    }

    @Px
    public int getCustomSize() {
        return this.customSize;
    }

    @Override // com.google.android.material.expandable.ExpandableTransformationWidget
    public int getExpandedComponentIdHint() {
        return this.expandableWidgetHelper.getExpandedComponentIdHint();
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        return getImpl().getHideMotionSpec();
    }

    public void getMeasuredContentRect(@NonNull Rect r4) {
        r4.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        offsetRectWithShadow(r4);
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList r0 = this.rippleColor;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getDefaultColor();
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.rippleColor;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return (ShapeAppearanceModel) h.g(getImpl().getShapeAppearance());
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        return getImpl().getShowMotionSpec();
    }

    public int getSize() {
        return this.size;
    }

    int getSizeDimension() {
        return getSizeDimension(this.size);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.imageTint;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.imageMode;
    }

    public boolean getUseCompatPadding() {
        return this.compatPadding;
    }

    public void hide() {
        hide(null);
    }

    public void hide(@Nullable OnVisibilityChangedListener r2) {
        hide(r2, true);
    }

    void hide(@Nullable OnVisibilityChangedListener r2, boolean r3) {
        getImpl().hide(wrapOnVisibilityChangedListener(r2), r3);
    }

    @Override // com.google.android.material.expandable.ExpandableWidget
    public boolean isExpanded() {
        return this.expandableWidgetHelper.isExpanded();
    }

    public boolean isOrWillBeHidden() {
        return getImpl().isOrWillBeHidden();
    }

    public boolean isOrWillBeShown() {
        return getImpl().isOrWillBeShown();
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().jumpDrawableToCurrentState();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        int r0 = getSizeDimension();
        this.imagePadding = (r0 - this.maxImageSize) / 2;
        getImpl().updatePadding();
        int r5 = Math.min(resolveAdjustedSize(r0, r3), resolveAdjustedSize(r0, r4));
        Rect r6 = this.shadowPadding;
        setMeasuredDimension((r6.left + r5) + r6.right, (r5 + r6.top) + r6.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof ExtendableSavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        ExtendableSavedState r4 = (ExtendableSavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        this.expandableWidgetHelper.onRestoreInstanceState((Bundle) h.g(r4.extendableStates.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable r0 = super.onSaveInstanceState();
        if (r0 != null) goto L5;
        r0 = new Bundle();
    L5:
        ExtendableSavedState r1 = new ExtendableSavedState(r0);
        r1.extendableStates.put("expandableWidgetHelper", this.expandableWidgetHelper.onSaveInstanceState());
        return r1;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent r4) {
        if (r4.getAction() != 0) goto L11;
        if (getContentRect(this.touchArea) == false) goto L11;
        if (this.touchArea.contains((int) r4.getX(), (int) r4.getY()) == true) goto L11;
        return false;
    L11:
        return super.onTouchEvent(r4);
    }

    public void removeOnHideAnimationListener(@NonNull Animator.AnimatorListener r2) {
        getImpl().removeOnHideAnimationListener(r2);
    }

    public void removeOnShowAnimationListener(@NonNull Animator.AnimatorListener r2) {
        getImpl().removeOnShowAnimationListener(r2);
    }

    public void removeTransformationCallback(@NonNull TransformationCallback<? extends FloatingActionButton> r3) {
        getImpl().removeTransformationCallback(new TransformationCallbackWrapper(this, r3));
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r2) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int r2) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList r2) {
        if (this.backgroundTint == r2) goto L6;
        this.backgroundTint = r2;
        getImpl().setBackgroundTintList(r2);
        return;
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
        if (this.backgroundTintMode == r2) goto L6;
        this.backgroundTintMode = r2;
        getImpl().setBackgroundTintMode(r2);
        return;
    }

    public void setCompatElevation(float r2) {
        getImpl().setElevation(r2);
    }

    public void setCompatElevationResource(@DimenRes int r2) {
        setCompatElevation(getResources().getDimension(r2));
    }

    public void setCompatHoveredFocusedTranslationZ(float r2) {
        getImpl().setHoveredFocusedTranslationZ(r2);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int r2) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(r2));
    }

    public void setCompatPressedTranslationZ(float r2) {
        getImpl().setPressedTranslationZ(r2);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int r2) {
        setCompatPressedTranslationZ(getResources().getDimension(r2));
    }

    public void setCustomSize(@Px int r2) {
        if (r2 < 0) goto L8;
        if (r2 == this.customSize) goto L9;
        this.customSize = r2;
        requestLayout();
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float r2) {
        super.setElevation(r2);
        getImpl().updateShapeElevation(r2);
    }

    public void setEnsureMinTouchTargetSize(boolean r2) {
        if (r2 == getImpl().getEnsureMinTouchTargetSize()) goto L6;
        getImpl().setEnsureMinTouchTargetSize(r2);
        requestLayout();
        return;
    }

    @Override // com.google.android.material.expandable.ExpandableWidget
    public boolean setExpanded(boolean r2) {
        return this.expandableWidgetHelper.setExpanded(r2);
    }

    @Override // com.google.android.material.expandable.ExpandableTransformationWidget
    public void setExpandedComponentIdHint(@IdRes int r2) {
        this.expandableWidgetHelper.setExpandedComponentIdHint(r2);
    }

    public void setHideMotionSpec(@Nullable MotionSpec r2) {
        getImpl().setHideMotionSpec(r2);
    }

    public void setHideMotionSpecResource(@AnimatorRes int r2) {
        setHideMotionSpec(MotionSpec.createFromResource(getContext(), r2));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r2) {
        if (getDrawable() == r2) goto L8;
        super.setImageDrawable(r2);
        getImpl().updateImageMatrixScale();
        if (this.imageTint == null) goto L9;
        onApplySupportImageTint();
        return;
    L9:
        return;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int r2) {
        this.imageHelper.i(r2);
        onApplySupportImageTint();
    }

    public void setRippleColor(@ColorInt int r1) {
        setRippleColor(ColorStateList.valueOf(r1));
    }

    public void setRippleColor(@Nullable ColorStateList r2) {
        if (this.rippleColor == r2) goto L6;
        this.rippleColor = r2;
        getImpl().setRippleColor(this.rippleColor);
        return;
    }

    @Override // android.view.View
    public void setScaleX(float r1) {
        super.setScaleX(r1);
        getImpl().onScaleChanged();
    }

    @Override // android.view.View
    public void setScaleY(float r1) {
        super.setScaleY(r1);
        getImpl().onScaleChanged();
    }

    @RestrictTo
    @VisibleForTesting
    public void setShadowPaddingEnabled(boolean r2) {
        getImpl().setShadowPaddingEnabled(r2);
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel r2) {
        getImpl().setShapeAppearance(r2);
    }

    public void setShowMotionSpec(@Nullable MotionSpec r2) {
        getImpl().setShowMotionSpec(r2);
    }

    public void setShowMotionSpecResource(@AnimatorRes int r2) {
        setShowMotionSpec(MotionSpec.createFromResource(getContext(), r2));
    }

    public void setSize(int r2) {
        this.customSize = 0;
        if (r2 == this.size) goto L6;
        this.size = r2;
        requestLayout();
        return;
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList r1) {
        setBackgroundTintList(r1);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode r1) {
        setBackgroundTintMode(r1);
    }

    public void setSupportImageTintList(@Nullable ColorStateList r2) {
        if (this.imageTint == r2) goto L6;
        this.imageTint = r2;
        onApplySupportImageTint();
        return;
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode r2) {
        if (this.imageMode == r2) goto L6;
        this.imageMode = r2;
        onApplySupportImageTint();
        return;
    }

    @Override // android.view.View
    public void setTranslationX(float r1) {
        super.setTranslationX(r1);
        getImpl().onTranslationChanged();
    }

    @Override // android.view.View
    public void setTranslationY(float r1) {
        super.setTranslationY(r1);
        getImpl().onTranslationChanged();
    }

    @Override // android.view.View
    public void setTranslationZ(float r1) {
        super.setTranslationZ(r1);
        getImpl().onTranslationChanged();
    }

    public void setUseCompatPadding(boolean r2) {
        if (this.compatPadding == r2) goto L6;
        this.compatPadding = r2;
        getImpl().onCompatShadowChanged();
        return;
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return getImpl().getEnsureMinTouchTargetSize();
    }

    public void show() {
        show(null);
    }

    public void show(@Nullable OnVisibilityChangedListener r2) {
        show(r2, true);
    }

    void show(@Nullable OnVisibilityChangedListener r2, boolean r3) {
        getImpl().show(wrapOnVisibilityChangedListener(r2), r3);
    }
}
