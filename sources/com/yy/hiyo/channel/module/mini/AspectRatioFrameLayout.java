package com.yy.hiyo.channel.module.mini;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
public final class AspectRatioFrameLayout extends YYFrameLayout {
    private final c a;

    @Nullable
    private b b;
    private float c;
    private int d;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResizeMode {
    }

    static /* synthetic */ class a {
    }

    public interface b {
        void a(float r1, float r2, boolean r3);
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
            if (AspectRatioFrameLayout.gc(this.f) != null) goto L5;
            return;
        L5:
            AspectRatioFrameLayout.gc(this.f).a(this.a, this.b, this.c);
        }
    }

    public AspectRatioFrameLayout(Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        if (r5 == null) goto L10;
        TypedArray r6 = r4.getTheme().obtainStyledAttributes(r5, new int[]{R.attr.resize_mode}, 0, 0);
        this.d = r6.getInt(0, 0);     // Catch: Throwable -> L7
        r6.recycle();
    L7:
        th = move-exception;
        r6.recycle();
        throw th;
    L10:
        this.a = new c(this, null);
    }

    static /* synthetic */ b gc(AspectRatioFrameLayout r0) {
        return r0.b;
    }

    public float getAspectRation() {
        return this.c;
    }

    public int getResizeMode() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r9, int r10) {
        super.onMeasure(r9, r10);
        if (this.c > 0.0f) goto L5;
        return;
    L5:
        int r11 = getMeasuredWidth();
        int r0 = getMeasuredHeight();
        float r1 = r11;
        float r2 = r0;
        float r3 = r1 / r2;
        float r4 = (this.c / r3) - 1.0f;
        if (Math.abs(r4) > 0.01f) goto L9;
        this.a.a(this.c, r3, false);
        return;
    L9:
        int r5 = this.d;
        if (r5 == 0) goto L22;
        if (r5 != 1) goto L13;
    L20:
        r0 = (int) (r1 / this.c);
    L24:
        this.a.a(this.c, r3, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r11, 1073741824), View.MeasureSpec.makeMeasureSpec(r0, 1073741824));
        return;
    L13:
        if (r5 != 2) goto L15;
    L19:
        r11 = (int) (r2 * this.c);
        goto L24
    L15:
        if (r5 != 4) goto L24;
        if (r4 <= 0.0f) goto L20;
    L22:
        if (r4 <= 0.0f) goto L19;
        goto L19
    }

    public void setAspectRatio(float r2) {
        if (this.c == r2) goto L6;
        this.c = r2;
        requestLayout();
        return;
    }

    public void setAspectRatioListener(@Nullable b r1) {
        this.b = r1;
    }

    public void setResizeMode(int r2) {
        if (this.d == r2) goto L6;
        this.d = r2;
        requestLayout();
        return;
    }
}
