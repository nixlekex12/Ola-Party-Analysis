package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import androidx.core.view.f3;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends ViewGroup {
    protected final C0023a a;
    protected final Context b;
    protected ActionMenuView c;
    protected ActionMenuPresenter d;
    protected int f;
    protected e3 g;
    private boolean h;
    private boolean i;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0023a implements f3 {
        private boolean a;
        int b;
        final /* synthetic */ a c;

        protected C0023a(a r1) {
            this.c = r1;
        }

        @Override // androidx.core.view.f3
        public void a(View r1) {
            this.a = true;
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            if (this.a == false) goto L5;
            return;
        L5:
            a r3 = this.c;
            r3.g = null;
            a.b(r3, this.b);
        }

        @Override // androidx.core.view.f3
        public void c(View r2) {
            a.a(this.c, 0);
            this.a = false;
        }

        public C0023a d(e3 r2, int r3) {
            this.c.g = r2;
            this.b = r3;
            return this;
        }
    }

    a(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    a(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.a = new C0023a(this);
        TypedValue r6 = new TypedValue();
        if (r3.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, r6, true) == true) goto L5;
    L7:
        this.b = r3;
        return;
    L5:
        if (r6.resourceId == 0) goto L7;
        this.b = new ContextThemeWrapper(r3, r6.resourceId);
    }

    static /* synthetic */ void a(a r0, int r1) {
        super.setVisibility(r1);
    }

    static /* synthetic */ void b(a r0, int r1) {
        super.setVisibility(r1);
    }

    protected static int d(int r0, int r1, boolean r2) {
        if (r2 == false) goto L5;
        return r0 - r1;
    L5:
        return r0 + r1;
    }

    protected int c(View r2, int r3, int r4, int r5) {
        r2.measure(View.MeasureSpec.makeMeasureSpec(r3, Integer.MIN_VALUE), r4);
        return Math.max(0, (r3 - r2.getMeasuredWidth()) - r5);
    }

    protected int e(View r3, int r4, int r5, int r6, boolean r7) {
        int r0 = r3.getMeasuredWidth();
        int r1 = r3.getMeasuredHeight();
        int r8 = r5 + ((r6 - r1) / 2);
        if (r7 == false) goto L5;
        r3.layout(r4 - r0, r8, r4, r1 + r8);
    L6:
        if (r7 == true) goto L8;
        return r0;
    L8:
        return -r0;
    L5:
        r3.layout(r4, r8, r4 + r0, r1 + r8);
        goto L6
    }

    public e3 f(int r3, long r4) {
        e3 r0 = this.g;
        if (r0 == null) goto L6;
        r0.c();
    L6:
        if (r3 == 0) goto L8;
        e3 r1 = ViewCompat.e(this).b(0.0f);
    L11:
        r1.i(r4);
        r1.k(this.a.d(r1, r3));
        return r1;
    L8:
        if (getVisibility() == 0) goto L10;
        setAlpha(0.0f);
    L10:
        r1 = ViewCompat.e(this).b(1.0f);
        goto L11
    }

    public int getAnimatedVisibility() {
        if (this.g == null) goto L7;
        return this.a.b;
    L7:
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration r6) {
        super.onConfigurationChanged(r6);
        TypedArray r0 = getContext().obtainStyledAttributes(null, new int[]{R.attr.background, R.attr.backgroundSplit, R.attr.backgroundStacked, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.customNavigationLayout, R.attr.displayOptions, R.attr.divider, R.attr.elevation, R.attr.height, R.attr.hideOnContentScroll, R.attr.homeAsUpIndicator, R.attr.homeLayout, R.attr.icon, R.attr.indeterminateProgressStyle, R.attr.itemPadding, R.attr.logo, R.attr.navigationMode, R.attr.popupTheme, R.attr.progressBarPadding, R.attr.progressBarStyle, R.attr.subtitle, R.attr.subtitleTextStyle, R.attr.title, R.attr.titleTextStyle}, R.attr.actionBarStyle, 0);
        setContentHeight(r0.getLayoutDimension(13, 0));
        r0.recycle();
        ActionMenuPresenter r1 = this.d;
        if (r1 == null) goto L6;
        r1.y(r6);
        return;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent r6) {
        int r0 = r6.getActionMasked();
        if (r0 != 9) goto L6;
        this.i = false;
    L6:
        if (this.i == true) goto L12;
        boolean r7 = super.onHoverEvent(r6);
        if (r0 != 9) goto L12;
        if (r7 == true) goto L12;
        this.i = true;
    L12:
        if (r0 != 10) goto L14;
    L15:
        this.i = false;
    L16:
        return true;
    L14:
        if (r0 != 3) goto L16;
        goto L15
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        int r0 = r5.getActionMasked();
        if (r0 != 0) goto L6;
        this.h = false;
    L6:
        if (this.h == true) goto L11;
        boolean r6 = super.onTouchEvent(r5);
        if (r0 != 0) goto L11;
        if (r6 == true) goto L11;
        this.h = true;
    L11:
        if (r0 != 1) goto L13;
    L14:
        this.h = false;
    L15:
        return true;
    L13:
        if (r0 != 3) goto L15;
        goto L14
    }

    public void setContentHeight(int r1) {
        this.f = r1;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        if (r2 == getVisibility()) goto L9;
        e3 r0 = this.g;
        if (r0 == null) goto L7;
        r0.c();
    L7:
        super.setVisibility(r2);
        return;
    }
}
