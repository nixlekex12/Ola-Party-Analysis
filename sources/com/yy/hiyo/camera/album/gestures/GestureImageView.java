package com.yy.hiyo.camera.album.gestures;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GestureImageView extends YYImageView {

    @NotNull
    private final Matrix d;

    @NotNull
    private c f;

    public static final class a implements c.e {
        final /* synthetic */ GestureImageView a;

        a(GestureImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.album.gestures.c.e
        public void a(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "state");
            GestureImageView.h(this.a, r2);
        }
    }

    @JvmOverloads
    public GestureImageView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GestureImageView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.d = new Matrix();
        c r5 = new c(this);
        this.f = r5;
        r5.B(new a(this));
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public /* synthetic */ GestureImageView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void h(GestureImageView r0, j r1) {
        r0.i(r1);
    }

    private final void i(j r2) {
        r2.b(this.d);
        setImageMatrix(this.d);
    }

    @NotNull
    public final c getController() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.f.F().n((r1 - getPaddingLeft()) - getPaddingRight(), (r2 - getPaddingTop()) - getPaddingBottom());
        this.f.f0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        return this.f.onTouch(this, r2);
    }

    public final void setController(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r7) {
        super.setImageDrawable(r7);
        i r0 = this.f.F();
        float r1 = r0.c();
        float r2 = r0.b();
        if (r7 != null) goto L6;
        r0.m(0.0f, 0.0f);
    L12:
        float r8 = r0.c();
        float r3 = r0.b();
        if (r8 > 0.0f) goto L15;
    L21:
        this.f.f0();
        return;
    L15:
        if (r3 <= 0.0f) goto L21;
        if (r1 <= 0.0f) goto L21;
        if (r2 <= 0.0f) goto L21;
        this.f.H().h(Math.min(r1 / r8, r2 / r3));
        this.f.l0();
        this.f.H().h(0.0f);
        return;
    L6:
        if (r7.getIntrinsicWidth() != (-1)) goto L8;
    L11:
        r0.m(r0.g(), r0.f());
        goto L12
    L8:
        if (r7.getIntrinsicHeight() == (-1)) goto L11;
        r0.m(r7.getIntrinsicWidth(), r7.getIntrinsicHeight());
        goto L12
    }
}
