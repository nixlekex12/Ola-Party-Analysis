package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {
    private c a;
    private boolean b;
    private float c;
    private float d;
    private float f;
    private Path g;
    ViewOutlineProvider h;
    RectF i;
    Drawable[] j;
    LayerDrawable k;

    class a extends ViewOutlineProvider {
        final /* synthetic */ ImageFilterView a;

        a(ImageFilterView r1) {
            this.a = r1;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r7, Outline r8) {
            int r3 = this.a.getWidth();
            int r4 = this.a.getHeight();
            r8.setRoundRect(0, 0, r3, r4, (Math.min(r3, r4) * ImageFilterView.e(this.a)) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        final /* synthetic */ ImageFilterView a;

        b(ImageFilterView r1) {
            this.a = r1;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r7, Outline r8) {
            r8.setRoundRect(0, 0, this.a.getWidth(), this.a.getHeight(), ImageFilterView.f(this.a));
        }
    }

    static class c {
        float[] a;
        ColorMatrix b;
        ColorMatrix c;
        float d;
        float e;
        float f;
        float g;

        c() {
            this.a = new float[20];
            this.b = new ColorMatrix();
            this.c = new ColorMatrix();
            this.d = 1.0f;
            this.e = 1.0f;
            this.f = 1.0f;
            this.g = 1.0f;
        }

        private void a(float r4) {
            float[] r0 = this.a;
            r0[0] = r4;
            r0[1] = 0.0f;
            r0[2] = 0.0f;
            r0[3] = 0.0f;
            r0[4] = 0.0f;
            r0[5] = 0.0f;
            r0[6] = r4;
            r0[7] = 0.0f;
            r0[8] = 0.0f;
            r0[9] = 0.0f;
            r0[10] = 0.0f;
            r0[11] = 0.0f;
            r0[12] = r4;
            r0[13] = 0.0f;
            r0[14] = 0.0f;
            r0[15] = 0.0f;
            r0[16] = 0.0f;
            r0[17] = 0.0f;
            r0[18] = 1.0f;
            r0[19] = 0.0f;
        }

        private void b(float r9) {
            float r1 = 1.0f - r9;
            float r2 = 0.2999f * r1;
            float r3 = 0.587f * r1;
            float r4 = r1 * 0.114f;
            float[] r5 = this.a;
            r5[0] = r2 + r9;
            r5[1] = r3;
            r5[2] = r4;
            r5[3] = 0.0f;
            r5[4] = 0.0f;
            r5[5] = r2;
            r5[6] = r3 + r9;
            r5[7] = r4;
            r5[8] = 0.0f;
            r5[9] = 0.0f;
            r5[10] = r2;
            r5[11] = r3;
            r5[12] = r4 + r9;
            r5[13] = 0.0f;
            r5[14] = 0.0f;
            r5[15] = 0.0f;
            r5[16] = 0.0f;
            r5[17] = 0.0f;
            r5[18] = 1.0f;
            r5[19] = 0.0f;
        }

        private void d(float r12) {
            if (r12 > 0.0f) goto L5;
            r12 = 0.01f;
        L5:
            float r1 = (5000.0f / r12) / 100.0f;
            if (r1 <= 66.0f) goto L8;
            double r7 = r1 - 60.0f;
            float r5 = ((float) Math.pow(r7, -0.13320475816726685d)) * 329.69873f;
            float r8 = ((float) Math.pow(r7, 0.07551484555006027d)) * 288.12216f;
        L10:
            if (r1 < 66.0f) goto L12;
            float r2 = 255.0f;
        L16:
            float r3 = Math.min(255.0f, Math.max(r5, 0.0f));
            float r6 = Math.min(255.0f, Math.max(r8, 0.0f));
            float r4 = Math.min(255.0f, Math.max(r2, 0.0f));
            float r9 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float r13 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float r10 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float r11 = Math.min(255.0f, Math.max(r9, 0.0f));
            float r14 = r4 / Math.min(255.0f, Math.max(r13, 0.0f));
            float[] r15 = this.a;
            r15[0] = r3 / r10;
            r15[1] = 0.0f;
            r15[2] = 0.0f;
            r15[3] = 0.0f;
            r15[4] = 0.0f;
            r15[5] = 0.0f;
            r15[6] = r6 / r11;
            r15[7] = 0.0f;
            r15[8] = 0.0f;
            r15[9] = 0.0f;
            r15[10] = 0.0f;
            r15[11] = 0.0f;
            r15[12] = r14;
            r15[13] = 0.0f;
            r15[14] = 0.0f;
            r15[15] = 0.0f;
            r15[16] = 0.0f;
            r15[17] = 0.0f;
            r15[18] = 1.0f;
            r15[19] = 0.0f;
            return;
        L12:
            if (r1 <= 19.0f) goto L14;
            r2 = (((float) Math.log(r1 - 10.0f)) * 138.51773f) - 305.0448f;
            goto L16
        L14:
            r2 = 0.0f;
            goto L16
        L8:
            r8 = (((float) Math.log(r1)) * 99.4708f) - 161.11957f;
            r5 = 255.0f;
            goto L10
        }

        void c(ImageView r6) {
            this.b.reset();
            float r0 = this.e;
            boolean r1 = true;
            if (r0 == 1.0f) goto L5;
            b(r0);
            this.b.set(this.a);
            boolean r2 = true;
        L6:
            float r3 = this.f;
            if (r3 == 1.0f) goto L9;
            this.c.setScale(r3, r3, r3, 1.0f);
            this.b.postConcat(this.c);
            r2 = true;
        L9:
            float r4 = this.g;
            if (r4 == 1.0f) goto L12;
            d(r4);
            this.c.set(this.a);
            this.b.postConcat(this.c);
            r2 = true;
        L12:
            float r5 = this.d;
            if (r5 == 1.0f) goto L15;
            a(r5);
            this.c.set(this.a);
            this.b.postConcat(this.c);
        L16:
            if (r1 == false) goto L18;
            r6.setColorFilter(new ColorMatrixColorFilter(this.b));
            return;
        L18:
            r6.clearColorFilter();
            return;
        L15:
            r1 = r2;
            goto L16
        L5:
            r2 = false;
            goto L6
        }
    }

    public ImageFilterView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = new c();
        this.b = true;
        this.c = 0.0f;
        this.d = 0.0f;
        this.f = Float.NaN;
        g(r2, r3);
    }

    public ImageFilterView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new c();
        this.b = true;
        this.c = 0.0f;
        this.d = 0.0f;
        this.f = Float.NaN;
        g(r1, r2);
    }

    static /* synthetic */ float e(ImageFilterView r0) {
        return r0.d;
    }

    static /* synthetic */ float f(ImageFilterView r0) {
        return r0.f;
    }

    private void g(Context r8, AttributeSet r9) {
        if (r9 == null) goto L40;
        TypedArray r10 = getContext().obtainStyledAttributes(r9, new int[]{R.attr.altSrc, R.attr.brightness, R.attr.contrast, R.attr.crossfade, R.attr.overlay, R.attr.round, R.attr.roundPercent, R.attr.saturation, R.attr.warmth});
        int r11 = r10.getIndexCount();
        Drawable r1 = r10.getDrawable(0);
        int r2 = 0;
    L5:
        if (r2 >= r11) goto L27;
        int r4 = r10.getIndex(r2);
        if (r4 != 3) goto L10;
        this.c = r10.getFloat(r4, 0.0f);
    L26:
        r2 = r2 + 1;
        goto L5
    L10:
        if (r4 != 8) goto L13;
        setWarmth(r10.getFloat(r4, 0.0f));
        goto L26
    L13:
        if (r4 != 7) goto L15;
        setSaturation(r10.getFloat(r4, 0.0f));
        goto L26
    L15:
        if (r4 != 2) goto L18;
        setContrast(r10.getFloat(r4, 0.0f));
        goto L26
    L18:
        if (r4 != 5) goto L21;
        setRound(r10.getDimension(r4, 0.0f));
        goto L26
    L21:
        if (r4 != 6) goto L24;
        setRoundPercent(r10.getFloat(r4, 0.0f));
        goto L26
    L24:
        if (r4 != 4) goto L26;
        setOverlay(r10.getBoolean(r4, this.b));
        goto L26
    L27:
        r10.recycle();
        if (r1 == null) goto L41;
        Drawable[] r12 = new Drawable[2];
        this.j = r12;
        r12[0] = getDrawable();
        this.j[1] = r1;
        LayerDrawable r13 = new LayerDrawable(this.j);
        this.k = r13;
        r13.getDrawable(1).setAlpha((int) (this.c * 255.0f));
        super.setImageDrawable(this.k);
        return;
    L41:
        return;
    }

    private void setOverlay(boolean r1) {
        this.b = r1;
    }

    @Override // android.view.View
    public void draw(Canvas r1) {
        super.draw(r1);
    }

    public float getBrightness() {
        return this.a.d;
    }

    public float getContrast() {
        return this.a.f;
    }

    public float getCrossfade() {
        return this.c;
    }

    public float getRound() {
        return this.f;
    }

    public float getRoundPercent() {
        return this.d;
    }

    public float getSaturation() {
        return this.a.e;
    }

    public float getWarmth() {
        return this.a.g;
    }

    public void setBrightness(float r2) {
        c r0 = this.a;
        r0.d = r2;
        r0.c(this);
    }

    public void setContrast(float r2) {
        c r0 = this.a;
        r0.f = r2;
        r0.c(this);
    }

    public void setCrossfade(float r4) {
        this.c = r4;
        if (this.j != null) goto L5;
        return;
    L5:
        if (this.b == true) goto L7;
        this.k.getDrawable(0).setAlpha((int) ((1.0f - this.c) * 255.0f));
    L7:
        this.k.getDrawable(1).setAlpha((int) (this.c * 255.0f));
        super.setImageDrawable(this.k);
    }

    @RequiresApi
    public void setRound(float r5) {
        if (Float.isNaN(r5) == false) goto L7;
        this.f = r5;
        float r6 = this.d;
        this.d = -1.0f;
        setRoundPercent(r6);
        return;
    L7:
        if (this.f == r5) goto L9;
        boolean r0 = true;
    L10:
        this.f = r5;
        if (r5 != 0.0f) goto L13;
        setClipToOutline(false);
    L23:
        if (r0 == false) goto L26;
        invalidateOutline();
        return;
    L26:
        return;
    L13:
        if (this.g != null) goto L16;
        this.g = new Path();
    L16:
        if (this.i != null) goto L19;
        this.i = new RectF();
    L19:
        if (this.h != null) goto L21;
        b r7 = new b(this);
        this.h = r7;
        setOutlineProvider(r7);
    L21:
        setClipToOutline(true);
        this.i.set(0.0f, 0.0f, getWidth(), getHeight());
        this.g.reset();
        Path r8 = this.g;
        RectF r1 = this.i;
        float r2 = this.f;
        r8.addRoundRect(r1, r2, r2, Path.Direction.CW);
        goto L23
    L9:
        r0 = false;
        goto L10
    }

    @RequiresApi
    public void setRoundPercent(float r6) {
        if (this.d == r6) goto L5;
        boolean r0 = true;
    L6:
        this.d = r6;
        if (r6 != 0.0f) goto L9;
        setClipToOutline(false);
    L19:
        if (r0 == false) goto L22;
        invalidateOutline();
        return;
    L22:
        return;
    L9:
        if (this.g != null) goto L12;
        this.g = new Path();
    L12:
        if (this.i != null) goto L15;
        this.i = new RectF();
    L15:
        if (this.h != null) goto L17;
        a r7 = new a(this);
        this.h = r7;
        setOutlineProvider(r7);
    L17:
        setClipToOutline(true);
        int r8 = getWidth();
        int r1 = getHeight();
        float r2 = (Math.min(r8, r1) * this.d) / 2.0f;
        this.i.set(0.0f, 0.0f, r8, r1);
        this.g.reset();
        this.g.addRoundRect(this.i, r2, r2, Path.Direction.CW);
        goto L19
    L5:
        r0 = false;
        goto L6
    }

    public void setSaturation(float r2) {
        c r0 = this.a;
        r0.e = r2;
        r0.c(this);
    }

    public void setWarmth(float r2) {
        c r0 = this.a;
        r0.g = r2;
        r0.c(this);
    }
}
