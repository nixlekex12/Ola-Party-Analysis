package com.handmark.pulltorefresh.library.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public abstract class d extends YYFrameLayout implements com.handmark.pulltorefresh.library.a {
    static final Interpolator u = null;
    protected final ImageView a;
    protected final ProgressBar b;
    protected final PullToRefreshBase.Mode c;
    protected final PullToRefreshBase.Orientation d;
    private final TextView f;
    private final TextView g;
    private final View h;
    protected YYTextView i;
    protected BallRotationProgressBar j;
    private CharSequence k;
    private CharSequence l;
    private CharSequence m;
    private CharSequence n;
    private RelativeLayout o;
    private boolean p;
    private CharSequence q;
    private CharSequence r;
    private CharSequence s;
    private int t;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[PullToRefreshBase.Mode.values().length];
            b = r0;
            r0[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L14:
            b[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L6:
            int[] r2 = new int[PullToRefreshBase.Orientation.values().length];
            a = r2;
            r2[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L18:
            a[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    static {
        u = new LinearInterpolator();
    }

    public d(Context r10, PullToRefreshBase.Mode r11, PullToRefreshBase.Orientation r12, TypedArray r13) {
        super(r10);
        this.c = r11;
        this.d = r12;
        if (a.a[r12.ordinal()] == 1) goto L5;
        LayoutInflater r0 = LayoutInflater.from(r10);
        int r2 = R.layout.pull_to_refresh_header_vertical;
    L6:
        r0.inflate(r2, this);
        RelativeLayout r1 = (RelativeLayout) findViewById(R.id.fl_inner);
        this.o = r1;
        this.f = (TextView) r1.findViewById(R.id.pull_to_refresh_text);
        ProgressBar r3 = (ProgressBar) this.o.findViewById(R.id.pull_to_refresh_progress);
        this.b = r3;
        this.g = (TextView) this.o.findViewById(R.id.pull_to_refresh_sub_text);
        ImageView r4 = (ImageView) this.o.findViewById(R.id.pull_to_refresh_image);
        this.a = r4;
        View r5 = this.o.findViewById(R.id.loading_txt);
        this.h = r5;
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) this.o.getLayoutParams();
        r4.setVisibility(4);
        r3.setVisibility(4);
        this.i = (YYTextView) findViewById(R.id.pull_loading_hint_text);
        this.j = (BallRotationProgressBar) findViewById(R.id.pull_loading_animview);
        int[] r7 = a.b;
        if (r7[r11.ordinal()] == 1) goto L14;
        if (r12 != PullToRefreshBase.Orientation.VERTICAL) goto L11;
        int r14 = 80;
    L12:
        r6.gravity = r14;
        this.q = r10.getString(R.string.pull_to_refresh_pull_label);
        this.r = r10.getString(R.string.pull_to_refresh_refreshing_label);
        this.s = r10.getString(R.string.pull_to_refresh_release_label);
        this.k = r10.getString(R.string.pull_to_refreshing_label);
        this.l = r10.getString(R.string.pull_to_refresh_label);
        this.m = r10.getString(R.string.pull_to_pull_refresh_label);
        this.n = r10.getString(R.string.pull_to_pull_over_label);
    L19:
        if (r13.hasValue(7) == false) goto L24;
        Drawable r15 = r13.getDrawable(7);
        if (r15 == null) goto L24;
        g.b(this, r15);
    L24:
        if (r13.hasValue(9) == false) goto L27;
        TypedValue r8 = new TypedValue();
        r13.getValue(9, r8);
        setTextAppearance(r8.data);
    L27:
        if (r13.hasValue(18) == false) goto L30;
        TypedValue r9 = new TypedValue();
        r13.getValue(18, r9);
        setSubTextAppearance(r9.data);
    L30:
        if (r13.hasValue(10) == false) goto L35;
        ColorStateList r16 = r13.getColorStateList(10);
        if (r16 == null) goto L35;
        setTextColor(r16);
    L35:
        if (r13.hasValue(8) == false) goto L39;
        ColorStateList r17 = r13.getColorStateList(8);
        if (r17 == null) goto L39;
        setSubTextColor(r17);
    L39:
        Drawable r18 = null;
        if (r13.hasValue(2) == false) goto L43;
        r18 = r13.getDrawable(2);
    L43:
        if (r7[r11.ordinal()] == 1) goto L51;
        if (r13.hasValue(5) == false) goto L48;
        r18 = r13.getDrawable(5);
    L56:
        if (r18 != null) goto L58;
        r18 = r10.getResources().getDrawable(getDefaultDrawableResId());
    L58:
        setLoadingDrawable(r18);
        int r19 = this.o.getPaddingLeft();
        int r110 = this.o.getPaddingRight();
        int r111 = (int) w0.b(10.0f, r10);
        this.o.setPadding(r19, 0, r110, r111);
        r5.setVisibility(8);
        Ac(false);
        return;
    L48:
        if (r13.hasValue(6) == false) goto L56;
        f.a("ptrDrawableTop", "ptrDrawableStart");
        r18 = r13.getDrawable(6);
        goto L56
    L51:
        if (r13.hasValue(4) == false) goto L54;
        r18 = r13.getDrawable(4);
        goto L56
    L54:
        if (r13.hasValue(3) == false) goto L56;
        f.a("ptrDrawableBottom", "ptrDrawableEnd");
        r18 = r13.getDrawable(3);
        goto L56
    L11:
        r14 = 5;
        goto L12
    L14:
        if (r12 != PullToRefreshBase.Orientation.VERTICAL) goto L16;
        int r112 = 48;
    L17:
        r6.gravity = r112;
        this.q = r10.getString(R.string.pull_to_refresh_from_bottom_pull_label);
        this.r = r10.getString(R.string.pull_to_refresh_from_bottom_refreshing_label);
        this.s = r10.getString(R.string.pull_to_refresh_from_bottom_release_label);
        goto L19
    L16:
        r112 = 3;
        goto L17
    L5:
        r0 = LayoutInflater.from(r10);
        r2 = R.layout.pull_to_refresh_header_horizontal;
        goto L6
    }

    private void setSubHeaderText(CharSequence r3) {
        if (this.g != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        this.g.setVisibility(8);
        return;
    L7:
        this.g.setText(r3);
        if (8 != this.g.getVisibility()) goto L13;
        this.g.setVisibility(0);
        return;
    }

    private void setSubTextAppearance(int r3) {
        TextView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setTextAppearance(getContext(), r3);
        return;
    }

    private void setSubTextColor(ColorStateList r2) {
        TextView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setTextColor(r2);
        return;
    }

    private void setTextAppearance(int r3) {
        TextView r0 = this.f;
        if (r0 == null) goto L5;
        r0.setTextAppearance(getContext(), r3);
    L5:
        TextView r1 = this.g;
        if (r1 == null) goto L9;
        r1.setTextAppearance(getContext(), r3);
        return;
    }

    private void setTextColor(ColorStateList r2) {
        TextView r0 = this.f;
        if (r0 == null) goto L5;
        r0.setTextColor(r2);
    L5:
        TextView r1 = this.g;
        if (r1 == null) goto L9;
        r1.setTextColor(r2);
        return;
    }

    public final void Ac(boolean r3) {
        this.o.setVisibility(0);
        if (this.p == false) goto L7;
        if (r3 == true) goto L8;
        this.j.k();
        this.j.setVisibility(0);
        this.j.i();
    L8:
        TextView r4 = this.g;
        if (r4 != null) goto L11;
        return;
    L11:
        if (TextUtils.isEmpty(r4.getText()) == false) goto L13;
        this.g.setVisibility(8);
        return;
    L13:
        this.g.setVisibility(0);
        return;
    L7:
        Bc();
        goto L8
    }

    protected abstract void Bc();

    public final void Cc() {
        if (4 != this.f.getVisibility()) goto L5;
        this.f.setVisibility(0);
    L5:
        this.b.getVisibility();
        this.a.getVisibility();
        if (4 != this.g.getVisibility()) goto L9;
        this.g.setVisibility(0);
    L9:
        if (4 != this.j.getVisibility()) goto L12;
        this.j.setVisibility(0);
        return;
    }

    public final void gc() {
        this.o.setVisibility(4);
        if (this.f.getVisibility() != 0) goto L6;
        this.f.setVisibility(4);
    L6:
        if (this.b.getVisibility() != 0) goto L9;
        this.b.setVisibility(4);
    L9:
        if (this.a.getVisibility() != 0) goto L12;
        this.a.setVisibility(4);
    L12:
        if (this.g.getVisibility() != 0) goto L15;
        this.g.setVisibility(4);
    L15:
        if (this.j.getVisibility() != 0) goto L18;
        this.j.setVisibility(4);
    L18:
        if (this.i.getVisibility() != 0) goto L21;
        this.i.setVisibility(4);
        return;
    }

    public final int getContentSize() {
        if (a.a[this.d.ordinal()] == 1) goto L7;
        return this.o.getHeight();
    L7:
        return this.o.getWidth();
    }

    protected abstract int getDefaultDrawableResId();

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected abstract void hc(Drawable r1);

    public final void jc(float r2) {
        if (this.p == true) goto L5;
        lc(r2);
    L5:
        BallRotationProgressBar r3 = this.j;
        if (r3 == null) goto L9;
        r3.setRelase_durtion(getContentSize());
        return;
    }

    protected abstract void lc(float r1);

    public void mc(boolean r3) {
        if (r3 == false) goto L5;
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        return;
    L5:
        this.i.setVisibility(8);
        this.j.setVisibility(0);
    }

    public final void pc(boolean r2) {
        this.i.setText(this.n);
    }

    public final void qc(boolean r2) {
        if (r2 == false) goto L5;
        this.i.setText(this.m);
        return;
    }

    public final void setHeight(int r2) {
        getLayoutParams().height = r2;
        requestLayout();
    }

    public void setLabelWhenOverPull(CharSequence r1) {
        this.n = r1;
    }

    public void setLabelWhenPullRefresh(CharSequence r1) {
        this.m = r1;
    }

    public void setLabelWhenRefresh(CharSequence r1) {
        this.l = r1;
    }

    public void setLabelWhenRefreshing(CharSequence r1) {
        this.k = r1;
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setLastUpdatedLabel(CharSequence r1) {
        setSubHeaderText(r1);
    }

    @Override // com.handmark.pulltorefresh.library.a
    public final void setLoadingDrawable(Drawable r2) {
        this.a.setImageDrawable(r2);
        hc(r2);
    }

    public void setMtranslatey(int r2) {
        this.t = r2;
        this.j.setMscrolly(r2);
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setPullLabel(CharSequence r1) {
        this.q = r1;
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setRefreshingLabel(CharSequence r1) {
        this.r = r1;
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setReleaseLabel(CharSequence r1) {
        this.s = r1;
    }

    public void setTextTypeface(Typeface r2) {
        this.f.setTypeface(r2);
    }

    public final void setWidth(int r2) {
        getLayoutParams().width = r2;
        requestLayout();
    }

    public final void setYYLogoLoading(Drawable r1) {
    }

    public final void uc(boolean r2) {
        if (r2 == false) goto L4;
        this.i.setText(this.k);
        return;
    L4:
        this.j.i();
    }

    public final void wc(boolean r2) {
        this.i.setText(this.l);
        this.j.j();
    }

    public final void xc() {
        this.j.k();
    }
}
