package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes12.dex */
public class GifTextureView extends TextureView {
    private static final ImageView.ScaleType[] h = null;
    private ImageView.ScaleType a;
    private final Matrix b;
    private i c;
    private c d;
    private float f;
    private h.b g;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImageView.ScaleType.values().length];
            a = r0;
            r0[ImageView.ScaleType.CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            a[ImageView.ScaleType.FIT_END.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            a[ImageView.ScaleType.FIT_START.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            a[ImageView.ScaleType.MATRIX.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    public interface b {
        void a(Canvas r1);
    }

    private static class c extends Thread implements TextureView.SurfaceTextureListener {
        final pl.droidsonroids.gif.b a;
        private GifInfoHandle b;
        private IOException c;
        long[] d;
        private final WeakReference<GifTextureView> f;

        class a implements Runnable {
            final /* synthetic */ GifTextureView a;
            final /* synthetic */ c b;

            a(c r1, GifTextureView r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GifTextureView.d(this.a, c.a(this.b));
            }
        }

        c(GifTextureView r3) {
            super(com.yy.base.taskexecutor.hook.f.f("GifRenderThread", "\u200bpl.droidsonroids.gif.GifTextureView$RenderThread"));
            this.a = new pl.droidsonroids.gif.b();
            this.b = new GifInfoHandle();
            this.f = new WeakReference(r3);
        }

        static /* synthetic */ GifInfoHandle a(c r0) {
            return r0.b;
        }

        static /* synthetic */ IOException b(c r0) {
            return r0.c;
        }

        void c(@NonNull GifTextureView r2, @Nullable b r3) {
            this.a.b();
            if (r3 == null) goto L5;
            l r0 = new l(r3);
        L6:
            GifTextureView.c(r2, r0);
            this.b.s();
            interrupt();
            return;
        L5:
            r0 = null;
            goto L6
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture r1, int r2, int r3) {
            GifTextureView r4 = this.f.get();
            if (r4 == null) goto L5;
            GifTextureView.d(r4, this.b);
        L5:
            this.a.c();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture r1) {
            this.a.b();
            this.b.s();
            interrupt();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture r1) {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            GifTextureView r0 = this.f.get();     // Catch: IOException -> L34
            if (r0 != null) goto L5;
            return;
        L5:
            GifInfoHandle r1 = GifTextureView.a(r0).c();     // Catch: IOException -> L34
            this.b = r1;     // Catch: IOException -> L34
            r1.C(1, r0.isOpaque());     // Catch: IOException -> L34
            if (GifTextureView.b(r0).b < 0) goto L8;
            this.b.B(GifTextureView.b(r0).b);     // Catch: IOException -> L34
        L8:
            GifTextureView r2 = this.f.get();
            if (r2 != null) goto L12;
            this.b.t();
            return;
        L12:
            GifTextureView.c(r2, this);
            boolean r3 = r2.isAvailable();
            this.a.d(r3);
            if (r3 == false) goto L15;
            r2.post(new a(this, r2));
        L15:
            this.b.D(GifTextureView.e(r2));
        L17:
            if (isInterrupted() == true) goto L32;
            this.a.a();     // Catch: InterruptedException -> L31
            GifTextureView r4 = this.f.get();
            if (r4 == null) goto L32;
            SurfaceTexture r5 = r4.getSurfaceTexture();
            if (r5 == null) goto L17;
            Surface r6 = new Surface(r5);
            this.b.a(r6, this.d);     // Catch: Throwable -> L28
            r6.release();
        L28:
            th = move-exception;
            r6.release();
            throw th;
        L31:
            Thread.currentThread().interrupt();
        L32:
            this.b.t();
            this.b = new GifInfoHandle();
            return;
        L34:
            e = move-exception;
            this.c = e;
        }
    }

    static {
        h = new ImageView.ScaleType[]{ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    }

    public GifTextureView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = ImageView.ScaleType.FIT_CENTER;
        this.b = new Matrix();
        this.f = 1.0f;
        h(r2, 0, 0);
    }

    public GifTextureView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = ImageView.ScaleType.FIT_CENTER;
        this.b = new Matrix();
        this.f = 1.0f;
        h(r2, r3, 0);
    }

    static /* synthetic */ i a(GifTextureView r0) {
        return r0.c;
    }

    static /* synthetic */ h.b b(GifTextureView r0) {
        return r0.g;
    }

    static /* synthetic */ void c(GifTextureView r0, TextureView.SurfaceTextureListener r1) {
        r0.setSuperSurfaceTextureListener(r1);
    }

    static /* synthetic */ void d(GifTextureView r0, GifInfoHandle r1) {
        r0.j(r1);
    }

    static /* synthetic */ float e(GifTextureView r0) {
        return r0.f;
    }

    private void f() {
        SurfaceTexture r0 = getSurfaceTexture();
        if (r0 == null) goto L10;
        Surface r1 = new Surface(r0);
        r1.unlockCanvasAndPost(r1.lockCanvas(null));     // Catch: Throwable -> L7
        r1.release();
        return;
    L7:
        th = move-exception;
        r1.release();
        throw th;
    }

    private static i g(TypedArray r3) {
        TypedValue r0 = new TypedValue();
        if (r3.getValue(0, r0) == true) goto L7;
        return null;
    L7:
        if (r0.resourceId == 0) goto L18;
        String r1 = r3.getResources().getResourceTypeName(r0.resourceId);
        if (h.a.contains(r1) == false) goto L13;
        return new i.d(r3.getResources(), r0.resourceId);
    L13:
        if ("string".equals(r1) == true) goto L18;
        throw new IllegalArgumentException("Expected string, drawable, mipmap or raw resource type. '" + r1 + "' is not supported");
    L18:
        return new i.b(r3.getResources().getAssets(), r0.string.toString());
    }

    private void h(AttributeSet r5, int r6, int r7) {
        if (r5 == null) goto L10;
        int r1 = r5.getAttributeIntValue("http://schemas.android.com/apk/res/android", "scaleType", -1);
        if (r1 < 0) goto L9;
        ImageView.ScaleType[] r2 = h;
        if (r1 >= r2.length) goto L9;
        this.a = r2[r1];
    L9:
        TypedArray r3 = getContext().obtainStyledAttributes(r5, new int[]{R.attr.gifSource, R.attr.isOpaque}, r6, r7);
        this.c = g(r3);
        super.setOpaque(r3.getBoolean(1, false));
        r3.recycle();
        this.g = new h.b(this, r5, r6, r7);
    L12:
        if (isInEditMode() == true) goto L17;
        c r8 = new c(this);
        this.d = r8;
        if (this.c == null) goto L18;
        com.yy.base.taskexecutor.hook.f.h(r8, "\u200bpl.droidsonroids.gif.GifTextureView").start();
        return;
    L18:
        return;
    L17:
        return;
    L10:
        super.setOpaque(false);
        this.g = new h.b();
        goto L12
    }

    private void j(GifInfoHandle r11) {
        Matrix r0 = new Matrix();
        float r1 = getWidth();
        float r2 = getHeight();
        float r3 = r11.n() / r1;
        float r4 = r11.g() / r2;
        RectF r5 = new RectF(0.0f, 0.0f, r11.n(), r11.g());
        RectF r6 = new RectF(0.0f, 0.0f, r1, r2);
        float r8 = 1.0f;
        switch(a.a[this.a.ordinal()]) {
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L13;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L21;
        };
    L5:
        r0.set(this.b);
    L11:
        r0.preScale(r3, r4);
        goto L21
    L6:
        return;
    L7:
        Matrix.ScaleToFit r12 = Matrix.ScaleToFit.START;
    L10:
        r0.setRectToRect(r5, r6, r12);
        goto L11
    L8:
        r12 = Matrix.ScaleToFit.END;
        goto L10
    L9:
        r12 = Matrix.ScaleToFit.CENTER;
        goto L10
    L18:
        r8 = 1.0f / Math.min(r3, r4);
    L19:
        r0.setScale(r3 * r8, r8 * r4, r1 / 2.0f, r2 / 2.0f);
        goto L21
    L20:
        r0.setScale(r3, r4, r1 / 2.0f, r2 / 2.0f);
    L21:
        super.setTransform(r0);
        return;
    L13:
        if (r11.n() <= r1) goto L15;
    L17:
        r8 = Math.min(1.0f / r3, 1.0f / r4);
        goto L19
    L15:
        if (r11.g() > r2) goto L17;
        goto L17
    }

    private void setSuperSurfaceTextureListener(TextureView.SurfaceTextureListener r1) {
        super.setSurfaceTextureListener(r1);
    }

    @Nullable
    public IOException getIOException() {
        if (c.b(this.d) == null) goto L7;
        return c.b(this.d);
    L7:
        return GifIOException.fromCode(c.a(this.d).j());
    }

    public ImageView.ScaleType getScaleType() {
        return this.a;
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return null;
    }

    @Override // android.view.TextureView
    public Matrix getTransform(Matrix r2) {
        if (r2 != null) goto L4;
        r2 = new Matrix();
    L4:
        r2.set(this.b);
        return r2;
    }

    public synchronized void i(@Nullable i r2, @Nullable b r3) {
        monitor-enter(this);
        this.d.c(this, r3);     // Catch: Throwable -> L14
        this.d.join();     // Catch: InterruptedException -> L6 Throwable -> L14
    L8:
        this.c = r2;     // Catch: Throwable -> L14
        c r4 = new c(this);     // Catch: Throwable -> L14
        this.d = r4;     // Catch: Throwable -> L14
        if (r2 == null) goto L11;
        com.yy.base.taskexecutor.hook.f.h(r4, "\u200bpl.droidsonroids.gif.GifTextureView").start();     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L11:
        f();     // Catch: Throwable -> L14
        goto L12
    L6:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.d.c(this, null);
        super.onDetachedFromWindow();
        SurfaceTexture r0 = getSurfaceTexture();
        if (r0 == null) goto L6;
        r0.release();
        return;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof GifViewSavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        GifViewSavedState r4 = (GifViewSavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        c r0 = this.d;
        r0.d = r4.mStates[0];
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c r0 = this.d;
        r0.d = c.a(r0).m();
        Parcelable r1 = super.onSaveInstanceState();
        if (this.g.a == false) goto L5;
        long[] r2 = this.d.d;
    L7:
        return new GifViewSavedState(r1, r2);
    L5:
        r2 = null;
        goto L7
    }

    public void setFreezesAnimation(boolean r2) {
        this.g.a = r2;
    }

    public void setImageMatrix(Matrix r1) {
        setTransform(r1);
    }

    public synchronized void setInputSource(@Nullable i r2) {
        monitor-enter(this);
        i(r2, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.view.TextureView
    public void setOpaque(boolean r2) {
        if (r2 == isOpaque()) goto L6;
        super.setOpaque(r2);
        setInputSource(this.c);
        return;
    }

    public void setScaleType(@NonNull ImageView.ScaleType r1) {
        this.a = r1;
        j(c.a(this.d));
    }

    public void setSpeed(@FloatRange float r2) {
        this.f = r2;
        c.a(this.d).D(r2);
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture r2) {
        throw new UnsupportedOperationException("Changing SurfaceTexture is not supported");
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener r2) {
        throw new UnsupportedOperationException("Changing SurfaceTextureListener is not supported");
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix r2) {
        this.b.set(r2);
        j(c.a(this.d));
    }
}
