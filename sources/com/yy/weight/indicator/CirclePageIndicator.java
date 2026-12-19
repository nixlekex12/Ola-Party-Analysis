package com.yy.weight.indicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.n0;
import androidx.core.view.y2;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class CirclePageIndicator extends YYView implements ViewPager.OnPageChangeListener {
    protected float f;
    protected final Paint g;
    protected final Paint h;
    protected final Paint i;
    protected ViewPager j;
    private ViewPager.OnPageChangeListener k;
    protected int l;
    protected int m;
    protected float n;
    protected int o;
    protected int p;
    protected boolean q;
    protected boolean r;
    protected int s;
    protected float t;
    protected int u;
    protected boolean v;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        int currentPage;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private SavedState(Parcel r1) {
            super(r1);
            this.currentPage = r1.readInt();
        }

        /* synthetic */ SavedState(Parcel r1, b r2) {
            this(r1);
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.currentPage);
        }
    }

    public CirclePageIndicator(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.vpiCirclePageIndicatorStyle);
    }

    public CirclePageIndicator(Context r18, AttributeSet r19, int r20) {
        super(r18, r19, r20);
        Paint r1 = new Paint(1);
        this.g = r1;
        Paint r3 = new Paint(1);
        this.h = r3;
        Paint r4 = new Paint(1);
        this.i = r4;
        this.t = -1.0f;
        this.u = -1;
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        Resources r5 = getResources();
        int r6 = r5.getColor(R.color.default_circle_indicator_page_color);
        int r7 = r5.getColor(R.color.default_circle_indicator_fill_color);
        int r8 = r5.getInteger(R.integer.default_circle_indicator_orientation);
        int r9 = r5.getColor(R.color.default_circle_indicator_stroke_color);
        float r10 = r5.getDimension(R.dimen.default_circle_indicator_stroke_width);
        float r11 = r5.getDimension(R.dimen.default_circle_indicator_radius);
        boolean r12 = r5.getBoolean(R.bool.default_circle_indicator_centered);
        boolean r13 = r5.getBoolean(R.bool.default_circle_indicator_snap);
        TypedArray r2 = r18.obtainStyledAttributes(r19, new int[]{android.R.attr.orientation, android.R.attr.background, R.attr.centered, R.attr.fillColor, R.attr.pageColor, R.attr.radius, R.attr.snap, R.attr.vpi_strokeColor, R.attr.vpi_strokeWidth}, r20, 0);
        this.q = r2.getBoolean(2, r12);
        this.p = r2.getInt(0, r8);
        r1.setStyle(Paint.Style.FILL);
        r1.setColor(r2.getColor(4, r6));
        r3.setStyle(Paint.Style.STROKE);
        r3.setColor(r2.getColor(7, r9));
        r3.setStrokeWidth(r2.getDimension(8, r10));
        r4.setStyle(Paint.Style.FILL);
        r4.setColor(r2.getColor(3, r7));
        this.f = r2.getDimension(5, r11);
        this.r = r2.getBoolean(6, r13);
        Drawable r14 = r2.getDrawable(1);
        if (r14 == null) goto L8;
        setBackground(r14);
    L8:
        r2.recycle();
        this.s = y2.d(ViewConfiguration.get(r18));
    }

    private int b(int r6) {
        int r0 = View.MeasureSpec.getMode(r6);
        int r7 = View.MeasureSpec.getSize(r6);
        if (r0 == 1073741824) goto L12;
        ViewPager r1 = this.j;
        if (r1 == null) goto L14;
        int r2 = r1.getAdapter().getCount();
        float r3 = getPaddingLeft() + getPaddingRight();
        float r4 = this.f;
        int r5 = (int) (((r3 + ((r2 * 2) * r4)) + ((r2 - 1) * r4)) + 1.0f);
        if (r0 != Integer.MIN_VALUE) goto L11;
        return Math.min(r5, r7);
    L11:
        return r5;
    L14:
        return r7;
    L12:
        return r7;
    }

    private int c(int r4) {
        int r0 = View.MeasureSpec.getMode(r4);
        int r5 = View.MeasureSpec.getSize(r4);
        if (r0 == 1073741824) goto L11;
        int r1 = (int) ((((this.f * 2.0f) + getPaddingTop()) + getPaddingBottom()) + 1.0f);
        if (r0 != Integer.MIN_VALUE) goto L9;
        return Math.min(r1, r5);
    L9:
        return r1;
    L11:
        return r5;
    }

    public int getFillColor() {
        return this.i.getColor();
    }

    public int getOrientation() {
        return this.p;
    }

    public int getPageColor() {
        return this.g.getColor();
    }

    public float getRadius() {
        return this.f;
    }

    public int getStrokeColor() {
        return this.h.getColor();
    }

    public float getStrokeWidth() {
        return this.h.getStrokeWidth();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        ViewPager r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getAdapter().getCount();
        if (r1 != 0) goto L9;
        return;
    L9:
        if (this.l < r1) goto L13;
        setCurrentItem(r1 - 1);
        return;
    L13:
        if (this.p != 0) goto L15;
        int r2 = getWidth();
        int r3 = getPaddingLeft();
        int r4 = getPaddingRight();
        int r5 = getPaddingTop();
    L16:
        float r6 = this.f;
        float r7 = 4.0f * r6;
        float r8 = r5 + r6;
        float r9 = r3 + r6;
        if (this.q == false) goto L20;
        r9 = r9 + ((((r2 - r3) - r4) / 2.0f) - (((r1 + r1) - 1) * r6));
    L20:
        if (this.h.getStrokeWidth() <= 0.0f) goto L22;
        r6 = r6 - (this.h.getStrokeWidth() / 2.0f);
    L22:
        int r10 = 0;
    L23:
        if (r10 >= r1) goto L35;
        float r11 = (r10 * r7) + r9;
        if (this.p != 0) goto L27;
        float r13 = r8;
    L29:
        if (this.g.getAlpha() <= 0) goto L31;
        r12.drawCircle(r11, r13, r6, this.g);
    L31:
        float r14 = this.f;
        if (r6 == r14) goto L34;
        r12.drawCircle(r11, r13, r14, this.h);
    L34:
        r10 = r10 + 1;
        goto L23
    L27:
        r13 = r11;
        r11 = r8;
        goto L29
    L35:
        boolean r15 = this.r;
        if (r15 == false) goto L38;
        int r16 = this.m;
    L39:
        float r17 = r16 * r7;
        if (r15 == true) goto L42;
        r17 = r17 + (this.n * r7);
    L42:
        float r18 = r9 + r17;
        if (this.p != 0) goto L45;
        r18 = r8;
        r8 = r18;
    L45:
        r12.drawCircle(r8, r18, this.f, this.i);
        return;
    L38:
        r16 = this.l;
        goto L39
    L15:
        r2 = getHeight();
        r3 = getPaddingTop();
        r4 = getPaddingBottom();
        r5 = getPaddingLeft();
        goto L16
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.p != 0) goto L5;
        int r4 = b(r2);
        int r5 = c(r3);
    L6:
        setMeasuredDimension(r4, r5);
        return;
    L5:
        r4 = c(r2);
        r5 = b(r3);
        goto L6
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r2) {
        this.o = r2;
        ViewPager.OnPageChangeListener r0 = this.k;
        if (r0 == null) goto L6;
        r0.onPageScrollStateChanged(r2);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r2, float r3, int r4) {
        this.l = r2;
        this.n = r3;
        invalidate();
        ViewPager.OnPageChangeListener r0 = this.k;
        if (r0 == null) goto L6;
        r0.onPageScrolled(r2, r3, r4);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r2) {
        if (this.r == false) goto L5;
    L6:
        this.l = r2;
        this.m = r2;
        invalidate();
    L7:
        ViewPager.OnPageChangeListener r0 = this.k;
        if (r0 == null) goto L11;
        r0.onPageSelected(r2);
        return;
    L11:
        return;
    L5:
        if (this.o != 0) goto L7;
        goto L6
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r2) {
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        int r4 = r3.currentPage;
        this.l = r4;
        this.m = r4;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.currentPage = this.l;
        return r1;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r11) {
        if (super.onTouchEvent(r11) == false) goto L5;
        return true;
    L5:
        ViewPager r0 = this.j;
        int r2 = 0;
        if (r0 != null) goto L8;
    L68:
        return false;
    L8:
        if (r0.getAdapter().getCount() == 0) goto L68;
        int r1 = r11.getAction() & 255;
        if (r1 != 0) goto L13;
        this.u = n0.d(r11, 0);
        float r12 = r11.getX();
    L66:
        this.t = r12;
    L67:
        return true;
    L13:
        if (r1 == 1) goto L45;
        if (r1 == 2) goto L29;
        if (r1 == 3) goto L45;
        if (r1 != 5) goto L20;
        int r3 = n0.b(r11);
        this.t = n0.e(r11, r3);
        this.u = n0.d(r11, r3);
        goto L67
    L20:
        if (r1 != 6) goto L67;
        int r4 = n0.b(r11);
        if (n0.d(r11, r4) != this.u) goto L27;
        if (r4 != 0) goto L26;
        r2 = 1;
    L26:
        this.u = n0.d(r11, r2);
    L27:
        r12 = n0.e(r11, n0.a(r11, this.u));
        goto L66
    L29:
        float r13 = n0.e(r11, n0.a(r11, this.u));
        float r5 = r13 - this.t;
        if (this.v == true) goto L35;
        if (Math.abs(r5) <= this.s) goto L35;
        this.v = true;
    L35:
        if (this.v == false) goto L67;
        this.t = r13;
        if (this.j.isFakeDragging() == false) goto L39;
    L69:
        this.j.fakeDragBy(r5);     // Catch: Exception -> L42
    L42:
        e = move-exception;
        m.d("CirclePageIndicator", "Exception by fakeDragBy:", new Object[]{e.getMessage()});
        goto L67
    L39:
        if (this.j.beginFakeDrag() == false) goto L67;
    L45:
        if (this.v == true) goto L60;
        int r6 = this.j.getAdapter().getCount();
        float r7 = getWidth();
        float r8 = r7 / 2.0f;
        float r9 = r7 / 6.0f;
        if (this.l <= 0) goto L54;
        if (r11.getX() >= (r8 - r9)) goto L54;
        if (r1 == 3) goto L52;
        this.j.setCurrentItem(this.l - 1);
    L52:
        return true;
    L54:
        if (this.l >= (r6 - 1)) goto L60;
        if (r11.getX() <= (r8 + r9)) goto L60;
        if (r1 == 3) goto L59;
        this.j.setCurrentItem(this.l + 1);
    L59:
        return true;
    L60:
        this.v = false;
        this.u = -1;
        if (this.j.isFakeDragging() == false) goto L67;
        this.j.endFakeDrag();     // Catch: Exception -> L64
    L64:
        m.l("CirclePageIndicator", "ex", new Object[0]);
        goto L67
    }

    public void setCentered(boolean r1) {
        this.q = r1;
        invalidate();
    }

    public void setCurrentItem(int r2) {
        ViewPager r0 = this.j;
        if (r0 == null) goto L7;
        r0.setCurrentItem(r2);
        this.l = r2;
        invalidate();
        return;
    L7:
        throw new IllegalStateException("ViewPager has not been bound.");
    }

    public void setFillColor(int r2) {
        this.i.setColor(r2);
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener r1) {
        this.k = r1;
    }

    public void setOrientation(int r2) {
        if (r2 != 0) goto L4;
    L8:
        this.p = r2;
        requestLayout();
        return;
    L4:
        if (r2 == 1) goto L8;
        throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
    }

    public void setPageColor(int r2) {
        this.g.setColor(r2);
        invalidate();
    }

    public void setRadius(float r1) {
        this.f = r1;
        invalidate();
    }

    public void setSnap(boolean r1) {
        this.r = r1;
        invalidate();
    }

    public void setStrokeColor(int r2) {
        this.h.setColor(r2);
        invalidate();
    }

    public void setStrokeWidth(float r2) {
        this.h.setStrokeWidth(r2);
        invalidate();
    }

    public void setViewPager(ViewPager r3) {
        ViewPager r0 = this.j;
        if (r0 != r3) goto L5;
        return;
    L5:
        if (r0 == null) goto L8;
        r0.setOnPageChangeListener(null);
    L8:
        if (r3.getAdapter() == null) goto L12;
        this.j = r3;
        r3.setOnPageChangeListener(this);
        invalidate();
        return;
    L12:
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }
}
