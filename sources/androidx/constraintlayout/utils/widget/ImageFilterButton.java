package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageButton;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {
    private ImageFilterView.c a;
    private float b;
    private float c;
    private float d;
    private Path f;
    ViewOutlineProvider g;
    RectF h;
    Drawable[] i;
    LayerDrawable j;
    private boolean k;

    class a extends ViewOutlineProvider {
        final /* synthetic */ ImageFilterButton a;

        a(ImageFilterButton r1) {
            this.a = r1;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r7, Outline r8) {
            int r3 = this.a.getWidth();
            int r4 = this.a.getHeight();
            r8.setRoundRect(0, 0, r3, r4, (Math.min(r3, r4) * ImageFilterButton.a(this.a)) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        final /* synthetic */ ImageFilterButton a;

        b(ImageFilterButton r1) {
            this.a = r1;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View r7, Outline r8) {
            r8.setRoundRect(0, 0, this.a.getWidth(), this.a.getHeight(), ImageFilterButton.b(this.a));
        }
    }

    public ImageFilterButton(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = new ImageFilterView.c();
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.k = true;
        c(r2, r3);
    }

    public ImageFilterButton(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ImageFilterView.c();
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = Float.NaN;
        this.k = true;
        c(r1, r2);
    }

    static /* synthetic */ float a(ImageFilterButton r0) {
        return r0.c;
    }

    static /* synthetic */ float b(ImageFilterButton r0) {
        return r0.d;
    }

    private void c(Context r8, AttributeSet r9) {
        setPadding(0, 0, 0, 0);
        if (r9 == null) goto L41;
        TypedArray r10 = getContext().obtainStyledAttributes(r9, new int[]{R.attr.altSrc, R.attr.brightness, R.attr.contrast, R.attr.crossfade, R.attr.overlay, R.attr.round, R.attr.roundPercent, R.attr.saturation, R.attr.warmth});
        int r0 = r10.getIndexCount();
        Drawable r1 = r10.getDrawable(0);
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L28;
        int r4 = r10.getIndex(r2);
        if (r4 != 3) goto L11;
        this.b = r10.getFloat(r4, 0.0f);
    L27:
        r2 = r2 + 1;
        goto L6
    L11:
        if (r4 != 8) goto L14;
        setWarmth(r10.getFloat(r4, 0.0f));
        goto L27
    L14:
        if (r4 != 7) goto L16;
        setSaturation(r10.getFloat(r4, 0.0f));
        goto L27
    L16:
        if (r4 != 2) goto L19;
        setContrast(r10.getFloat(r4, 0.0f));
        goto L27
    L19:
        if (r4 != 5) goto L22;
        setRound(r10.getDimension(r4, 0.0f));
        goto L27
    L22:
        if (r4 != 6) goto L25;
        setRoundPercent(r10.getFloat(r4, 0.0f));
        goto L27
    L25:
        if (r4 != 4) goto L27;
        setOverlay(r10.getBoolean(r4, this.k));
        goto L27
    L28:
        r10.recycle();
        if (r1 == null) goto L42;
        Drawable[] r11 = new Drawable[2];
        this.i = r11;
        r11[0] = getDrawable();
        this.i[1] = r1;
        LayerDrawable r12 = new LayerDrawable(this.i);
        this.j = r12;
        r12.getDrawable(1).setAlpha((int) (this.b * 255.0f));
        super.setImageDrawable(this.j);
        return;
    L42:
        return;
    }

    private void setOverlay(boolean r1) {
        this.k = r1;
    }

    @Override // android.view.View
    public void draw(Canvas r1) {
        super.draw(r1);
    }

    public float getContrast() {
        return this.a.f;
    }

    public float getCrossfade() {
        return this.b;
    }

    public float getRound() {
        return this.d;
    }

    public float getRoundPercent() {
        return this.c;
    }

    public float getSaturation() {
        return this.a.e;
    }

    public float getWarmth() {
        return this.a.g;
    }

    public void setBrightness(float r2) {
        ImageFilterView.c r0 = this.a;
        r0.d = r2;
        r0.c(this);
    }

    public void setContrast(float r2) {
        ImageFilterView.c r0 = this.a;
        r0.f = r2;
        r0.c(this);
    }

    public void setCrossfade(float r4) {
        this.b = r4;
        if (this.i != null) goto L5;
        return;
    L5:
        if (this.k == true) goto L7;
        this.j.getDrawable(0).setAlpha((int) ((1.0f - this.b) * 255.0f));
    L7:
        this.j.getDrawable(1).setAlpha((int) (this.b * 255.0f));
        super.setImageDrawable(this.j);
    }

    @RequiresApi
    public void setRound(float r5) {
        if (Float.isNaN(r5) == false) goto L7;
        this.d = r5;
        float r6 = this.c;
        this.c = -1.0f;
        setRoundPercent(r6);
        return;
    L7:
        if (this.d == r5) goto L9;
        boolean r0 = true;
    L10:
        this.d = r5;
        if (r5 != 0.0f) goto L13;
        setClipToOutline(false);
    L23:
        if (r0 == false) goto L26;
        invalidateOutline();
        return;
    L26:
        return;
    L13:
        if (this.f != null) goto L16;
        this.f = new Path();
    L16:
        if (this.h != null) goto L19;
        this.h = new RectF();
    L19:
        if (this.g != null) goto L21;
        b r7 = new b(this);
        this.g = r7;
        setOutlineProvider(r7);
    L21:
        setClipToOutline(true);
        this.h.set(0.0f, 0.0f, getWidth(), getHeight());
        this.f.reset();
        Path r8 = this.f;
        RectF r1 = this.h;
        float r2 = this.d;
        r8.addRoundRect(r1, r2, r2, Path.Direction.CW);
        goto L23
    L9:
        r0 = false;
        goto L10
    }

    @RequiresApi
    public void setRoundPercent(float r6) {
        if (this.c == r6) goto L5;
        boolean r0 = true;
    L6:
        this.c = r6;
        if (r6 != 0.0f) goto L9;
        setClipToOutline(false);
    L19:
        if (r0 == false) goto L22;
        invalidateOutline();
        return;
    L22:
        return;
    L9:
        if (this.f != null) goto L12;
        this.f = new Path();
    L12:
        if (this.h != null) goto L15;
        this.h = new RectF();
    L15:
        if (this.g != null) goto L17;
        a r7 = new a(this);
        this.g = r7;
        setOutlineProvider(r7);
    L17:
        setClipToOutline(true);
        int r8 = getWidth();
        int r1 = getHeight();
        float r2 = (Math.min(r8, r1) * this.c) / 2.0f;
        this.h.set(0.0f, 0.0f, r8, r1);
        this.f.reset();
        this.f.addRoundRect(this.h, r2, r2, Path.Direction.CW);
        goto L19
    L5:
        r0 = false;
        goto L6
    }

    public void setSaturation(float r2) {
        ImageFilterView.c r0 = this.a;
        r0.e = r2;
        r0.c(this);
    }

    public void setWarmth(float r2) {
        ImageFilterView.c r0 = this.a;
        r0.g = r2;
        r0.c(this);
    }
}
