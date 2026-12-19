package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.a;
import androidx.core.util.h;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ImageMatrixProperty;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.internal.StateListAnimator;
import com.google.android.material.ripple.RippleDrawableCompat;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
class FloatingActionButtonImpl {
    static final TimeInterpolator ELEVATION_ANIM_INTERPOLATOR = null;
    static final int[] EMPTY_STATE_SET = null;
    static final int[] ENABLED_STATE_SET = null;
    static final int[] FOCUSED_ENABLED_STATE_SET = null;
    static final int[] HOVERED_ENABLED_STATE_SET = null;
    static final int[] HOVERED_FOCUSED_ENABLED_STATE_SET = null;
    static final int[] PRESSED_ENABLED_STATE_SET = null;
    private int animState;

    @Nullable
    BorderDrawable borderDrawable;

    @Nullable
    Drawable contentBackground;

    @Nullable
    private Animator currentAnimator;

    @Nullable
    private MotionSpec defaultHideMotionSpec;

    @Nullable
    private MotionSpec defaultShowMotionSpec;
    float elevation;
    boolean ensureMinTouchTargetSize;
    private ArrayList<Animator.AnimatorListener> hideListeners;

    @Nullable
    private MotionSpec hideMotionSpec;
    float hoveredFocusedTranslationZ;
    private float imageMatrixScale;
    private int maxImageSize;
    int minTouchTargetSize;

    @Nullable
    private ViewTreeObserver.OnPreDrawListener preDrawListener;
    float pressedTranslationZ;

    @Nullable
    Drawable rippleDrawable;
    private float rotation;
    boolean shadowPaddingEnabled;
    final ShadowViewDelegate shadowViewDelegate;

    @Nullable
    ShapeAppearanceModel shapeAppearance;

    @Nullable
    MaterialShapeDrawable shapeDrawable;
    private ArrayList<Animator.AnimatorListener> showListeners;

    @Nullable
    private MotionSpec showMotionSpec;

    @NonNull
    private final StateListAnimator stateListAnimator;
    private final Matrix tmpMatrix;
    private final Rect tmpRect;
    private final RectF tmpRectF1;
    private final RectF tmpRectF2;
    private ArrayList<InternalTransformationCallback> transformationCallbacks;
    final FloatingActionButton view;

    private class DisabledElevationAnimation extends ShadowAnimatorImpl {
        final /* synthetic */ FloatingActionButtonImpl this$0;

