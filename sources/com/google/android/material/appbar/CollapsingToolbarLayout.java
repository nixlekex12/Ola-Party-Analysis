package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    private static final int DEF_STYLE_RES = 2131952379;

    @NonNull
    final CollapsingTextHelper collapsingTextHelper;
    private boolean collapsingTitleEnabled;

    @Nullable
    private Drawable contentScrim;
    int currentOffset;
    private boolean drawCollapsingTitle;
    private View dummyView;
    private int expandedMarginBottom;
    private int expandedMarginEnd;
    private int expandedMarginStart;
    private int expandedMarginTop;

    @Nullable
    WindowInsetsCompat lastInsets;
    private AppBarLayout.OnOffsetChangedListener onOffsetChangedListener;
    private boolean refreshToolbar;
    private int scrimAlpha;
    private long scrimAnimationDuration;
    private ValueAnimator scrimAnimator;
    private int scrimVisibleHeightTrigger;
    private boolean scrimsAreShown;

    @Nullable
    Drawable statusBarScrim;
    private final Rect tmpRect;

    @Nullable
    private ViewGroup toolbar;

    @Nullable
    private View toolbarDirectChild;
    private int toolbarId;

    public static class LayoutParams extends FrameLayout.LayoutParams {
        int collapseMode;
        float parallaxMult;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(int r1, int r2, int r3) {
            super(r1, r2, r3);
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(Context r3, AttributeSet r4) {
            super(r3, r4);
            this.parallaxMult = 0.5f;
            TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.layout_collapseMode, R.attr.layout_collapseParallaxMultiplier});
            this.collapseMode = r5.getInt(0, 0);
            setParallaxMultiplier(r5.getFloat(1, 0.5f));
            r5.recycle();
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams r1) {
            super(r1);
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams r1) {
            super(r1);
            this.parallaxMult = 0.5f;
        }

        @RequiresApi
        public LayoutParams(@NonNull FrameLayout.LayoutParams r1) {
            super(r1);
            this.parallaxMult = 0.5f;
        }

        public int getCollapseMode() {
            return this.collapseMode;
        }

        public float getParallaxMultiplier() {
            return this.parallaxMult;
        }

        public void setCollapseMode(int r1) {
            this.collapseMode = r1;
        }

        public void setParallaxMultiplier(float r1) {
            this.parallaxMult = r1;
        }
    }

    private class OffsetUpdateListener implements AppBarLayout.OnOffsetChangedListener {
        final /* synthetic */ CollapsingToolbarLayout this$0;

        OffsetUpdateListener(CollapsingToolbarLayout r1) {
            this.this$0 = r1;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout r9, int r10) {
            CollapsingToolbarLayout r11 = this.this$0;
            r11.currentOffset = r10;
            WindowInsetsCompat r12 = r11.lastInsets;
            if (r12 == null) goto L5;
            int r13 = r12.l();
        L6:
            int r1 = this.this$0.getChildCount();
            int r2 = 0;
        L7:
            if (r2 >= r1) goto L17;
            View r3 = this.this$0.getChildAt(r2);
            LayoutParams r4 = (LayoutParams) r3.getLayoutParams();
            ViewOffsetHelper r5 = CollapsingToolbarLayout.getViewOffsetHelper(r3);
            int r6 = r4.collapseMode;
            if (r6 != 1) goto L11;
            int r7 = androidx.core.math.a.b(-r10, 0, this.this$0.getMaxOffsetForPinChild(r3));
        L15:
            r5.setTopAndBottomOffset(r7);
        L16:
            r2 = r2 + 1;
            goto L7
        L11:
            if (r6 != 2) goto L16;
            r7 = Math.round((-r10) * r4.parallaxMult);
            goto L15
        L17:
            this.this$0.updateScrimVisibility();
            CollapsingToolbarLayout r0 = this.this$0;
            if (r0.statusBarScrim == null) goto L21;
            if (r13 <= 0) goto L21;
            ViewCompat.o0(r0);
        L21:
            this.this$0.collapsingTextHelper.setExpansionFraction(Math.abs(r10) / ((this.this$0.getHeight() - ViewCompat.H(this.this$0)) - r13));
            return;
        L5:
            r13 = 0;
            goto L6
        }
    }

    static {
    }

    public CollapsingToolbarLayout(@NonNull Context r2) {
        this(r2, null);
    }

    public CollapsingToolbarLayout(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.collapsingToolbarLayoutStyle);
    }

    public CollapsingToolbarLayout(@NonNull Context r10, @Nullable AttributeSet r11, int r12) {
        int r4 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(r10, r11, r12, r4), r11, r12);
        this.refreshToolbar = true;
        this.tmpRect = new Rect();
        this.scrimVisibleHeightTrigger = -1;
        Context r0 = getContext();
        CollapsingTextHelper r7 = new CollapsingTextHelper(this);
        this.collapsingTextHelper = r7;
        r7.setTextSizeInterpolator(AnimationUtils.DECELERATE_INTERPOLATOR);
        TypedArray r13 = ThemeEnforcement.obtainStyledAttributes(r0, r11, new int[]{R.attr.collapsedTitleGravity, R.attr.collapsedTitleTextAppearance, R.attr.contentScrim, R.attr.expandedTitleGravity, R.attr.expandedTitleMargin, R.attr.expandedTitleMarginBottom, R.attr.expandedTitleMarginEnd, R.attr.expandedTitleMarginStart, R.attr.expandedTitleMarginTop, R.attr.expandedTitleTextAppearance, R.attr.maxLines, R.attr.scrimAnimationDuration, R.attr.scrimVisibleHeightTrigger, R.attr.statusBarScrim, R.attr.title, R.attr.titleEnabled, R.attr.toolbarId}, r12, r4, new int[0]);
        r7.setExpandedTextGravity(r13.getInt(3, 8388691));
        r7.setCollapsedTextGravity(r13.getInt(0, 8388627));
        int r14 = r13.getDimensionPixelSize(4, 0);
        this.expandedMarginBottom = r14;
        this.expandedMarginEnd = r14;
        this.expandedMarginTop = r14;
        this.expandedMarginStart = r14;
        if (r13.hasValue(7) == false) goto L6;
        this.expandedMarginStart = r13.getDimensionPixelSize(7, 0);
    L6:
        if (r13.hasValue(6) == false) goto L9;
        this.expandedMarginEnd = r13.getDimensionPixelSize(6, 0);
    L9:
        if (r13.hasValue(8) == false) goto L12;
        this.expandedMarginTop = r13.getDimensionPixelSize(8, 0);
    L12:
        if (r13.hasValue(5) == false) goto L14;
        this.expandedMarginBottom = r13.getDimensionPixelSize(5, 0);
    L14:
        this.collapsingTitleEnabled = r13.getBoolean(15, true);
        setTitle(r13.getText(14));
        r7.setExpandedTextAppearance(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        r7.setCollapsedTextAppearance(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (r13.hasValue(9) == false) goto L18;
        r7.setExpandedTextAppearance(r13.getResourceId(9, 0));
    L18:
        if (r13.hasValue(1) == false) goto L20;
        r7.setCollapsedTextAppearance(r13.getResourceId(1, 0));
    L20:
        this.scrimVisibleHeightTrigger = r13.getDimensionPixelSize(12, -1);
        if (r13.hasValue(10) == false) goto L23;
        r7.setMaxLines(r13.getInt(10, 1));
    L23:
        this.scrimAnimationDuration = r13.getInt(11, 600);
        setContentScrim(r13.getDrawable(2));
        setStatusBarScrim(r13.getDrawable(13));
        this.toolbarId = r13.getResourceId(16, -1);
        r13.recycle();
        setWillNotDraw(false);
        ViewCompat.M0(this, new AnonymousClass1(this));
    }

    private void animateScrim(int r5) {
        ensureToolbar();
        ValueAnimator r0 = this.scrimAnimator;
        if (r0 != null) goto L10;
        ValueAnimator r1 = new ValueAnimator();
        this.scrimAnimator = r1;
        r1.setDuration(this.scrimAnimationDuration);
        ValueAnimator r2 = this.scrimAnimator;
        if (r5 <= this.scrimAlpha) goto L7;
        TimeInterpolator r3 = AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
    L8:
        r2.setInterpolator(r3);
        this.scrimAnimator.addUpdateListener(new AnonymousClass2(this));
    L12:
        this.scrimAnimator.setIntValues(new int[]{this.scrimAlpha, r5});
        this.scrimAnimator.start();
        return;
    L7:
        r3 = AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
        goto L8
    L10:
        if (r0.isRunning() == false) goto L12;
        this.scrimAnimator.cancel();
        goto L12
    }

    private void ensureToolbar() {
        if (this.refreshToolbar == true) goto L5;
        return;
    L5:
        ViewGroup r0 = null;
        this.toolbar = null;
        this.toolbarDirectChild = null;
        int r1 = this.toolbarId;
        if (r1 == (-1)) goto L11;
        ViewGroup r2 = (ViewGroup) findViewById(r1);
        this.toolbar = r2;
        if (r2 == null) goto L11;
        this.toolbarDirectChild = findDirectChild(r2);
    L11:
        if (this.toolbar != null) goto L19;
        int r3 = getChildCount();
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L18;
        View r5 = getChildAt(r4);
        if (isToolbar(r5) == true) goto L16;
        r4 = r4 + 1;
        goto L13
    L16:
        r0 = (ViewGroup) r5;
    L18:
        this.toolbar = r0;
    L19:
        updateDummyView();
        this.refreshToolbar = false;
    }

    @NonNull
    private View findDirectChild(@NonNull View r3) {
        ViewParent r0 = r3.getParent();
    L3:
        if (r0 == this) goto L9;
        if (r0 == null) goto L9;
        if ((r0 instanceof View) == false) goto L8;
        r3 = r0;
    L8:
        r0 = r0.getParent();
    L9:
        return r3;
    }

    private static int getHeightWithMargins(@NonNull View r2) {
        ViewGroup.LayoutParams r0 = r2.getLayoutParams();
        if ((r0 instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        return (r2.getMeasuredHeight() + r1.topMargin) + r1.bottomMargin;
    L7:
        return r2.getMeasuredHeight();
    }

    private static CharSequence getToolbarTitle(View r1) {
        if ((r1 instanceof Toolbar) == false) goto L7;
        return ((Toolbar) r1).getTitle();
    L7:
        if ((r1 instanceof android.widget.Toolbar) == true) goto L9;
        return null;
    L9:
        return ((android.widget.Toolbar) r1).getTitle();
    }

    @NonNull
    static ViewOffsetHelper getViewOffsetHelper(@NonNull View r2) {
        ViewOffsetHelper r1 = (ViewOffsetHelper) r2.getTag(R.id.view_offset_helper);
        if (r1 != null) goto L6;
        ViewOffsetHelper r3 = new ViewOffsetHelper(r2);
        r2.setTag(R.id.view_offset_helper, r3);
        return r3;
    L6:
        return r1;
    }

    private static boolean isToolbar(View r1) {
        if ((r1 instanceof Toolbar) == false) goto L5;
    L8:
        return true;
    L5:
        if ((r1 instanceof android.widget.Toolbar) == true) goto L8;
        return false;
    }

    private boolean isToolbarChild(View r4) {
        View r0 = this.toolbarDirectChild;
        if (r0 == null) goto L9;
        if (r0 == this) goto L9;
        if (r4 == r0) goto L13;
    L11:
        return false;
    L13:
        return true;
    L9:
        if (r4 != this.toolbar) goto L11;
        return true;
    }

    private void updateCollapsedBounds(boolean r10) {
        View r0 = this.toolbarDirectChild;
        if (r0 != null) goto L6;
        r0 = this.toolbar;
    L6:
        int r1 = getMaxOffsetForPinChild(r0);
        DescendantOffsetUtils.getDescendantRect(this, this.dummyView, this.tmpRect);
        ViewGroup r2 = this.toolbar;
        int r3 = 0;
        if ((r2 instanceof Toolbar) == false) goto L10;
        Toolbar r4 = (Toolbar) r2;
        r3 = r4.getTitleMarginStart();
        int r5 = r4.getTitleMarginEnd();
        int r6 = r4.getTitleMarginTop();
        int r7 = r4.getTitleMarginBottom();
    L15:
        CollapsingTextHelper r8 = this.collapsingTextHelper;
        Rect r9 = this.tmpRect;
        int r11 = r9.left;
        if (r10 == false) goto L18;
        int r12 = r5;
    L19:
        int r13 = r11 + r12;
        int r14 = (r9.top + r1) + r6;
        int r15 = r9.right;
        if (r10 == true) goto L23;
        r3 = r5;
    L23:
        r8.setCollapsedBounds(r13, r14, r15 - r3, (r9.bottom + r1) - r7);
        return;
    L18:
        r12 = r3;
        goto L19
    L10:
        if (Build.VERSION.SDK_INT >= 24) goto L12;
    L14:
        r7 = 0;
        r5 = 0;
        r6 = 0;
        goto L15
    L12:
        if ((r2 instanceof android.widget.Toolbar) == false) goto L14;
        android.widget.Toolbar r16 = (android.widget.Toolbar) r2;
        r3 = a.a(r16);
        r5 = b.a(r16);
        r6 = c.a(r16);
        r7 = d.a(r16);
        goto L15
    }

    private void updateContentDescriptionFromTitle() {
        setContentDescription(getTitle());
    }

    private void updateDummyView() {
        if (this.collapsingTitleEnabled == true) goto L10;
        View r0 = this.dummyView;
        if (r0 == null) goto L10;
        ViewParent r1 = r0.getParent();
        if ((r1 instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) r1).removeView(this.dummyView);
    L10:
        if (this.collapsingTitleEnabled == true) goto L12;
        return;
    L12:
        if (this.toolbar != null) goto L14;
        return;
    L14:
        if (this.dummyView != null) goto L17;
        this.dummyView = new View(getContext());
    L17:
        if (this.dummyView.getParent() != null) goto L22;
        this.toolbar.addView(this.dummyView, -1, -1);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas r7) {
        super.draw(r7);
        ensureToolbar();
        if (this.toolbar != null) goto L10;
        Drawable r0 = this.contentScrim;
        if (r0 == null) goto L10;
        if (this.scrimAlpha <= 0) goto L10;
        r0.mutate().setAlpha(this.scrimAlpha);
        this.contentScrim.draw(r7);
    L10:
        if (this.collapsingTitleEnabled == false) goto L15;
        if (this.drawCollapsingTitle == false) goto L15;
        this.collapsingTextHelper.draw(r7);
    L15:
        if (this.statusBarScrim != null) goto L17;
        return;
    L17:
        if (this.scrimAlpha <= 0) goto L26;
        WindowInsetsCompat r1 = this.lastInsets;
        if (r1 == null) goto L21;
        int r2 = r1.l();
    L22:
        if (r2 <= 0) goto L27;
        this.statusBarScrim.setBounds(0, -this.currentOffset, getWidth(), r2 - this.currentOffset);
        this.statusBarScrim.mutate().setAlpha(this.scrimAlpha);
        this.statusBarScrim.draw(r7);
        return;
    L27:
        return;
    L21:
        r2 = 0;
        goto L22
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r5, View r6, long r7) {
        if (this.contentScrim != null) goto L5;
    L9:
        boolean r0 = false;
    L11:
        if (super.drawChild(r5, r6, r7) == true) goto L16;
        if (r0 == true) goto L17;
        return false;
    L17:
        return true;
    L16:
        return true;
    L5:
        if (this.scrimAlpha <= 0) goto L9;
        if (isToolbarChild(r6) == false) goto L9;
        this.contentScrim.mutate().setAlpha(this.scrimAlpha);
        this.contentScrim.draw(r5);
        r0 = true;
        goto L11
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] r0 = getDrawableState();
        Drawable r1 = this.statusBarScrim;
        boolean r2 = false;
        if (r1 != null) goto L5;
    L7:
        Drawable r3 = this.contentScrim;
        if (r3 != null) goto L10;
    L12:
        CollapsingTextHelper r4 = this.collapsingTextHelper;
        if (r4 == null) goto L15;
        r2 = r2 | r4.setState(r0);
    L15:
        if (r2 == false) goto L18;
        invalidate();
        return;
    L18:
        return;
    L10:
        if (r3.isStateful() == false) goto L12;
        r2 = r2 | r3.setState(r0);
        goto L12
    L5:
        if (r1.isStateful() == false) goto L7;
        r2 = false | r1.setState(r0);
        goto L7
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new LayoutParams(r2);
    }

    public int getCollapsedTitleGravity() {
        return this.collapsingTextHelper.getCollapsedTextGravity();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.collapsingTextHelper.getCollapsedTypeface();
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.contentScrim;
    }

    public int getExpandedTitleGravity() {
        return this.collapsingTextHelper.getExpandedTextGravity();
    }

    public int getExpandedTitleMarginBottom() {
        return this.expandedMarginBottom;
    }

    public int getExpandedTitleMarginEnd() {
        return this.expandedMarginEnd;
    }

    public int getExpandedTitleMarginStart() {
        return this.expandedMarginStart;
    }

    public int getExpandedTitleMarginTop() {
        return this.expandedMarginTop;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.collapsingTextHelper.getExpandedTypeface();
    }

    @RestrictTo
    public int getMaxLines() {
        return this.collapsingTextHelper.getMaxLines();
    }

    final int getMaxOffsetForPinChild(@NonNull View r4) {
        ViewOffsetHelper r0 = getViewOffsetHelper(r4);
        LayoutParams r1 = (LayoutParams) r4.getLayoutParams();
        return ((getHeight() - r0.getLayoutTop()) - r4.getHeight()) - ((FrameLayout.LayoutParams) r1).bottomMargin;
    }

    int getScrimAlpha() {
        return this.scrimAlpha;
    }

    public long getScrimAnimationDuration() {
        return this.scrimAnimationDuration;
    }

    public int getScrimVisibleHeightTrigger() {
        int r0 = this.scrimVisibleHeightTrigger;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        WindowInsetsCompat r1 = this.lastInsets;
        if (r1 == null) goto L8;
        int r2 = r1.l();
    L9:
        int r3 = ViewCompat.H(this);
        if (r3 <= 0) goto L14;
        return Math.min((r3 * 2) + r2, getHeight());
    L14:
        return getHeight() / 3;
    L8:
        r2 = 0;
        goto L9
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.statusBarScrim;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.collapsingTitleEnabled == true) goto L7;
        return null;
    L7:
        return this.collapsingTextHelper.getText();
    }

    public boolean isTitleEnabled() {
        return this.collapsingTitleEnabled;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object r0 = getParent();
        if ((r0 instanceof AppBarLayout) == false) goto L9;
        ViewCompat.H0(this, ViewCompat.D((View) r0));
        if (this.onOffsetChangedListener != null) goto L7;
        this.onOffsetChangedListener = new OffsetUpdateListener(this);
    L7:
        ((AppBarLayout) r0).addOnOffsetChangedListener(this.onOffsetChangedListener);
        ViewCompat.u0(this);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent r0 = getParent();
        AppBarLayout.OnOffsetChangedListener r1 = this.onOffsetChangedListener;
        if (r1 != null) goto L5;
    L7:
        super.onDetachedFromWindow();
        return;
    L5:
        if ((r0 instanceof AppBarLayout) == false) goto L7;
        ((AppBarLayout) r0).removeOnOffsetChangedListener(r1);
        goto L7
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        super.onLayout(r6, r7, r8, r9, r10);
        WindowInsetsCompat r11 = this.lastInsets;
        int r0 = 0;
        if (r11 == null) goto L12;
        int r12 = r11.l();
        int r1 = getChildCount();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L12;
        View r3 = getChildAt(r2);
        if (ViewCompat.D(r3) == true) goto L11;
        if (r3.getTop() >= r12) goto L11;
        ViewCompat.i0(r3, r12);
    L11:
        r2 = r2 + 1;
    L12:
        int r13 = getChildCount();
        int r4 = 0;
    L13:
        if (r4 >= r13) goto L16;
        getViewOffsetHelper(getChildAt(r4)).onViewLayout();
        r4 = r4 + 1;
        goto L13
    L16:
        if (this.collapsingTitleEnabled == false) goto L41;
        View r14 = this.dummyView;
        if (r14 == null) goto L41;
        boolean r5 = true;
        if (ViewCompat.a0(r14) == true) goto L22;
    L24:
        boolean r15 = false;
    L25:
        this.drawCollapsingTitle = r15;
        if (r15 == false) goto L41;
        if (ViewCompat.G(this) == 1) goto L31;
        r5 = false;
    L31:
        updateCollapsedBounds(r5);
        CollapsingTextHelper r16 = this.collapsingTextHelper;
        if (r5 == false) goto L34;
        int r17 = this.expandedMarginEnd;
    L35:
        int r18 = this.tmpRect.top + this.expandedMarginTop;
        int r19 = r9 - r7;
        if (r5 == false) goto L38;
        int r20 = this.expandedMarginStart;
    L39:
        r16.setExpandedBounds(r17, r18, r19 - r20, (r10 - r8) - this.expandedMarginBottom);
        this.collapsingTextHelper.recalculate();
        goto L41
    L38:
        r20 = this.expandedMarginEnd;
        goto L39
    L34:
        r17 = this.expandedMarginStart;
        goto L35
    L22:
        if (this.dummyView.getVisibility() != 0) goto L24;
        r15 = true;
    L41:
        if (this.toolbar != null) goto L43;
    L47:
        updateScrimVisibility();
        int r21 = getChildCount();
    L48:
        if (r0 >= r21) goto L50;
        getViewOffsetHelper(getChildAt(r0)).applyOffsets();
        r0 = r0 + 1;
        goto L48
    L50:
        return;
    L43:
        if (this.collapsingTitleEnabled == false) goto L47;
        if (TextUtils.isEmpty(this.collapsingTextHelper.getText()) == false) goto L47;
        setTitle(getToolbarTitle(this.toolbar));
        goto L47
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        ensureToolbar();
        super.onMeasure(r2, r3);
        int r4 = View.MeasureSpec.getMode(r3);
        WindowInsetsCompat r0 = this.lastInsets;
        if (r0 == null) goto L5;
        int r1 = r0.l();
    L6:
        if (r4 != 0) goto L9;
        if (r1 <= 0) goto L9;
        super.onMeasure(r2, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + r1, 1073741824));
    L9:
        ViewGroup r5 = this.toolbar;
        if (r5 == null) goto L19;
        View r6 = this.toolbarDirectChild;
        if (r6 == null) goto L16;
        if (r6 == this) goto L16;
        int r7 = getHeightWithMargins(r6);
    L17:
        setMinimumHeight(r7);
        return;
    L16:
        r7 = getHeightWithMargins(r5);
        goto L17
    L19:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        Drawable r5 = this.contentScrim;
        if (r5 == null) goto L6;
        r5.setBounds(0, 0, r1, r2);
        return;
    }

    WindowInsetsCompat onWindowInsetChanged(@NonNull WindowInsetsCompat r3) {
        if (ViewCompat.D(this) == false) goto L5;
        WindowInsetsCompat r0 = r3;
    L7:
        if (androidx.core.util.c.a(this.lastInsets, r0) == true) goto L10;
        this.lastInsets = r0;
        requestLayout();
    L10:
        return r3.c();
    L5:
        r0 = null;
        goto L7
    }

    public void setCollapsedTitleGravity(int r2) {
        this.collapsingTextHelper.setCollapsedTextGravity(r2);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int r2) {
        this.collapsingTextHelper.setCollapsedTextAppearance(r2);
    }

    public void setCollapsedTitleTextColor(@ColorInt int r1) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(r1));
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList r2) {
        this.collapsingTextHelper.setCollapsedTextColor(r2);
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface r2) {
        this.collapsingTextHelper.setCollapsedTypeface(r2);
    }

    public void setContentScrim(@Nullable Drawable r4) {
        Drawable r0 = this.contentScrim;
        if (r0 == r4) goto L14;
        Drawable r1 = null;
        if (r0 == null) goto L7;
        r0.setCallback(null);
    L7:
        if (r4 == null) goto L9;
        r1 = r4.mutate();
    L9:
        this.contentScrim = r1;
        if (r1 == null) goto L12;
        r1.setBounds(0, 0, getWidth(), getHeight());
        this.contentScrim.setCallback(this);
        this.contentScrim.setAlpha(this.scrimAlpha);
    L12:
        ViewCompat.o0(this);
        return;
    }

    public void setContentScrimColor(@ColorInt int r2) {
        setContentScrim(new ColorDrawable(r2));
    }

    public void setContentScrimResource(@DrawableRes int r2) {
        setContentScrim(ContextCompat.getDrawable(getContext(), r2));
    }

    public void setExpandedTitleColor(@ColorInt int r1) {
        setExpandedTitleTextColor(ColorStateList.valueOf(r1));
    }

    public void setExpandedTitleGravity(int r2) {
        this.collapsingTextHelper.setExpandedTextGravity(r2);
    }

    public void setExpandedTitleMargin(int r1, int r2, int r3, int r4) {
        this.expandedMarginStart = r1;
        this.expandedMarginTop = r2;
        this.expandedMarginEnd = r3;
        this.expandedMarginBottom = r4;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int r1) {
        this.expandedMarginBottom = r1;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int r1) {
        this.expandedMarginEnd = r1;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int r1) {
        this.expandedMarginStart = r1;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int r1) {
        this.expandedMarginTop = r1;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int r2) {
        this.collapsingTextHelper.setExpandedTextAppearance(r2);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList r2) {
        this.collapsingTextHelper.setExpandedTextColor(r2);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface r2) {
        this.collapsingTextHelper.setExpandedTypeface(r2);
    }

    @RestrictTo
    public void setMaxLines(int r2) {
        this.collapsingTextHelper.setMaxLines(r2);
    }

    void setScrimAlpha(int r2) {
        if (r2 != this.scrimAlpha) goto L5;
        return;
    L5:
        if (this.contentScrim == null) goto L9;
        ViewGroup r0 = this.toolbar;
        if (r0 == null) goto L9;
        ViewCompat.o0(r0);
    L9:
        this.scrimAlpha = r2;
        ViewCompat.o0(this);
    }

    public void setScrimAnimationDuration(@IntRange long r1) {
        this.scrimAnimationDuration = r1;
    }

    public void setScrimVisibleHeightTrigger(@IntRange int r2) {
        if (this.scrimVisibleHeightTrigger == r2) goto L6;
        this.scrimVisibleHeightTrigger = r2;
        updateScrimVisibility();
        return;
    }

    public void setScrimsShown(boolean r2) {
        if (ViewCompat.b0(this) == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        setScrimsShown(r2, r0);
        return;
    L5:
        if (isInEditMode() == true) goto L7;
        r0 = true;
        goto L8
    }

    public void setScrimsShown(boolean r3, boolean r4) {
        if (this.scrimsAreShown == r3) goto L16;
        int r0 = 255;
        if (r4 == false) goto L10;
        if (r3 == true) goto L9;
        r0 = 0;
    L9:
        animateScrim(r0);
    L14:
        this.scrimsAreShown = r3;
        return;
    L10:
        if (r3 == true) goto L13;
        r0 = 0;
    L13:
        setScrimAlpha(r0);
        goto L14
    }

    public void setStatusBarScrim(@Nullable Drawable r3) {
        Drawable r0 = this.statusBarScrim;
        if (r0 == r3) goto L21;
        Drawable r1 = null;
        if (r0 == null) goto L7;
        r0.setCallback(null);
    L7:
        if (r3 == null) goto L9;
        r1 = r3.mutate();
    L9:
        this.statusBarScrim = r1;
        if (r1 != null) goto L12;
    L19:
        ViewCompat.o0(this);
        return;
    L12:
        if (r1.isStateful() == false) goto L14;
        this.statusBarScrim.setState(getDrawableState());
    L14:
        androidx.core.graphics.drawable.a.m(this.statusBarScrim, ViewCompat.G(this));
        Drawable r4 = this.statusBarScrim;
        if (getVisibility() != 0) goto L17;
        boolean r2 = true;
    L18:
        r4.setVisible(r2, false);
        this.statusBarScrim.setCallback(this);
        this.statusBarScrim.setAlpha(this.scrimAlpha);
        goto L19
    L17:
        r2 = false;
        goto L18
    }

    public void setStatusBarScrimColor(@ColorInt int r2) {
        setStatusBarScrim(new ColorDrawable(r2));
    }

    public void setStatusBarScrimResource(@DrawableRes int r2) {
        setStatusBarScrim(ContextCompat.getDrawable(getContext(), r2));
    }

    public void setTitle(@Nullable CharSequence r2) {
        this.collapsingTextHelper.setText(r2);
        updateContentDescriptionFromTitle();
    }

    public void setTitleEnabled(boolean r2) {
        if (r2 == this.collapsingTitleEnabled) goto L6;
        this.collapsingTitleEnabled = r2;
        updateContentDescriptionFromTitle();
        updateDummyView();
        requestLayout();
        return;
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        if (r3 != 0) goto L5;
        boolean r4 = true;
    L6:
        Drawable r1 = this.statusBarScrim;
        if (r1 != null) goto L9;
    L11:
        Drawable r2 = this.contentScrim;
        if (r2 != null) goto L14;
        return;
    L14:
        if (r2.isVisible() == r4) goto L18;
        this.contentScrim.setVisible(r4, false);
        return;
    L18:
        return;
    L9:
        if (r1.isVisible() == r4) goto L11;
        this.statusBarScrim.setVisible(r4, false);
        goto L11
    L5:
        r4 = false;
        goto L6
    }

    final void updateScrimVisibility() {
        if (this.contentScrim != null) goto L7;
        if (this.statusBarScrim != null) goto L7;
        return;
    L7:
        if ((getHeight() + this.currentOffset) >= getScrimVisibleHeightTrigger()) goto L9;
        boolean r0 = true;
    L10:
        setScrimsShown(r0);
        return;
    L9:
        r0 = false;
        goto L10
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable r2) {
        if (super.verifyDrawable(r2) == false) goto L5;
    L10:
        return true;
    L5:
        if (r2 == this.contentScrim) goto L10;
        if (r2 == this.statusBarScrim) goto L10;
        return false;
    }
}
