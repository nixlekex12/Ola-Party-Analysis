package com.yy.base.memoryrecycle.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Animation;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.style.ViewStyleChangeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class YYTextView extends AppCompatTextView implements g, com.yy.base.memoryrecycle.style.a {
    private boolean isNoWrapSpace;
    private final p mCallbackHandler;
    private boolean mIsAttachToWindow;
    private TextUtils.TruncateAt mRealEllipsize;
    private boolean mSettingDrawable;
    private final ViewStyleChangeHelper mViewStyleChangeHelper;
    private float[] radius;
    private Drawable radiusDrawable;

    public YYTextView(Context r2) {
        super(r2);
        this.mViewStyleChangeHelper = new ViewStyleChangeHelper(this);
        this.mCallbackHandler = new p("YYTextView");
        init(null);
        adjustEllipsize();
    }

    public YYTextView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mViewStyleChangeHelper = new ViewStyleChangeHelper(this);
        this.mCallbackHandler = new p("YYTextView");
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r3, this, r4);
        init(r4);
        adjustEllipsize();
    }

    public YYTextView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.mViewStyleChangeHelper = new ViewStyleChangeHelper(this);
        this.mCallbackHandler = new p("YYTextView");
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r2, this, r3);
        init(r3);
        adjustEllipsize();
    }

    private void adjustEllipsize() {
        if (getMaxLines() == 1) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT > 21) goto L9;
        setEllipsize(null);
        return;
    }

    private boolean catchCrash(IndexOutOfBoundsException r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r6.getMessage() != null) goto L8;
    L19:
        return false;
    L8:
        if (r6.getMessage().contains("setSpan") == false) goto L19;
        StackTraceElement[] r7 = r6.getStackTrace();
        int r1 = r7.length;
        int r2 = 0;
    L10:
        if (r2 >= r1) goto L19;
        String r3 = r7[r2].getMethodName();
        if (TextUtils.equals(r3, "removeViewInternal") == true) goto L17;
        if (TextUtils.equals(r3, "removeViewAt") == true) goto L23;
        r2 = r2 + 1;
        goto L10
    L23:
        return true;
    L17:
        return true;
    }

    private void checkViewLevel() {
        int r1 = getLevelInWindow(1, this);
        if (r1 > 15) goto L13;
        com.yy.base.a.l("ViewLevel", "level:%d textView id:%d", new Object[]{Integer.valueOf(r1), Integer.valueOf(getId())});
        return;
    L13:
        String r5 = getResources().getResourceEntryName(getId());     // Catch: Resources.NotFoundException -> L6
    L8:
        if (r1 <= 20) goto L10;
        com.yy.base.a.c("ViewLevel", "fix bug level:%d textView id:%d name:%s", new Object[]{Integer.valueOf(r1), Integer.valueOf(getId()), r5});
        return;
    L10:
        com.yy.base.a.c("ViewLevel", "check level:%d textView id:%d name:%s", new Object[]{Integer.valueOf(r1), Integer.valueOf(getId()), r5});
        return;
    L6:
        r5 = "unkown";
        goto L8
    }

    private int getLevelInWindow(int r2, View r3) {
        if (r3 != null) goto L4;
        return r2;
    L4:
        if (r3.getParent() != null) goto L6;
        return r2;
    L6:
        if ((r3.getParent() instanceof View) == true) goto L9;
        return r2;
    L9:
        return getLevelInWindow(r2 + 1, (View) r3.getParent());
    }

    private float getMaxLineWidth(Layout r5) {
        int r0 = r5.getLineCount();
        float r1 = 0.0f;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1 = Math.max(r5.getLineWidth(r2), r1);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public static GradientDrawable getRoundDrawable(float[] r1, @ColorInt int r2) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setCornerRadii(r1);
        r0.setColor(r2);
        return r0;
    }

    private void init(AttributeSet r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        this.mViewStyleChangeHelper.p(r6);
        logCreate();
        TypedArray r7 = getResources().obtainAttributes(r6, new int[]{R.attr.bottom_left, R.attr.bottom_right, R.attr.hg_font, R.attr.no_wrap_space, R.attr.radius, R.attr.rtl, R.attr.top_left, R.attr.top_right});
        this.isNoWrapSpace = r7.getBoolean(3, false);
        float r0 = r7.getDimension(4, 0.0f);
        float r2 = r7.getDimension(6, r0);
        float r3 = r7.getDimension(7, r0);
        float r1 = r7.getDimension(0, r0);
        setRadius(r2, r3, r7.getDimension(1, r0), r1);
        int r4 = r7.getInt(2, -1);
        if (r4 == (-1)) goto L7;
        com.yy.base.memoryrecycle.a.a().d(this, r4);
    L7:
        r7.recycle();
    }

    private void updateRadiusBackground(@Nullable Drawable r2, float[] r3) {
        if ((r2 instanceof ColorDrawable) == false) goto L7;
        GradientDrawable r4 = getRoundDrawable(r3, ((ColorDrawable) r2).getColor());
    L5:
        this.radiusDrawable = r4;
        setBackground(r4);
        return;
    L7:
        if ((r2 instanceof GradientDrawable) == false) goto L10;
        r4 = (GradientDrawable) r2;
        r4.setCornerRadii(r3);
        goto L5
    }

    private void updateRadiusBackground(float[] r2) {
        updateRadiusBackground(getBackground(), r2);
    }

    @Override // android.widget.TextView, android.view.View
    public void addExtraDataToAccessibilityNodeInfo(AccessibilityNodeInfo r1, String r2, Bundle r3) {
        super.addExtraDataToAccessibilityNodeInfo(r1, r2, r3);     // Catch: NegativeArraySizeException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.a.c("YYTextView", "addExtraDataToAccessibilityNodeInfo", new Object[]{e});
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(g.a r2) {
        this.mCallbackHandler.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.style.a
    public void changeStyle(int r2) {
        this.mViewStyleChangeHelper.changeStyle(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.forceLayout();
        return;
    L5:
        if (j.a(r0.d(this)) == false) goto L7;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        if (this.mSettingDrawable == true) goto L5;
        com.yy.base.memoryrecycle.drawablerecycle.a.j(this);
    L5:
        Drawable r0 = super.getBackground();
        if (this.mSettingDrawable == true) goto L8;
        com.yy.base.memoryrecycle.drawablerecycle.a.k(this);
    L8:
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public Drawable getBackgroundInner() {
        return super.getBackground();
    }

    @Override // android.view.View
    public Object getTag(int r2) {
        return super.getTag(r2);
    L4:
        e = move-exception;
        com.yy.base.a.d("YYTextView", e);
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public View getTheRealView() {
        return this;
    }

    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public void invalidate() {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.invalidate();
        return;
    L5:
        if (j.a(r0.f(this)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(int r7, int r8, int r9, int r10) {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r7, r8, r9, r10);
        return;
    L5:
        if (j.a(r0.g(this, r7, r8, r9, r10)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(Rect r2) {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r2);
        return;
    L5:
        if (j.a(r0.h(this, r2)) == false) goto L7;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r2) {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.invalidateDrawable(r2);
        return;
    L5:
        if (j.a(r0.i(this, r2)) == false) goto L7;
    }

    @Override // android.view.View
    public void invalidateOutline() {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.invalidateOutline();
        return;
    L5:
        if (j.a(r0.j(this)) == false) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return this.mIsAttachToWindow;
    }

    public boolean isNoWrapSpace() {
        return this.isNoWrapSpace;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        return this.mCallbackHandler.k();
    }

    public /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        this.mIsAttachToWindow = true;
        int r1 = Build.VERSION.SDK_INT;
        if (r1 != 27) goto L5;
    L19:
        super.onAttachedToWindow();     // Catch: IndexOutOfBoundsException -> L10
    L14:
        com.yy.base.memoryrecycle.drawablerecycle.a.e(this);
        this.mCallbackHandler.l(this);
        if (this.mCallbackHandler.k() == true) goto L21;
        super.setEllipsize(this.mRealEllipsize);
        return;
    L21:
        return;
    L10:
        e = move-exception;
        if (com.yy.base.g.f == true) goto L18;
        com.yy.base.a.c("YYTextView", "safeOnAttachedToWindow", new Object[]{e});
        goto L14
    L18:
        throw e;
    L5:
        if (r1 == 26) goto L19;
        super.onAttachedToWindow();
        goto L14
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.mIsAttachToWindow = false;
        super.onDetachedFromWindow();
        this.mCallbackHandler.m(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.i(this);
        TextUtils.TruncateAt r0 = this.mRealEllipsize;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 != TextUtils.TruncateAt.MARQUEE) goto L9;
        super.setEllipsize(null);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L14;
        super.onDraw(r3);
        return;
    L14:
        super.onDraw(r3);     // Catch: IndexOutOfBoundsException -> L6
        return;
    L6:
        e = move-exception;
        if (com.yy.base.a.b == true) goto L11;
        com.yy.base.a.c("YYTextView", "YYTextView ondraw, exception:", new Object[]{e.toString()});
        return;
    L11:
        throw new RuntimeException(e);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
        super.onFocusChanged(r1, r2, r3);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        if (catchCrash(e) == false) goto L9;
        com.yy.base.a.c("YYTextView", "%s", new Object[]{e, this});
        return;
    L9:
        throw e;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        if (this.isNoWrapSpace == true) goto L5;
        return;
    L5:
        if (View.MeasureSpec.getMode(r2) != 0) goto L9;
        int r4 = (int) Math.ceil(getMaxLineWidth(getLayout()));
        setMeasuredDimension(Math.min((r4 + getPaddingStart()) + getPaddingEnd(), getMeasuredWidth()), getMeasuredHeight());
        return;
    }

    @Override // android.widget.TextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (Build.VERSION.SDK_INT < 26) goto L13;
        return super.onPreDraw();
    L6:
        e = move-exception;
        if (com.yy.base.a.b == false) goto L10;
        Toast.makeText(getContext(), "YYTextView onPreDraw IndexOutOfBoundsException", 1).show();
    L10:
        com.yy.base.a.d("YYTextView", e);
        return true;
    L13:
        return super.onPreDraw();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        return super.onTouchEvent(r2);
    L4:
        e = move-exception;
        if ((e instanceof IndexOutOfBoundsException) == false) goto L9;
        return false;
    L9:
        throw e;
    }

    public void onWindowInvisible() {
        this.mCallbackHandler.p(this);
        TextUtils.TruncateAt r0 = this.mRealEllipsize;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 != TextUtils.TruncateAt.MARQUEE) goto L9;
        super.setEllipsize(null);
        return;
    }

    public void onWindowRealVisible() {
        this.mCallbackHandler.q(this);
        if (isAttachToWindow() == false) goto L6;
        super.setEllipsize(this.mRealEllipsize);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        return super.performLongClick();
    L4:
        e = move-exception;
        com.yy.base.a.c("YYTextView", "performLongClick, exception:", new Object[]{e});
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(g.a r2) {
        this.mCallbackHandler.s(r2);
    }

    @Override // android.view.View
    public void requestLayout() {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.requestLayout();
        return;
    L5:
        if (j.a(r0.t(this)) == false) goto L7;
    }

    @Override // android.view.View
    public void setBackground(Drawable r3) {
        super.setBackground(r3);
        float[] r0 = this.radius;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == this.radiusDrawable) goto L9;
        updateRadiusBackground(r3, r0);
        return;
    }

    @Override // android.view.View
    public void setBackgroundColor(int r2) {
        super.setBackgroundColor(r2);
        if (this.radius != null) goto L5;
        return;
    L5:
        if (getBackground() == this.radiusDrawable) goto L9;
        updateRadiusBackground(this.radius);
        return;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void setBackgroundDrawable(Drawable r2) {
        this.mSettingDrawable = true;
        com.yy.base.memoryrecycle.drawablerecycle.a.h(this, r2);
        super.setBackgroundDrawable(r2);
        this.mSettingDrawable = false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void setBackgroundResource(int r2) {
        this.mSettingDrawable = true;
        com.yy.base.memoryrecycle.drawablerecycle.a.g(this, r2);
        super.setBackgroundResource(r2);
        this.mSettingDrawable = false;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawables(r1, r2, r3, r4);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt r3) {
        if (getMaxLines() != 1) goto L7;
        if (Build.VERSION.SDK_INT > 21) goto L7;
        return;
    L7:
        if (isAttachToWindow() == true) goto L9;
    L11:
        this.mRealEllipsize = r3;
        return;
    L9:
        if (isWindowInVisible() == true) goto L11;
        super.setEllipsize(r3);
        goto L11
    }

    @Override // android.view.View
    public void setForeground(Drawable r1) {
        super.setForeground(r1);
    }

    public void setHGFont(int r2) {
        if (r2 != (-1)) goto L5;
        return;
    L5:
        com.yy.base.memoryrecycle.a.a().d(this, r2);
    }

    public void setNoWrapSpace(boolean r1) {
        this.isNoWrapSpace = r1;
    }

    public void setRadius(float r1) {
        setRadius(r1, r1, r1, r1);
    }

    public void setRadius(float r11, float r12, float r13, float r14) {
        if (r11 > 0.0f) goto L13;
        if (r12 > 0.0f) goto L13;
        if (r13 > 0.0f) goto L13;
        if (r14 > 0.0f) goto L13;
        com.yy.base.a.b("YYTextView", "setRadius fail, is less than 0", new Object[0]);
        return;
    L13:
        if (isInEditMode() == false) goto L15;
    L18:
        this.radius = new float[]{r11, r11, r12, r12, r13, r13, r14, r14};
    L19:
        updateRadiusBackground(this.radius);
        return;
    L15:
        if (com.yy.base.memoryrecycle.a.a().c() == true) goto L18;
        this.radius = new float[]{r12, r12, r11, r11, r14, r14, r13, r13};
        goto L19
    }

    public void setRtl() {
        if (com.yy.base.memoryrecycle.a.a().c() == false) goto L6;
        setGravity(5);
        return;
    }

    @Override // android.view.View
    public void setTag(int r3, Object r4) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        super.setTag(r3, r4);
        return;
    L5:
        post(new l(this, r3, r4));
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        com.yy.base.memoryrecycle.drawablerecycle.a.p(this, r2);
        this.mCallbackHandler.w(this, r2);
    }

    @Override // android.view.View
    public void startAnimation(Animation r2) {
        super.startAnimation(r2);
        this.mCallbackHandler.x(this, r2);
    }
}
