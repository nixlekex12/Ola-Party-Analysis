package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
class a0 {
    private static final boolean a = false;
    private static final boolean b = false;
    private static final boolean c = false;

    static class a implements TypeEvaluator<Matrix> {
        final float[] a;
        final float[] b;
        final Matrix c;

        a() {
            this.a = new float[9];
            this.b = new float[9];
            this.c = new Matrix();
        }

        public Matrix a(float r3, Matrix r4, Matrix r5) {
            r4.getValues(this.a);
            r5.getValues(this.b);
            int r6 = 0;
        L4:
            if (r6 >= 9) goto L6;
            float[] r7 = this.b;
            float r0 = r7[r6];
            float r1 = this.a[r6];
            r7[r6] = r1 + ((r0 - r1) * r3);
            r6 = r6 + 1;
            goto L4
        L6:
            this.c.setValues(this.b);
            return this.c;
        }

        @Override // android.animation.TypeEvaluator
        public /* bridge */ /* synthetic */ Matrix evaluate(float r1, Matrix r2, Matrix r3) {
            return a(r1, r2, r3);
        }
    }

    static {
        int r0 = Build.VERSION.SDK_INT;
        boolean r1 = true;
        a = true;
        b = true;
        if (r0 >= 28) goto L6;
        r1 = false;
    L6:
        c = r1;
    }

    static View a(ViewGroup r7, View r8, View r9) {
        Matrix r0 = new Matrix();
        r0.setTranslate(-r9.getScrollX(), -r9.getScrollY());
        l0.j(r8, r0);
        l0.k(r7, r0);
        RectF r10 = new RectF(0.0f, 0.0f, r8.getWidth(), r8.getHeight());
        r0.mapRect(r10);
        int r1 = Math.round(r10.left);
        int r2 = Math.round(r10.top);
        int r3 = Math.round(r10.right);
        int r4 = Math.round(r10.bottom);
        ImageView r5 = new ImageView(r8.getContext());
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap r11 = b(r8, r0, r10, r7);
        if (r11 == null) goto L5;
        r5.setImageBitmap(r11);
    L5:
        r5.measure(View.MeasureSpec.makeMeasureSpec(r3 - r1, 1073741824), View.MeasureSpec.makeMeasureSpec(r4 - r2, 1073741824));
        r5.layout(r1, r2, r3, r4);
        return r5;
    }

    private static Bitmap b(View r9, Matrix r10, RectF r11, ViewGroup r12) {
        if (a == false) goto L8;
        boolean r0 = !r9.isAttachedToWindow();
        if (r12 == null) goto L9;
        boolean r2 = r12.isAttachedToWindow();
    L10:
        boolean r3 = b;
        Bitmap r4 = null;
        if (r3 == false) goto L16;
        if (r0 == false) goto L16;
        if (r2 == true) goto L15;
        return null;
    L15:
        ViewGroup r1 = (ViewGroup) r9.getParent();
        int r5 = r1.indexOfChild(r9);
        r12.getOverlay().add(r9);
    L17:
        int r6 = Math.round(r11.width());
        int r7 = Math.round(r11.height());
        if (r6 <= 0) goto L24;
        if (r7 <= 0) goto L24;
        float r8 = Math.min(1.0f, 1048576.0f / (r6 * r7));
        int r13 = Math.round(r6 * r8);
        int r14 = Math.round(r7 * r8);
        r10.postTranslate(-r11.left, -r11.top);
        r10.postScale(r8, r8);
        if (c == false) goto L23;
        Picture r15 = new Picture();
        Canvas r16 = r15.beginRecording(r13, r14);
        r16.concat(r10);
        r9.draw(r16);
        r15.endRecording();
        r4 = z.a(r15);
        goto L24
    L23:
        r4 = Bitmap.createBitmap(r13, r14, Bitmap.Config.ARGB_8888);
        Canvas r17 = new Canvas(r4);
        r17.concat(r10);
        r9.draw(r17);
    L24:
        if (r3 == false) goto L27;
        if (r0 == false) goto L27;
        r12.getOverlay().remove(r9);
        r1.addView(r9, r5);
    L27:
        return r4;
    L16:
        r1 = null;
        r5 = 0;
    L9:
        r2 = false;
        goto L10
    L8:
        r0 = false;
        goto L9
    }

    static Animator c(Animator r3, Animator r4) {
        if (r3 != null) goto L4;
        return r4;
    L4:
        if (r4 != null) goto L6;
        return r3;
    L6:
        AnimatorSet r0 = new AnimatorSet();
        r0.playTogether(new Animator[]{r3, r4});
        return r0;
    }
}
