package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ChangeBounds extends Transition {
    private static final String[] d = null;
    private static final Property<Drawable, PointF> f = null;
    private static final Property<k, PointF> g = null;
    private static final Property<k, PointF> h = null;
    private static final Property<View, PointF> i = null;
    private static final Property<View, PointF> j = null;
    private static final Property<View, PointF> k = null;
    private static s l;
    private int[] a;
    private boolean b;
    private boolean c;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ BitmapDrawable b;
        final /* synthetic */ View c;
        final /* synthetic */ float d;
        final /* synthetic */ ChangeBounds f;

        a(ChangeBounds r1, ViewGroup r2, BitmapDrawable r3, View r4, float r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            l0.b(this.a).remove(this.b);
            l0.h(this.c, this.d);
        }
    }

    static class b extends Property<Drawable, PointF> {
        private Rect a;

        b(Class r1, String r2) {
            super(r1, r2);
            this.a = new Rect();
        }

        public PointF a(Drawable r3) {
            r3.copyBounds(this.a);
            Rect r0 = this.a;
            return new PointF(r0.left, r0.top);
        }

        public void b(Drawable r3, PointF r4) {
            r3.copyBounds(this.a);
            this.a.offsetTo(Math.round(r4.x), Math.round(r4.y));
            r3.setBounds(this.a);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(Drawable r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(Drawable r1, PointF r2) {
            b(r1, r2);
        }
    }

    static class c extends Property<k, PointF> {
        c(Class r1, String r2) {
            super(r1, r2);
        }

        public PointF a(k r1) {
            return null;
        }

        public void b(k r1, PointF r2) {
            r1.c(r2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(k r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(k r1, PointF r2) {
            b(r1, r2);
        }
    }

    static class d extends Property<k, PointF> {
        d(Class r1, String r2) {
            super(r1, r2);
        }

        public PointF a(k r1) {
            return null;
        }

        public void b(k r1, PointF r2) {
            r1.a(r2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(k r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(k r1, PointF r2) {
            b(r1, r2);
        }
    }

    static class e extends Property<View, PointF> {
        e(Class r1, String r2) {
            super(r1, r2);
        }

        public PointF a(View r1) {
            return null;
        }

        public void b(View r4, PointF r5) {
            l0.g(r4, r4.getLeft(), r4.getTop(), Math.round(r5.x), Math.round(r5.y));
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(View r1, PointF r2) {
            b(r1, r2);
        }
    }

    static class f extends Property<View, PointF> {
        f(Class r1, String r2) {
            super(r1, r2);
        }

        public PointF a(View r1) {
            return null;
        }

        public void b(View r4, PointF r5) {
            l0.g(r4, Math.round(r5.x), Math.round(r5.y), r4.getRight(), r4.getBottom());
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(View r1, PointF r2) {
            b(r1, r2);
        }
    }

    static class g extends Property<View, PointF> {
        g(Class r1, String r2) {
            super(r1, r2);
        }

        public PointF a(View r1) {
            return null;
        }

        public void b(View r4, PointF r5) {
            int r0 = Math.round(r5.x);
            int r6 = Math.round(r5.y);
            l0.g(r4, r0, r6, r4.getWidth() + r0, r4.getHeight() + r6);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View r1) {
            return a(r1);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(View r1, PointF r2) {
            b(r1, r2);
        }
    }

    class h extends AnimatorListenerAdapter {
        final /* synthetic */ k a;
        final /* synthetic */ ChangeBounds b;
        private k mViewBounds;

        h(ChangeBounds r1, k r2) {
            this.b = r1;
            this.a = r2;
            this.mViewBounds = r2;
        }
    }

    class i extends AnimatorListenerAdapter {
        private boolean a;
        final /* synthetic */ View b;
        final /* synthetic */ Rect c;
        final /* synthetic */ int d;
        final /* synthetic */ int f;
        final /* synthetic */ int g;
        final /* synthetic */ int h;
        final /* synthetic */ ChangeBounds i;

        i(ChangeBounds r1, View r2, Rect r3, int r4, int r5, int r6, int r7) {
            this.i = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r5) {
            if (this.a == true) goto L6;
            ViewCompat.F0(this.b, this.c);
            l0.g(this.b, this.d, this.f, this.g, this.h);
            return;
        }
    }

    class j extends w {
        boolean a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ ChangeBounds c;

        j(ChangeBounds r1, ViewGroup r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionCancel(@NonNull Transition r2) {
            i0.d(this.b, false);
            this.a = true;
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r3) {
            if (this.a == true) goto L5;
            i0.d(this.b, false);
        L5:
            r3.removeListener(this);
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionPause(@NonNull Transition r2) {
            i0.d(this.b, false);
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionResume(@NonNull Transition r2) {
            i0.d(this.b, true);
        }
    }

    private static class k {
        private int a;
        private int b;
        private int c;
        private int d;
        private View e;
        private int f;
        private int g;

        k(View r1) {
            this.e = r1;
        }

        private void b() {
            l0.g(this.e, this.a, this.b, this.c, this.d);
            this.f = 0;
            this.g = 0;
        }

        void a(PointF r2) {
            this.c = Math.round(r2.x);
            this.d = Math.round(r2.y);
            int r3 = this.g + 1;
            this.g = r3;
            if (this.f != r3) goto L6;
            b();
            return;
        }

        void c(PointF r2) {
            this.a = Math.round(r2.x);
            this.b = Math.round(r2.y);
            int r3 = this.f + 1;
            this.f = r3;
            if (r3 != this.g) goto L6;
            b();
            return;
        }
    }

    static {
        d = new String[]{"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
        f = new b(PointF.class, "boundsOrigin");
        g = new c(PointF.class, "topLeft");
        h = new d(PointF.class, "bottomRight");
        i = new e(PointF.class, "bottomRight");
        j = new f(PointF.class, "topLeft");
        k = new g(PointF.class, "position");
        l = new s();
    }

    public ChangeBounds() {
        this.a = new int[2];
    }

    @SuppressLint({"RestrictedApi"})
    public ChangeBounds(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.a = new int[2];
        TypedArray r5 = r3.obtainStyledAttributes(r4, v.d);
        boolean r6 = androidx.core.content.res.m.a(r5, (XmlResourceParser) r4, "resizeClip", 0, false);
        r5.recycle();
        c(r6);
    }

    private boolean b(View r4, View r5) {
        if (this.c == false) goto L11;
        b0 r0 = getMatchedTransitionValues(r4, true);
        if (r0 != null) goto L10;
        if (r4 == r5) goto L14;
    L8:
        return false;
    L14:
        return true;
    L10:
        if (r5 != r0.b) goto L8;
        return true;
    L11:
        return true;
    }

    private void captureValues(b0 r8) {
        View r0 = r8.b;
        if (ViewCompat.b0(r0) == false) goto L5;
    L8:
        r8.a.put("android:changeBounds:bounds", new Rect(r0.getLeft(), r0.getTop(), r0.getRight(), r0.getBottom()));
        r8.a.put("android:changeBounds:parent", r8.b.getParent());
        if (this.c == false) goto L12;
        r8.b.getLocationInWindow(this.a);
        r8.a.put("android:changeBounds:windowX", Integer.valueOf(this.a[0]));
        r8.a.put("android:changeBounds:windowY", Integer.valueOf(this.a[1]));
    L12:
        if (this.b == false) goto L16;
        r8.a.put("android:changeBounds:clip", ViewCompat.y(r0));
        return;
    L16:
        return;
    L5:
        if (r0.getWidth() != 0) goto L8;
        if (r0.getHeight() != 0) goto L8;
    }

    public void c(boolean r1) {
        this.b = r1;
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
    @Nullable
    public Animator createAnimator(@NonNull ViewGroup r19, @Nullable b0 r20, @Nullable b0 r21) {
        if (r20 == null) goto L78;
        if (r21 == null) goto L82;
        Map<String, Object> r3 = r20.a;
        Map<String, Object> r4 = r21.a;
        ViewGroup r5 = (ViewGroup) r3.get("android:changeBounds:parent");
        ViewGroup r6 = (ViewGroup) r4.get("android:changeBounds:parent");
        if (r5 == null) goto L76;
        if (r6 == null) goto L81;
        View r9 = r21.b;
        if (b(r5, r6) == false) goto L68;
        Rect r7 = (Rect) r20.a.get("android:changeBounds:bounds");
        Rect r8 = (Rect) r21.a.get("android:changeBounds:bounds");
        int r10 = r7.left;
        int r11 = r8.left;
        int r12 = r7.top;
        int r13 = r8.top;
        int r14 = r7.right;
        int r15 = r8.right;
        int r16 = r7.bottom;
        int r17 = r8.bottom;
        int r18 = r14 - r10;
        int r2 = r16 - r12;
        int r110 = r15 - r11;
        int r22 = r17 - r13;
        Rect r0 = (Rect) r20.a.get("android:changeBounds:clip");
        Rect r23 = (Rect) r21.a.get("android:changeBounds:clip");
        if (r18 == 0) goto L15;
        if (r2 == 0) goto L15;
    L17:
        if (r10 != r11) goto L21;
        if (r12 != r13) goto L21;
        int r1 = 0;
    L22:
        if (r14 != r15) goto L24;
        if (r16 != r17) goto L24;
    L26:
        if (r0 != null) goto L28;
    L29:
        if (r0 != null) goto L32;
        if (r23 == null) goto L32;
    L31:
        r1 = r1 + 1;
    L32:
        if (r1 > 0) goto L34;
        return null;
    L34:
        if (this.b == true) goto L47;
        View r24 = r9;
        l0.g(r24, r10, r12, r14, r16);
        if (r1 != 2) goto L41;
        if (r18 != r110) goto L40;
        if (r2 != r22) goto L40;
        Path r25 = getPathMotion().getPath(r10, r12, r11, r13);
        Property<View, PointF> r26 = k;
    L46:
        Animator r27 = p.a(r24, r26, r25);
    L65:
        if ((r24.getParent() instanceof ViewGroup) == false) goto L67;
        ViewGroup r28 = (ViewGroup) r24.getParent();
        i0.d(r28, true);
        addListener(new j(this, r28));
    L67:
        return r27;
    L40:
        k r29 = new k(r24);
        ObjectAnimator r30 = p.a(r29, g, getPathMotion().getPath(r10, r12, r11, r13));
        ObjectAnimator r31 = p.a(r29, h, getPathMotion().getPath(r14, r16, r15, r17));
        AnimatorSet r32 = new AnimatorSet();
        r32.playTogether(new Animator[]{r30, r31});
        r32.addListener(new h(this, r29));
        r27 = r32;
        goto L65
    L41:
        if (r10 != r11) goto L45;
        if (r12 != r13) goto L45;
        r25 = getPathMotion().getPath(r14, r16, r15, r17);
        r26 = i;
    L45:
        r25 = getPathMotion().getPath(r10, r12, r11, r13);
        r26 = j;
        goto L46
    L47:
        r24 = r9;
        l0.g(r24, r10, r12, Math.max(r18, r110) + r10, Math.max(r2, r22) + r12);
        if (r10 != r11) goto L52;
        if (r12 != r13) goto L52;
        ObjectAnimator r111 = null;
    L53:
        if (r0 != null) goto L55;
        int r33 = 0;
        Rect r34 = new Rect(0, 0, r18, r2);
    L56:
        if (r23 != null) goto L58;
        Rect r35 = new Rect(r33, r33, r110, r22);
    L60:
        if (r34.equals(r35) == true) goto L62;
        ViewCompat.F0(r24, r34);
        s r36 = l;
        Object[] r37 = new Object[2];
        r37[r33] = r34;
        r37[1] = r35;
        ObjectAnimator r112 = ObjectAnimator.ofObject(r24, "clipBounds", r36, r37);
        r112.addListener(new i(this, r24, r23, r11, r13, r15, r17));
        ObjectAnimator r38 = r112;
    L63:
        r27 = a0.c(r111, r38);
        goto L65
    L62:
        r38 = null;
        goto L63
    L58:
        r35 = r23;
        goto L60
    L55:
        r33 = 0;
        r34 = r0;
    L52:
        r111 = p.a(r24, k, getPathMotion().getPath(r10, r12, r11, r13));
        goto L53
    L28:
        if (r0.equals(r23) == false) goto L31;
    L24:
        r1 = r1 + 1;
    L21:
        r1 = 1;
    L15:
        if (r110 == 0) goto L25;
        if (r22 != 0) goto L17;
    L25:
        r1 = 0;
        goto L26
    L68:
        int r39 = ((Integer) r20.a.get("android:changeBounds:windowX")).intValue();
        int r40 = ((Integer) r20.a.get("android:changeBounds:windowY")).intValue();
        int r41 = ((Integer) r21.a.get("android:changeBounds:windowX")).intValue();
        int r42 = ((Integer) r21.a.get("android:changeBounds:windowY")).intValue();
        if (r39 != r41) goto L74;
        if (r40 != r42) goto L74;
        return null;
    L74:
        r19.getLocationInWindow(this.a);
        Bitmap r43 = Bitmap.createBitmap(r9.getWidth(), r9.getHeight(), Bitmap.Config.ARGB_8888);
        r9.draw(new Canvas(r43));
        BitmapDrawable r44 = new BitmapDrawable(r43);
        float r45 = l0.c(r9);
        l0.h(r9, 0.0f);
        l0.b(r19).add(r44);
        PathMotion r46 = getPathMotion();
        int[] r113 = this.a;
        int r114 = r113[0];
        int r115 = r113[1];
        ObjectAnimator r116 = ObjectAnimator.ofPropertyValuesHolder(r44, new PropertyValuesHolder[]{q.a(f, r46.getPath(r39 - r114, r40 - r115, r41 - r114, r42 - r115))});
        r116.addListener(new a(this, r19, r44, r9, r45));
        return r116;
    L81:
        return null;
    L76:
        return null;
    L82:
        return null;
    L78:
        return null;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public String[] getTransitionProperties() {
        return d;
    }
}