        DisabledElevationAnimation(FloatingActionButtonImpl r2) {
            this.this$0 = r2;
            super(r2, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        protected float getTargetShadowSize() {
            return 0.0f;
        }
    }

    private class ElevateToHoveredFocusedTranslationZAnimation extends ShadowAnimatorImpl {
        final /* synthetic */ FloatingActionButtonImpl this$0;

        ElevateToHoveredFocusedTranslationZAnimation(FloatingActionButtonImpl r2) {
            this.this$0 = r2;
            super(r2, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        protected float getTargetShadowSize() {
            FloatingActionButtonImpl r0 = this.this$0;
            return r0.elevation + r0.hoveredFocusedTranslationZ;
        }
    }

    private class ElevateToPressedTranslationZAnimation extends ShadowAnimatorImpl {
        final /* synthetic */ FloatingActionButtonImpl this$0;

        ElevateToPressedTranslationZAnimation(FloatingActionButtonImpl r2) {
            this.this$0 = r2;
            super(r2, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        protected float getTargetShadowSize() {
            FloatingActionButtonImpl r0 = this.this$0;
            return r0.elevation + r0.pressedTranslationZ;
        }
    }

    interface InternalTransformationCallback {
        void onScaleChanged();

        void onTranslationChanged();
    }

    interface InternalVisibilityChangedListener {
        void onHidden();

        void onShown();
    }

    private class ResetElevationAnimation extends ShadowAnimatorImpl {
        final /* synthetic */ FloatingActionButtonImpl this$0;

        ResetElevationAnimation(FloatingActionButtonImpl r2) {
            this.this$0 = r2;
            super(r2, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        protected float getTargetShadowSize() {
            return this.this$0.elevation;
        }
    }

    private abstract class ShadowAnimatorImpl extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        private float shadowSizeEnd;
        private float shadowSizeStart;
        final /* synthetic */ FloatingActionButtonImpl this$0;
        private boolean validValues;

        private ShadowAnimatorImpl(FloatingActionButtonImpl r1) {
            this.this$0 = r1;
        }

        /* synthetic */ ShadowAnimatorImpl(FloatingActionButtonImpl r1, AnonymousClass1 r2) {
            this(r1);
        }

        protected abstract float getTargetShadowSize();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.this$0.updateShapeElevation((int) this.shadowSizeEnd);
            this.validValues = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator r4) {
            if (this.validValues == true) goto L9;
            MaterialShapeDrawable r0 = this.this$0.shapeDrawable;
            if (r0 != null) goto L7;
            float r1 = 0.0f;
        L8:
            this.shadowSizeStart = r1;
            this.shadowSizeEnd = getTargetShadowSize();
            this.validValues = true;
            goto L9
        L7:
            r1 = r0.getElevation();
        L9:
            FloatingActionButtonImpl r2 = this.this$0;
            float r3 = this.shadowSizeStart;
            r2.updateShapeElevation((int) (r3 + ((this.shadowSizeEnd - r3) * r4.getAnimatedFraction())));
        }
    }

    static {
        ELEVATION_ANIM_INTERPOLATOR = AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
        PRESSED_ENABLED_STATE_SET = new int[]{R.attr.state_pressed, R.attr.state_enabled};
        HOVERED_FOCUSED_ENABLED_STATE_SET = new int[]{R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
        FOCUSED_ENABLED_STATE_SET = new int[]{R.attr.state_focused, R.attr.state_enabled};
        HOVERED_ENABLED_STATE_SET = new int[]{R.attr.state_hovered, R.attr.state_enabled};
        ENABLED_STATE_SET = new int[]{R.attr.state_enabled};
        EMPTY_STATE_SET = new int[0];
    }

    FloatingActionButtonImpl(FloatingActionButton r3, ShadowViewDelegate r4) {
        this.shadowPaddingEnabled = true;
        this.imageMatrixScale = 1.0f;
        this.tmpRect = new Rect();
        this.tmpRectF1 = new RectF();
        this.tmpRectF2 = new RectF();
        this.tmpMatrix = new Matrix();
        this.view = r3;
        this.shadowViewDelegate = r4;
        StateListAnimator r5 = new StateListAnimator();
        this.stateListAnimator = r5;
        r5.addState(PRESSED_ENABLED_STATE_SET, createElevationAnimator(new ElevateToPressedTranslationZAnimation(this)));
        r5.addState(HOVERED_FOCUSED_ENABLED_STATE_SET, createElevationAnimator(new ElevateToHoveredFocusedTranslationZAnimation(this)));
        r5.addState(FOCUSED_ENABLED_STATE_SET, createElevationAnimator(new ElevateToHoveredFocusedTranslationZAnimation(this)));
        r5.addState(HOVERED_ENABLED_STATE_SET, createElevationAnimator(new ElevateToHoveredFocusedTranslationZAnimation(this)));
        r5.addState(ENABLED_STATE_SET, createElevationAnimator(new ResetElevationAnimation(this)));
        r5.addState(EMPTY_STATE_SET, createElevationAnimator(new DisabledElevationAnimation(this)));
        this.rotation = r3.getRotation();
    }

    static /* synthetic */ int access$002(FloatingActionButtonImpl r0, int r1) {
        r0.animState = r1;
        return r1;
    }

    static /* synthetic */ Animator access$102(FloatingActionButtonImpl r0, Animator r1) {
        r0.currentAnimator = r1;
        return r1;
    }

    static /* synthetic */ float access$202(FloatingActionButtonImpl r0, float r1) {
        r0.imageMatrixScale = r1;
        return r1;
    }

    private void calculateImageMatrixFromScale(float r6, @NonNull Matrix r7) {
        r7.reset();
        Drawable r0 = this.view.getDrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.maxImageSize == 0) goto L9;
        RectF r1 = this.tmpRectF1;
        RectF r2 = this.tmpRectF2;
        r1.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int r3 = this.maxImageSize;
        r2.set(0.0f, 0.0f, r3, r3);
        r7.setRectToRect(r1, r2, Matrix.ScaleToFit.CENTER);
        int r4 = this.maxImageSize;
        r7.postScale(r6, r6, r4 / 2.0f, r4 / 2.0f);
        return;
    }

    @NonNull
    private AnimatorSet createAnimator(@NonNull MotionSpec r7, float r8, float r9, float r10) {
        ArrayList r0 = new ArrayList();
        ObjectAnimator r11 = ObjectAnimator.ofFloat(this.view, View.ALPHA, new float[]{r8});
        r7.getTiming("opacity").apply(r11);
        r0.add(r11);
        ObjectAnimator r12 = ObjectAnimator.ofFloat(this.view, View.SCALE_X, new float[]{r9});
        r7.getTiming("scale").apply(r12);
        workAroundOreoBug(r12);
        r0.add(r12);
        ObjectAnimator r13 = ObjectAnimator.ofFloat(this.view, View.SCALE_Y, new float[]{r9});
        r7.getTiming("scale").apply(r13);
        workAroundOreoBug(r13);
        r0.add(r13);
        calculateImageMatrixFromScale(r10, this.tmpMatrix);
        ObjectAnimator r14 = ObjectAnimator.ofObject(this.view, new ImageMatrixProperty(), new AnonymousClass3(this), new Matrix[]{new Matrix(this.tmpMatrix)});
        r7.getTiming("iconScale").apply(r14);
        r0.add(r14);
        AnimatorSet r15 = new AnimatorSet();
        AnimatorSetCompat.playTogether(r15, r0);
        return r15;
    }

    @NonNull
    private ValueAnimator createElevationAnimator(@NonNull ShadowAnimatorImpl r4) {
        ValueAnimator r0 = new ValueAnimator();
        r0.setInterpolator(ELEVATION_ANIM_INTERPOLATOR);
        r0.setDuration(100);
        r0.addListener(r4);
        r0.addUpdateListener(r4);
        r0.setFloatValues(new float[]{0.0f, 1.0f});
        return r0;
    }

    private MotionSpec getDefaultHideMotionSpec() {
        if (this.defaultHideMotionSpec != null) goto L6;
        this.defaultHideMotionSpec = MotionSpec.createFromResource(this.view.getContext(), com.live.party.R.animator.design_fab_hide_motion_spec);
    L6:
        return (MotionSpec) h.g(this.defaultHideMotionSpec);
    }

    private MotionSpec getDefaultShowMotionSpec() {
        if (this.defaultShowMotionSpec != null) goto L6;
        this.defaultShowMotionSpec = MotionSpec.createFromResource(this.view.getContext(), com.live.party.R.animator.design_fab_show_motion_spec);
    L6:
        return (MotionSpec) h.g(this.defaultShowMotionSpec);
    }

    @NonNull
    private ViewTreeObserver.OnPreDrawListener getOrCreatePreDrawListener() {
        if (this.preDrawListener != null) goto L6;
        this.preDrawListener = new AnonymousClass5(this);
    L6:
        return this.preDrawListener;
    }

    private boolean shouldAnimateVisibilityChange() {
        if (ViewCompat.b0(this.view) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.view.isInEditMode() == true) goto L7;
        return true;
    }

    private void workAroundOreoBug(ObjectAnimator r3) {
        if (Build.VERSION.SDK_INT == 26) goto L5;
        return;
    L5:
        r3.setEvaluator(new AnonymousClass4(this));
    }

    public void addOnHideAnimationListener(@NonNull Animator.AnimatorListener r2) {
        if (this.hideListeners != null) goto L5;
        this.hideListeners = new ArrayList();
    L5:
        this.hideListeners.add(r2);
    }

    void addOnShowAnimationListener(@NonNull Animator.AnimatorListener r2) {
        if (this.showListeners != null) goto L5;
        this.showListeners = new ArrayList();
    L5:
        this.showListeners.add(r2);
    }

    void addTransformationCallback(@NonNull InternalTransformationCallback r2) {
        if (this.transformationCallbacks != null) goto L5;
        this.transformationCallbacks = new ArrayList();
    L5:
        this.transformationCallbacks.add(r2);
    }

    MaterialShapeDrawable createShapeDrawable() {
        return new MaterialShapeDrawable((ShapeAppearanceModel) h.g(this.shapeAppearance));
    }

    @Nullable
    final Drawable getContentBackground() {
        return this.contentBackground;
    }

    float getElevation() {
        return this.elevation;
    }

    boolean getEnsureMinTouchTargetSize() {
        return this.ensureMinTouchTargetSize;
    }

    @Nullable
    final MotionSpec getHideMotionSpec() {
        return this.hideMotionSpec;
    }

    float getHoveredFocusedTranslationZ() {
        return this.hoveredFocusedTranslationZ;
    }

    void getPadding(@NonNull Rect r6) {
        if (this.ensureMinTouchTargetSize == false) goto L5;
        int r0 = (this.minTouchTargetSize - this.view.getSizeDimension()) / 2;
    L7:
        if (this.shadowPaddingEnabled == false) goto L9;
        float r1 = getElevation() + this.pressedTranslationZ;
    L10:
        int r2 = Math.max(r0, (int) Math.ceil(r1));
        int r3 = Math.max(r0, (int) Math.ceil(r1 * 1.5f));
        r6.set(r2, r3, r2, r3);
        return;
    L9:
        r1 = 0.0f;
        goto L10
    L5:
        r0 = 0;
        goto L7
    }

    float getPressedTranslationZ() {
        return this.pressedTranslationZ;
    }

    @Nullable
    final ShapeAppearanceModel getShapeAppearance() {
        return this.shapeAppearance;
    }

    @Nullable
    final MotionSpec getShowMotionSpec() {
        return this.showMotionSpec;
    }

    void hide(@Nullable final InternalVisibilityChangedListener r3, final boolean r4) {
        if (isOrWillBeHidden() == false) goto L5;
        return;
    L5:
        Animator r0 = this.currentAnimator;
        if (r0 == null) goto L9;
        r0.cancel();
    L9:
        if (shouldAnimateVisibilityChange() == false) goto L21;
        MotionSpec r1 = this.hideMotionSpec;
        if (r1 != null) goto L14;
        r1 = getDefaultHideMotionSpec();
    L14:
        AnimatorSet r2 = createAnimator(r1, 0.0f, 0.0f, 0.0f);
        r2.addListener(new AnonymousClass1(this, r4, r3));
        ArrayList<Animator.AnimatorListener> r5 = this.hideListeners;
        if (r5 == null) goto L20;
        Iterator<Animator.AnimatorListener> r6 = r5.iterator();
    L18:
        if (r6.hasNext() == false) goto L20;
        r2.addListener(r6.next());
    L20:
        r2.start();
        return;
    L21:
        FloatingActionButton r7 = this.view;
        if (r4 == false) goto L24;
        int r8 = 8;
    L25:
        r7.internalSetVisibility(r8, r4);
        if (r3 == null) goto L31;
        r3.onHidden();
        return;
    L31:
        return;
    L24:
        r8 = 4;
        goto L25
    }

    void initializeBackgroundDrawable(ColorStateList r1, @Nullable PorterDuff.Mode r2, ColorStateList r3, int r4) {
        MaterialShapeDrawable r5 = createShapeDrawable();
        this.shapeDrawable = r5;
        r5.setTintList(r1);
        if (r2 == null) goto L5;
        this.shapeDrawable.setTintMode(r2);
    L5:
        this.shapeDrawable.setShadowColor(-12303292);
        this.shapeDrawable.initializeElevationOverlay(this.view.getContext());
        RippleDrawableCompat r6 = new RippleDrawableCompat(this.shapeDrawable.getShapeAppearanceModel());
        r6.setTintList(RippleUtils.sanitizeRippleDrawableColor(r3));
        this.rippleDrawable = r6;
        this.contentBackground = new LayerDrawable(new Drawable[]{(Drawable) h.g(this.shapeDrawable), r6});
    }

    boolean isOrWillBeHidden() {
        if (this.view.getVisibility() != 0) goto L9;
        if (this.animState != 1) goto L12;
        return true;
    L12:
        return false;
    L9:
        if (this.animState == 2) goto L13;
        return true;
    L13:
        return false;
    }

    boolean isOrWillBeShown() {
        if (this.view.getVisibility() == 0) goto L9;
        if (this.animState != 2) goto L12;
        return true;
    L12:
        return false;
    L9:
        if (this.animState == 1) goto L13;
        return true;
    L13:
        return false;
    }

    void jumpDrawableToCurrentState() {
        this.stateListAnimator.jumpToCurrentState();
    }

    void onAttachedToWindow() {
        MaterialShapeDrawable r0 = this.shapeDrawable;
        if (r0 == null) goto L6;
        MaterialShapeUtils.setParentAbsoluteElevation(this.view, r0);
    L6:
        if (requirePreDrawListener() == false) goto L9;
        this.view.getViewTreeObserver().addOnPreDrawListener(getOrCreatePreDrawListener());
        return;
    }

    void onCompatShadowChanged() {
    }

    void onDetachedFromWindow() {
        ViewTreeObserver r0 = this.view.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener r1 = this.preDrawListener;
        if (r1 == null) goto L6;
        r0.removeOnPreDrawListener(r1);
        this.preDrawListener = null;
        return;
    }

    void onDrawableStateChanged(int[] r2) {
        this.stateListAnimator.setState(r2);
    }

    void onElevationsChanged(float r1, float r2, float r3) {
        updatePadding();
        updateShapeElevation(r1);
    }

    void onPaddingUpdated(@NonNull Rect r8) {
        h.h(this.contentBackground, "Didn't initialize content background");
        if (shouldAddPadding() == false) goto L5;
        Drawable r0 = new InsetDrawable(this.contentBackground, r8.left, r8.top, r8.right, r8.bottom);
        ShadowViewDelegate r9 = this.shadowViewDelegate;
    L6:
        r9.setBackgroundDrawable(r0);
        return;
    L5:
        r9 = this.shadowViewDelegate;
        r0 = this.contentBackground;
        goto L6
    }

    void onPreDraw() {
        float r0 = this.view.getRotation();
        if (this.rotation == r0) goto L6;
        this.rotation = r0;
        updateFromViewRotation();
        return;
    }

    void onScaleChanged() {
        ArrayList<InternalTransformationCallback> r0 = this.transformationCallbacks;
        if (r0 == null) goto L8;
        Iterator<InternalTransformationCallback> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().onScaleChanged();
        goto L6
    L10:
        return;
    }

    void onTranslationChanged() {
        ArrayList<InternalTransformationCallback> r0 = this.transformationCallbacks;
        if (r0 == null) goto L8;
        Iterator<InternalTransformationCallback> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().onTranslationChanged();
        goto L6
    L10:
        return;
    }

    public void removeOnHideAnimationListener(@NonNull Animator.AnimatorListener r2) {
        ArrayList<Animator.AnimatorListener> r0 = this.hideListeners;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.remove(r2);
    }

    void removeOnShowAnimationListener(@NonNull Animator.AnimatorListener r2) {
        ArrayList<Animator.AnimatorListener> r0 = this.showListeners;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.remove(r2);
    }

    void removeTransformationCallback(@NonNull InternalTransformationCallback r2) {
        ArrayList<InternalTransformationCallback> r0 = this.transformationCallbacks;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.remove(r2);
    }

    boolean requirePreDrawListener() {
        return true;
    }

    void setBackgroundTintList(@Nullable ColorStateList r2) {
        MaterialShapeDrawable r0 = this.shapeDrawable;
        if (r0 == null) goto L5;
        r0.setTintList(r2);
    L5:
        BorderDrawable r1 = this.borderDrawable;
        if (r1 == null) goto L9;
        r1.setBorderTint(r2);
        return;
    }

    void setBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
        MaterialShapeDrawable r0 = this.shapeDrawable;
        if (r0 == null) goto L6;
        r0.setTintMode(r2);
        return;
    }

    final void setElevation(float r3) {
        if (this.elevation == r3) goto L6;
        this.elevation = r3;
        onElevationsChanged(r3, this.hoveredFocusedTranslationZ, this.pressedTranslationZ);
        return;
    }

    void setEnsureMinTouchTargetSize(boolean r1) {
        this.ensureMinTouchTargetSize = r1;
    }

    final void setHideMotionSpec(@Nullable MotionSpec r1) {
        this.hideMotionSpec = r1;
    }

    final void setHoveredFocusedTranslationZ(float r3) {
        if (this.hoveredFocusedTranslationZ == r3) goto L6;
        this.hoveredFocusedTranslationZ = r3;
        onElevationsChanged(this.elevation, r3, this.pressedTranslationZ);
        return;
    }

    final void setImageMatrixScale(float r2) {
        this.imageMatrixScale = r2;
        Matrix r0 = this.tmpMatrix;
        calculateImageMatrixFromScale(r2, r0);
        this.view.setImageMatrix(r0);
    }

    final void setMaxImageSize(int r2) {
        if (this.maxImageSize == r2) goto L6;
        this.maxImageSize = r2;
        updateImageMatrixScale();
        return;
    }

    void setMinTouchTargetSize(int r1) {
        this.minTouchTargetSize = r1;
    }

    final void setPressedTranslationZ(float r3) {
        if (this.pressedTranslationZ == r3) goto L6;
        this.pressedTranslationZ = r3;
        onElevationsChanged(this.elevation, this.hoveredFocusedTranslationZ, r3);
        return;
    }

    void setRippleColor(@Nullable ColorStateList r2) {
        Drawable r0 = this.rippleDrawable;
        if (r0 == null) goto L6;
        a.o(r0, RippleUtils.sanitizeRippleDrawableColor(r2));
        return;
    }

    void setShadowPaddingEnabled(boolean r1) {
        this.shadowPaddingEnabled = r1;
        updatePadding();
    }

    final void setShapeAppearance(@NonNull ShapeAppearanceModel r3) {
        this.shapeAppearance = r3;
        MaterialShapeDrawable r0 = this.shapeDrawable;
        if (r0 == null) goto L5;
        r0.setShapeAppearanceModel(r3);
    L5:
        Object r1 = this.rippleDrawable;
        if ((r1 instanceof Shapeable) == false) goto L8;
        ((Shapeable) r1).setShapeAppearanceModel(r3);
    L8:
        BorderDrawable r2 = this.borderDrawable;
        if (r2 == null) goto L12;
        r2.setShapeAppearanceModel(r3);
        return;
    }

    final void setShowMotionSpec(@Nullable MotionSpec r1) {
        this.showMotionSpec = r1;
    }

    boolean shouldAddPadding() {
        return true;
    }

    final boolean shouldExpandBoundsForA11y() {
        if (this.ensureMinTouchTargetSize == true) goto L5;
    L8:
        return true;
    L5:
        if (this.view.getSizeDimension() >= this.minTouchTargetSize) goto L8;
        return false;
    }

    void show(@Nullable final InternalVisibilityChangedListener r4, final boolean r5) {
        if (isOrWillBeShown() == false) goto L5;
        return;
    L5:
        Animator r0 = this.currentAnimator;
        if (r0 == null) goto L9;
        r0.cancel();
    L9:
        if (shouldAnimateVisibilityChange() == true) goto L11;
        this.view.internalSetVisibility(0, r5);
        this.view.setAlpha(1.0f);
        this.view.setScaleY(1.0f);
        this.view.setScaleX(1.0f);
        setImageMatrixScale(1.0f);
        if (r4 == null) goto L30;
        r4.onShown();
        return;
    L30:
        return;
    L11:
        if (this.view.getVisibility() == 0) goto L13;
        this.view.setAlpha(0.0f);
        this.view.setScaleY(0.0f);
        this.view.setScaleX(0.0f);
        setImageMatrixScale(0.0f);
    L13:
        MotionSpec r1 = this.showMotionSpec;
        if (r1 != null) goto L17;
        r1 = getDefaultShowMotionSpec();
    L17:
        AnimatorSet r2 = createAnimator(r1, 1.0f, 1.0f, 1.0f);
        r2.addListener(new AnonymousClass2(this, r5, r4));
        ArrayList<Animator.AnimatorListener> r6 = this.showListeners;
        if (r6 == null) goto L23;
        Iterator<Animator.AnimatorListener> r7 = r6.iterator();
    L21:
        if (r7.hasNext() == false) goto L23;
        r2.addListener(r7.next());
    L23:
        r2.start();
    }

    void updateFromViewRotation() {
        MaterialShapeDrawable r0 = this.shapeDrawable;
        if (r0 == null) goto L6;
        r0.setShadowCompatRotation((int) this.rotation);
        return;
    }

    final void updateImageMatrixScale() {
        setImageMatrixScale(this.imageMatrixScale);
    }

    final void updatePadding() {
        Rect r0 = this.tmpRect;
        getPadding(r0);
        onPaddingUpdated(r0);
        this.shadowViewDelegate.setShadowPadding(r0.left, r0.top, r0.right, r0.bottom);
    }

    void updateShapeElevation(float r2) {
        MaterialShapeDrawable r0 = this.shapeDrawable;
        if (r0 == null) goto L6;
        r0.setElevation(r2);
        return;
    }
}
