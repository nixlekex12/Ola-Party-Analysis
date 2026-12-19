package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    private boolean A;
    private boolean B;
    private int C;
    private boolean D;
    private float E;
    private float F;
    private int G;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private final Paint x;
    private final Rect y;
    private int z;

    class a implements View.OnClickListener {
        final /* synthetic */ PagerTabStrip a;

        a(PagerTabStrip r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            ViewPager r3 = this.a.a;
            r3.setCurrentItem(r3.getCurrentItem() - 1);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ PagerTabStrip a;

        b(PagerTabStrip r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            ViewPager r3 = this.a.a;
            r3.setCurrentItem(r3.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(@NonNull Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Paint r6 = new Paint();
        this.x = r6;
        this.y = new Rect();
        this.z = 255;
        this.A = false;
        this.B = false;
        int r1 = this.o;
        this.r = r1;
        r6.setColor(r1);
        float r7 = r4.getResources().getDisplayMetrics().density;
        this.s = (int) ((3.0f * r7) + 0.5f);
        this.t = (int) ((6.0f * r7) + 0.5f);
        this.u = (int) (64.0f * r7);
        this.w = (int) ((16.0f * r7) + 0.5f);
        this.C = (int) ((1.0f * r7) + 0.5f);
        this.v = (int) ((r7 * 32.0f) + 0.5f);
        this.G = ViewConfiguration.get(r4).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.b.setFocusable(true);
        this.b.setOnClickListener(new a(this));
        this.d.setFocusable(true);
        this.d.setOnClickListener(new b(this));
        if (getBackground() != null) goto L6;
        this.A = true;
        return;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    void d(int r6, float r7, boolean r8) {
        Rect r0 = this.y;
        int r1 = getHeight();
        int r2 = this.c.getLeft() - this.w;
        int r3 = this.c.getRight() + this.w;
        int r4 = r1 - this.s;
        r0.set(r2, r4, r3, r1);
        super.d(r6, r7, r8);
        this.z = (int) ((Math.abs(r7 - 0.5f) * 2.0f) * 255.0f);
        r0.union(this.c.getLeft() - this.w, r4, this.c.getRight() + this.w, r1);
        invalidate(r0);
    }

    public boolean getDrawFullUnderline() {
        return this.A;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    int getMinHeight() {
        return Math.max(super.getMinHeight(), this.v);
    }

    @ColorInt
    public int getTabIndicatorColor() {
        return this.r;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r15) {
        super.onDraw(r15);
        int r0 = getHeight();
        int r1 = this.c.getLeft() - this.w;
        int r2 = this.c.getRight() + this.w;
        int r3 = r0 - this.s;
        this.x.setColor((this.z << 24) | (this.r & 16777215));
        float r5 = r0;
        r15.drawRect(r1, r3, r2, r5, this.x);
        if (this.A == false) goto L6;
        this.x.setColor((-16777216) | (this.r & 16777215));
        r15.drawRect(getPaddingLeft(), r0 - this.C, getWidth() - getPaddingRight(), r5, this.x);
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        int r0 = r5.getAction();
        if (r0 != 0) goto L5;
    L7:
        float r2 = r5.getX();
        float r6 = r5.getY();
        if (r0 == 0) goto L25;
        if (r0 == 1) goto L19;
        if (r0 == 2) goto L14;
    L26:
        return true;
    L14:
        if (Math.abs(r2 - this.E) <= this.G) goto L16;
    L17:
        this.D = true;
        goto L26
    L16:
        if (Math.abs(r6 - this.F) <= this.G) goto L26;
    L19:
        if (r2 >= (this.c.getLeft() - this.w)) goto L23;
        ViewPager r7 = this.a;
        int r1 = r7.getCurrentItem() - 1;
    L21:
        r7.setCurrentItem(r1);
        goto L26
    L23:
        if (r2 <= (this.c.getRight() + this.w)) goto L26;
        r7 = this.a;
        r1 = r7.getCurrentItem() + 1;
        goto L21
    L25:
        this.E = r2;
        this.F = r6;
        this.D = false;
        goto L26
    L5:
        if (this.D == false) goto L7;
        return false;
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int r2) {
        super.setBackgroundColor(r2);
        if (this.B == false) goto L5;
        return;
    L5:
        if ((r2 & (-16777216)) != 0) goto L7;
        boolean r3 = true;
    L8:
        this.A = r3;
        return;
    L7:
        r3 = false;
        goto L8
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r2) {
        super.setBackgroundDrawable(r2);
        if (this.B == true) goto L9;
        if (r2 != null) goto L6;
        boolean r3 = true;
    L7:
        this.A = r3;
        return;
    L6:
        r3 = false;
        goto L7
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int r2) {
        super.setBackgroundResource(r2);
        if (this.B == true) goto L9;
        if (r2 != 0) goto L6;
        boolean r3 = true;
    L7:
        this.A = r3;
        return;
    L6:
        r3 = false;
        goto L7
    }

    public void setDrawFullUnderline(boolean r1) {
        this.A = r1;
        this.B = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int r2, int r3, int r4, int r5) {
        int r0 = this.t;
        if (r5 >= r0) goto L5;
        r5 = r0;
    L5:
        super.setPadding(r2, r3, r4, r5);
    }

    public void setTabIndicatorColor(@ColorInt int r2) {
        this.r = r2;
        this.x.setColor(r2);
        invalidate();
    }

    public void setTabIndicatorColorResource(@ColorRes int r2) {
        setTabIndicatorColor(ContextCompat.getColor(getContext(), r2));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int r2) {
        int r0 = this.u;
        if (r2 >= r0) goto L5;
        r2 = r0;
    L5:
        super.setTextSpacing(r2);
    }
}
