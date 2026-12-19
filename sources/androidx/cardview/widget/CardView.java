package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR = null;
    private static final c IMPL = null;
    private final b mCardViewDelegate;
    private boolean mCompatPadding;
    final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    class a implements b {
        private Drawable a;
        final /* synthetic */ CardView b;

        a(CardView r1) {
            this.b = r1;
        }

        @Override // androidx.cardview.widget.b
        public boolean a() {
            return this.b.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public void b(Drawable r2) {
            this.a = r2;
            this.b.setBackgroundDrawable(r2);
        }

        @Override // androidx.cardview.widget.b
        public Drawable c() {
            return this.a;
        }

        @Override // androidx.cardview.widget.b
        public boolean d() {
            return this.b.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.b
        public View e() {
            return this.b;
        }

        @Override // androidx.cardview.widget.b
        public void setShadowPadding(int r4, int r5, int r6, int r7) {
            this.b.mShadowBounds.set(r4, r5, r6, r7);
            CardView r0 = this.b;
            Rect r1 = r0.mContentPadding;
            CardView.access$001(r0, r4 + r1.left, r5 + r1.top, r6 + r1.right, r7 + r1.bottom);
        }
    }

    static {
        COLOR_BACKGROUND_ATTR = new int[]{R.attr.colorBackground};
        androidx.cardview.widget.a r0 = new androidx.cardview.widget.a();
        IMPL = r0;
        r0.n();
    }

    public CardView(@NonNull Context r2) {
        this(r2, null);
    }

    public CardView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, com.live.party.R.attr.cardViewStyle);
    }

    public CardView(@NonNull Context r10, @Nullable AttributeSet r11, int r12) {
        super(r10, r11, r12);
        Rect r0 = new Rect();
        this.mContentPadding = r0;
        this.mShadowBounds = new Rect();
        a r3 = new a(this);
        this.mCardViewDelegate = r3;
        TypedArray r13 = r10.obtainStyledAttributes(r11, new int[]{R.attr.minWidth, R.attr.minHeight, com.live.party.R.attr.cardBackgroundColor, com.live.party.R.attr.cardCornerRadius, com.live.party.R.attr.cardElevation, com.live.party.R.attr.cardMaxElevation, com.live.party.R.attr.cardPreventCornerOverlap, com.live.party.R.attr.cardUseCompatPadding, com.live.party.R.attr.contentPadding, com.live.party.R.attr.contentPaddingBottom, com.live.party.R.attr.contentPaddingLeft, com.live.party.R.attr.contentPaddingRight, com.live.party.R.attr.contentPaddingTop}, r12, com.live.party.R.style.CardView);
        if (r13.hasValue(2) == false) goto L6;
        ColorStateList r14 = r13.getColorStateList(2);
    L5:
        ColorStateList r5 = r14;
        float r6 = r13.getDimension(3, 0.0f);
        float r7 = r13.getDimension(4, 0.0f);
        float r15 = r13.getDimension(5, 0.0f);
        this.mCompatPadding = r13.getBoolean(7, false);
        this.mPreventCornerOverlap = r13.getBoolean(6, true);
        int r1 = r13.getDimensionPixelSize(8, 0);
        r0.left = r13.getDimensionPixelSize(10, r1);
        r0.top = r13.getDimensionPixelSize(12, r1);
        r0.right = r13.getDimensionPixelSize(11, r1);
        r0.bottom = r13.getDimensionPixelSize(9, r1);
        if (r7 <= r15) goto L14;
        float r8 = r7;
    L15:
        this.mUserSetMinWidth = r13.getDimensionPixelSize(0, 0);
        this.mUserSetMinHeight = r13.getDimensionPixelSize(1, 0);
        r13.recycle();
        IMPL.l(r3, r10, r5, r6, r7, r8);
        return;
    L14:
        r8 = r15;
        goto L15
    L6:
        TypedArray r2 = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
        int r9 = r2.getColor(0, 0);
        r2.recycle();
        float[] r4 = new float[3];
        Color.colorToHSV(r9, r4);
        if (r4[2] <= 0.5f) goto L9;
        Resources r16 = getResources();
        int r17 = com.live.party.R.color.cardview_light_background;
    L10:
        r14 = ColorStateList.valueOf(r16.getColor(r17));
        goto L5
    L9:
        r16 = getResources();
        r17 = com.live.party.R.color.cardview_dark_background;
        goto L10
    }

    static /* synthetic */ void access$001(CardView r0, int r1, int r2, int r3, int r4) {
        super.setPadding(r1, r2, r3, r4);
    }

    static /* synthetic */ void access$101(CardView r0, int r1) {
        super.setMinimumWidth(r1);
    }

    static /* synthetic */ void access$201(CardView r0, int r1) {
        super.setMinimumHeight(r1);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return IMPL.j(this.mCardViewDelegate);
    }

    public float getCardElevation() {
        return IMPL.d(this.mCardViewDelegate);
    }

    @Px
    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    @Px
    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    @Px
    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    @Px
    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return IMPL.b(this.mCardViewDelegate);
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public float getRadius() {
        return IMPL.a(this.mCardViewDelegate);
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        c r0 = IMPL;
        if ((r0 instanceof androidx.cardview.widget.a) == true) goto L14;
        int r1 = View.MeasureSpec.getMode(r7);
        if (r1 == Integer.MIN_VALUE) goto L8;
        if (r1 == 1073741824) goto L8;
    L9:
        int r2 = View.MeasureSpec.getMode(r8);
        if (r2 == Integer.MIN_VALUE) goto L13;
        if (r2 != 1073741824) goto L14;
    L13:
        r8 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.c(this.mCardViewDelegate)), View.MeasureSpec.getSize(r8)), r2);
    L8:
        r7 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.f(this.mCardViewDelegate)), View.MeasureSpec.getSize(r7)), r1);
    L14:
        super.onMeasure(r7, r8);
    }

    public void setCardBackgroundColor(@ColorInt int r3) {
        IMPL.o(this.mCardViewDelegate, ColorStateList.valueOf(r3));
    }

    public void setCardBackgroundColor(@Nullable ColorStateList r3) {
        IMPL.o(this.mCardViewDelegate, r3);
    }

    public void setCardElevation(float r3) {
        IMPL.i(this.mCardViewDelegate, r3);
    }

    public void setContentPadding(@Px int r2, @Px int r3, @Px int r4, @Px int r5) {
        this.mContentPadding.set(r2, r3, r4, r5);
        IMPL.e(this.mCardViewDelegate);
    }

    public void setMaxCardElevation(float r3) {
        IMPL.g(this.mCardViewDelegate, r3);
    }

    @Override // android.view.View
    public void setMinimumHeight(int r1) {
        this.mUserSetMinHeight = r1;
        super.setMinimumHeight(r1);
    }

    @Override // android.view.View
    public void setMinimumWidth(int r1) {
        this.mUserSetMinWidth = r1;
        super.setMinimumWidth(r1);
    }

    @Override // android.view.View
    public void setPadding(int r1, int r2, int r3, int r4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int r1, int r2, int r3, int r4) {
    }

    public void setPreventCornerOverlap(boolean r2) {
        if (r2 == this.mPreventCornerOverlap) goto L6;
        this.mPreventCornerOverlap = r2;
        IMPL.k(this.mCardViewDelegate);
        return;
    }

    public void setRadius(float r3) {
        IMPL.h(this.mCardViewDelegate, r3);
    }

    public void setUseCompatPadding(boolean r2) {
        if (this.mCompatPadding == r2) goto L6;
        this.mCompatPadding = r2;
        IMPL.m(this.mCardViewDelegate);
        return;
    }
}
