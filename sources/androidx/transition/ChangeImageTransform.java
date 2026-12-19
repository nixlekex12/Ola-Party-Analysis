package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ChangeImageTransform extends Transition {
    private static final String[] a = null;
    private static final TypeEvaluator<Matrix> b = null;
    private static final Property<ImageView, Matrix> c = null;

    static class a implements TypeEvaluator<Matrix> {
        a() {
        }

        public Matrix a(float r1, Matrix r2, Matrix r3) {
            return null;
        }

        @Override // android.animation.TypeEvaluator
        public /* bridge */ /* synthetic */ Matrix evaluate(float r1, Matrix r2, Matrix r3) {
            return a(r1, r2, r3);
        }
    }

    static class b extends Property<ImageView, Matrix> {
        b(Class r1, String r2) {
            super(r1, r2);
        }

        public Matrix a(ImageView r1) {
            return null;
        }

        public void b(ImageView r1, Matrix r2) {
            n.a(r1, r2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Matrix get(ImageView r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(ImageView r1, Matrix r2) {
            b(r1, r2);
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImageView.ScaleType.values().length];
            a = r0;
            r0[ImageView.ScaleType.FIT_XY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
        a = new String[]{"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};
        b = new a();
        c = new b(Matrix.class, "animatedTransform");
    }

    public ChangeImageTransform() {
    }

    public ChangeImageTransform(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    private static Matrix b(ImageView r5) {
        Drawable r0 = r5.getDrawable();
        int r1 = r0.getIntrinsicWidth();
        float r2 = r5.getWidth();
        float r3 = r1;
        int r4 = r0.getIntrinsicHeight();
        float r6 = r5.getHeight();
        float r7 = r4;
        float r8 = Math.max(r2 / r3, r6 / r7);
        int r9 = Math.round((r2 - (r3 * r8)) / 2.0f);
        int r10 = Math.round((r6 - (r7 * r8)) / 2.0f);
        Matrix r11 = new Matrix();
        r11.postScale(r8, r8);
        r11.postTranslate(r9, r10);
        return r11;
    }

    @NonNull
    private static Matrix c(@NonNull ImageView r2) {
        Drawable r0 = r2.getDrawable();
        if (r0.getIntrinsicWidth() <= 0) goto L16;
        if (r0.getIntrinsicHeight() <= 0) goto L16;
        int r1 = c.a[r2.getScaleType().ordinal()];
        if (r1 == 1) goto L14;
        if (r1 != 2) goto L16;
        return b(r2);
    L14:
        return g(r2);
    L16:
        return new Matrix(r2.getImageMatrix());
    }

    private void captureValues(b0 r7) {
        View r0 = r7.b;
        if ((r0 instanceof ImageView) == true) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L13;
        ImageView r1 = (ImageView) r0;
        if (r1.getDrawable() != null) goto L10;
        return;
    L10:
        Map<String, Object> r8 = r7.a;
        r8.put("android:changeImageTransform:bounds", new Rect(r0.getLeft(), r0.getTop(), r0.getRight(), r0.getBottom()));
        r8.put("android:changeImageTransform:matrix", c(r1));
        return;
    }

    private ObjectAnimator e(ImageView r5, Matrix r6, Matrix r7) {
        return ObjectAnimator.ofObject(r5, c, new a0.a(), new Matrix[]{r6, r7});
    }

    @NonNull
    private ObjectAnimator f(@NonNull ImageView r6) {
        Property<ImageView, Matrix> r0 = c;
        TypeEvaluator<Matrix> r1 = b;
        Matrix r3 = o.a;
        return ObjectAnimator.ofObject(r6, r0, r1, new Matrix[]{r3, r3});
    }

    private static Matrix g(ImageView r4) {
        Drawable r0 = r4.getDrawable();
        Matrix r1 = new Matrix();
        r1.postScale(r4.getWidth() / r0.getIntrinsicWidth(), r4.getHeight() / r0.getIntrinsicHeight());
        return r1;
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(@NonNull b0 r1) {
        captureValues(r1);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(@NonNull b0 r1) {
        captureValues(r1);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(@NonNull ViewGroup r5, b0 r6, b0 r7) {
        if (r6 == null) goto L33;
        if (r7 == null) goto L36;
        Rect r0 = (Rect) r6.a.get("android:changeImageTransform:bounds");
        Rect r1 = (Rect) r7.a.get("android:changeImageTransform:bounds");
        if (r0 == null) goto L34;
        if (r1 == null) goto L37;
        Matrix r8 = (Matrix) r6.a.get("android:changeImageTransform:matrix");
        Matrix r2 = (Matrix) r7.a.get("android:changeImageTransform:matrix");
        if (r8 != null) goto L13;
        if (r2 != null) goto L13;
    L16:
        boolean r3 = true;
    L19:
        if (r0.equals(r1) == false) goto L22;
        if (r3 == false) goto L22;
        return null;
    L22:
        ImageView r9 = (ImageView) r7.b;
        Drawable r10 = r9.getDrawable();
        int r4 = r10.getIntrinsicWidth();
        int r11 = r10.getIntrinsicHeight();
        if (r4 <= 0) goto L32;
        if (r11 <= 0) goto L32;
        if (r8 != null) goto L28;
        r8 = o.a;
    L28:
        if (r2 != null) goto L30;
        r2 = o.a;
    L30:
        c.set(r9, r8);
        return e(r9, r8, r2);
    L32:
        return f(r9);
    L13:
        if (r8 != null) goto L15;
    L17:
        r3 = false;
        goto L19
    L15:
        if (r8.equals(r2) == false) goto L17;
    L37:
        return null;
    L34:
        return null;
    L36:
        return null;
    L33:
        return null;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return a;
    }
}
