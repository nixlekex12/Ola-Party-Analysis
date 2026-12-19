package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.f;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.internal.d;
import com.scwang.smartrefresh.layout.util.b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements f {
    public static String A;
    public static String B;
    public static String C;
    public static String D;
    public static String w;
    public static String x;
    public static String y;
    public static String z;
    protected String q;
    protected Date r;
    protected TextView s;
    protected SharedPreferences t;
    protected DateFormat u;
    protected boolean v;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RefreshState.values().length];
            a = r0;
            r0[RefreshState.None.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[RefreshState.PullDownToRefresh.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[RefreshState.Refreshing.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[RefreshState.RefreshReleased.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[RefreshState.ReleaseToRefresh.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[RefreshState.ReleaseToTwoLevel.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[RefreshState.Loading.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    static {
    }

    public ClassicsHeader(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ClassicsHeader(Context r9, AttributeSet r10, int r11) {
        super(r9, r10, r11);
        this.q = "LAST_UPDATE_TIME";
        this.v = true;
        if (w != null) goto L6;
        w = r9.getString(R.string.srl_header_pulling);
    L6:
        if (x != null) goto L9;
        x = r9.getString(R.string.srl_header_refreshing);
    L9:
        if (y != null) goto L12;
        y = r9.getString(R.string.srl_header_loading);
    L12:
        if (z != null) goto L15;
        z = r9.getString(R.string.srl_header_release);
    L15:
        if (A != null) goto L18;
        A = r9.getString(R.string.srl_header_finish);
    L18:
        if (B != null) goto L21;
        B = r9.getString(R.string.srl_header_failed);
    L21:
        if (C != null) goto L24;
        C = r9.getString(R.string.srl_header_update);
    L24:
        if (D != null) goto L26;
        D = r9.getString(R.string.srl_header_secondary);
    L26:
        TextView r0 = new TextView(r9);
        this.s = r0;
        r0.setTextColor(-8618884);
        this.u = new SimpleDateFormat(C, Locale.getDefault());
        ImageView r1 = this.d;
        TextView r2 = this.s;
        ImageView r3 = this.f;
        LinearLayout r4 = this.g;
        b r5 = new b();
        TypedArray r12 = r9.obtainStyledAttributes(r10, new int[]{R.attr.srlAccentColor, R.attr.srlClassicsSpinnerStyle, R.attr.srlDrawableArrow, R.attr.srlDrawableArrowSize, R.attr.srlDrawableMarginRight, R.attr.srlDrawableProgress, R.attr.srlDrawableProgressSize, R.attr.srlDrawableSize, R.attr.srlEnableLastTime, R.attr.srlFinishDuration, R.attr.srlPrimaryColor, R.attr.srlTextSizeTime, R.attr.srlTextSizeTitle, R.attr.srlTextTimeMarginTop});
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) r1.getLayoutParams();
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) r3.getLayoutParams();
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        r8.topMargin = r12.getDimensionPixelSize(13, r5.a(0.0f));
        int r13 = r12.getDimensionPixelSize(4, r5.a(20.0f));
        r7.rightMargin = r13;
        r6.rightMargin = r13;
        r6.width = r12.getLayoutDimension(3, r6.width);
        r6.height = r12.getLayoutDimension(3, r6.height);
        r7.width = r12.getLayoutDimension(6, r7.width);
        r7.height = r12.getLayoutDimension(6, r7.height);
        r6.width = r12.getLayoutDimension(7, r6.width);
        r6.height = r12.getLayoutDimension(7, r6.height);
        r7.width = r12.getLayoutDimension(7, r7.width);
        r7.height = r12.getLayoutDimension(7, r7.height);
        this.n = r12.getInt(9, this.n);
        int r14 = 8;
        this.v = r12.getBoolean(8, this.v);
        this.b = SpinnerStyle.values()[r12.getInt(1, this.b.ordinal())];
        if (r12.hasValue(2) == false) goto L29;
        this.d.setImageDrawable(r12.getDrawable(2));
    L31:
        if (r12.hasValue(5) == false) goto L33;
        this.f.setImageDrawable(r12.getDrawable(5));
    L35:
        if (r12.hasValue(12) == false) goto L37;
        this.c.setTextSize(0, r12.getDimensionPixelSize(12, b.b(16.0f)));
    L39:
        if (r12.hasValue(11) == false) goto L41;
        this.s.setTextSize(0, r12.getDimensionPixelSize(11, b.b(12.0f)));
    L43:
        if (r12.hasValue(10) == false) goto L46;
        m(r12.getColor(10, 0));
    L46:
        if (r12.hasValue(0) == false) goto L48;
        n(r12.getColor(0, 0));
    L48:
        r12.recycle();
        r2.setId(4);
        if (this.v == false) goto L51;
        r14 = 0;
    L51:
        r2.setVisibility(r14);
        r4.addView(r2, r8);
        TextView r15 = this.c;
        if (isInEditMode() == false) goto L54;
        String r16 = x;
    L55:
        r15.setText(r16);
        if ((r9 instanceof FragmentActivity) == false) goto L66;
        FragmentManager r17 = ((FragmentActivity) r9).getSupportFragmentManager();     // Catch: Throwable -> L68
        if (r17 == null) goto L66;
        List<Fragment> r18 = r17.getFragments();     // Catch: Throwable -> L68
        if (r18 == null) goto L66;
        if (r18.size() <= 0) goto L66;
        o(new Date());     // Catch: Throwable -> L68
        return;
    L66:
        this.q += r9.getClass().getName();
        this.t = r9.getSharedPreferences("ClassicsHeader", 0);
        o(new Date(this.t.getLong(this.q, System.currentTimeMillis())));
        return;
    L54:
        r16 = w;
        goto L55
    L41:
        this.s.setTextSize(12.0f);
        goto L43
    L37:
        this.c.setTextSize(16.0f);
        goto L39
    L33:
        d r19 = new d();
        this.j = r19;
        r19.a(-10066330);
        this.f.setImageDrawable(this.j);
        goto L35
    L29:
        com.scwang.smartrefresh.layout.internal.a r110 = new com.scwang.smartrefresh.layout.internal.a();
        this.i = r110;
        r110.a(-10066330);
        this.d.setImageDrawable(this.i);
        goto L31
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NonNull i r3, boolean r4) {
        TextView r0 = this.c;
        if (r4 == false) goto L7;
        r0.setText(A);
        if (this.r == null) goto L9;
        o(new Date());
    L9:
        return super.h(r3, r4);
    L7:
        r0.setText(B);
        goto L9
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.listener.f
    public void i(@NonNull i r4, @NonNull RefreshState r5, @NonNull RefreshState r6) {
        ImageView r7 = this.d;
        TextView r8 = this.s;
        int r2 = 8;
        switch(a.a[r6.ordinal()]) {
            case 1: goto L13;
            case 2: goto L16;
            case 3: goto L11;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L5;
            default: goto L22;
        };
    L5:
        r7.setVisibility(8);
        if (this.v == false) goto L8;
        r2 = 4;
    L8:
        r8.setVisibility(r2);
        this.c.setText(y);
        return;
    L9:
        this.c.setText(D);
    L17:
        r7.animate().rotation(0.0f);
        return;
    L10:
        this.c.setText(z);
        r7.animate().rotation(180.0f);
        return;
    L11:
        this.c.setText(x);
        r7.setVisibility(8);
        return;
    L16:
        this.c.setText(w);
        r7.setVisibility(0);
        goto L17
    L22:
        return;
    L13:
        if (this.v == false) goto L15;
        r2 = 0;
    L15:
        r8.setVisibility(r2);
        goto L16
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics
    public /* bridge */ /* synthetic */ InternalClassics l(@ColorInt int r1) {
        return n(r1);
    }

    public ClassicsHeader n(@ColorInt int r4) {
        this.s.setTextColor((16777215 & r4) | (-872415232));
        return (ClassicsHeader) super.l(r4);
    }

    public ClassicsHeader o(Date r5) {
        this.r = r5;
        this.s.setText(this.u.format(r5));
        if (this.t != null) goto L5;
    L7:
        return this;
    L5:
        if (isInEditMode() == true) goto L7;
        this.t.edit().putLong(this.q, r5.getTime()).apply();
        goto L7
    }
}
