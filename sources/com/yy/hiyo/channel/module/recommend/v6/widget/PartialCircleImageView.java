package com.yy.hiyo.channel.module.recommend.v6.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PartialCircleImageView extends RecycleImageView {

    @NotNull
    public static final a E = null;

    @NotNull
    private final j A;

    @NotNull
    private final j B;

    @NotNull
    private final j C;

    @NotNull
    private final j D;
    private int m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private int s;
    private int t;

    @NotNull
    private final j u;

    @NotNull
    private final j v;

    @NotNull
    private final j w;

    @NotNull
    private final j x;

    @NotNull
    private final j y;

    @NotNull
    private final j z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        E = new a(null);
    }

    public PartialCircleImageView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public PartialCircleImageView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.n = Float.MAX_VALUE;
        this.o = Float.MAX_VALUE;
        this.p = Float.MAX_VALUE;
        this.q = Float.MAX_VALUE;
        this.s = -1;
        this.u = k.b(PartialCircleImageView$paint$2.INSTANCE);
        this.v = k.b(PartialCircleImageView$borderPaint$2.INSTANCE);
        this.w = k.b(PartialCircleImageView$path$2.INSTANCE);
        this.x = k.b(PartialCircleImageView$borderPath$2.INSTANCE);
        this.y = k.b(PartialCircleImageView$srcPath$2.INSTANCE);
        this.z = k.b(PartialCircleImageView$srcRectF$2.INSTANCE);
        this.A = k.b(PartialCircleImageView$srcRectF2$2.INSTANCE);
        this.B = k.b(PartialCircleImageView$borderRectF$2.INSTANCE);
        this.C = k.b(PartialCircleImageView$xfermode$2.INSTANCE);
        this.D = k.b(PartialCircleImageView$srcRadii$2.INSTANCE);
        p(r2, r3);
    }

    private final Paint getBorderPaint() {
        return (Paint) this.v.getValue();
    }

    private final Path getBorderPath() {
        return (Path) this.x.getValue();
    }

    private final RectF getBorderRectF() {
        return (RectF) this.B.getValue();
    }

    private final Paint getPaint() {
        return (Paint) this.u.getValue();
    }

    private final Path getPath() {
        return (Path) this.w.getValue();
    }

    private final Path getSrcPath() {
        return (Path) this.y.getValue();
    }

    private final float[] getSrcRadii() {
        return (float[]) this.D.getValue();
    }

    private final RectF getSrcRectF() {
        return (RectF) this.z.getValue();
    }

    private final RectF getSrcRectF2() {
        return (RectF) this.A.getValue();
    }

    private final Xfermode getXfermode() {
        return (Xfermode) this.C.getValue();
    }

    private final void n() {
        float[] r0 = getSrcRadii();
        float r1 = this.n;
        if (r1 < Float.MAX_VALUE) goto L5;
    L7:
        r1 = this.m;
    L8:
        r0[1] = r1;
        getSrcRadii()[0] = getSrcRadii()[1];
        float[] r2 = getSrcRadii();
        float r3 = this.o;
        if (r3 < Float.MAX_VALUE) goto L11;
    L13:
        r3 = this.m;
    L14:
        r2[3] = r3;
        getSrcRadii()[2] = getSrcRadii()[3];
        float[] r4 = getSrcRadii();
        float r5 = this.q;
        if (r5 < Float.MAX_VALUE) goto L17;
    L19:
        r5 = this.m;
    L20:
        r4[5] = r5;
        getSrcRadii()[4] = getSrcRadii()[5];
        float[] r6 = getSrcRadii();
        float r7 = this.p;
        if (r7 < Float.MAX_VALUE) goto L23;
    L25:
        r7 = this.m;
    L26:
        r6[7] = r7;
        getSrcRadii()[6] = getSrcRadii()[7];
        return;
    L23:
        if (r7 <= 0.0f) goto L25;
    L17:
        if (r5 <= 0.0f) goto L19;
    L11:
        if (r3 <= 0.0f) goto L13;
    L5:
        if (r1 <= 0.0f) goto L7;
        goto L7
    }

    private final void o(Canvas r5) {
        if (this.r <= 0.0f) goto L6;
        getBorderPath().reset();
        getBorderPath().addRoundRect(getBorderRectF(), getSrcRadii(), Path.Direction.CCW);
        r5.drawPath(getBorderPath(), getBorderPaint());
        return;
    }

    private final void p(Context r5, AttributeSet r6) {
        if (r6 == null) goto L5;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.borderColor, R.attr.borderWidth, R.attr.radiusBottomLeft, R.attr.radiusBottomRight, R.attr.radiusTopLeft, R.attr.radiusTopRight});
        Intrinsics.checkNotNullExpressionValue(r7, "context.obtainStyledAttr…leImageView\n            )");
        this.n = r7.getDimension(4, this.n);
        this.o = r7.getDimension(5, this.o);
        this.p = r7.getDimension(2, this.p);
        this.q = r7.getDimension(3, this.q);
        setBorderWidth(r7.getDimension(1, this.r));
        setBorderColor(r7.getColor(0, this.s));
        s(this.n, this.o, this.p, this.q);
        r7.recycle();
    L5:
        getPaint().setAntiAlias(true);
        getPaint().setStyle(Paint.Style.FILL);
        getPaint().setXfermode(getXfermode());
        getBorderPaint().setStyle(Paint.Style.STROKE);
        getBorderPaint().setAntiAlias(true);
    }

    private final void q() {
        getBorderRectF().set(getSrcRectF());
        RectF r0 = getBorderRectF();
        float r1 = this.r;
        r0.inset(r1 / 2.0f, r1 / 2.0f);
    }

    private final void r() {
        RectF r0 = getSrcRectF();
        int r1 = this.t;
        r0.set(0.0f, 0.0f, r1, r1);
        RectF r2 = getSrcRectF2();
        int r3 = this.t;
        r2.set(0.0f, 0.0f, r3, r3);
        getSrcRectF().inset(-1.0f, -1.0f);
    }

    public final int getBorderColor() {
        return this.s;
    }

    public final float getBorderWidth() {
        return this.r;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(@NotNull Canvas r5) {
        Intrinsics.checkNotNullParameter(r5, "canvas");
        r5.saveLayer(getSrcRectF(), null, 31);
        super.onDraw(r5);
        getPath().reset();
        getPath().addRoundRect(getSrcRectF2(), getSrcRadii(), Path.Direction.CCW);
        if (Build.VERSION.SDK_INT > 27) goto L5;
        Path r0 = getPath();
    L6:
        r5.drawPath(r0, getPaint());
        r5.restore();
        o(r5);
        return;
    L5:
        getSrcPath().reset();
        getSrcPath().addRect(getSrcRectF(), Path.Direction.CCW);
        getSrcPath().op(getPath(), Path.Op.DIFFERENCE);
        r0 = getSrcPath();
        goto L6
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        int r3 = Math.min(getMeasuredWidth(), getMeasuredHeight());
        this.t = r3;
        this.m = r3 / 2;
        setMeasuredDimension(r3, r3);
        n();
        r();
        q();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(@Nullable Parcelable r2) {
        if ((r2 instanceof Bundle) == false) goto L5;
        Bundle r3 = (Bundle) r2;
        super.onRestoreInstanceState(r3.getParcelable("state_instance"));
        this.n = r3.getFloat("state_radius_top_left");
        this.o = r3.getFloat("state_radius_top_right");
        this.p = r3.getFloat("state_radius_bottom_left");
        this.q = r3.getFloat("state_radius_bottom_right");
        return;
    L5:
        super.onRestoreInstanceState(r2);
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        r0.putParcelable("state_instance", super.onSaveInstanceState());
        r0.putFloat("state_radius_top_left", this.n);
        r0.putFloat("state_radius_top_right", this.o);
        r0.putFloat("state_radius_bottom_left", this.p);
        r0.putFloat("state_radius_bottom_right", this.q);
        return r0;
    }

    public final void s(float r6, float r7, float r8, float r9) {
        if (e0.i() == false) goto L5;
        r7 = r6;
        r6 = r7;
        r9 = r8;
        r8 = r9;
    L5:
        boolean r1 = true;
        if (r6 != this.n) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == true) goto L11;
    L27:
        this.n = r6;
        this.o = r7;
        this.p = r8;
        this.q = r9;
        if (r1 == false) goto L31;
        requestLayout();
        return;
    L31:
        return;
    L11:
        if (r7 != this.o) goto L13;
        boolean r2 = true;
    L14:
        if (r2 == false) goto L27;
        if (r8 != this.p) goto L18;
        boolean r3 = true;
    L19:
        if (r3 == false) goto L27;
        if (r9 != this.q) goto L23;
        boolean r4 = true;
    L24:
        if (r4 == false) goto L27;
        r1 = false;
        goto L27
    L23:
        r4 = false;
        goto L24
    L18:
        r3 = false;
        goto L19
    L13:
        r2 = false;
        goto L14
    L8:
        r0 = false;
        goto L9
    }

    public final void setBorderColor(int r2) {
        this.s = r2;
        getBorderPaint().setColor(this.s);
    }

    public final void setBorderWidth(float r2) {
        this.r = r2;
        getBorderPaint().setStrokeWidth(this.r);
    }
}
