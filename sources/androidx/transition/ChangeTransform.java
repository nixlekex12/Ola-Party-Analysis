package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ChangeTransform extends Transition {
    private static final String[] d = null;
    private static final Property<e, float[]> f = null;
    private static final Property<e, PointF> g = null;
    private static final boolean h = false;
    boolean a;
    private boolean b;
    private Matrix c;

    static class a extends Property<e, float[]> {
        a(Class r1, String r2) {
            super(r1, r2);
        }

        public float[] a(e r1) {
            return null;
        }

        public void b(e r1, float[] r2) {
            r1.d(r2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ float[] get(e r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(e r1, float[] r2) {
            b(r1, r2);
        }
    }

    static class b extends Property<e, PointF> {
        b(Class r1, String r2) {
            super(r1, r2);
        }

        public PointF a(e r1) {
            return null;
        }

        public void b(e r1, PointF r2) {
            r1.c(r2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(e r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(e r1, PointF r2) {
            b(r1, r2);
        }
    }

    class c extends AnimatorListenerAdapter {
        private boolean a;
        private Matrix b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Matrix d;
        final /* synthetic */ View f;
        final /* synthetic */ f g;
        final /* synthetic */ e h;
        final /* synthetic */ ChangeTransform i;

        c(ChangeTransform r1, boolean r2, Matrix r3, View r4, f r5, e r6) {
            this.i = r1;
            this.c = r2;
            this.d = r3;
            this.f = r4;
            this.g = r5;
            this.h = r6;
            this.b = new Matrix();
        }

        private void a(Matrix r3) {
            this.b.set(r3);
            this.f.setTag(R.id.transition_transform, this.b);
            this.g.a(this.f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            if (this.a == false) goto L5;
        L10:
            l0.f(this.f, null);
            this.g.a(this.f);
            return;
        L5:
            if (this.c == true) goto L7;
        L9:
            this.f.setTag(R.id.transition_transform, null);
            this.f.setTag(R.id.parent_matrix, null);
            goto L10
        L7:
            if (this.i.a == false) goto L9;
            a(this.d);
            goto L10
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator r1) {
            a(this.h.a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator r1) {
            ChangeTransform.f(this.f);
        }
    }

    private static class d extends w {
        private View a;
        private h b;

        d(View r1, h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r3) {
            r3.removeListener(this);
            l.b(this.a);
            this.a.setTag(R.id.transition_transform, null);
            this.a.setTag(R.id.parent_matrix, null);
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionPause(@NonNull Transition r2) {
            this.b.setVisibility(4);
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionResume(@NonNull Transition r2) {
            this.b.setVisibility(0);
        }
    }

    private static class e {
        private final Matrix a;
        private final View b;
        private final float[] c;
        private float d;
        private float e;

        e(View r2, float[] r3) {
            this.a = new Matrix();
            this.b = r2;
            float[] r4 = (float[]) r3.clone();
            this.c = r4;
            this.d = r4[2];
            this.e = r4[5];
            b();
        }

        private void b() {
            float[] r0 = this.c;
            r0[2] = this.d;
            r0[5] = this.e;
            this.a.setValues(r0);
            l0.f(this.b, this.a);
        }

        Matrix a() {
            return this.a;
        }

        void c(PointF r2) {
            this.d = r2.x;
            this.e = r2.y;
            b();
        }

        void d(float[] r4) {
            System.arraycopy(r4, 0, this.c, 0, r4.length);
            b();
        }
    }

    private static class f {
        final float a;
        final float b;
        final float c;
        final float d;
        final float e;
        final float f;
        final float g;
        final float h;

        f(View r2) {
            this.a = r2.getTranslationX();
            this.b = r2.getTranslationY();
            this.c = ViewCompat.T(r2);
            this.d = r2.getScaleX();
            this.e = r2.getScaleY();
            this.f = r2.getRotationX();
            this.g = r2.getRotationY();
            this.h = r2.getRotation();
        }

        public void a(View r10) {
            ChangeTransform.h(r10, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof f) == true) goto L5;
            return false;
        L5:
            f r5 = (f) r4;
            if (r5.a == this.a) goto L8;
            return false;
        L8:
            if (r5.b == this.b) goto L10;
            return false;
        L10:
            if (r5.c == this.c) goto L12;
            return false;
        L12:
            if (r5.d == this.d) goto L14;
            return false;
        L14:
            if (r5.e == this.e) goto L16;
            return false;
        L16:
            if (r5.f == this.f) goto L18;
            return false;
        L18:
            if (r5.g == this.g) goto L20;
            return false;
        L20:
            if (r5.h != this.h) goto L30;
            return true;
        L30:
            return false;
        }

        public int hashCode() {
            float r0 = this.a;
            int r1 = 0;
            if (r0 == 0.0f) goto L5;
            int r2 = Float.floatToIntBits(r0);
        L6:
            int r3 = r2 * 31;
            float r4 = this.b;
            if (r4 == 0.0f) goto L9;
            int r5 = Float.floatToIntBits(r4);
        L10:
            int r6 = (r3 + r5) * 31;
            float r7 = this.c;
            if (r7 == 0.0f) goto L13;
            int r8 = Float.floatToIntBits(r7);
        L14:
            int r9 = (r6 + r8) * 31;
            float r10 = this.d;
            if (r10 == 0.0f) goto L17;
            int r11 = Float.floatToIntBits(r10);
        L18:
            int r12 = (r9 + r11) * 31;
            float r13 = this.e;
            if (r13 == 0.0f) goto L21;
            int r14 = Float.floatToIntBits(r13);
        L22:
            int r15 = (r12 + r14) * 31;
            float r16 = this.f;
            if (r16 == 0.0f) goto L25;
            int r17 = Float.floatToIntBits(r16);
        L26:
            int r18 = (r15 + r17) * 31;
            float r19 = this.g;
            if (r19 == 0.0f) goto L29;
            int r20 = Float.floatToIntBits(r19);
        L30:
            int r21 = (r18 + r20) * 31;
            float r22 = this.h;
            if (r22 == 0.0f) goto L34;
            r1 = Float.floatToIntBits(r22);
        L34:
            return r21 + r1;
        L29:
            r20 = 0;
            goto L30
        L25:
            r17 = 0;
            goto L26
        L21:
            r14 = 0;
            goto L22
        L17:
            r11 = 0;
            goto L18
        L13:
            r8 = 0;
            goto L14
        L9:
            r5 = 0;
            goto L10
        L5:
            r2 = 0;
            goto L6
        }
    }

    static {
        d = new String[]{"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
        f = new a(float[].class, "nonTranslations");
        g = new b(PointF.class, "translations");
        h = true;
    }

    public ChangeTransform() {
        this.a = true;
        this.b = true;
        this.c = new Matrix();
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeTransform(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.a = true;
        this.b = true;
        this.c = new Matrix();
        TypedArray r6 = r4.obtainStyledAttributes(r5, v.g);
        XmlPullParser r7 = (XmlPullParser) r5;
        this.a = androidx.core.content.res.m.a(r6, r7, "reparentWithOverlay", 1, true);
        this.b = androidx.core.content.res.m.a(r6, r7, "reparent", 0, true);
        r6.recycle();
    }

    private void b(ViewGroup r4, b0 r5, b0 r6) {
        View r0 = r6.b;
        Matrix r2 = new Matrix((Matrix) r6.a.get("android:changeTransform:parentMatrix"));
        l0.k(r4, r2);
        h r7 = l.a(r0, r4, r2);
        if (r7 != null) goto L5;
        return;
    L5:
        r7.a((ViewGroup) r5.a.get("android:changeTransform:parent"), r5.b);
        Transition r1 = this;
    L6:
        TransitionSet r3 = r1.mParent;
        if (r3 == null) goto L9;
        r1 = r3;
        goto L6
    L9:
        r1.addListener(new d(r0, r7));
        if (h == false) goto L17;
        View r8 = r5.b;
        if (r8 == r6.b) goto L14;
        l0.h(r8, 0.0f);
    L14:
        l0.h(r0, 1.0f);
        return;
    }

    private ObjectAnimator c(b0 r13, b0 r14, boolean r15) {
        Matrix r16 = (Matrix) r13.a.get("android:changeTransform:matrix");
        Matrix r0 = (Matrix) r14.a.get("android:changeTransform:matrix");
        if (r16 != null) goto L5;
        r16 = o.a;
    L5:
        if (r0 != null) goto L7;
        r0 = o.a;
    L7:
        Matrix r4 = r0;
        if (r16.equals(r4) == false) goto L11;
        return null;
    L11:
        f r6 = (f) r14.a.get("android:changeTransform:transforms");
        View r5 = r14.b;
        f(r5);
        float[] r1 = new float[9];
        r16.getValues(r1);
        float[] r17 = new float[9];
        r4.getValues(r17);
        e r7 = new e(r5, r1);
        ObjectAnimator r18 = ObjectAnimator.ofPropertyValuesHolder(r7, new PropertyValuesHolder[]{PropertyValuesHolder.ofObject(f, new androidx.transition.f(new float[9]), new float[][]{r1, r17}), q.a(g, getPathMotion().getPath(r1[2], r1[5], r17[2], r17[5]))});
        c r19 = new c(this, r15, r4, r5, r6, r7);
        r18.addListener(r19);
        androidx.transition.a.a(r18, r19);
        return r18;
    }

    private void captureValues(b0 r5) {
        View r0 = r5.b;
        if (r0.getVisibility() != 8) goto L5;
        return;
    L5:
        r5.a.put("android:changeTransform:parent", r0.getParent());
        r5.a.put("android:changeTransform:transforms", new f(r0));
        Matrix r1 = r0.getMatrix();
        if (r1 != null) goto L8;
    L11:
        Matrix r2 = null;
    L12:
        r5.a.put("android:changeTransform:matrix", r2);
        if (this.b == false) goto L16;
        Matrix r3 = new Matrix();
        ViewGroup r4 = (ViewGroup) r0.getParent();
        l0.j(r4, r3);
        r3.preTranslate(-r4.getScrollX(), -r4.getScrollY());
        r5.a.put("android:changeTransform:parentMatrix", r3);
        r5.a.put("android:changeTransform:intermediateMatrix", r0.getTag(R.id.transition_transform));
        r5.a.put("android:changeTransform:intermediateParentMatrix", r0.getTag(R.id.parent_matrix));
        return;
    L16:
        return;
    L8:
        if (r1.isIdentity() == true) goto L11;
        r2 = new Matrix(r1);
        goto L12
    }

    private boolean e(ViewGroup r4, ViewGroup r5) {
        boolean r1 = true;
        if (isValidTarget(r4) == true) goto L5;
    L12:
        if (r4 == r5) goto L16;
    L14:
        r1 = false;
    L16:
        return r1;
    L5:
        if (isValidTarget(r5) == false) goto L12;
        b0 r6 = getMatchedTransitionValues(r4, true);
        if (r6 != null) goto L10;
        return false;
    L10:
        if (r5 != r6.b) goto L14;
        goto L14
    }

    static void f(View r9) {
        h(r9, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    private void g(b0 r5, b0 r6) {
        Matrix r0 = (Matrix) r6.a.get("android:changeTransform:parentMatrix");
        r6.b.setTag(R.id.parent_matrix, r0);
        Matrix r7 = this.c;
        r7.reset();
        r0.invert(r7);
        Matrix r1 = (Matrix) r5.a.get("android:changeTransform:matrix");
        if (r1 != null) goto L5;
        r1 = new Matrix();
        r5.a.put("android:changeTransform:matrix", r1);
    L5:
        r1.postConcat((Matrix) r5.a.get("android:changeTransform:parentMatrix"));
        r1.postConcat(r7);
    }

    static void h(View r0, float r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8) {
        r0.setTranslationX(r1);
        r0.setTranslationY(r2);
        ViewCompat.c1(r0, r3);
        r0.setScaleX(r4);
        r0.setScaleY(r5);
        r0.setRotationX(r6);
        r0.setRotationY(r7);
        r0.setRotation(r8);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(@NonNull b0 r1) {
        captureValues(r1);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(@NonNull b0 r2) {
        captureValues(r2);
        if (h == true) goto L6;
        ((ViewGroup) r2.b.getParent()).startViewTransition(r2.b);
        return;
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(@NonNull ViewGroup r6, b0 r7, b0 r8) {
        if (r7 == null) goto L33;
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r7.a.containsKey("android:changeTransform:parent") == true) goto L7;
        return null;
    L7:
        if (r8.a.containsKey("android:changeTransform:parent") == false) goto L37;
        ViewGroup r0 = (ViewGroup) r7.a.get("android:changeTransform:parent");
        ViewGroup r1 = (ViewGroup) r8.a.get("android:changeTransform:parent");
        if (this.b == true) goto L12;
    L14:
        boolean r2 = false;
    L15:
        Matrix r3 = (Matrix) r7.a.get("android:changeTransform:intermediateMatrix");
        if (r3 == null) goto L18;
        r7.a.put("android:changeTransform:matrix", r3);
    L18:
        Matrix r4 = (Matrix) r7.a.get("android:changeTransform:intermediateParentMatrix");
        if (r4 == null) goto L21;
        r7.a.put("android:changeTransform:parentMatrix", r4);
    L21:
        if (r2 == false) goto L23;
        g(r7, r8);
    L23:
        ObjectAnimator r5 = c(r7, r8, r2);
        if (r2 == false) goto L30;
        if (r5 == null) goto L30;
        if (this.a == false) goto L30;
        b(r6, r7, r8);
    L32:
        return r5;
    L30:
        if (h == true) goto L32;
        r0.endViewTransition(r7.b);
        goto L32
    L12:
        if (e(r0, r1) == true) goto L14;
        r2 = true;
        goto L15
    L37:
        return null;
    L33:
        return null;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return d;
    }
}
