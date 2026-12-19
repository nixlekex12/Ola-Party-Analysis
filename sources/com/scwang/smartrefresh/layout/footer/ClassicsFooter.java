package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.e;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.internal.d;
import com.scwang.smartrefresh.layout.util.b;

/* JADX INFO: loaded from: classes4.dex */
public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements e {
    public static String r;
    public static String s;
    public static String t;
    public static String u;
    public static String v;
    public static String w;
    public static String x;
    protected boolean q;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RefreshState.values().length];
            a = r0;
            r0[RefreshState.None.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            a[RefreshState.PullUpToLoad.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            a[RefreshState.Loading.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            a[RefreshState.LoadReleased.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            a[RefreshState.ReleaseToLoad.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            a[RefreshState.Refreshing.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static {
    }

    public ClassicsFooter(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ClassicsFooter(Context r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        if (r != null) goto L6;
        r = r6.getString(R.string.srl_footer_pulling);
    L6:
        if (s != null) goto L9;
        s = r6.getString(R.string.srl_footer_release);
    L9:
        if (t != null) goto L12;
        t = r6.getString(R.string.srl_footer_loading);
    L12:
        if (u != null) goto L15;
        u = r6.getString(R.string.srl_footer_refreshing);
    L15:
        if (v != null) goto L18;
        v = r6.getString(R.string.srl_footer_finish);
    L18:
        if (w != null) goto L21;
        w = r6.getString(R.string.srl_footer_failed);
    L21:
        if (x != null) goto L23;
        x = r6.getString(R.string.srl_footer_nothing);
    L23:
        ImageView r9 = this.d;
        ImageView r0 = this.f;
        b r1 = new b();
        this.c.setTextColor(-10066330);
        TextView r2 = this.c;
        if (isInEditMode() == false) goto L26;
        String r4 = t;
    L27:
        r2.setText(r4);
        TypedArray r10 = r6.obtainStyledAttributes(r7, new int[]{R.attr.srlAccentColor, R.attr.srlClassicsSpinnerStyle, R.attr.srlDrawableArrow, R.attr.srlDrawableArrowSize, R.attr.srlDrawableMarginRight, R.attr.srlDrawableProgress, R.attr.srlDrawableProgressSize, R.attr.srlDrawableSize, R.attr.srlFinishDuration, R.attr.srlPrimaryColor, R.attr.srlTextSizeTitle});
        RelativeLayout.LayoutParams r11 = (RelativeLayout.LayoutParams) r9.getLayoutParams();
        RelativeLayout.LayoutParams r12 = (RelativeLayout.LayoutParams) r0.getLayoutParams();
        int r3 = r10.getDimensionPixelSize(4, r1.a(20.0f));
        r12.rightMargin = r3;
        r11.rightMargin = r3;
        r11.width = r10.getLayoutDimension(3, r11.width);
        r11.height = r10.getLayoutDimension(3, r11.height);
        r12.width = r10.getLayoutDimension(6, r12.width);
        r12.height = r10.getLayoutDimension(6, r12.height);
        r11.width = r10.getLayoutDimension(7, r11.width);
        r11.height = r10.getLayoutDimension(7, r11.height);
        r12.width = r10.getLayoutDimension(7, r12.width);
        r12.height = r10.getLayoutDimension(7, r12.height);
        this.n = r10.getInt(8, this.n);
        this.b = SpinnerStyle.values()[r10.getInt(1, this.b.ordinal())];
        if (r10.hasValue(2) == false) goto L30;
        this.d.setImageDrawable(r10.getDrawable(2));
    L32:
        if (r10.hasValue(5) == false) goto L34;
        this.f.setImageDrawable(r10.getDrawable(5));
    L36:
        if (r10.hasValue(10) == false) goto L38;
        this.c.setTextSize(0, r10.getDimensionPixelSize(10, b.b(16.0f)));
    L40:
        if (r10.hasValue(9) == false) goto L43;
        m(r10.getColor(9, 0));
    L43:
        if (r10.hasValue(0) == false) goto L45;
        l(r10.getColor(0, 0));
    L45:
        r10.recycle();
        return;
    L38:
        this.c.setTextSize(16.0f);
        goto L40
    L34:
        d r13 = new d();
        this.j = r13;
        r13.a(-10066330);
        this.f.setImageDrawable(this.j);
        goto L36
    L30:
        com.scwang.smartrefresh.layout.internal.a r14 = new com.scwang.smartrefresh.layout.internal.a();
        this.i = r14;
        r14.a(-10066330);
        this.d.setImageDrawable(this.i);
        goto L32
    L26:
        r4 = r;
        goto L27
    }

    @Override // com.scwang.smartrefresh.layout.api.e
    public boolean a(boolean r3) {
        if (this.q == r3) goto L11;
        this.q = r3;
        ImageView r0 = this.d;
        if (r3 == false) goto L7;
        this.c.setText(x);
        int r4 = 8;
    L8:
        r0.setVisibility(r4);
        return true;
    L7:
        this.c.setText(r);
        r4 = 0;
        goto L8
    L11:
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void g(@NonNull i r2, int r3, int r4) {
        if (this.q == true) goto L6;
        super.g(r2, r3, r4);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NonNull i r3, boolean r4) {
        if (this.q == true) goto L10;
        TextView r0 = this.c;
        if (r4 == false) goto L7;
        String r1 = v;
    L8:
        r0.setText(r1);
        return super.h(r3, r4);
    L7:
        r1 = w;
        goto L8
    L10:
        return 0;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.listener.f
    public void i(@NonNull i r2, @NonNull RefreshState r3, @NonNull RefreshState r4) {
        ImageView r5 = this.d;
        if (this.q == false) goto L5;
        return;
    L5:
        switch(a.a[r4.ordinal()]) {
            case 1: goto L10;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            default: goto L17;
        };
    L7:
        this.c.setText(u);
        r5.setVisibility(8);
        return;
    L8:
        this.c.setText(s);
        ViewPropertyAnimator r6 = r5.animate();
        float r7 = 0.0f;
    L12:
        r6.rotation(r7);
        return;
    L9:
        r5.setVisibility(8);
        this.c.setText(t);
        return;
    L10:
        r5.setVisibility(0);
    L11:
        this.c.setText(r);
        r6 = r5.animate();
        r7 = 180.0f;
        goto L12
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @Deprecated
    public void setPrimaryColors(@ColorInt int... r3) {
        if (this.b != SpinnerStyle.FixedBehind) goto L6;
        super.setPrimaryColors(r3);
        return;
    }
}
