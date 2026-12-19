package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.l2;
import androidx.core.graphics.drawable.a;
import androidx.core.util.e;
import androidx.core.util.f;
import androidx.core.util.g;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.j;
import androidx.core.view.b1;
import androidx.core.view.u;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@ViewPager.DecorView
public class TabLayout extends HorizontalScrollView {
    private static final int DEF_STYLE_RES = 2131952384;
    private static final e<Tab> tabPool = null;
    private AdapterChangeListener adapterChangeListener;
    private int contentInsetStart;

    @Nullable
    private BaseOnTabSelectedListener currentVpSelectedListener;
    boolean inlineLabel;
    int mode;
    private TabLayoutOnPageChangeListener pageChangeListener;

    @Nullable
    private PagerAdapter pagerAdapter;
    private DataSetObserver pagerAdapterObserver;
    private final int requestedTabMaxWidth;
    private final int requestedTabMinWidth;
    private ValueAnimator scrollAnimator;
    private final int scrollableTabMinWidth;

    @Nullable
    private BaseOnTabSelectedListener selectedListener;
    private final ArrayList<BaseOnTabSelectedListener> selectedListeners;

    @Nullable
    private Tab selectedTab;
    private boolean setupViewPagerImplicitly;

    @NonNull
    final SlidingTabIndicator slidingTabIndicator;
    final int tabBackgroundResId;
    int tabGravity;
    ColorStateList tabIconTint;
    PorterDuff.Mode tabIconTintMode;
    int tabIndicatorAnimationDuration;
    int tabIndicatorAnimationMode;
    boolean tabIndicatorFullWidth;
    int tabIndicatorGravity;
    private TabIndicatorInterpolator tabIndicatorInterpolator;
    int tabMaxWidth;
    int tabPaddingBottom;
    int tabPaddingEnd;
    int tabPaddingStart;
    int tabPaddingTop;
    ColorStateList tabRippleColorStateList;

    @NonNull
    Drawable tabSelectedIndicator;
    private int tabSelectedIndicatorColor;
    int tabTextAppearance;
    ColorStateList tabTextColors;
    float tabTextMultiLineSize;
    float tabTextSize;
    private final e<TabView> tabViewPool;
    private final ArrayList<Tab> tabs;
    boolean unboundedRipple;

    @Nullable
    ViewPager viewPager;

    private class AdapterChangeListener implements ViewPager.OnAdapterChangeListener {
        private boolean autoRefresh;
        final /* synthetic */ TabLayout this$0;

        AdapterChangeListener(TabLayout r1) {
            this.this$0 = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(@NonNull ViewPager r2, @Nullable PagerAdapter r3, @Nullable PagerAdapter r4) {
            TabLayout r5 = this.this$0;
            if (r5.viewPager != r2) goto L6;
            r5.setPagerAdapter(r4, this.autoRefresh);
            return;
        }

        void setAutoRefresh(boolean r1) {
            this.autoRefresh = r1;
        }
    }

    @Deprecated
    public interface BaseOnTabSelectedListener<T extends Tab> {
        void onTabReselected(T r1);

        void onTabSelected(T r1);

        void onTabUnselected(T r1);
    }

    public @interface LabelVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Mode {
    }

    public interface OnTabSelectedListener extends BaseOnTabSelectedListener<Tab> {
    }

    private class PagerAdapterObserver extends DataSetObserver {
        final /* synthetic */ TabLayout this$0;

        PagerAdapterObserver(TabLayout r1) {
            this.this$0 = r1;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            this.this$0.populateFromPagerAdapter();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            this.this$0.populateFromPagerAdapter();
        }
    }

    class SlidingTabIndicator extends LinearLayout {
        ValueAnimator indicatorAnimator;
        private int layoutDirection;
        int selectedPosition;
        float selectionOffset;
        final /* synthetic */ TabLayout this$0;

        SlidingTabIndicator(TabLayout r1, Context r2) {
            this.this$0 = r1;
            super(r2);
            this.selectedPosition = -1;
            this.layoutDirection = -1;
            setWillNotDraw(false);
        }

        static /* synthetic */ void access$1300(SlidingTabIndicator r0, View r1, View r2, float r3) {
            r0.tweenIndicatorPosition(r1, r2, r3);
        }

        private void jumpIndicatorToSelectedPosition() {
            View r0 = getChildAt(this.selectedPosition);
            TabIndicatorInterpolator r1 = TabLayout.access$1200(this.this$0);
            TabLayout r2 = this.this$0;
            r1.setIndicatorBoundsForTab(r2, r0, r2.tabSelectedIndicator);
        }

        private void tweenIndicatorPosition(View r8, View r9, float r10) {
            if (r8 != null) goto L4;
        L6:
            boolean r0 = false;
        L7:
            if (r0 == false) goto L9;
            TabIndicatorInterpolator r1 = TabLayout.access$1200(this.this$0);
            TabLayout r2 = this.this$0;
            r1.setIndicatorBoundsForOffset(r2, r8, r9, r10, r2.tabSelectedIndicator);
        L10:
            ViewCompat.o0(this);
            return;
        L9:
            Drawable r11 = this.this$0.tabSelectedIndicator;
            r11.setBounds(-1, r11.getBounds().top, -1, this.this$0.tabSelectedIndicator.getBounds().bottom);
            goto L10
        L4:
            if (r8.getWidth() <= 0) goto L6;
            r0 = true;
            goto L7
        }

        private void updateOrRecreateIndicatorAnimation(boolean r4, final int r5, int r6) {
            final View r0 = getChildAt(this.selectedPosition);
            final View r1 = getChildAt(r5);
            if (r1 != null) goto L6;
            jumpIndicatorToSelectedPosition();
            return;
        L6:
            ValueAnimator.AnimatorUpdateListener r2 = new AnonymousClass1(this, r0, r1);
            if (r4 == false) goto L9;
            ValueAnimator r7 = new ValueAnimator();
            this.indicatorAnimator = r7;
            r7.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
            r7.setDuration(r6);
            r7.setFloatValues(new float[]{0.0f, 1.0f});
            r7.addUpdateListener(r2);
            r7.addListener(new AnonymousClass2(this, r5));
            r7.start();
            return;
        L9:
            this.indicatorAnimator.removeAllUpdateListeners();
            this.indicatorAnimator.addUpdateListener(r2);
        }

        void animateIndicatorToPosition(int r2, int r3) {
            ValueAnimator r0 = this.indicatorAnimator;
            if (r0 != null) goto L5;
        L7:
            updateOrRecreateIndicatorAnimation(true, r2, r3);
            return;
        L5:
            if (r0.isRunning() == false) goto L7;
            this.indicatorAnimator.cancel();
            goto L7
        }

        boolean childrenNeedLayout() {
            int r0 = getChildCount();
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L9;
            if (getChildAt(r2).getWidth() <= 0) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return true;
        L9:
            return false;
        }

        @Override // android.view.View
        public void draw(@NonNull Canvas r6) {
            int r0 = this.this$0.tabSelectedIndicator.getBounds().height();
            if (r0 >= 0) goto L5;
            r0 = this.this$0.tabSelectedIndicator.getIntrinsicHeight();
        L5:
            int r1 = this.this$0.tabIndicatorGravity;
            int r2 = 0;
            if (r1 != 0) goto L8;
            r2 = getHeight() - r0;
        L15:
            r0 = getHeight();
        L17:
            if (this.this$0.tabSelectedIndicator.getBounds().width() <= 0) goto L25;
            Rect r3 = this.this$0.tabSelectedIndicator.getBounds();
            this.this$0.tabSelectedIndicator.setBounds(r3.left, r2, r3.right, r0);
            TabLayout r4 = this.this$0;
            Drawable r5 = r4.tabSelectedIndicator;
            if (TabLayout.access$1400(r4) == 0) goto L24;
            r5 = a.r(r5);
            if (Build.VERSION.SDK_INT != 21) goto L23;
            r5.setColorFilter(TabLayout.access$1400(this.this$0), PorterDuff.Mode.SRC_IN);
            goto L24
        L23:
            a.n(r5, TabLayout.access$1400(this.this$0));
        L24:
            r5.draw(r6);
        L25:
            super.draw(r6);
            return;
        L8:
            if (r1 == 1) goto L13;
            if (r1 == 2) goto L17;
            if (r1 == 3) goto L15;
            r0 = 0;
            goto L17
        L13:
            r2 = (getHeight() - r0) / 2;
            r0 = (getHeight() + r0) / 2;
            goto L17
        }

