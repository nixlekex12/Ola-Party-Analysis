package com.yy.hiyo.camera.album.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.e0;
import com.yy.hiyo.camera.album.extensions.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FastScroller extends YYFrameLayout {
    private boolean a;
    private boolean b;
    private int c;

    @Nullable
    private View d;

    @Nullable
    private TextView f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private boolean s;

    @Nullable
    private Function1<? super Integer, Unit> t;
    private boolean u;
    private final long v;

    @Nullable
    private RecyclerView w;

    @Nullable
    private SwipeRefreshLayout x;

    @NotNull
    private Handler y;

    @NotNull
    private Handler z;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ FastScroller a;

        a(FastScroller r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (FastScroller.Ec(this.a) == true) goto L6;
            FastScroller.Cc(this.a);
            return;
        L6:
            if (r3 != 0) goto L8;
            FastScroller.Cc(this.a);
            return;
        L8:
            if (r3 != 1) goto L14;
            FastScroller.Nc(this.a);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "rv");
            if (FastScroller.Ec(this.a) == false) goto L17;
            View r5 = FastScroller.wc(this.a);
            Intrinsics.e(r5);
            if (r5.isSelected() == true) goto L15;
            TextView r6 = FastScroller.lc(this.a);
            if (r6 == null) goto L10;
            r6.setAlpha(0.0f);
        L10:
            TextView r7 = FastScroller.lc(this.a);
            if (r7 == null) goto L14;
            r7.setText("");
        L14:
            FastScroller.pc(this.a).removeCallbacksAndMessages(null);
        L15:
            FastScroller r8 = this.a;
            FastScroller.Ic(r8, FastScroller.qc(r8) + r3);
            FastScroller r9 = this.a;
            FastScroller.Jc(r9, FastScroller.uc(r9) + r4);
            FastScroller r10 = this.a;
            FastScroller.Ic(r10, (int) FastScroller.Bc(r10, 0, FastScroller.Ac(r10), FastScroller.qc(this.a)));
            FastScroller r11 = this.a;
            FastScroller.Jc(r11, (int) FastScroller.Bc(r11, 0, FastScroller.xc(r11), FastScroller.uc(this.a)));
            FastScroller.Oc(this.a);
            return;
        }
    }

    public FastScroller(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.p = 1;
        this.q = 1;
        this.v = 1000;
        this.y = new Handler();
        this.z = new Handler();
    }

    public FastScroller(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.p = 1;
        this.q = 1;
        this.v = 1000;
        this.y = new Handler();
        this.z = new Handler();
    }

    public static final /* synthetic */ int Ac(FastScroller r0) {
        return r0.p;
    }

    public static final /* synthetic */ float Bc(FastScroller r0, int r1, int r2, float r3) {
        return r0.Sc(r1, r2, r3);
    }

    public static final /* synthetic */ void Cc(FastScroller r0) {
        r0.Tc();
    }

    public static final /* synthetic */ boolean Ec(FastScroller r0) {
        return r0.s;
    }

    public static final /* synthetic */ void Fc(FastScroller r0, int r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void Ic(FastScroller r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void Jc(FastScroller r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Kc(FastScroller r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void Mc(FastScroller r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void Nc(FastScroller r0) {
        r0.gd();
    }

    public static final /* synthetic */ void Oc(FastScroller r0) {
        r0.rd();
    }

    private final float Sc(int r1, int r2, float r3) {
        return Math.min(Math.max(r1, r3), r2);
    }

    private final void Tc() {
        View r0 = this.d;
        Intrinsics.e(r0);
        if (r0.isSelected() == true) goto L8;
        this.z.removeCallbacksAndMessages(null);
        this.z.postDelayed(new com.yy.hiyo.camera.album.views.a(this), this.v);
        if (this.f == null) goto L9;
        this.y.removeCallbacksAndMessages(null);
        this.y.postDelayed(new b(this), this.v);
        return;
    L9:
        return;
    }

    private static final void Uc(FastScroller r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View r2 = r1.d;
        Intrinsics.e(r2);
        r2.animate().alpha(0.0f).start();
    }

    private static final void Vc(final FastScroller r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        TextView r0 = r2.f;
        if (r0 == null) goto L10;
        ViewPropertyAnimator r1 = r0.animate();
        if (r1 == null) goto L11;
        ViewPropertyAnimator r3 = r1.alpha(0.0f);
        if (r3 == null) goto L12;
        r3.withEndAction(new c(r2));
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void Yc(FastScroller r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        TextView r0 = r2.f;
        if (r0 == null) goto L5;
        Float r1 = Float.valueOf(r0.getAlpha());
    L7:
        if (Intrinsics.a(r1, 0.0f) == false) goto L13;
        TextView r3 = r2.f;
        if (r3 == null) goto L14;
        r3.setText("");
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ed(FastScroller r1, RecyclerView r2, SwipeRefreshLayout r3, Function1 r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        r1.dd(r2, r3, r4);
    }

    public static /* synthetic */ void gc(FastScroller r0) {
        Uc(r0);
    }

    private final void gd() {
        if (this.s == true) goto L5;
        return;
    L5:
        this.z.removeCallbacksAndMessages(null);
        View r0 = this.d;
        Intrinsics.e(r0);
        r0.animate().cancel();
        View r1 = this.d;
        Intrinsics.e(r1);
        r1.setAlpha(1.0f);
        if (this.k == 0) goto L8;
        return;
    L8:
        if (this.l != 0) goto L12;
        View r2 = this.d;
        Intrinsics.e(r2);
        this.k = r2.getWidth();
        View r3 = this.d;
        Intrinsics.e(r3);
        this.l = r3.getHeight();
        return;
    }

    private final GradientDrawable getBubbleBackgroundDrawable() {
        TextView r0 = this.f;
        if (r0 == null) goto L5;
        Drawable r1 = r0.getBackground();
    L7:
        if ((r1 instanceof GradientDrawable) == true) goto L9;
        return null;
    L9:
        return (GradientDrawable) r1;
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void hc(FastScroller r0) {
        Vc(r0);
    }

    private final void hd() {
        View r0 = this.d;
        Intrinsics.e(r0);
        r0.setSelected(true);
        SwipeRefreshLayout r1 = this.x;
        if (r1 == null) goto L6;
        r1.setEnabled(false);
    L6:
        gd();
    }

    public static /* synthetic */ void jc(FastScroller r0) {
        Yc(r0);
    }

    public static final /* synthetic */ TextView lc(FastScroller r0) {
        return r0.f;
    }

    public static final /* synthetic */ int mc(FastScroller r0) {
        return r0.m;
    }

    public static final /* synthetic */ Handler pc(FastScroller r0) {
        return r0.y;
    }

    public static final /* synthetic */ int qc(FastScroller r0) {
        return r0.i;
    }

    private final void rd() {
        View r0 = this.d;
        Intrinsics.e(r0);
        if (r0.isSelected() == false) goto L5;
        return;
    L5:
        if (this.w != null) goto L8;
        return;
    L8:
        if (this.a == false) goto L10;
        float r1 = this.i;
        int r2 = this.p;
        int r3 = this.g;
        float r4 = (r1 / (r2 - r3)) * (r3 - this.k);
        View r5 = this.d;
        Intrinsics.e(r5);
        r5.setX(Sc(0, this.g - this.k, r4));
    L11:
        gd();
        return;
    L10:
        float r6 = this.j;
        int r7 = this.q;
        int r8 = this.h;
        float r9 = (r6 / (r7 - r8)) * (r8 - this.l);
        View r10 = this.d;
        Intrinsics.e(r10);
        r10.setY(Sc(0, this.h - this.l, r9));
        goto L11
    }

    private final void setPosition(float r7) {
        if (this.a == false) goto L13;
        View r0 = this.d;
        Intrinsics.e(r0);
        r0.setX(Sc(0, this.g - this.k, r7 - this.n));
        if (this.f != null) goto L7;
    L23:
        Tc();
        return;
    L7:
        if (this.b == false) goto L23;
        View r8 = this.d;
        Intrinsics.e(r8);
        if (r8.isSelected() == false) goto L23;
        TextView r9 = this.f;
        Intrinsics.e(r9);
        int r10 = r9.getWidth();
        TextView r1 = this.f;
        Intrinsics.e(r1);
        int r3 = this.r;
        int r4 = this.g - r10;
        View r5 = this.d;
        Intrinsics.e(r5);
        r1.setX(Sc(r3, r4, r5.getX() - r10));
        this.y.removeCallbacksAndMessages(null);
        TextView r11 = this.f;
        if (r11 == null) goto L23;
    L22:
        r11.setAlpha(1.0f);
        goto L23
    L13:
        View r2 = this.d;
        Intrinsics.e(r2);
        r2.setY(Sc(0, this.h - this.l, r7 - this.o));
        if (this.f == null) goto L23;
        if (this.b == false) goto L23;
        View r12 = this.d;
        Intrinsics.e(r12);
        if (r12.isSelected() == false) goto L23;
        TextView r13 = this.f;
        Intrinsics.e(r13);
        int r6 = this.r;
        int r14 = this.h - this.m;
        View r15 = this.d;
        Intrinsics.e(r15);
        r13.setY(Sc(r6, r14, r15.getY() - this.m));
        this.y.removeCallbacksAndMessages(null);
        r11 = this.f;
        if (r11 != null) goto L22;
        goto L22
    }

    private final void setRecyclerViewPosition(float r9) {
        RecyclerView r0 = this.w;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.a == false) goto L7;
        int r1 = this.i;
        int r4 = this.p;
        float r3 = r1 / r4;
        float r10 = r9 - this.n;
        int r5 = this.g;
        int r11 = ((int) ((r4 - r5) * (r10 / (r5 - this.k)))) - r1;
        Intrinsics.e(r0);
        r0.scrollBy(r11, 0);
    L8:
        RecyclerView r12 = this.w;
        Intrinsics.e(r12);
        RecyclerView.Adapter r13 = r12.getAdapter();
        Intrinsics.e(r13);
        int r14 = r13.getItemCount();
        int r15 = (int) Sc(0, r14 - 1, r3 * r14);
        Function1<? super Integer, Unit> r2 = this.t;
        if (r2 == null) goto L13;
        r2.invoke(Integer.valueOf(r15));
        return;
    L13:
        return;
    L7:
        int r6 = this.j;
        int r7 = this.q;
        r3 = r6 / r7;
        float r16 = r9 - this.o;
        int r8 = this.h;
        int r17 = ((int) ((r7 - r8) * (r16 / (r8 - this.l)))) - r6;
        Intrinsics.e(r0);
        r0.scrollBy(0, r17);
        goto L8
    }

    public static final /* synthetic */ int uc(FastScroller r0) {
        return r0.j;
    }

    public static final /* synthetic */ View wc(FastScroller r0) {
        return r0.d;
    }

    public static final /* synthetic */ int xc(FastScroller r0) {
        return r0.q;
    }

    public final void ad() {
        RecyclerView r0 = this.w;
        if (r0 != null) goto L5;
        return;
    L5:
        boolean r2 = false;
        if (this.u == true) goto L23;
        Intrinsics.e(r0);
        RecyclerView.Adapter r1 = r0.getAdapter();
        RecyclerView r3 = this.w;
        Intrinsics.e(r3);
        RecyclerView.m r4 = r3.getLayoutManager();
        if ((r4 instanceof GridLayoutManager) == false) goto L10;
        GridLayoutManager r5 = (GridLayoutManager) r4;
    L11:
        if (r5 == null) goto L13;
        int r6 = r5.k();
    L14:
        Intrinsics.e(r1);
        double r7 = Math.floor(((double) (r1.getItemCount() - 1)) / ((double) r6)) + ((double) 1);
        RecyclerView r8 = this.w;
        Intrinsics.e(r8);
        View r9 = r8.getChildAt(this.c);
        if (r9 == null) goto L17;
        int r10 = r9.getHeight();
    L19:
        if (this.a == false) goto L21;
        this.p = (int) (r7 * ((double) r10));
        goto L23
    L21:
        this.q = (int) (r7 * ((double) r10));
        goto L23
    L17:
        r10 = 0;
        goto L19
    L13:
        r6 = 1;
        goto L14
    L10:
        r5 = null;
    L23:
        if (this.a == false) goto L28;
        if (this.p > this.g) goto L29;
    L30:
        this.s = r2;
        if (r2 == true) goto L55;
        this.y.removeCallbacksAndMessages(null);
        TextView r11 = this.f;
        if (r11 == null) goto L37;
        ViewPropertyAnimator r12 = r11.animate();
        if (r12 == null) goto L37;
        r12.cancel();
    L37:
        TextView r13 = this.f;
        if (r13 == null) goto L41;
        r13.setAlpha(0.0f);
    L41:
        TextView r14 = this.f;
        if (r14 == null) goto L45;
        r14.setText("");
    L45:
        this.z.removeCallbacksAndMessages(null);
        View r15 = this.d;
        if (r15 == null) goto L50;
        ViewPropertyAnimator r16 = r15.animate();
        if (r16 == null) goto L50;
        r16.cancel();
    L50:
        View r17 = this.d;
        if (r17 == null) goto L56;
        r17.setAlpha(0.0f);
        return;
    L56:
        return;
    L55:
        return;
    L29:
        r2 = true;
        goto L30
    L28:
        if (this.q <= this.h) goto L30;
        goto L29
    }

    public final void bd() {
        RecyclerView r0 = this.w;
        if (r0 == null) goto L6;
        e0.g(r0, new FastScroller$measureRecyclerViewOnRedraw$1(this));
        return;
    }

    public final void cd() {
        this.i = 0;
        this.j = 0;
    }

    public final void dd(@NotNull RecyclerView r2, @Nullable SwipeRefreshLayout r3, @Nullable Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        this.w = r2;
        this.x = r3;
        this.r = (int) getContext().getResources().getDimension(R.dimen.tiny_margin);
        sd();
        r2.setOnScrollListener(new a(this));
        this.t = r4;
        bd();
    }

    public final boolean getAllowBubbleDisplay() {
        return this.b;
    }

    public final int getMeasureItemIndex() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void id() {
        GradientDrawable r0 = getBubbleBackgroundDrawable();
        if (r0 == null) goto L6;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.setColor(ContextKt.l(r1).b());
        return;
    }

    public final void kd() {
        od();
        qd();
        id();
    }

    public final void od() {
        GradientDrawable r0 = getBubbleBackgroundDrawable();
        if (r0 == null) goto L6;
        int r1 = (int) getResources().getDisplayMetrics().density;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        r0.setStroke(r1, ContextKt.i(r2));
        return;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View r0 = getChildAt(0);
        this.d = r0;
        Intrinsics.e(r0);
        e0.g(r0, new AnonymousClass1(this));
        View r1 = getChildAt(1);
        if ((r1 instanceof TextView) == false) goto L5;
        TextView r2 = (TextView) r1;
    L6:
        this.f = r2;
        if (r2 == null) goto L10;
        e0.g(r2, new AnonymousClass2(this));
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.g = r1;
        this.h = r2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (this.s == false) goto L5;
        View r0 = this.d;
        Intrinsics.e(r0);
        if (r0.isSelected() == false) goto L9;
    L22:
        int r1 = r4.getAction();
        if (r1 == 0) goto L46;
        if (r1 != 1) goto L26;
    L38:
        this.o = 0;
        View r2 = this.d;
        Intrinsics.e(r2);
        r2.setSelected(false);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        if (ContextKt.l(r5).e() == false) goto L44;
        SwipeRefreshLayout r6 = this.x;
        if (r6 == null) goto L44;
        r6.setEnabled(true);
    L44:
        Tc();
        return true;
    L26:
        if (r1 == 2) goto L31;
        if (r1 == 3) goto L38;
        return super.onTouchEvent(r4);
    L31:
        if (this.s == false) goto L57;
        if (this.a == false) goto L36;
        setPosition(r4.getX());     // Catch: Exception -> L53
        float r7 = r4.getX();     // Catch: Exception -> L53
    L35:
        setRecyclerViewPosition(r7);     // Catch: Exception -> L53
        return true;
    L36:
        setPosition(r4.getY());     // Catch: Exception -> L53
        r7 = r4.getY();     // Catch: Exception -> L53
    L61:
        return true;
    L57:
        return true;
    L46:
        if (this.a == false) goto L48;
        float r8 = r4.getX();
        View r3 = this.d;
        Intrinsics.e(r3);
        this.n = (int) (r8 - r3.getX());
    L50:
        if (this.s == false) goto L60;
        hd();
        return true;
    L60:
        return true;
    L48:
        float r9 = r4.getY();
        View r10 = this.d;
        Intrinsics.e(r10);
        this.o = (int) (r9 - r10.getY());
        goto L50
    L9:
        if (this.a == false) goto L16;
        View r11 = this.d;
        Intrinsics.e(r11);
        float r12 = r11.getX();
        float r13 = this.k + r12;
        if (r4.getX() < r12) goto L15;
        if (r4.getX() <= r13) goto L22;
    L15:
        return super.onTouchEvent(r4);
    L16:
        View r14 = this.d;
        Intrinsics.e(r14);
        float r15 = r14.getY();
        float r16 = this.l + r15;
        if (r4.getY() < r15) goto L21;
        if (r4.getY() <= r16) goto L22;
    L21:
        return super.onTouchEvent(r4);
    L5:
        return super.onTouchEvent(r4);
    }

    public final void pd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        TextView r0 = this.f;
        if (r0 == null) goto L7;
        r0.setText(r2);
        return;
    }

    public final void qd() {
        TextView r0 = this.f;
        if (r0 == null) goto L6;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r0.setTextColor(ContextKt.l(r1).v());
        return;
    }

    public final void sd() {
        View r0 = this.d;
        Intrinsics.e(r0);
        Drawable r1 = r0.getBackground();
        Intrinsics.checkNotNullExpressionValue(r1, "handle!!.background");
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        u.a(r1, ContextKt.i(r2));
        od();
    }

    public final void setAllowBubbleDisplay(boolean r1) {
        this.b = r1;
    }

    public final void setContentHeight(int r3) {
        this.q = r3;
        boolean r4 = true;
        this.u = true;
        rd();
        if (this.q > this.h) goto L6;
        r4 = false;
    L6:
        this.s = r4;
    }

    public final void setContentWidth(int r3) {
        this.p = r3;
        boolean r4 = true;
        this.u = true;
        rd();
        if (this.p > this.g) goto L6;
        r4 = false;
    L6:
        this.s = r4;
    }

    public final void setHorizontal(boolean r1) {
        this.a = r1;
    }

    public final void setMeasureItemIndex(int r1) {
        this.c = r1;
    }

    public final void setScrollToX(int r1) {
        ad();
        this.i = r1;
        rd();
        Tc();
    }

    public final void setScrollToY(int r1) {
        ad();
        this.j = r1;
        rd();
        Tc();
    }
}
