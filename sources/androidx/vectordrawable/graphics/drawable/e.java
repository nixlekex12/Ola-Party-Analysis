package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.annotation.AnimatorRes;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class e {

    private static class a implements TypeEvaluator<androidx.core.graphics.h.b[]> {
        private androidx.core.graphics.h.b[] a;

        a() {
        }

        public androidx.core.graphics.h.b[] a(float r5, androidx.core.graphics.h.b[] r6, androidx.core.graphics.h.b[] r7) {
            if (androidx.core.graphics.h.b(r6, r7) == false) goto L14;
            if (androidx.core.graphics.h.b(this.a, r6) == true) goto L7;
            this.a = androidx.core.graphics.h.f(r6);
        L7:
            int r0 = 0;
        L9:
            if (r0 >= r6.length) goto L12;
            this.a[r0].d(r6[r0], r7[r0], r5);
            r0 = r0 + 1;
            goto L9
        L12:
            return this.a;
        L14:
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }

        @Override // android.animation.TypeEvaluator
        public /* bridge */ /* synthetic */ androidx.core.graphics.h.b[] evaluate(float r1, androidx.core.graphics.h.b[] r2, androidx.core.graphics.h.b[] r3) {
            return a(r1, r2, r3);
        }
    }

    private static Animator a(Context r8, Resources r9, Resources.Theme r10, XmlPullParser r11, float r12) throws XmlPullParserException, IOException {
        return b(r8, r9, r10, r11, Xml.asAttributeSet(r11), null, 0, r12);
    }

    private static Animator b(Context r18, Resources r19, Resources.Theme r20, XmlPullParser r21, AttributeSet r22, AnimatorSet r23, int r24, float r25) throws XmlPullParserException, IOException {
        int r12 = r21.getDepth();
        Animator r0 = null;
        ArrayList r13 = null;
    L3:
        int r1 = r21.next();
        int r14 = 0;
        if (r1 != 3) goto L8;
        if (r21.getDepth() > r12) goto L8;
    L37:
        if (r23 == null) goto L46;
        if (r13 == null) goto L46;
        Animator[] r2 = new Animator[r13.size()];
        Iterator r3 = r13.iterator();
    L41:
        if (r3.hasNext() == false) goto L43;
        r2[r14] = (Animator) r3.next();
        r14 = r14 + 1;
        goto L41
    L43:
        if (r24 != 0) goto L45;
        r23.playTogether(r2);
        goto L46
    L45:
        r23.playSequentially(r2);
    L46:
        return r0;
    L8:
        if (r1 == 1) goto L37;
        if (r1 != 2) goto L3;
        String r4 = r21.getName();
        if (r4.equals("objectAnimator") == false) goto L17;
        r0 = n(r18, r19, r20, r22, r25, r21);
    L30:
        if (r23 == null) goto L3;
        if (r14 != 0) goto L3;
        if (r13 != null) goto L34;
        r13 = new ArrayList();
    L34:
        r13.add(r0);
        goto L3
    L17:
        if (r4.equals("animator") == false) goto L20;
        r0 = l(r18, r19, r20, r22, null, r25, r21);
        goto L30
    L20:
        if (r4.equals("set") == false) goto L23;
        AnimatorSet r15 = new AnimatorSet();
        TypedArray r6 = m.k(r19, r20, r22, androidx.vectordrawable.graphics.drawable.a.h);
        b(r18, r19, r20, r21, r22, r15, m.g(r6, r21, "ordering", 0, 0), r25);
        r6.recycle();
        r0 = r15;
        goto L30
    L23:
        if (r4.equals("propertyValuesHolder") == false) goto L36;
        PropertyValuesHolder[] r5 = p(r18, r19, r20, r21, Xml.asAttributeSet(r21));
        if (r5 != null) goto L27;
    L29:
        r14 = 1;
        goto L30
    L27:
        if ((r0 instanceof ValueAnimator) == false) goto L29;
        ((ValueAnimator) r0).setValues(r5);
        goto L29
    L36:
        throw new RuntimeException("Unknown animator name: " + r21.getName());
    }

    private static Keyframe c(Keyframe r2, float r3) {
        if (r2.getType() != Float.TYPE) goto L6;
        return Keyframe.ofFloat(r3);
    L6:
        if (r2.getType() != Integer.TYPE) goto L9;
        return Keyframe.ofInt(r3);
    L9:
        return Keyframe.ofObject(r3);
    }

    private static void d(Keyframe[] r2, float r3, int r4, int r5) {
        float r6 = r3 / ((r5 - r4) + 2);
    L3:
        if (r4 > r5) goto L5;
        r2[r4].setFraction(r2[r4 - 1].getFraction() + r6);
        r4 = r4 + 1;
        goto L3
    }

    private static PropertyValuesHolder e(TypedArray r11, int r12, int r13, int r14, String r15) {
        TypedValue r0 = r11.peekValue(r13);
        if (r0 == null) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        int r1 = r0.type;
    L9:
        TypedValue r4 = r11.peekValue(r14);
        if (r4 == null) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == false) goto L15;
        int r6 = r4.type;
    L17:
        if (r12 != 4) goto L26;
        if (r3 == true) goto L20;
    L21:
        if (r5 == true) goto L23;
    L25:
        r12 = 0;
        goto L26
    L23:
        if (h(r6) == false) goto L25;
    L24:
        r12 = 3;
        goto L26
    L20:
        if (h(r1) == true) goto L24;
    L26:
        if (r12 != 0) goto L28;
        boolean r7 = true;
    L29:
        PropertyValuesHolder r8 = null;
        if (r12 != 2) goto L46;
        String r16 = r11.getString(r13);
        String r17 = r11.getString(r14);
        androidx.core.graphics.h.b[] r18 = androidx.core.graphics.h.d(r16);
        androidx.core.graphics.h.b[] r19 = androidx.core.graphics.h.d(r17);
        if (r18 != null) goto L34;
        if (r19 != null) goto L34;
        return null;
    L34:
        if (r18 == null) goto L44;
        a r2 = new a();
        if (r19 != null) goto L38;
        PropertyValuesHolder r110 = PropertyValuesHolder.ofObject(r15, r2, new Object[]{r18});
    L95:
        return r110;
    L38:
        if (androidx.core.graphics.h.b(r18, r19) == false) goto L41;
        r110 = PropertyValuesHolder.ofObject(r15, r2, new Object[]{r18, r19});
        goto L95
    L41:
        throw new InflateException(" Can't morph from " + r16 + " to " + r17);
    L44:
        if (r19 != null) goto L97;
        return null;
    L97:
        return PropertyValuesHolder.ofObject(r15, new a(), new Object[]{r19});
    L46:
        if (r12 != 3) goto L48;
        f r111 = f.a();
    L50:
        if (r7 == false) goto L66;
        if (r3 == false) goto L61;
        if (r1 != 5) goto L54;
        float r112 = r11.getDimension(r13, 0.0f);
    L55:
        if (r5 == false) goto L60;
        if (r6 != 5) goto L58;
        float r113 = r11.getDimension(r14, 0.0f);
    L59:
        PropertyValuesHolder r114 = PropertyValuesHolder.ofFloat(r15, new float[]{r112, r113});
    L65:
        r8 = r114;
    L90:
        if (r8 == null) goto L98;
        if (r111 == null) goto L99;
        r8.setEvaluator(r111);
        return r8;
    L99:
        return r8;
    L98:
        return r8;
    L58:
        r113 = r11.getFloat(r14, 0.0f);
        goto L59
    L60:
        r114 = PropertyValuesHolder.ofFloat(r15, new float[]{r112});
        goto L65
    L54:
        r112 = r11.getFloat(r13, 0.0f);
        goto L55
    L61:
        if (r6 != 5) goto L63;
        float r115 = r11.getDimension(r14, 0.0f);
    L64:
        r114 = PropertyValuesHolder.ofFloat(r15, new float[]{r115});
        goto L65
    L63:
        r115 = r11.getFloat(r14, 0.0f);
        goto L64
    L66:
        if (r3 == false) goto L82;
        if (r1 != 5) goto L70;
        int r116 = (int) r11.getDimension(r13, 0.0f);
    L73:
        if (r5 == false) goto L81;
        if (r6 != 5) goto L77;
        int r117 = (int) r11.getDimension(r14, 0.0f);
    L80:
        r8 = PropertyValuesHolder.ofInt(r15, new int[]{r116, r117});
        goto L90
    L77:
        if (h(r6) == false) goto L79;
        r117 = r11.getColor(r14, 0);
        goto L80
    L79:
        r117 = r11.getInt(r14, 0);
        goto L80
    L81:
        r8 = PropertyValuesHolder.ofInt(r15, new int[]{r116});
        goto L90
    L70:
        if (h(r1) == false) goto L72;
        r116 = r11.getColor(r13, 0);
        goto L73
    L72:
        r116 = r11.getInt(r13, 0);
        goto L73
    L82:
        if (r5 == false) goto L90;
        if (r6 != 5) goto L86;
        int r118 = (int) r11.getDimension(r14, 0.0f);
    L89:
        r8 = PropertyValuesHolder.ofInt(r15, new int[]{r118});
        goto L90
    L86:
        if (h(r6) == false) goto L88;
        r118 = r11.getColor(r14, 0);
        goto L89
    L88:
        r118 = r11.getInt(r14, 0);
        goto L89
    L48:
        r111 = null;
        goto L50
    L28:
        r7 = false;
        goto L29
    L15:
        r6 = 0;
        goto L17
    L12:
        r5 = false;
        goto L13
    L8:
        r1 = 0;
        goto L9
    L5:
        r3 = false;
        goto L6
    }

    private static int f(TypedArray r3, int r4, int r5) {
        TypedValue r6 = r3.peekValue(r4);
        boolean r0 = true;
        if (r6 == null) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        int r7 = r6.type;
    L9:
        TypedValue r8 = r3.peekValue(r5);
        if (r8 != null) goto L13;
        r0 = false;
    L13:
        if (r0 == false) goto L15;
        int r9 = r8.type;
    L16:
        if (r2 == true) goto L18;
    L19:
        if (r0 == true) goto L21;
        return 0;
    L21:
        if (h(r9) == false) goto L25;
    L22:
        return 3;
    L25:
        return 0;
    L18:
        if (h(r7) == true) goto L22;
    L15:
        r9 = 0;
        goto L16
    L8:
        r7 = 0;
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    private static int g(Resources r1, Resources.Theme r2, AttributeSet r3, XmlPullParser r4) {
        TypedArray r5 = m.k(r1, r2, r3, androidx.vectordrawable.graphics.drawable.a.j);
        int r6 = 0;
        TypedValue r7 = m.l(r5, r4, "value", 0);
        if (r7 == null) goto L5;
        boolean r8 = true;
    L6:
        if (r8 == true) goto L8;
    L10:
        r5.recycle();
        return r6;
    L8:
        if (h(r7.type) == false) goto L10;
        r6 = 3;
        goto L10
    L5:
        r8 = false;
        goto L6
    }

    private static boolean h(int r1) {
        if (r1 >= 28) goto L5;
    L7:
        return false;
    L5:
        if (r1 > 31) goto L7;
        return true;
    }

    public static Animator i(Context r2, @AnimatorRes int r3) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        return AnimatorInflater.loadAnimator(r2, r3);
    L6:
        return j(r2, r2.getResources(), r2.getTheme(), r3);
    }

    public static Animator j(Context r1, Resources r2, Resources.Theme r3, @AnimatorRes int r4) throws Resources.NotFoundException {
        return k(r1, r2, r3, r4, 1.0f);
    }

    public static Animator k(Context r2, Resources r3, Resources.Theme r4, @AnimatorRes int r5, float r6) throws Resources.NotFoundException {
        XmlResourceParser r1 = null;
        r1 = r3.getAnimation(r5);     // Catch: Throwable -> L7 IOException -> L9 XmlPullParserException -> L12
        Animator r7 = a(r2, r3, r4, r1, r6);     // Catch: Throwable -> L7 IOException -> L9 XmlPullParserException -> L12
        if (r1 == null) goto L6;
        r1.close();
    L6:
        return r7;
    L7:
        th = move-exception;
        if (r1 == null) goto L17;
        r1.close();
    L17:
        throw th;
    L12:
        e = move-exception;
        Resources.NotFoundException r8 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(r5));     // Catch: Throwable -> L7
        r8.initCause(e);     // Catch: Throwable -> L7
        throw r8;     // Catch: Throwable -> L7
    L9:
        e = move-exception;
        Resources.NotFoundException r9 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(r5));     // Catch: Throwable -> L7
        r9.initCause(e);     // Catch: Throwable -> L7
        throw r9;     // Catch: Throwable -> L7
    }

    private static ValueAnimator l(Context r2, Resources r3, Resources.Theme r4, AttributeSet r5, ValueAnimator r6, float r7, XmlPullParser r8) throws Resources.NotFoundException {
        TypedArray r0 = m.k(r3, r4, r5, androidx.vectordrawable.graphics.drawable.a.g);
        TypedArray r9 = m.k(r3, r4, r5, androidx.vectordrawable.graphics.drawable.a.k);
        if (r6 != null) goto L5;
        r6 = new ValueAnimator();
    L5:
        q(r6, r0, r9, r7, r8);
        int r10 = m.h(r0, r8, "interpolator", 0, 0);
        if (r10 <= 0) goto L8;
        r6.setInterpolator(d.a(r2, r10));
    L8:
        r0.recycle();
        if (r9 == null) goto L11;
        r9.recycle();
    L11:
        return r6;
    }

    private static Keyframe m(Context r6, Resources r7, Resources.Theme r8, AttributeSet r9, int r10, XmlPullParser r11) throws XmlPullParserException, IOException {
        TypedArray r12 = m.k(r7, r8, r9, androidx.vectordrawable.graphics.drawable.a.j);
        float r13 = m.f(r12, r11, "fraction", 3, -1.0f);
        TypedValue r2 = m.l(r12, r11, "value", 0);
        if (r2 == null) goto L5;
        boolean r4 = true;
    L7:
        if (r10 != 4) goto L13;
        if (r4 == true) goto L10;
    L12:
        r10 = 0;
        goto L13
    L10:
        if (h(r2.type) == false) goto L12;
        r10 = 3;
    L13:
        if (r4 == false) goto L20;
        if (r10 == 0) goto L19;
        if (r10 == 1) goto L18;
        if (r10 == 3) goto L18;
        Keyframe r14 = null;
    L23:
        int r15 = m.h(r12, r11, "interpolator", 1, 0);
        if (r15 <= 0) goto L26;
        r14.setInterpolator(d.a(r6, r15));
    L26:
        r12.recycle();
        return r14;
    L18:
        r14 = Keyframe.ofInt(r13, m.g(r12, r11, "value", 0, 0));
        goto L23
    L19:
        r14 = Keyframe.ofFloat(r13, m.f(r12, r11, "value", 0, 0.0f));
        goto L23
    L20:
        if (r10 != 0) goto L22;
        r14 = Keyframe.ofFloat(r13);
        goto L23
    L22:
        r14 = Keyframe.ofInt(r13);
        goto L23
    L5:
        r4 = false;
        goto L7
    }

    private static ObjectAnimator n(Context r8, Resources r9, Resources.Theme r10, AttributeSet r11, float r12, XmlPullParser r13) throws Resources.NotFoundException {
        ObjectAnimator r7 = new ObjectAnimator();
        l(r8, r9, r10, r11, r7, r12, r13);
        return r7;
    }

    private static PropertyValuesHolder o(Context r9, Resources r10, Resources.Theme r11, XmlPullParser r12, String r13, int r14) throws XmlPullParserException, IOException {
        PropertyValuesHolder r0 = null;
        ArrayList r1 = null;
    L3:
        int r2 = r12.next();
        if (r2 == 3) goto L18;
        if (r2 == 1) goto L18;
        if (r12.getName().equals("keyframe") == false) goto L3;
        if (r14 != 4) goto L12;
        r14 = g(r10, r11, Xml.asAttributeSet(r12), r12);
    L12:
        Keyframe r3 = m(r9, r10, r11, Xml.asAttributeSet(r12), r14, r12);
        if (r3 == null) goto L17;
        if (r1 != null) goto L16;
        r1 = new ArrayList();
    L16:
        r1.add(r3);
    L17:
        r12.next();
    L18:
        if (r1 == null) goto L53;
        int r15 = r1.size();
        if (r15 <= 0) goto L53;
        int r16 = 0;
        Keyframe r17 = (Keyframe) r1.get(0);
        Keyframe r18 = (Keyframe) r1.get(r15 - 1);
        float r4 = r18.getFraction();
        if (r4 < 1.0f) goto L24;
    L27:
        float r19 = r17.getFraction();
        if (r19 != 0.0f) goto L30;
    L33:
        Keyframe[] r110 = new Keyframe[r15];
        r1.toArray(r110);
    L34:
        if (r16 >= r15) goto L50;
        Keyframe r111 = r110[r16];
        if (r111.getFraction() >= 0.0f) goto L49;
        if (r16 != 0) goto L39;
        r111.setFraction(0.0f);
        goto L49
    L39:
        int r5 = r15 - 1;
        if (r16 != r5) goto L42;
        r111.setFraction(1.0f);
        goto L49
    L42:
        int r112 = r16 + 1;
        int r6 = r16;
    L43:
        if (r112 >= r5) goto L48;
        if (r110[r112].getFraction() >= 0.0f) goto L48;
        r6 = r112;
        r112 = r112 + 1;
    L48:
        d(r110, r110[r6 + 1].getFraction() - r110[r16 - 1].getFraction(), r16, r6);
    L49:
        r16 = r16 + 1;
        goto L34
    L50:
        r0 = PropertyValuesHolder.ofKeyframe(r13, r110);
        if (r14 != 3) goto L53;
        r0.setEvaluator(f.a());
        goto L53
    L30:
        if (r19 >= 0.0f) goto L32;
        r17.setFraction(0.0f);
        goto L33
    L32:
        r1.add(0, c(r17, 0.0f));
        r15 = r15 + 1;
        goto L33
    L24:
        if (r4 >= 0.0f) goto L26;
        r18.setFraction(1.0f);
        goto L27
    L26:
        r1.add(r1.size(), c(r18, 1.0f));
        r15 = r15 + 1;
    L53:
        return r0;
    }

    private static PropertyValuesHolder[] p(Context r17, Resources r18, Resources.Theme r19, XmlPullParser r20, AttributeSet r21) throws XmlPullParserException, IOException {
        PropertyValuesHolder[] r7 = null;
        ArrayList r8 = null;
    L3:
        int r0 = r20.getEventType();
        int r9 = 0;
        if (r0 == 3) goto L21;
        if (r0 == 1) goto L21;
        if (r0 != 2) goto L9;
        if (r20.getName().equals("propertyValuesHolder") == false) goto L9;
        TypedArray r14 = m.k(r18, r19, r21, androidx.vectordrawable.graphics.drawable.a.i);
        String r15 = m.i(r14, r20, "propertyName", 3);
        int r5 = m.g(r14, r20, "valueType", 2, 4);
        PropertyValuesHolder r1 = o(r17, r18, r19, r20, r15, r5);
        if (r1 != null) goto L15;
        r1 = e(r14, r5, 0, 1, r15);
    L15:
        if (r1 == null) goto L19;
        if (r8 != null) goto L18;
        r8 = new ArrayList();
    L18:
        r8.add(r1);
    L19:
        r14.recycle();
    L9:
        r20.next();
    L21:
        if (r8 == null) goto L25;
        int r2 = r8.size();
        r7 = new PropertyValuesHolder[r2];
    L23:
        if (r9 >= r2) goto L25;
        r7[r9] = (PropertyValuesHolder) r8.get(r9);
        r9 = r9 + 1;
    L25:
        return r7;
    }

    private static void q(ValueAnimator r11, TypedArray r12, TypedArray r13, float r14, XmlPullParser r15) {
        long r2 = m.g(r12, r15, "duration", 1, 300);
        long r6 = m.g(r12, r15, "startOffset", 2, 0);
        int r0 = m.g(r12, r15, "valueType", 7, 4);
        if (m.j(r15, "valueFrom") == true) goto L5;
    L12:
        r11.setDuration(r2);
        r11.setStartDelay(r6);
        r11.setRepeatCount(m.g(r12, r15, "repeatCount", 3, 0));
        r11.setRepeatMode(m.g(r12, r15, "repeatMode", 4, 1));
        if (r13 == null) goto L16;
        r(r11, r13, r0, r14, r15);
        return;
    L16:
        return;
    L5:
        if (m.j(r15, "valueTo") == false) goto L12;
        if (r0 != 4) goto L9;
        r0 = f(r12, 5, 6);
    L9:
        PropertyValuesHolder r4 = e(r12, r0, 5, 6, "");
        if (r4 == null) goto L12;
        r11.setValues(new PropertyValuesHolder[]{r4});
        goto L12
    }

    private static void r(ValueAnimator r5, TypedArray r6, int r7, float r8, XmlPullParser r9) {
        ObjectAnimator r10 = (ObjectAnimator) r5;
        String r0 = m.i(r6, r9, "pathData", 1);
        if (r0 == null) goto L13;
        String r1 = m.i(r6, r9, "propertyXName", 2);
        String r11 = m.i(r6, r9, "propertyYName", 3);
        if (r7 != 2) goto L7;
    L7:
        if (r1 != null) goto L12;
        if (r11 != null) goto L12;
        throw new InflateException(r6.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    L12:
        s(androidx.core.graphics.h.e(r0), r10, r8 * 0.5f, r1, r11);
        return;
    L13:
        r10.setPropertyName(m.i(r6, r9, "propertyName", 0));
    }

    private static void s(Path r17, ObjectAnimator r18, float r19, String r20, String r21) {
        PathMeasure r4 = new PathMeasure(r17, false);
        ArrayList r6 = new ArrayList();
        float r7 = 0.0f;
        r6.add(Float.valueOf(0.0f));
        float r8 = 0.0f;
    L3:
        r8 = r8 + r4.getLength();
        r6.add(Float.valueOf(r8));
        if (r4.nextContour() == true) goto L3;
        PathMeasure r5 = new PathMeasure(r17, false);
        int r0 = Math.min(100, ((int) (r8 / r19)) + 1);
        float[] r9 = new float[r0];
        float[] r11 = new float[r0];
        float[] r13 = new float[2];
        float r10 = r8 / (r0 - 1);
        int r14 = 0;
        int r15 = 0;
    L6:
        PropertyValuesHolder r12 = null;
        if (r14 >= r0) goto L14;
        r5.getPosTan(r7 - ((Float) r6.get(r15)).floatValue(), r13, null);
        r9[r14] = r13[0];
        r11[r14] = r13[1];
        r7 = r7 + r10;
        int r16 = r15 + 1;
        if (r16 >= r6.size()) goto L13;
        if (r7 <= ((Float) r6.get(r16)).floatValue()) goto L13;
        r5.nextContour();
        r15 = r16;
    L13:
        r14 = r14 + 1;
        goto L6
    L14:
        if (r20 == null) goto L16;
        PropertyValuesHolder r1 = PropertyValuesHolder.ofFloat(r20, r9);
    L17:
        if (r21 == null) goto L20;
        r12 = PropertyValuesHolder.ofFloat(r21, r11);
    L20:
        if (r1 != null) goto L22;
        r18.setValues(new PropertyValuesHolder[]{r12});
        return;
    L22:
        if (r12 != null) goto L24;
        r18.setValues(new PropertyValuesHolder[]{r1});
        return;
    L24:
        r18.setValues(new PropertyValuesHolder[]{r1, r12});
        return;
    L16:
        r1 = null;
        goto L17
    }
}
