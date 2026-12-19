package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class Slide extends Visibility {
    private static final TimeInterpolator c = null;
    private static final TimeInterpolator d = null;
    private static final g f = null;
    private static final g g = null;
    private static final g h = null;
    private static final g i = null;
    private static final g j = null;
    private static final g k = null;
    private g a;
    private int b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GravityFlag {
    }

    static class a extends h {
        a() {
            super(null);
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup r1, View r2) {
            return r2.getTranslationX() - r1.getWidth();
        }
    }

    static class b extends h {
        b() {
            super(null);
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup r3, View r4) {
            boolean r1 = true;
            if (ViewCompat.G(r3) == 1) goto L6;
            r1 = false;
        L6:
            float r5 = r4.getTranslationX();
            float r6 = r3.getWidth();
            if (r1 == false) goto L10;
            return r5 + r6;
        L10:
            return r5 - r6;
        }
    }

    static class c extends i {
        c() {
            super(null);
        }

        @Override // androidx.transition.Slide.g
        public float a(ViewGroup r1, View r2) {
            return r2.getTranslationY() - r1.getHeight();
        }
    }

    static class d extends h {
        d() {
            super(null);
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup r1, View r2) {
            return r2.getTranslationX() + r1.getWidth();
        }
    }

    static class e extends h {
        e() {
            super(null);
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup r3, View r4) {
            boolean r1 = true;
            if (ViewCompat.G(r3) == 1) goto L6;
            r1 = false;
        L6:
            float r5 = r4.getTranslationX();
            float r6 = r3.getWidth();
            if (r1 == false) goto L10;
            return r5 - r6;
        L10:
            return r5 + r6;
        }
    }

    static class f extends i {
        f() {
            super(null);
        }

        @Override // androidx.transition.Slide.g
        public float a(ViewGroup r1, View r2) {
            return r2.getTranslationY() + r1.getHeight();
        }
    }

    private interface g {
        float a(ViewGroup r1, View r2);

        float b(ViewGroup r1, View r2);
    }

    private static abstract class h implements g {
        private h() {
        }

        /* synthetic */ h(a r1) {
            this();
        }

        @Override // androidx.transition.Slide.g
        public float a(ViewGroup r1, View r2) {
            return r2.getTranslationY();
        }
    }

    private static abstract class i implements g {
        private i() {
        }

        /* synthetic */ i(a r1) {
            this();
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup r1, View r2) {
            return r2.getTranslationX();
        }
    }

    static {
        c = new DecelerateInterpolator();
        d = new AccelerateInterpolator();
        f = new a();
        g = new b();
        h = new c();
        i = new d();
        j = new e();
        k = new f();
    }

    public Slide() {
        this.a = k;
        this.b = 80;
        b(80);
    }

    @SuppressLint({"RestrictedApi"})
    public Slide(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.a = k;
        this.b = 80;
        TypedArray r6 = r4.obtainStyledAttributes(r5, v.h);
        int r7 = androidx.core.content.res.m.g(r6, (XmlPullParser) r5, "slideEdge", 0, 80);
        r6.recycle();
        b(r7);
    }

    private void captureValues(b0 r3) {
        int[] r1 = new int[2];
        r3.b.getLocationOnScreen(r1);
        r3.a.put("android:slide:screenPosition", r1);
    }

    public void b(int r2) {
        if (r2 != 3) goto L5;
        g r0 = f;
    L22:
        this.a = r0;
        this.b = r2;
        u r1 = new u();
        r1.j(r2);
        setPropagation(r1);
        return;
    L5:
        if (r2 != 5) goto L7;
        r0 = i;
        goto L22
    L7:
        if (r2 != 48) goto L9;
        r0 = h;
        goto L22
    L9:
        if (r2 != 80) goto L11;
        r0 = k;
        goto L22
    L11:
        if (r2 != 8388611) goto L13;
        r0 = g;
        goto L22
    L13:
        if (r2 != 8388613) goto L16;
        r0 = j;
        goto L22
    L16:
        throw new IllegalArgumentException("Invalid slide direction");
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(@NonNull b0 r1) {
        super.captureEndValues(r1);
        captureValues(r1);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(@NonNull b0 r1) {
        super.captureStartValues(r1);
        captureValues(r1);
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup r11, View r12, b0 r13, b0 r14) {
        if (r14 != null) goto L5;
        return null;
    L5:
        int[] r15 = (int[]) r14.a.get("android:slide:screenPosition");
        float r6 = r12.getTranslationX();
        float r7 = r12.getTranslationY();
        float r4 = this.a.b(r11, r12);
        float r5 = this.a.a(r11, r12);
        return d0.a(r12, r14, r15[0], r15[1], r4, r5, r6, r7, c, this);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup r11, View r12, b0 r13, b0 r14) {
        if (r13 != null) goto L5;
        return null;
    L5:
        int[] r15 = (int[]) r13.a.get("android:slide:screenPosition");
        float r4 = r12.getTranslationX();
        float r5 = r12.getTranslationY();
        float r6 = this.a.b(r11, r12);
        float r7 = this.a.a(r11, r12);
        return d0.a(r12, r13, r15[0], r15[1], r4, r5, r6, r7, d, this);
    }
}