        float getIndicatorPosition() {
            return this.selectedPosition + this.selectionOffset;
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            super.onLayout(r1, r2, r3, r4, r5);
            ValueAnimator r6 = this.indicatorAnimator;
            if (r6 != null) goto L5;
        L7:
            jumpIndicatorToSelectedPosition();
            return;
        L5:
            if (r6.isRunning() == false) goto L7;
            updateOrRecreateIndicatorAnimation(false, this.selectedPosition, -1);
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int r9, int r10) {
            super.onMeasure(r9, r10);
            if (View.MeasureSpec.getMode(r9) == 1073741824) goto L5;
            return;
        L5:
            TabLayout r0 = this.this$0;
            boolean r3 = true;
            if (r0.tabGravity != 1) goto L8;
        L9:
            int r1 = getChildCount();
            int r2 = 0;
            int r4 = 0;
            int r5 = 0;
        L10:
            if (r4 >= r1) goto L15;
            View r6 = getChildAt(r4);
            if (r6.getVisibility() != 0) goto L14;
            r5 = Math.max(r5, r6.getMeasuredWidth());
        L14:
            r4 = r4 + 1;
            goto L10
        L15:
            if (r5 > 0) goto L17;
            return;
        L17:
            int r7 = (int) ViewUtils.dpToPx(getContext(), 16);
            if ((r5 * r1) > (getMeasuredWidth() - (r7 * 2))) goto L28;
            boolean r8 = false;
        L20:
            if (r2 >= r1) goto L27;
            LinearLayout.LayoutParams r11 = (LinearLayout.LayoutParams) getChildAt(r2).getLayoutParams();
            if (r11.width == r5) goto L24;
        L25:
            r11.width = r5;
            r11.weight = 0.0f;
            r8 = true;
        L26:
            r2 = r2 + 1;
            goto L20
        L24:
            if (r11.weight == 0.0f) goto L26;
        L27:
            r3 = r8;
        L29:
            if (r3 == false) goto L39;
            super.onMeasure(r9, r10);
            return;
        L39:
            return;
        L28:
            TabLayout r12 = this.this$0;
            r12.tabGravity = 0;
            r12.updateTabViews(false);
            goto L29
        L8:
            if (r0.mode == 2) goto L9;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int r3) {
            super.onRtlPropertiesChanged(r3);
            if (Build.VERSION.SDK_INT < 23) goto L5;
            return;
        L5:
            if (this.layoutDirection == r3) goto L9;
            requestLayout();
            this.layoutDirection = r3;
            return;
        }

        void setIndicatorPositionFromTabPosition(int r2, float r3) {
            ValueAnimator r0 = this.indicatorAnimator;
            if (r0 != null) goto L5;
        L7:
            this.selectedPosition = r2;
            this.selectionOffset = r3;
            tweenIndicatorPosition(getChildAt(r2), getChildAt(this.selectedPosition + 1), this.selectionOffset);
            return;
        L5:
            if (r0.isRunning() == false) goto L7;
            this.indicatorAnimator.cancel();
            goto L7
        }

        void setSelectedIndicatorHeight(int r5) {
            Rect r0 = this.this$0.tabSelectedIndicator.getBounds();
            this.this$0.tabSelectedIndicator.setBounds(r0.left, 0, r0.right, r5);
            requestLayout();
        }
    }

    public static class Tab {

        @Nullable
        private CharSequence contentDesc;

        @Nullable
        private View customView;

        @Nullable
        private Drawable icon;
        private int id;

        @LabelVisibility
        private int labelVisibilityMode;

        @Nullable
        public TabLayout parent;
        private int position;

        @Nullable
        private Object tag;

        @Nullable
        private CharSequence text;

        @NonNull
        public TabView view;

        public Tab() {
            this.position = -1;
            this.labelVisibilityMode = 1;
            this.id = -1;
        }

        static /* synthetic */ int access$000(Tab r0) {
            return r0.id;
        }

        static /* synthetic */ int access$1100(Tab r0) {
            return r0.labelVisibilityMode;
        }

        static /* synthetic */ CharSequence access$200(Tab r0) {
            return r0.contentDesc;
        }

        static /* synthetic */ CharSequence access$300(Tab r0) {
            return r0.text;
        }

        @Nullable
        public BadgeDrawable getBadge() {
            return TabView.access$900(this.view);
        }

        @Nullable
        public CharSequence getContentDescription() {
            TabView r0 = this.view;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.getContentDescription();
        }

        @Nullable
        public View getCustomView() {
            return this.customView;
        }

        @Nullable
        public Drawable getIcon() {
            return this.icon;
        }

        public int getId() {
            return this.id;
        }

        @NonNull
        public BadgeDrawable getOrCreateBadge() {
            return TabView.access$700(this.view);
        }

        public int getPosition() {
            return this.position;
        }

        @LabelVisibility
        public int getTabLabelVisibility() {
            return this.labelVisibilityMode;
        }

        @Nullable
        public Object getTag() {
            return this.tag;
        }

        @Nullable
        public CharSequence getText() {
            return this.text;
        }

