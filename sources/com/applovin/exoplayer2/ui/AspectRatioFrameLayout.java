package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {
    private final c a;
    private float b;
    private int c;

    static /* synthetic */ class a {
    }

    public interface b {
    }

    private final class c implements Runnable {
        private float a;
        private float b;
        private boolean c;
        private boolean d;
        final /* synthetic */ AspectRatioFrameLayout f;

        private c(AspectRatioFrameLayout r1) {
            this.f = r1;
        }

        /* synthetic */ c(AspectRatioFrameLayout r1, a r2) {
            this(r1);
        }

        public void a(float r1, float r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            if (this.d == true) goto L6;
            this.d = true;
            this.f.post(this);
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d = false;
            AspectRatioFrameLayout.a(this.f);
        }
    }

    public AspectRatioFrameLayout(Context r2) {
        this(r2, null);
    }

    public AspectRatioFrameLayout(Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        this.c = 0;
        if (r5 == null) goto L10;
        TypedArray r6 = r4.getTheme().obtainStyledAttributes(r5, new int[]{R.attr.al_resize_mode}, 0, 0);
        this.c = r6.getInt(0, 0);     // Catch: Throwable -> L7
        r6.recycle();
    L7:
        th = move-exception;
        r6.recycle();
        throw th;
    L10:
        this.a = new c(this, null);
    }

    static /* synthetic */ b a(AspectRatioFrameLayout r0) {
        r0.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r9, int r10) {
        super.onMeasure(r9, r10);
        if (this.b > 0.0f) goto L5;
        return;
    L5:
        int r11 = getMeasuredWidth();
        int r0 = getMeasuredHeight();
        float r1 = r11;
        float r2 = r0;
        float r3 = r1 / r2;
        float r4 = (this.b / r3) - 1.0f;
        if (Math.abs(r4) > 0.01f) goto L9;
        this.a.a(this.b, r3, false);
        return;
    L9:
        int r5 = this.c;
        if (r5 == 0) goto L21;
        if (r5 != 1) goto L13;
    L22:
        r0 = (int) (r1 / this.b);
    L24:
        this.a.a(this.b, r3, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r11, 1073741824), View.MeasureSpec.makeMeasureSpec(r0, 1073741824));
        return;
    L13:
        if (r5 != 2) goto L15;
    L23:
        r11 = (int) (r2 * this.b);
        goto L24
    L15:
        if (r5 != 4) goto L24;
        if (r4 <= 0.0f) goto L22;
    L21:
        if (r4 <= 0.0f) goto L23;
        goto L22
    }

    public void setAspectRatio(float r2) {
        if (this.b == r2) goto L6;
        this.b = r2;
        requestLayout();
        return;
    }

    public void setAspectRatioListener(@Nullable b r1) {
    }

    public void setResizeMode(int r2) {
        if (this.c == r2) goto L6;
        this.c = r2;
        requestLayout();
        return;
    }
}