        public boolean isSelected() {
            TabLayout r0 = this.parent;
            if (r0 == null) goto L10;
            if (r0.getSelectedTabPosition() != this.position) goto L7;
            return true;
        L7:
            return false;
        L10:
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public void removeBadge() {
            TabView.access$800(this.view);
        }

        void reset() {
            this.parent = null;
            this.view = null;
            this.tag = null;
            this.icon = null;
            this.id = -1;
            this.text = null;
            this.contentDesc = null;
            this.position = -1;
            this.customView = null;
        }

        public void select() {
            TabLayout r0 = this.parent;
            if (r0 == null) goto L7;
            r0.selectTab(this);
            return;
        L7:
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        public Tab setContentDescription(@StringRes int r2) {
            TabLayout r0 = this.parent;
            if (r0 == null) goto L7;
            return setContentDescription(r0.getResources().getText(r2));
        L7:
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        public Tab setContentDescription(@Nullable CharSequence r1) {
            this.contentDesc = r1;
            updateView();
            return this;
        }

        @NonNull
        public Tab setCustomView(@LayoutRes int r4) {
            return setCustomView(LayoutInflater.from(this.view.getContext()).inflate(r4, this.view, false));
        }

        @NonNull
        public Tab setCustomView(@Nullable View r1) {
            this.customView = r1;
            updateView();
            return this;
        }

        @NonNull
        public Tab setIcon(@DrawableRes int r2) {
            TabLayout r0 = this.parent;
            if (r0 == null) goto L7;
            return setIcon(androidx.appcompat.content.res.a.b(r0.getContext(), r2));
        L7:
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        public Tab setIcon(@Nullable Drawable r4) {
            this.icon = r4;
            TabLayout r5 = this.parent;
            if (r5.tabGravity != 1) goto L5;
        L6:
            r5.updateTabViews(true);
        L7:
            updateView();
            if (BadgeUtils.USE_COMPAT_PARENT == true) goto L10;
        L14:
            return this;
        L10:
            if (TabView.access$500(this.view) == false) goto L14;
            if (TabView.access$600(this.view).isVisible() == false) goto L14;
            this.view.invalidate();
            goto L14
        L5:
            if (r5.mode != 2) goto L7;
            goto L6
        }

        @NonNull
        public Tab setId(int r2) {
            this.id = r2;
            TabView r0 = this.view;
            if (r0 == null) goto L5;
            r0.setId(r2);
        L5:
            return this;
        }

        void setPosition(int r1) {
            this.position = r1;
        }

        @NonNull
        public Tab setTabLabelVisibility(@LabelVisibility int r4) {
            this.labelVisibilityMode = r4;
            TabLayout r5 = this.parent;
            if (r5.tabGravity != 1) goto L5;
        L6:
            r5.updateTabViews(true);
        L7:
            updateView();
            if (BadgeUtils.USE_COMPAT_PARENT == true) goto L10;
        L14:
            return this;
        L10:
            if (TabView.access$500(this.view) == false) goto L14;
            if (TabView.access$600(this.view).isVisible() == false) goto L14;
            this.view.invalidate();
            goto L14
        L5:
            if (r5.mode != 2) goto L7;
            goto L6
        }

        @NonNull
        public Tab setTag(@Nullable Object r1) {
            this.tag = r1;
            return this;
        }

        @NonNull
        public Tab setText(@StringRes int r2) {
            TabLayout r0 = this.parent;
            if (r0 == null) goto L7;
            return setText(r0.getResources().getText(r2));
        L7:
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        public Tab setText(@Nullable CharSequence r2) {
            if (TextUtils.isEmpty(this.contentDesc) == true) goto L5;
        L7:
            this.text = r2;
            updateView();
            return this;
        L5:
            if (TextUtils.isEmpty(r2) == true) goto L7;
            this.view.setContentDescription(r2);
            goto L7
        }

        void updateView() {
            TabView r0 = this.view;
            if (r0 == null) goto L6;
            r0.update();
            return;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TabGravity {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TabIndicatorAnimationMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TabIndicatorGravity {
    }

    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {
        private int previousScrollState;
        private int scrollState;

        @NonNull
        private final WeakReference<TabLayout> tabLayoutRef;

        public TabLayoutOnPageChangeListener(TabLayout r2) {
            this.tabLayoutRef = new WeakReference(r2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r2) {
            this.previousScrollState = this.scrollState;
            this.scrollState = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r6, float r7, int r8) {
            TabLayout r9 = this.tabLayoutRef.get();
            if (r9 == null) goto L17;
            int r0 = this.scrollState;
            boolean r1 = false;
            if (r0 == 2) goto L7;
        L10:
            boolean r4 = true;
        L11:
            if (r0 == 2) goto L13;
        L14:
            r1 = true;
        L15:
            r9.setScrollPosition(r6, r7, r4, r1);
            return;
        L13:
            if (this.previousScrollState == 0) goto L15;
        L7:
            if (this.previousScrollState == 1) goto L10;
            r4 = false;
            goto L11
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            TabLayout r0 = this.tabLayoutRef.get();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.getSelectedTabPosition() != r4) goto L7;
            return;
        L7:
            if (r4 >= r0.getTabCount()) goto L21;
            int r1 = this.scrollState;
            if (r1 != 0) goto L11;
        L16:
            boolean r2 = true;
        L17:
            r0.selectTab(r0.getTabAt(r4), r2);
            return;
        L11:
            if (r1 == 2) goto L13;
        L15:
            r2 = false;
            goto L17
        L13:
            if (this.previousScrollState != 0) goto L15;
        }

        void reset() {
            this.scrollState = 0;
            this.previousScrollState = 0;
        }
    }

    public final class TabView extends LinearLayout {

        @Nullable
        private View badgeAnchorView;

        @Nullable
        private BadgeDrawable badgeDrawable;

        @Nullable
        private Drawable baseBackgroundDrawable;

        @Nullable
        private ImageView customIconView;

        @Nullable
        private TextView customTextView;

        @Nullable
        private View customView;
        private int defaultMaxLines;
        private ImageView iconView;
        private Tab tab;
        private TextView textView;
        final /* synthetic */ TabLayout this$0;

        public TabView(@NonNull TabLayout r4, Context r5) {
            this.this$0 = r4;
            super(r5);
            this.defaultMaxLines = 2;
            updateBackgroundDrawable(r5);
            ViewCompat.N0(this, r4.tabPaddingStart, r4.tabPaddingTop, r4.tabPaddingEnd, r4.tabPaddingBottom);
            setGravity(17);
            setOrientation(!r4.inlineLabel ? 1 : 0);
            setClickable(true);
            ViewCompat.Q0(this, b1.b(getContext(), 1002));
        }

        static /* synthetic */ void access$100(TabView r0, Context r1) {
            r0.updateBackgroundDrawable(r1);
        }

        static /* synthetic */ void access$1000(TabView r0, View r1) {
            r0.tryUpdateBadgeDrawableBounds(r1);
        }

        static /* synthetic */ void access$400(TabView r0, Canvas r1) {
            r0.drawBackground(r1);
        }

        static /* synthetic */ boolean access$500(TabView r0) {
            return r0.hasBadgeDrawable();
        }

        static /* synthetic */ BadgeDrawable access$600(TabView r0) {
            return r0.badgeDrawable;
        }

        static /* synthetic */ BadgeDrawable access$700(TabView r0) {
            return r0.getOrCreateBadge();
        }

        static /* synthetic */ void access$800(TabView r0) {
            r0.removeBadge();
        }

        static /* synthetic */ BadgeDrawable access$900(TabView r0) {
            return r0.getBadge();
        }

        private void addOnLayoutChangeListener(@Nullable final View r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            r2.addOnLayoutChangeListener(new AnonymousClass1(this, r2));
        }

        private float approximateLineWidth(@NonNull Layout r1, int r2, float r3) {
            return r1.getLineWidth(r2) * (r3 / r1.getPaint().getTextSize());
        }

        private void clipViewToPaddingForBadge(boolean r2) {
            setClipChildren(r2);
            setClipToPadding(r2);
            ViewGroup r0 = (ViewGroup) getParent();
            if (r0 == null) goto L6;
            r0.setClipChildren(r2);
            r0.setClipToPadding(r2);
            return;
        }

        @NonNull
        private FrameLayout createPreApi18BadgeAnchorRoot() {
            FrameLayout r0 = new FrameLayout(getContext());
            r0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return r0;
        }

        private void drawBackground(@NonNull Canvas r6) {
            Drawable r0 = this.baseBackgroundDrawable;
            if (r0 == null) goto L6;
            r0.setBounds(getLeft(), getTop(), getRight(), getBottom());
            this.baseBackgroundDrawable.draw(r6);
            return;
        }

        @Nullable
        private BadgeDrawable getBadge() {
            return this.badgeDrawable;
        }

        @Nullable
        private FrameLayout getCustomParentForBadge(@NonNull View r3) {
            if (r3 == this.iconView) goto L8;
            if (r3 == this.textView) goto L8;
            return null;
        L8:
            if (BadgeUtils.USE_COMPAT_PARENT == true) goto L10;
            return null;
        L10:
            return (FrameLayout) r3.getParent();
        }

        @NonNull
        private BadgeDrawable getOrCreateBadge() {
            if (this.badgeDrawable != null) goto L5;
            this.badgeDrawable = BadgeDrawable.create(getContext());
        L5:
            tryUpdateBadgeAnchor();
            BadgeDrawable r0 = this.badgeDrawable;
            if (r0 == null) goto L9;
            return r0;
        L9:
            throw new IllegalStateException("Unable to create badge");
        }

        private boolean hasBadgeDrawable() {
            if (this.badgeDrawable == null) goto L5;
            return true;
        L5:
            return false;
        }

        private void inflateAndAddDefaultIconView() {
            if (BadgeUtils.USE_COMPAT_PARENT == false) goto L5;
            FrameLayout r0 = createPreApi18BadgeAnchorRoot();
            addView(r0, 0);
            ViewGroup r1 = r0;
        L6:
            ImageView r2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, r1, false);
            this.iconView = r2;
            r1.addView(r2, 0);
            return;
        L5:
            r1 = this;
            goto L6
        }

        private void inflateAndAddDefaultTextView() {
            if (BadgeUtils.USE_COMPAT_PARENT == false) goto L5;
            FrameLayout r0 = createPreApi18BadgeAnchorRoot();
            addView(r0);
            ViewGroup r1 = r0;
        L6:
            TextView r2 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, r1, false);
            this.textView = r2;
            r1.addView(r2);
            return;
        L5:
            r1 = this;
            goto L6
        }

        private void removeBadge() {
            if (this.badgeAnchorView == null) goto L5;
            tryRemoveBadgeFromAnchor();
        L5:
            this.badgeDrawable = null;
        }

        private void tryAttachBadgeToAnchor(@Nullable View r3) {
            if (hasBadgeDrawable() == true) goto L5;
            return;
        L5:
            if (r3 == null) goto L8;
            clipViewToPaddingForBadge(false);
            BadgeUtils.attachBadgeDrawable(this.badgeDrawable, r3, getCustomParentForBadge(r3));
            this.badgeAnchorView = r3;
            return;
        }

        private void tryRemoveBadgeFromAnchor() {
            if (hasBadgeDrawable() == true) goto L5;
            return;
        L5:
            clipViewToPaddingForBadge(true);
            View r0 = this.badgeAnchorView;
            if (r0 == null) goto L9;
            BadgeUtils.detachBadgeDrawable(this.badgeDrawable, r0);
            this.badgeAnchorView = null;
            return;
        }

        private void tryUpdateBadgeAnchor() {
            if (hasBadgeDrawable() == true) goto L6;
            return;
        L6:
            if (this.customView == null) goto L9;
        L7:
            tryRemoveBadgeFromAnchor();
            return;
        L9:
            if (this.iconView == null) goto L20;
            Tab r0 = this.tab;
            if (r0 == null) goto L20;
            if (r0.getIcon() == null) goto L20;
            View r1 = this.badgeAnchorView;
            View r2 = this.iconView;
            if (r1 == r2) goto L18;
            tryRemoveBadgeFromAnchor();
            View r3 = this.iconView;
        L17:
            tryAttachBadgeToAnchor(r3);
            return;
        L18:
            tryUpdateBadgeDrawableBounds(r2);
            return;
        L20:
            if (this.textView == null) goto L7;
            Tab r4 = this.tab;
            if (r4 == null) goto L7;
            if (r4.getTabLabelVisibility() != 1) goto L7;
            View r5 = this.badgeAnchorView;
            r2 = this.textView;
            if (r5 == r2) goto L18;
            tryRemoveBadgeFromAnchor();
            r3 = this.textView;
            goto L17
        }

        private void tryUpdateBadgeDrawableBounds(@NonNull View r3) {
            if (hasBadgeDrawable() == true) goto L5;
            return;
        L5:
            if (r3 != this.badgeAnchorView) goto L9;
            BadgeUtils.setBadgeDrawableBounds(this.badgeDrawable, r3, getCustomParentForBadge(r3));
            return;
        }

        private void updateBackgroundDrawable(Context r6) {
            int r0 = this.this$0.tabBackgroundResId;
            GradientDrawable r1 = null;
            if (r0 == 0) goto L9;
            Drawable r7 = androidx.appcompat.content.res.a.b(r6, r0);
            this.baseBackgroundDrawable = r7;
            if (r7 != null) goto L7;
        L10:
            GradientDrawable r8 = new GradientDrawable();
            r8.setColor(0);
            Drawable r9 = r8;
            if (this.this$0.tabRippleColorStateList == null) goto L19;
            GradientDrawable r2 = new GradientDrawable();
            r2.setCornerRadius(1.0E-5f);
            r2.setColor(-1);
            ColorStateList r3 = RippleUtils.convertToRippleDrawableColor(this.this$0.tabRippleColorStateList);
            boolean r4 = this.this$0.unboundedRipple;
            GradientDrawable r10 = r8;
            if (r4 == false) goto L15;
            r10 = null;
        L15:
            if (r4 == true) goto L18;
            r1 = r2;
        L18:
            r9 = new RippleDrawable(r3, r10, r1);
        L19:
            ViewCompat.C0(this, r9);
            this.this$0.invalidate();
            return;
        L7:
            if (r7.isStateful() == false) goto L10;
            this.baseBackgroundDrawable.setState(getDrawableState());
            goto L10
        L9:
            this.baseBackgroundDrawable = null;
            goto L10
        }

        private void updateTextAndIcon(@Nullable TextView r8, @Nullable ImageView r9) {
            Tab r0 = this.tab;
            CharSequence r1 = null;
            if (r0 != null) goto L5;
        L7:
            Drawable r2 = null;
        L8:
            Tab r3 = this.tab;
            if (r3 == null) goto L11;
            CharSequence r4 = r3.getText();
        L13:
            if (r9 == null) goto L17;
            if (r2 == null) goto L16;
            r9.setImageDrawable(r2);
            r9.setVisibility(0);
            setVisibility(0);
            goto L17
        L16:
            r9.setVisibility(8);
            r9.setImageDrawable(null);
        L17:
            boolean r5 = !TextUtils.isEmpty(r4);
            if (r8 == null) goto L26;
            if (r5 == false) goto L25;
            r8.setText(r4);
            if (Tab.access$1100(this.tab) != 1) goto L23;
            r8.setVisibility(0);
        L24:
            setVisibility(0);
            goto L26
        L23:
            r8.setVisibility(8);
            goto L24
        L25:
            r8.setVisibility(8);
            r8.setText(null);
        L26:
            if (r9 == null) goto L42;
            ViewGroup.MarginLayoutParams r10 = (ViewGroup.MarginLayoutParams) r9.getLayoutParams();
            if (r5 == true) goto L30;
        L32:
            int r6 = 0;
        L34:
            if (this.this$0.inlineLabel == false) goto L39;
            if (r6 == u.a(r10)) goto L42;
            u.c(r10, r6);
            r10.bottomMargin = 0;
        L41:
            r9.setLayoutParams(r10);
            r9.requestLayout();
            goto L42
        L39:
            if (r6 == r10.bottomMargin) goto L42;
            r10.bottomMargin = r6;
            u.c(r10, 0);
            goto L41
        L30:
            if (r9.getVisibility() != 0) goto L32;
            r6 = (int) ViewUtils.dpToPx(getContext(), 8);
        L42:
            Tab r11 = this.tab;
            if (r11 == null) goto L45;
            r1 = Tab.access$200(r11);
        L45:
            if (r5 == true) goto L48;
            r4 = r1;
        L48:
            l2.a(this, r4);
            return;
        L11:
            r4 = null;
            goto L13
        L5:
            if (r0.getIcon() == null) goto L7;
            r2 = a.r(this.tab.getIcon()).mutate();
            goto L8
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] r0 = getDrawableState();
            Drawable r1 = this.baseBackgroundDrawable;
            boolean r2 = false;
            if (r1 != null) goto L5;
        L7:
            if (r2 == false) goto L10;
            invalidate();
            this.this$0.invalidate();
            return;
        L10:
            return;
        L5:
            if (r1.isStateful() == false) goto L7;
            r2 = false | this.baseBackgroundDrawable.setState(r0);
            goto L7
        }

        int getContentHeight() {
            int r3 = 0;
            View[] r1 = {this.textView, this.iconView, this.customView};
            int r2 = 0;
            int r5 = 0;
            boolean r6 = false;
        L3:
            if (r3 >= 3) goto L17;
            View r7 = r1[r3];
            if (r7 == null) goto L15;
            if (r7.getVisibility() != 0) goto L15;
            if (r6 == false) goto L10;
            r5 = Math.min(r5, r7.getTop());
        L11:
            if (r6 == false) goto L13;
            r2 = Math.max(r2, r7.getBottom());
        L14:
            r6 = true;
            goto L15
        L13:
            r2 = r7.getBottom();
            goto L14
        L10:
            r5 = r7.getTop();
        L15:
            r3 = r3 + 1;
            goto L3
        L17:
            return r2 - r5;
        }

        int getContentWidth() {
            int r3 = 0;
            View[] r1 = {this.textView, this.iconView, this.customView};
            int r2 = 0;
            int r5 = 0;
            boolean r6 = false;
        L3:
            if (r3 >= 3) goto L17;
            View r7 = r1[r3];
            if (r7 == null) goto L15;
            if (r7.getVisibility() != 0) goto L15;
            if (r6 == false) goto L10;
            r5 = Math.min(r5, r7.getLeft());
        L11:
            if (r6 == false) goto L13;
            r2 = Math.max(r2, r7.getRight());
        L14:
            r6 = true;
            goto L15
        L13:
            r2 = r7.getRight();
            goto L14
        L10:
            r5 = r7.getLeft();
        L15:
            r3 = r3 + 1;
            goto L3
        L17:
            return r2 - r5;
        }

        @Nullable
        public Tab getTab() {
            return this.tab;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo r7) {
            super.onInitializeAccessibilityNodeInfo(r7);
            BadgeDrawable r0 = this.badgeDrawable;
            if (r0 != null) goto L5;
        L7:
            j r8 = j.J0(r7);
            r8.g0(j.c.a(0, 1, this.tab.getPosition(), 1, false, isSelected()));
            if (isSelected() == false) goto L10;
            r8.e0(false);
            r8.U(j.a.i);
        L10:
            r8.x0(getResources().getString(R.string.item_view_role_description));
            return;
        L5:
            if (r0.isVisible() == false) goto L7;
            r7.setContentDescription(getContentDescription() + ", " + this.badgeDrawable.getContentDescription());
            goto L7
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int r8, int r9) {
            int r0 = View.MeasureSpec.getSize(r8);
            int r1 = View.MeasureSpec.getMode(r8);
            int r2 = this.this$0.getTabMaxWidth();
            if (r2 <= 0) goto L7;
            if (r1 == 0) goto L6;
            if (r0 <= r2) goto L7;
        L6:
            r8 = View.MeasureSpec.makeMeasureSpec(this.this$0.tabMaxWidth, Integer.MIN_VALUE);
        L7:
            super.onMeasure(r8, r9);
            if (this.textView == null) goto L35;
            float r3 = this.this$0.tabTextSize;
            int r4 = this.defaultMaxLines;
            ImageView r5 = this.iconView;
            boolean r6 = true;
            if (r5 != null) goto L12;
        L14:
            TextView r7 = this.textView;
            if (r7 != null) goto L17;
        L19:
            float r10 = this.textView.getTextSize();
            int r11 = this.textView.getLineCount();
            int r12 = TextViewCompat.d(this.textView);
            if (r3 != r10) goto L24;
            if (r12 < 0) goto L36;
            if (r4 != r12) goto L24;
            return;
        L36:
            return;
        L24:
            if (this.this$0.mode != 1) goto L32;
            if (r3 <= r10) goto L32;
            if (r11 != 1) goto L32;
            Layout r13 = this.textView.getLayout();
            if (r13 != null) goto L30;
        L31:
            r6 = false;
            goto L32
        L30:
            if (approximateLineWidth(r13, 0, r3) > ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) goto L31;
        L32:
            if (r6 == false) goto L38;
            this.textView.setTextSize(0, r3);
            this.textView.setMaxLines(r4);
            super.onMeasure(r8, r9);
            return;
        L38:
            return;
        L17:
            if (r7.getLineCount() <= 1) goto L19;
            r3 = this.this$0.tabTextMultiLineSize;
            goto L19
        L12:
            if (r5.getVisibility() != 0) goto L14;
            r4 = 1;
            goto L19
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean r0 = super.performClick();
            if (this.tab == null) goto L8;
            if (r0 == true) goto L6;
            playSoundEffect(0);
        L6:
            this.tab.select();
            return true;
        L8:
            return r0;
        }

        void reset() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void setSelected(boolean r2) {
            if (isSelected() != r2) goto L6;
        L6:
            super.setSelected(r2);
            TextView r0 = this.textView;
            if (r0 == null) goto L9;
            r0.setSelected(r2);
        L9:
            ImageView r1 = this.iconView;
            if (r1 == null) goto L12;
            r1.setSelected(r2);
        L12:
            View r3 = this.customView;
            if (r3 == null) goto L16;
            r3.setSelected(r2);
            return;
        }

        void setTab(@Nullable Tab r2) {
            if (r2 == this.tab) goto L6;
            this.tab = r2;
            update();
            return;
        }

        final void update() {
            Tab r0 = this.tab;
            Drawable r1 = null;
            if (r0 == null) goto L5;
            View r2 = r0.getCustomView();
        L6:
            if (r2 == null) goto L22;
            ViewParent r3 = r2.getParent();
            if (r3 == this) goto L12;
            if (r3 == null) goto L11;
            ((ViewGroup) r3).removeView(r2);
        L11:
            addView(r2);
        L12:
            this.customView = r2;
            TextView r4 = this.textView;
            if (r4 == null) goto L15;
            r4.setVisibility(8);
        L15:
            ImageView r5 = this.iconView;
            if (r5 == null) goto L18;
            r5.setVisibility(8);
            this.iconView.setImageDrawable(null);
        L18:
            TextView r6 = (TextView) r2.findViewById(android.R.id.text1);
            this.customTextView = r6;
            if (r6 == null) goto L21;
            this.defaultMaxLines = TextViewCompat.d(r6);
        L21:
            this.customIconView = (ImageView) r2.findViewById(android.R.id.icon);
        L27:
            if (this.customView == null) goto L29;
            TextView r7 = this.customTextView;
            if (r7 == null) goto L49;
        L50:
            updateTextAndIcon(r7, this.customIconView);
        L51:
            if (r0 != null) goto L53;
        L55:
            if (r0 != null) goto L57;
        L59:
            boolean r8 = false;
        L60:
            setSelected(r8);
            return;
        L57:
            if (r0.isSelected() == false) goto L59;
            r8 = true;
            goto L60
        L53:
            if (TextUtils.isEmpty(Tab.access$200(r0)) == true) goto L55;
            setContentDescription(Tab.access$200(r0));
            goto L55
        L49:
            if (this.customIconView == null) goto L51;
        L29:
            if (this.iconView != null) goto L31;
            inflateAndAddDefaultIconView();
        L31:
            if (r0 != null) goto L33;
        L35:
            if (r1 == null) goto L40;
            a.o(r1, this.this$0.tabIconTint);
            PorterDuff.Mode r9 = this.this$0.tabIconTintMode;
            if (r9 == null) goto L40;
            a.p(r1, r9);
        L40:
            if (this.textView != null) goto L42;
            inflateAndAddDefaultTextView();
            this.defaultMaxLines = TextViewCompat.d(this.textView);
        L42:
            TextViewCompat.q(this.textView, this.this$0.tabTextAppearance);
            ColorStateList r10 = this.this$0.tabTextColors;
            if (r10 == null) goto L45;
            this.textView.setTextColor(r10);
        L45:
            updateTextAndIcon(this.textView, this.iconView);
            tryUpdateBadgeAnchor();
            addOnLayoutChangeListener(this.iconView);
            addOnLayoutChangeListener(this.textView);
            goto L51
        L33:
            if (r0.getIcon() == null) goto L35;
            r1 = a.r(r0.getIcon()).mutate();
            goto L35
        L22:
            View r11 = this.customView;
            if (r11 == null) goto L25;
            removeView(r11);
            this.customView = null;
        L25:
            this.customTextView = null;
            this.customIconView = null;
            goto L27
        L5:
            r2 = null;
            goto L6
        }

        final void updateOrientation() {
            setOrientation(!this.this$0.inlineLabel ? 1 : 0);
            TextView r0 = this.customTextView;
            if (r0 == null) goto L5;
        L8:
            ImageView r1 = this.customIconView;
        L9:
            updateTextAndIcon(r0, r1);
            return;
        L5:
            if (this.customIconView != null) goto L8;
            r0 = this.textView;
            r1 = this.iconView;
            goto L9
        }
    }

    public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {
        private final ViewPager viewPager;

        public ViewPagerOnTabSelectedListener(ViewPager r1) {
            this.viewPager = r1;
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(Tab r1) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(@NonNull Tab r2) {
            this.viewPager.setCurrentItem(r2.getPosition());
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(Tab r1) {
        }
    }

    static {
        tabPool = new g(16);
    }

    public TabLayout(@NonNull Context r2) {
        this(r2, null);
    }

    public TabLayout(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.tabStyle);
    }

    public TabLayout(@NonNull Context r13, @Nullable AttributeSet r14, int r15) {
        int r4 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(r13, r14, r15, r4), r14, r15);
        this.tabs = new ArrayList();
        this.tabSelectedIndicator = new GradientDrawable();
        this.tabSelectedIndicatorColor = 0;
        this.tabMaxWidth = Integer.MAX_VALUE;
        this.selectedListeners = new ArrayList();
        this.tabViewPool = new f(12);
        Context r7 = getContext();
        setHorizontalScrollBarEnabled(false);
        SlidingTabIndicator r8 = new SlidingTabIndicator(this, r7);
        this.slidingTabIndicator = r8;
        super.addView(r8, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray r16 = ThemeEnforcement.obtainStyledAttributes(r7, r14, new int[]{R.attr.tabBackground, R.attr.tabContentStart, R.attr.tabGravity, R.attr.tabIconTint, R.attr.tabIconTintMode, R.attr.tabIndicator, R.attr.tabIndicatorAnimationDuration, R.attr.tabIndicatorAnimationMode, R.attr.tabIndicatorColor, R.attr.tabIndicatorFullWidth, R.attr.tabIndicatorGravity, R.attr.tabIndicatorHeight, R.attr.tabInlineLabel, R.attr.tabMaxWidth, R.attr.tabMinWidth, R.attr.tabMode, R.attr.tabPadding, R.attr.tabPaddingBottom, R.attr.tabPaddingEnd, R.attr.tabPaddingStart, R.attr.tabPaddingTop, R.attr.tabRippleColor, R.attr.tabSelectedTextColor, R.attr.tabTextAppearance, R.attr.tabTextColor, R.attr.tabUnboundedRipple}, r15, r4, new int[]{23});
        if ((getBackground() instanceof ColorDrawable) == false) goto L5;
        ColorDrawable r17 = (ColorDrawable) getBackground();
        MaterialShapeDrawable r0 = new MaterialShapeDrawable();
        r0.setFillColor(ColorStateList.valueOf(r17.getColor()));
        r0.initializeElevationOverlay(r7);
        r0.setElevation(ViewCompat.A(this));
        ViewCompat.C0(this, r0);
    L5:
        setSelectedTabIndicator(MaterialResources.getDrawable(r7, r16, 5));
        setSelectedTabIndicatorColor(r16.getColor(8, 0));
        r8.setSelectedIndicatorHeight(r16.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(r16.getInt(10, 0));
        setTabIndicatorFullWidth(r16.getBoolean(9, true));
        setTabIndicatorAnimationMode(r16.getInt(7, 0));
        int r1 = r16.getDimensionPixelSize(16, 0);
        this.tabPaddingBottom = r1;
        this.tabPaddingEnd = r1;
        this.tabPaddingTop = r1;
        this.tabPaddingStart = r1;
        this.tabPaddingStart = r16.getDimensionPixelSize(19, r1);
        this.tabPaddingTop = r16.getDimensionPixelSize(20, this.tabPaddingTop);
        this.tabPaddingEnd = r16.getDimensionPixelSize(18, this.tabPaddingEnd);
        this.tabPaddingBottom = r16.getDimensionPixelSize(17, this.tabPaddingBottom);
        int r2 = r16.getResourceId(23, R.style.TextAppearance_Design_Tab);
        this.tabTextAppearance = r2;
        TypedArray r18 = r7.obtainStyledAttributes(r2, new int[]{android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.textAllCaps, R.attr.textLocale});
        this.tabTextSize = r18.getDimensionPixelSize(0, 0);     // Catch: Throwable -> L15
        this.tabTextColors = MaterialResources.getColorStateList(r7, r18, 3);     // Catch: Throwable -> L15
        r18.recycle();
        if (r16.hasValue(24) == false) goto L11;
        this.tabTextColors = MaterialResources.getColorStateList(r7, r16, 24);
    L11:
        if (r16.hasValue(22) == false) goto L13;
        this.tabTextColors = createColorStateList(this.tabTextColors.getDefaultColor(), r16.getColor(22, 0));
    L13:
        this.tabIconTint = MaterialResources.getColorStateList(r7, r16, 3);
        this.tabIconTintMode = ViewUtils.parseTintMode(r16.getInt(4, -1), null);
        this.tabRippleColorStateList = MaterialResources.getColorStateList(r7, r16, 21);
        this.tabIndicatorAnimationDuration = r16.getInt(6, 300);
        this.requestedTabMinWidth = r16.getDimensionPixelSize(14, -1);
        this.requestedTabMaxWidth = r16.getDimensionPixelSize(13, -1);
        this.tabBackgroundResId = r16.getResourceId(0, 0);
        this.contentInsetStart = r16.getDimensionPixelSize(1, 0);
        this.mode = r16.getInt(15, 1);
        this.tabGravity = r16.getInt(2, 0);
        this.inlineLabel = r16.getBoolean(12, false);
        this.unboundedRipple = r16.getBoolean(25, false);
        r16.recycle();
        Resources r19 = getResources();
        this.tabTextMultiLineSize = r19.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
        this.scrollableTabMinWidth = r19.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
        applyModeAndGravity();
        return;
    L15:
        th = move-exception;
        r18.recycle();
        throw th;
    }

    static /* synthetic */ TabIndicatorInterpolator access$1200(TabLayout r0) {
        return r0.tabIndicatorInterpolator;
    }

    static /* synthetic */ int access$1400(TabLayout r0) {
        return r0.tabSelectedIndicatorColor;
    }

    private void addTabFromItemView(@NonNull TabItem r3) {
        Tab r0 = newTab();
        CharSequence r1 = r3.text;
        if (r1 == null) goto L5;
        r0.setText(r1);
    L5:
        Drawable r2 = r3.icon;
        if (r2 == null) goto L8;
        r0.setIcon(r2);
    L8:
        int r4 = r3.customLayout;
        if (r4 == 0) goto L12;
        r0.setCustomView(r4);
    L12:
        if (TextUtils.isEmpty(r3.getContentDescription()) == true) goto L14;
        r0.setContentDescription(r3.getContentDescription());
    L14:
        addTab(r0);
    }

    private void addTabView(@NonNull Tab r4) {
        TabView r0 = r4.view;
        r0.setSelected(false);
        r0.setActivated(false);
        this.slidingTabIndicator.addView(r0, r4.getPosition(), createLayoutParamsForTabs());
    }

    private void addViewInternal(View r2) {
        if ((r2 instanceof TabItem) == false) goto L7;
        addTabFromItemView((TabItem) r2);
        return;
    L7:
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void animateToTab(int r7) {
        if (r7 != (-1)) goto L6;
        return;
    L6:
        if (getWindowToken() != null) goto L8;
    L17:
        setScrollPosition(r7, 0.0f, true);
        return;
    L8:
        if (ViewCompat.b0(this) == false) goto L17;
        if (this.slidingTabIndicator.childrenNeedLayout() == true) goto L17;
        int r0 = getScrollX();
        int r2 = calculateScrollXForTab(r7, 0.0f);
        if (r0 == r2) goto L15;
        ensureScrollAnimator();
        this.scrollAnimator.setIntValues(new int[]{r0, r2});
        this.scrollAnimator.start();
    L15:
        this.slidingTabIndicator.animateIndicatorToPosition(r7, this.tabIndicatorAnimationDuration);
    }

    private void applyGravityForModeScrollable(int r2) {
        if (r2 == 0) goto L9;
        int r0 = 1;
        if (r2 != 1) goto L6;
        SlidingTabIndicator r3 = this.slidingTabIndicator;
    L11:
        r3.setGravity(r0);
        return;
    L6:
        if (r2 != 2) goto L13;
    L10:
        r3 = this.slidingTabIndicator;
        r0 = 8388611;
        goto L11
    L13:
        return;
    L9:
        Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        goto L10
    }

    private void applyModeAndGravity() {
        int r0 = this.mode;
        if (r0 == 0) goto L7;
        if (r0 == 2) goto L7;
        int r1 = 0;
    L8:
        ViewCompat.N0(this.slidingTabIndicator, r1, 0, 0, 0);
        int r2 = this.mode;
        if (r2 == 0) goto L17;
        if (r2 == 1) goto L14;
        if (r2 == 2) goto L14;
    L18:
        updateTabViews(true);
        return;
    L14:
        if (this.tabGravity != 2) goto L16;
        Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
    L16:
        this.slidingTabIndicator.setGravity(1);
        goto L18
    L17:
        applyGravityForModeScrollable(this.tabGravity);
    L7:
        r1 = Math.max(0, this.contentInsetStart - this.tabPaddingStart);
        goto L8
    }

    private int calculateScrollXForTab(int r5, float r6) {
        int r0 = this.mode;
        int r1 = 0;
        if (r0 == 0) goto L7;
        if (r0 == 2) goto L7;
        return 0;
    L7:
        View r2 = this.slidingTabIndicator.getChildAt(r5);
        int r7 = r5 + 1;
        if (r7 >= this.slidingTabIndicator.getChildCount()) goto L10;
        View r8 = this.slidingTabIndicator.getChildAt(r7);
    L11:
        if (r2 == null) goto L13;
        int r3 = r2.getWidth();
    L14:
        if (r8 == null) goto L16;
        r1 = r8.getWidth();
    L16:
        int r9 = (r2.getLeft() + (r3 / 2)) - (getWidth() / 2);
        int r10 = (int) (((r3 + r1) * 0.5f) * r6);
        if (ViewCompat.G(this) != 0) goto L20;
        return r9 + r10;
    L20:
        return r9 - r10;
    L13:
        r3 = 0;
        goto L14
    L10:
        r8 = null;
        goto L11
    }

    private void configureTab(@NonNull Tab r2, int r3) {
        r2.setPosition(r3);
        this.tabs.add(r3, r2);
        int r4 = this.tabs.size();
    L3:
        r3 = r3 + 1;
        if (r3 >= r4) goto L6;
        this.tabs.get(r3).setPosition(r3);
        goto L3
    }

    @NonNull
    private static ColorStateList createColorStateList(int r4, int r5) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{r5, r4});
    }

    @NonNull
    private LinearLayout.LayoutParams createLayoutParamsForTabs() {
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-2, -1);
        updateTabViewLayoutParams(r0);
        return r0;
    }

    @NonNull
    private TabView createTabView(@NonNull Tab r3) {
        e<TabView> r0 = this.tabViewPool;
        if (r0 == null) goto L5;
        TabView r1 = r0.a();
    L6:
        if (r1 != null) goto L8;
        r1 = new TabView(this, getContext());
    L8:
        r1.setTab(r3);
        r1.setFocusable(true);
        r1.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(Tab.access$200(r3)) == false) goto L11;
        CharSequence r4 = Tab.access$300(r3);
    L12:
        r1.setContentDescription(r4);
        return r1;
    L11:
        r4 = Tab.access$200(r3);
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    private void dispatchTabReselected(@NonNull Tab r3) {
        int r0 = this.selectedListeners.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        this.selectedListeners.get(r0).onTabReselected(r3);
        r0 = r0 - 1;
        goto L3
    }

    private void dispatchTabSelected(@NonNull Tab r3) {
        int r0 = this.selectedListeners.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        this.selectedListeners.get(r0).onTabSelected(r3);
        r0 = r0 - 1;
        goto L3
    }

    private void dispatchTabUnselected(@NonNull Tab r3) {
        int r0 = this.selectedListeners.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        this.selectedListeners.get(r0).onTabUnselected(r3);
        r0 = r0 - 1;
        goto L3
    }

    private void ensureScrollAnimator() {
        if (this.scrollAnimator != null) goto L6;
        ValueAnimator r0 = new ValueAnimator();
        this.scrollAnimator = r0;
        r0.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
        this.scrollAnimator.setDuration(this.tabIndicatorAnimationDuration);
        this.scrollAnimator.addUpdateListener(new AnonymousClass1(this));
        return;
    }

    @Dimension
    private int getDefaultHeight() {
        int r0 = this.tabs.size();
        boolean r1 = false;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        Tab r3 = this.tabs.get(r2);
        if (r3 == null) goto L11;
        if (r3.getIcon() == null) goto L11;
        if (TextUtils.isEmpty(r3.getText()) == true) goto L11;
        r1 = true;
    L11:
        r2 = r2 + 1;
    L12:
        if (r1 == true) goto L14;
    L16:
        return 48;
    L14:
        if (this.inlineLabel == true) goto L16;
        return 72;
    }

    private int getTabMinWidth() {
        int r0 = this.requestedTabMinWidth;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        int r1 = this.mode;
        if (r1 == 0) goto L12;
        if (r1 == 2) goto L12;
        return 0;
    L12:
        return this.scrollableTabMinWidth;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.slidingTabIndicator.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void removeTabViewAt(int r3) {
        TabView r0 = (TabView) this.slidingTabIndicator.getChildAt(r3);
        this.slidingTabIndicator.removeViewAt(r3);
        if (r0 == null) goto L5;
        r0.reset();
        this.tabViewPool.b(r0);
    L5:
        requestLayout();
    }

    private void setSelectedTabView(int r7) {
        int r0 = this.slidingTabIndicator.getChildCount();
        if (r7 >= r0) goto L15;
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L19;
        View r3 = this.slidingTabIndicator.getChildAt(r2);
        boolean r4 = true;
        if (r2 != r7) goto L9;
        boolean r5 = true;
    L10:
        r3.setSelected(r5);
        if (r2 == r7) goto L14;
        r4 = false;
    L14:
        r3.setActivated(r4);
        r2 = r2 + 1;
        goto L5
    L9:
        r5 = false;
        goto L10
    L19:
        return;
    }

    private void setupWithViewPager(@Nullable ViewPager r3, boolean r4, boolean r5) {
        ViewPager r0 = this.viewPager;
        if (r0 == null) goto L10;
        TabLayoutOnPageChangeListener r1 = this.pageChangeListener;
        if (r1 == null) goto L7;
        r0.removeOnPageChangeListener(r1);
    L7:
        AdapterChangeListener r2 = this.adapterChangeListener;
        if (r2 == null) goto L10;
        this.viewPager.removeOnAdapterChangeListener(r2);
    L10:
        BaseOnTabSelectedListener r6 = this.currentVpSelectedListener;
        if (r6 == null) goto L13;
        removeOnTabSelectedListener(r6);
        this.currentVpSelectedListener = null;
    L13:
        if (r3 == null) goto L24;
        this.viewPager = r3;
        if (this.pageChangeListener != null) goto L17;
        this.pageChangeListener = new TabLayoutOnPageChangeListener(this);
    L17:
        this.pageChangeListener.reset();
        r3.addOnPageChangeListener(this.pageChangeListener);
        ViewPagerOnTabSelectedListener r7 = new ViewPagerOnTabSelectedListener(r3);
        this.currentVpSelectedListener = r7;
        addOnTabSelectedListener(r7);
        PagerAdapter r8 = r3.getAdapter();
        if (r8 == null) goto L21;
        setPagerAdapter(r8, r4);
    L21:
        if (this.adapterChangeListener != null) goto L23;
        this.adapterChangeListener = new AdapterChangeListener(this);
    L23:
        this.adapterChangeListener.setAutoRefresh(r4);
        r3.addOnAdapterChangeListener(this.adapterChangeListener);
        setScrollPosition(r3.getCurrentItem(), 0.0f, true);
    L25:
        this.setupViewPagerImplicitly = r5;
        return;
    L24:
        this.viewPager = null;
        setPagerAdapter(null, false);
        goto L25
    }

    private void updateAllTabs() {
        int r0 = this.tabs.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.tabs.get(r1).updateView();
        r1 = r1 + 1;
        goto L3
    }

    private void updateTabViewLayoutParams(@NonNull LinearLayout.LayoutParams r3) {
        if (this.mode == 1) goto L5;
    L7:
        r3.width = -2;
        float r0 = 0.0f;
    L8:
        r3.weight = r0;
        return;
    L5:
        if (this.tabGravity != 0) goto L7;
        r3.width = 0;
        r0 = 1.0f;
        goto L8
    }

    @Deprecated
    public void addOnTabSelectedListener(@Nullable BaseOnTabSelectedListener r2) {
        if (this.selectedListeners.contains(r2) == true) goto L6;
        this.selectedListeners.add(r2);
        return;
    }

    public void addOnTabSelectedListener(@NonNull OnTabSelectedListener r1) {
        addOnTabSelectedListener(r1);
    }

    public void addTab(@NonNull Tab r2) {
        addTab(r2, this.tabs.isEmpty());
    }

    public void addTab(@NonNull Tab r2, int r3) {
        addTab(r2, r3, this.tabs.isEmpty());
    }

    public void addTab(@NonNull Tab r2, int r3, boolean r4) {
        if (r2.parent != this) goto L9;
        configureTab(r2, r3);
        addTabView(r2);
        if (r4 == false) goto L10;
        r2.select();
        return;
    L10:
        return;
    L9:
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    public void addTab(@NonNull Tab r2, boolean r3) {
        addTab(r2, this.tabs.size(), r3);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View r1) {
        addViewInternal(r1);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View r1, int r2) {
        addViewInternal(r1);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View r1, int r2, ViewGroup.LayoutParams r3) {
        addViewInternal(r1);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View r1, ViewGroup.LayoutParams r2) {
        addViewInternal(r1);
    }

    public void clearOnTabSelectedListeners() {
        this.selectedListeners.clear();
    }

    protected Tab createTabFromPool() {
        Tab r0 = tabPool.a();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new Tab();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        Tab r0 = this.selectedTab;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.getPosition();
    }

    @Nullable
    public Tab getTabAt(int r2) {
        if (r2 >= 0) goto L4;
    L7:
        return null;
    L4:
        if (r2 >= getTabCount()) goto L7;
        return this.tabs.get(r2);
    }

    public int getTabCount() {
        return this.tabs.size();
    }

    public int getTabGravity() {
        return this.tabGravity;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.tabIconTint;
    }

    public int getTabIndicatorAnimationMode() {
        return this.tabIndicatorAnimationMode;
    }

    public int getTabIndicatorGravity() {
        return this.tabIndicatorGravity;
    }

    int getTabMaxWidth() {
        return this.tabMaxWidth;
    }

    public int getTabMode() {
        return this.mode;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.tabRippleColorStateList;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.tabSelectedIndicator;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.tabTextColors;
    }

    public boolean hasUnboundedRipple() {
        return this.unboundedRipple;
    }

    public boolean isInlineLabel() {
        return this.inlineLabel;
    }

    public boolean isTabIndicatorFullWidth() {
        return this.tabIndicatorFullWidth;
    }

    @NonNull
    public Tab newTab() {
        Tab r0 = createTabFromPool();
        r0.parent = this;
        r0.view = createTabView(r0);
        if (Tab.access$000(r0) == (-1)) goto L5;
        r0.view.setId(Tab.access$000(r0));
    L5:
        return r0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.setParentAbsoluteElevation(this);
        if (this.viewPager != null) goto L8;
        ViewParent r0 = getParent();
        if ((r0 instanceof ViewPager) == false) goto L9;
        setupWithViewPager((ViewPager) r0, true, true);
        return;
    L9:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.setupViewPagerImplicitly == false) goto L6;
        setupWithViewPager(null);
        this.setupViewPagerImplicitly = false;
        return;
    }

    @Override // android.view.View
    protected void onDraw(@NonNull Canvas r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.slidingTabIndicator.getChildCount()) goto L9;
        View r1 = this.slidingTabIndicator.getChildAt(r0);
        if ((r1 instanceof TabView) == false) goto L8;
        TabView.access$400((TabView) r1, r4);
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        super.onDraw(r4);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo r4) {
        super.onInitializeAccessibilityNodeInfo(r4);
        j.J0(r4).f0(j.b.b(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        int r0 = Math.round(ViewUtils.dpToPx(getContext(), getDefaultHeight()));
        int r1 = View.MeasureSpec.getMode(r8);
        boolean r4 = false;
        if (r1 == Integer.MIN_VALUE) goto L8;
        if (r1 != 0) goto L12;
        r8 = View.MeasureSpec.makeMeasureSpec((r0 + getPaddingTop()) + getPaddingBottom(), 1073741824);
    L12:
        int r2 = View.MeasureSpec.getSize(r7);
        if (View.MeasureSpec.getMode(r7) == 0) goto L19;
        int r3 = this.requestedTabMaxWidth;
        if (r3 > 0) goto L18;
        r3 = (int) (r2 - ViewUtils.dpToPx(getContext(), 56));
    L18:
        this.tabMaxWidth = r3;
    L19:
        super.onMeasure(r7, r8);
        if (getChildCount() != 1) goto L36;
        View r9 = getChildAt(0);
        int r5 = this.mode;
        if (r5 == 0) goto L31;
        if (r5 == 1) goto L28;
        if (r5 == 2) goto L31;
    L33:
        if (r4 == false) goto L37;
        r9.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(r8, getPaddingTop() + getPaddingBottom(), r9.getLayoutParams().height));
        return;
    L37:
        return;
    L28:
        if (r9.getMeasuredWidth() == getMeasuredWidth()) goto L33;
    L29:
        r4 = true;
    L31:
        if (r9.getMeasuredWidth() >= getMeasuredWidth()) goto L33;
    L36:
        return;
    L8:
        if (getChildCount() != 1) goto L12;
        if (View.MeasureSpec.getSize(r8) < r0) goto L12;
        getChildAt(0).setMinimumHeight(r0);
        goto L12
    }

    void populateFromPagerAdapter() {
        removeAllTabs();
        PagerAdapter r0 = this.pagerAdapter;
        if (r0 == null) goto L17;
        int r1 = r0.getCount();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        addTab(newTab().setText(this.pagerAdapter.getPageTitle(r2)), false);
        r2 = r2 + 1;
        goto L5
    L7:
        ViewPager r3 = this.viewPager;
        if (r3 == null) goto L18;
        if (r1 <= 0) goto L19;
        int r4 = r3.getCurrentItem();
        if (r4 != getSelectedTabPosition()) goto L13;
        return;
    L13:
        if (r4 >= getTabCount()) goto L21;
        selectTab(getTabAt(r4));
        return;
    L21:
        return;
    L19:
        return;
    L18:
        return;
    }

    protected boolean releaseFromTabPool(Tab r2) {
        return tabPool.b(r2);
    }

    public void removeAllTabs() {
        int r0 = this.slidingTabIndicator.getChildCount() - 1;
    L3:
        if (r0 < 0) goto L5;
        removeTabViewAt(r0);
        r0 = r0 - 1;
        goto L3
    L5:
        Iterator<Tab> r1 = this.tabs.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        Tab r2 = r1.next();
        r1.remove();
        r2.reset();
        releaseFromTabPool(r2);
        goto L7
    L9:
        this.selectedTab = null;
    }

    @Deprecated
    public void removeOnTabSelectedListener(@Nullable BaseOnTabSelectedListener r2) {
        this.selectedListeners.remove(r2);
    }

    public void removeOnTabSelectedListener(@NonNull OnTabSelectedListener r1) {
        removeOnTabSelectedListener(r1);
    }

    public void removeTab(@NonNull Tab r2) {
        if (r2.parent != this) goto L7;
        removeTabAt(r2.getPosition());
        return;
    L7:
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    public void removeTabAt(int r6) {
        Tab r0 = this.selectedTab;
        if (r0 == null) goto L5;
        int r1 = r0.getPosition();
    L6:
        removeTabViewAt(r6);
        Tab r2 = this.tabs.remove(r6);
        if (r2 == null) goto L9;
        r2.reset();
        releaseFromTabPool(r2);
    L9:
        int r3 = this.tabs.size();
        int r4 = r6;
    L10:
        if (r4 >= r3) goto L12;
        this.tabs.get(r4).setPosition(r4);
        r4 = r4 + 1;
        goto L10
    L12:
        if (r1 == r6) goto L14;
        return;
    L14:
        if (this.tabs.isEmpty() == false) goto L16;
        Tab r7 = null;
    L17:
        selectTab(r7);
        return;
    L16:
        r7 = this.tabs.get(Math.max(0, r6 - 1));
        goto L17
    L5:
        r1 = 0;
        goto L6
    }

    public void selectTab(@Nullable Tab r2) {
        selectTab(r2, true);
    }

    public void selectTab(@Nullable Tab r5, boolean r6) {
        Tab r0 = this.selectedTab;
        if (r0 != r5) goto L7;
        if (r0 == null) goto L25;
        dispatchTabReselected(r5);
        animateToTab(r5.getPosition());
        return;
    L25:
        return;
    L7:
        if (r5 == null) goto L9;
        int r2 = r5.getPosition();
    L10:
        if (r6 == false) goto L19;
        if (r0 != null) goto L13;
    L14:
        if (r2 == (-1)) goto L16;
        setScrollPosition(r2, 0.0f, true);
    L17:
        if (r2 == (-1)) goto L19;
        setSelectedTabView(r2);
    L16:
        animateToTab(r2);
        goto L17
    L13:
        if (r0.getPosition() != (-1)) goto L16;
    L19:
        this.selectedTab = r5;
        if (r0 == null) goto L22;
        dispatchTabUnselected(r0);
    L22:
        if (r5 == null) goto L27;
        dispatchTabSelected(r5);
        return;
    L27:
        return;
    L9:
        r2 = -1;
        goto L10
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float r1) {
        super.setElevation(r1);
        MaterialShapeUtils.setElevation(this, r1);
    }

    public void setInlineLabel(boolean r3) {
        if (this.inlineLabel == r3) goto L16;
        this.inlineLabel = r3;
        int r4 = 0;
    L6:
        if (r4 >= this.slidingTabIndicator.getChildCount()) goto L11;
        View r0 = this.slidingTabIndicator.getChildAt(r4);
        if ((r0 instanceof TabView) == false) goto L10;
        ((TabView) r0).updateOrientation();
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        applyModeAndGravity();
        return;
    }

    public void setInlineLabelResource(@BoolRes int r2) {
        setInlineLabel(getResources().getBoolean(r2));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable BaseOnTabSelectedListener r2) {
        BaseOnTabSelectedListener r0 = this.selectedListener;
        if (r0 == null) goto L5;
        removeOnTabSelectedListener(r0);
    L5:
        this.selectedListener = r2;
        if (r2 == null) goto L9;
        addOnTabSelectedListener(r2);
        return;
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable OnTabSelectedListener r1) {
        setOnTabSelectedListener(r1);
    }

    void setPagerAdapter(@Nullable PagerAdapter r3, boolean r4) {
        PagerAdapter r0 = this.pagerAdapter;
        if (r0 == null) goto L7;
        DataSetObserver r1 = this.pagerAdapterObserver;
        if (r1 == null) goto L7;
        r0.unregisterDataSetObserver(r1);
    L7:
        this.pagerAdapter = r3;
        if (r4 == false) goto L14;
        if (r3 == null) goto L14;
        if (this.pagerAdapterObserver != null) goto L13;
        this.pagerAdapterObserver = new PagerAdapterObserver(this);
    L13:
        r3.registerDataSetObserver(this.pagerAdapterObserver);
    L14:
        populateFromPagerAdapter();
    }

    void setScrollAnimatorListener(Animator.AnimatorListener r2) {
        ensureScrollAnimator();
        this.scrollAnimator.addListener(r2);
    }

    public void setScrollPosition(int r2, float r3, boolean r4) {
        setScrollPosition(r2, r3, r4, true);
    }

    public void setScrollPosition(int r3, float r4, boolean r5, boolean r6) {
        int r0 = Math.round(r3 + r4);
        if (r0 >= 0) goto L5;
        return;
    L5:
        if (r0 >= this.slidingTabIndicator.getChildCount()) goto L20;
        if (r6 == false) goto L9;
        this.slidingTabIndicator.setIndicatorPositionFromTabPosition(r3, r4);
    L9:
        ValueAnimator r7 = this.scrollAnimator;
        if (r7 != null) goto L12;
    L14:
        scrollTo(calculateScrollXForTab(r3, r4), 0);
        if (r5 == false) goto L19;
        setSelectedTabView(r0);
        return;
    L19:
        return;
    L12:
        if (r7.isRunning() == false) goto L14;
        this.scrollAnimator.cancel();
        goto L14
    }

    public void setSelectedTabIndicator(@DrawableRes int r2) {
        if (r2 == 0) goto L4;
        Drawable r3 = androidx.appcompat.content.res.a.b(getContext(), r2);
    L5:
        setSelectedTabIndicator(r3);
        return;
    L4:
        r3 = null;
        goto L5
    }

    public void setSelectedTabIndicator(@Nullable Drawable r2) {
        if (this.tabSelectedIndicator == r2) goto L9;
        if (r2 != null) goto L7;
        r2 = new GradientDrawable();
    L7:
        this.tabSelectedIndicator = r2;
        return;
    }

    public void setSelectedTabIndicatorColor(@ColorInt int r1) {
        this.tabSelectedIndicatorColor = r1;
    }

    public void setSelectedTabIndicatorGravity(int r2) {
        if (this.tabIndicatorGravity == r2) goto L6;
        this.tabIndicatorGravity = r2;
        ViewCompat.o0(this.slidingTabIndicator);
        return;
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int r2) {
        this.slidingTabIndicator.setSelectedIndicatorHeight(r2);
    }

    public void setTabGravity(int r2) {
        if (this.tabGravity == r2) goto L6;
        this.tabGravity = r2;
        applyModeAndGravity();
        return;
    }

    public void setTabIconTint(@Nullable ColorStateList r2) {
        if (this.tabIconTint == r2) goto L6;
        this.tabIconTint = r2;
        updateAllTabs();
        return;
    }

    public void setTabIconTintResource(@ColorRes int r2) {
        setTabIconTint(androidx.appcompat.content.res.a.a(getContext(), r2));
    }

    public void setTabIndicatorAnimationMode(int r3) {
        this.tabIndicatorAnimationMode = r3;
        if (r3 != 0) goto L5;
        TabIndicatorInterpolator r4 = new TabIndicatorInterpolator();
    L10:
        this.tabIndicatorInterpolator = r4;
        return;
    L5:
        if (r3 != 1) goto L8;
        r4 = new ElasticTabIndicatorInterpolator();
        goto L10
    L8:
        throw new IllegalArgumentException(r3 + " is not a valid TabIndicatorAnimationMode");
    }

    public void setTabIndicatorFullWidth(boolean r1) {
        this.tabIndicatorFullWidth = r1;
        ViewCompat.o0(this.slidingTabIndicator);
    }

    public void setTabMode(int r2) {
        if (r2 == this.mode) goto L6;
        this.mode = r2;
        applyModeAndGravity();
        return;
    }

    public void setTabRippleColor(@Nullable ColorStateList r3) {
        if (this.tabRippleColorStateList == r3) goto L11;
        this.tabRippleColorStateList = r3;
        int r4 = 0;
    L6:
        if (r4 >= this.slidingTabIndicator.getChildCount()) goto L15;
        View r0 = this.slidingTabIndicator.getChildAt(r4);
        if ((r0 instanceof TabView) == false) goto L10;
        TabView.access$100((TabView) r0, getContext());
    L10:
        r4 = r4 + 1;
        goto L6
    L15:
        return;
    }

    public void setTabRippleColorResource(@ColorRes int r2) {
        setTabRippleColor(androidx.appcompat.content.res.a.a(getContext(), r2));
    }

    public void setTabTextColors(int r1, int r2) {
        setTabTextColors(createColorStateList(r1, r2));
    }

    public void setTabTextColors(@Nullable ColorStateList r2) {
        if (this.tabTextColors == r2) goto L6;
        this.tabTextColors = r2;
        updateAllTabs();
        return;
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter r2) {
        setPagerAdapter(r2, false);
    }

    public void setUnboundedRipple(boolean r3) {
        if (this.unboundedRipple == r3) goto L11;
        this.unboundedRipple = r3;
        int r4 = 0;
    L6:
        if (r4 >= this.slidingTabIndicator.getChildCount()) goto L15;
        View r0 = this.slidingTabIndicator.getChildAt(r4);
        if ((r0 instanceof TabView) == false) goto L10;
        TabView.access$100((TabView) r0, getContext());
    L10:
        r4 = r4 + 1;
        goto L6
    L15:
        return;
    }

    public void setUnboundedRippleResource(@BoolRes int r2) {
        setUnboundedRipple(getResources().getBoolean(r2));
    }

    public void setupWithViewPager(@Nullable ViewPager r2) {
        setupWithViewPager(r2, true);
    }

    public void setupWithViewPager(@Nullable ViewPager r2, boolean r3) {
        setupWithViewPager(r2, r3, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    void updateTabViews(boolean r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.slidingTabIndicator.getChildCount()) goto L9;
        View r1 = this.slidingTabIndicator.getChildAt(r0);
        r1.setMinimumWidth(getTabMinWidth());
        updateTabViewLayoutParams((LinearLayout.LayoutParams) r1.getLayoutParams());
        if (r4 == false) goto L8;
        r1.requestLayout();
    L8:
        r0 = r0 + 1;
        goto L4
    }
}
