package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.R$id;
import com.live.party.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class q {
    private final MotionLayout a;
    androidx.constraintlayout.widget.d b;
    b c;
    private boolean d;
    private ArrayList<b> e;
    private b f;
    private ArrayList<b> g;
    private SparseArray<androidx.constraintlayout.widget.b> h;
    private HashMap<String, Integer> i;
    private SparseIntArray j;
    private boolean k;
    private int l;
    private int m;
    private MotionEvent n;
    private boolean o;
    private boolean p;
    private MotionLayout.f q;
    private boolean r;
    float s;
    float t;

    class a implements Interpolator {
        final /* synthetic */ androidx.constraintlayout.motion.utils.c a;
        final /* synthetic */ q b;

        a(q r1, androidx.constraintlayout.motion.utils.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r4) {
            return (float) this.a.a(r4);
        }
    }

    public static class b {
        private int a;
        private boolean b;
        private int c;
        private int d;
        private int e;
        private String f;
        private int g;
        private int h;
        private float i;
        private final q j;
        private ArrayList<h> k;
        private t l;
        private ArrayList<a> m;
        private int n;
        private boolean o;
        private int p;
        private int q;
        private int r;

        static class a implements View.OnClickListener {
            private final b a;
            int b;
            int c;

            public a(Context r3, b r4, XmlPullParser r5) {
                this.b = -1;
                this.c = 17;
                this.a = r4;
                TypedArray r6 = r3.obtainStyledAttributes(Xml.asAttributeSet(r5), new int[]{R.attr.clickAction, R.attr.targetId});
                int r7 = r6.getIndexCount();
                int r8 = 0;
            L3:
                if (r8 >= r7) goto L10;
                int r0 = r6.getIndex(r8);
                if (r0 != 1) goto L7;
                this.b = r6.getResourceId(r0, this.b);
            L9:
                r8 = r8 + 1;
                goto L3
            L7:
                if (r0 != 0) goto L9;
                this.c = r6.getInt(r0, this.c);
                goto L9
            L10:
                r6.recycle();
            }

            public void a(MotionLayout r7, int r8, b r9) {
                int r0 = this.b;
                View r10 = r7;
                if (r0 == (-1)) goto L6;
                r10 = r7.findViewById(r0);
            L6:
                if (r10 != null) goto L9;
                Log.e("MotionScene", "OnClick could not find id " + this.b);
                return;
            L9:
                int r1 = b.c(r9);
                int r11 = b.a(r9);
                if (r1 != (-1)) goto L13;
                r10.setOnClickListener(this);
                return;
            L13:
                int r2 = this.c;
                boolean r3 = false;
                if ((r2 & 1) == 0) goto L17;
                if (r8 != r1) goto L17;
                boolean r4 = true;
            L19:
                if ((r2 & 256) == 0) goto L22;
                if (r8 != r1) goto L22;
                boolean r5 = true;
            L23:
                boolean r6 = r4 | r5;
                if ((r2 & 1) == 0) goto L27;
                if (r8 != r1) goto L27;
                boolean r12 = true;
            L28:
                boolean r13 = r12 | r6;
                if ((r2 & 16) == 0) goto L32;
                if (r8 != r11) goto L32;
                boolean r14 = true;
            L33:
                boolean r15 = r13 | r14;
                if ((r2 & 4096) == 0) goto L38;
                if (r8 != r11) goto L38;
                r3 = true;
            L38:
                if ((r15 | r3) == false) goto L41;
                r10.setOnClickListener(this);
                return;
            L41:
                return;
            L32:
                r14 = false;
            L27:
                r12 = false;
            L22:
                r5 = false;
            L17:
                r4 = false;
                goto L19
            }

            boolean b(b r5, MotionLayout r6) {
                b r0 = this.a;
                if (r0 != r5) goto L5;
                return true;
            L5:
                int r7 = b.a(r0);
                int r1 = b.c(this.a);
                int r8 = r6.f;
                if (r1 != (-1)) goto L11;
                if (r8 != r7) goto L16;
                return false;
            L16:
                return true;
            L11:
                if (r8 == r1) goto L17;
                if (r8 == r7) goto L18;
                return false;
            L18:
                return true;
            L17:
                return true;
            }

            public void c(MotionLayout r3) {
                int r0 = this.b;
                if (r0 != (-1)) goto L5;
                return;
            L5:
                View r4 = r3.findViewById(r0);
                if (r4 != null) goto L9;
                Log.e("MotionScene", " (*)  could not find id " + this.b);
                return;
            L9:
                r4.setOnClickListener(null);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r8) {
                MotionLayout r9 = q.c(b.s(this.a));
                if (r9.n4() == true) goto L6;
                return;
            L6:
                if (b.c(this.a) != (-1)) goto L13;
                int r0 = r9.getCurrentState();
                if (r0 != (-1)) goto L11;
                r9.C4(b.a(this.a));
                return;
            L11:
                b r1 = new b(b.s(this.a), this.a);
                b.d(r1, r0);
                b.b(r1, b.a(this.a));
                r9.setTransition(r1);
                r9.z4();
                return;
            L13:
                b r2 = b.s(this.a).c;
                int r3 = this.c;
                boolean r4 = false;
                if ((r3 & 1) == 0) goto L16;
            L19:
                boolean r5 = true;
            L21:
                if ((r3 & 16) == 0) goto L23;
            L26:
                boolean r6 = true;
            L27:
                if (r5 == false) goto L30;
                if (r6 == false) goto L30;
                boolean r7 = true;
            L31:
                if (r7 == false) goto L41;
                b r10 = b.s(this.a).c;
                b r11 = this.a;
                if (r10 == r11) goto L36;
                r9.setTransition(r11);
            L36:
                if (r9.getCurrentState() == r9.getEndState()) goto L43;
                if (r9.getProgress() > 0.5f) goto L43;
                r4 = r5;
                r6 = false;
            L43:
                if (b(r2, r9) == false) goto L61;
                if (r4 == true) goto L46;
            L48:
                if (r6 == true) goto L50;
            L52:
                if (r4 == true) goto L54;
            L57:
                if (r6 == true) goto L59;
                return;
            L59:
                if ((this.c & 4096) == 0) goto L66;
                r9.setTransition(this.a);
                float r12 = 0.0f;
            L56:
                r9.setProgress(r12);
                return;
            L66:
                return;
            L54:
                if ((this.c & 256) == 0) goto L57;
                r9.setTransition(this.a);
                r12 = 1.0f;
                goto L56
            L50:
                if ((this.c & 16) == 0) goto L52;
                r9.setTransition(this.a);
                r9.A4();
                return;
            L46:
                if ((this.c & 1) == 0) goto L48;
                r9.setTransition(this.a);
                r9.z4();
                return;
            L61:
                return;
            L41:
                r4 = r5;
            L30:
                r7 = false;
                goto L31
            L23:
                if ((r3 & 4096) != 0) goto L26;
                r6 = false;
                goto L27
            L16:
                if ((r3 & 256) != 0) goto L19;
                r5 = false;
                goto L21
            }
        }

        b(q r3, Context r4, XmlPullParser r5) {
            this.a = -1;
            this.c = -1;
            this.d = -1;
            this.g = -1;
            this.h = 400;
            this.k = new ArrayList();
            this.l = null;
            this.m = new ArrayList();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.h = q.d(r3);
            this.q = q.a(r3);
            this.j = r3;
            v(r3, r4, Xml.asAttributeSet(r5));
        }

        b(q r3, b r4) {
            this.a = -1;
            this.c = -1;
            this.d = -1;
            this.g = -1;
            this.h = 400;
            this.k = new ArrayList();
            this.l = null;
            this.m = new ArrayList();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.j = r3;
            if (r4 == null) goto L6;
            this.p = r4.p;
            this.e = r4.e;
            this.f = r4.f;
            this.g = r4.g;
            this.h = r4.h;
            this.k = r4.k;
            this.i = r4.i;
            this.q = r4.q;
            return;
        }

        static /* synthetic */ int a(b r0) {
            return r0.c;
        }

        static /* synthetic */ int b(b r0, int r1) {
            r0.c = r1;
            return r1;
        }

        static /* synthetic */ int c(b r0) {
            return r0.d;
        }

        static /* synthetic */ int d(b r0, int r1) {
            r0.d = r1;
            return r1;
        }

        static /* synthetic */ boolean e(b r0) {
            return r0.b;
        }

        static /* synthetic */ ArrayList f(b r0) {
            return r0.k;
        }

        static /* synthetic */ int g(b r0) {
            return r0.e;
        }

        static /* synthetic */ String h(b r0) {
            return r0.f;
        }

        static /* synthetic */ int i(b r0) {
            return r0.g;
        }

        static /* synthetic */ int j(b r0) {
            return r0.h;
        }

        static /* synthetic */ int k(b r0) {
            return r0.p;
        }

        static /* synthetic */ float l(b r0) {
            return r0.i;
        }

        static /* synthetic */ t m(b r0) {
            return r0.l;
        }

        static /* synthetic */ t n(b r0, t r1) {
            r0.l = r1;
            return r1;
        }

        static /* synthetic */ int o(b r0) {
            return r0.a;
        }

        static /* synthetic */ ArrayList p(b r0) {
            return r0.m;
        }

        static /* synthetic */ boolean q(b r0) {
            return r0.o;
        }

        static /* synthetic */ int r(b r0) {
            return r0.n;
        }

        static /* synthetic */ q s(b r0) {
            return r0.j;
        }

        private void u(q r10, Context r11, TypedArray r12) {
            int r0 = r12.getIndexCount();
            int r2 = 0;
        L4:
            if (r2 >= r0) goto L53;
            int r5 = r12.getIndex(r2);
            if (r5 != 2) goto L12;
            this.c = r12.getResourceId(r5, this.c);
            if ("layout".equals(r11.getResources().getResourceTypeName(this.c)) == false) goto L51;
            androidx.constraintlayout.widget.b r3 = new androidx.constraintlayout.widget.b();
            r3.C(r11, this.c);
            SparseArray r4 = q.b(r10);
            int r6 = this.c;
        L10:
            r4.append(r6, r3);
        L51:
            r2 = r2 + 1;
            goto L4
        L12:
            if (r5 != 3) goto L17;
            this.d = r12.getResourceId(r5, this.d);
            if ("layout".equals(r11.getResources().getResourceTypeName(this.d)) == false) goto L51;
            r3 = new androidx.constraintlayout.widget.b();
            r3.C(r11, this.d);
            r4 = q.b(r10);
            r6 = this.d;
            goto L10
        L17:
            if (r5 != 6) goto L30;
            int r7 = r12.peekValue(r5).type;
            if (r7 != 1) goto L23;
            int r8 = r12.getResourceId(r5, -1);
            this.g = r8;
            if (r8 == (-1)) goto L51;
        L22:
            this.e = -2;
            goto L51
        L23:
            if (r7 != 3) goto L28;
            String r9 = r12.getString(r5);
            this.f = r9;
            if (r9.indexOf("/") <= 0) goto L27;
            this.g = r12.getResourceId(r5, -1);
            goto L22
        L27:
            this.e = -1;
            goto L51
        L28:
            this.e = r12.getInteger(r5, this.e);
            goto L51
        L30:
            if (r5 != 4) goto L33;
            this.h = r12.getInt(r5, this.h);
            goto L51
        L33:
            if (r5 != 8) goto L35;
            this.i = r12.getFloat(r5, this.i);
            goto L51
        L35:
            if (r5 != 1) goto L37;
            this.n = r12.getInteger(r5, this.n);
            goto L51
        L37:
            if (r5 != 0) goto L40;
            this.a = r12.getResourceId(r5, this.a);
            goto L51
        L40:
            if (r5 != 9) goto L43;
            this.o = r12.getBoolean(r5, this.o);
            goto L51
        L43:
            if (r5 != 7) goto L46;
            this.p = r12.getInteger(r5, -1);
            goto L51
        L46:
            if (r5 != 5) goto L49;
            this.q = r12.getInteger(r5, 0);
            goto L51
        L49:
            if (r5 != 10) goto L51;
            this.r = r12.getInteger(r5, 0);
            goto L51
        L53:
            if (this.d != (-1)) goto L73;
            this.b = true;
            return;
        }

        private void v(q r2, Context r3, AttributeSet r4) {
            TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{android.R.attr.id, R.attr.autoTransition, R.attr.constraintSetEnd, R.attr.constraintSetStart, R.attr.duration, R.attr.layoutDuringTransition, R.attr.motionInterpolator, R.attr.pathMotionArc, R.attr.staggered, R.attr.transitionDisable, R.attr.transitionFlags});
            u(r2, r3, r5);
            r5.recycle();
        }

        public t A() {
            return this.l;
        }

        public boolean B() {
            return !this.o;
        }

        public boolean C(int r2) {
            if ((r2 & this.r) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public void D(int r1) {
            this.h = r1;
        }

        public void t(Context r3, XmlPullParser r4) {
            this.m.add(new a(r3, this, r4));
        }

        public int w() {
            return this.n;
        }

        public int x() {
            return this.c;
        }

        public int y() {
            return this.q;
        }

        public int z() {
            return this.d;
        }
    }

    q(Context r3, MotionLayout r4, int r5) {
        this.e = new ArrayList();
        this.f = null;
        this.g = new ArrayList();
        this.h = new SparseArray();
        this.i = new HashMap();
        this.j = new SparseIntArray();
        this.k = false;
        this.l = 400;
        this.m = 0;
        this.o = false;
        this.p = false;
        this.a = r4;
        C(r3, r5);
        SparseArray<androidx.constraintlayout.widget.b> r6 = this.h;
        int r7 = R$id.motion_base;
        r6.put(r7, new androidx.constraintlayout.widget.b());
        this.i.put("motion_base", Integer.valueOf(r7));
    }

    private boolean A(int r5) {
        int r0 = this.j.get(r5);
        int r1 = this.j.size();
    L3:
        if (r0 <= 0) goto L11;
        if (r0 == r5) goto L6;
        int r3 = r1 - 1;
        if (r1 < 0) goto L9;
        r0 = this.j.get(r0);
        r1 = r3;
        goto L3
    L9:
        return true;
    L6:
        return true;
    L11:
        return false;
    }

    private boolean B() {
        if (this.q == null) goto L5;
        return true;
    L5:
        return false;
    }

    private void C(Context r9, int r10) {
        XmlResourceParser r0 = r9.getResources().getXml(r10);
        b r1 = null;
        int r2 = r0.getEventType();     // Catch: IOException -> L66 XmlPullParserException -> L69
    L4:
        byte r3 = 1;
        if (r2 == 1) goto L85;
        if (r2 != 0) goto L8;
        r0.getName();     // Catch: IOException -> L66 XmlPullParserException -> L69
    L64:
        r2 = r0.next();     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L84
    L8:
        if (r2 != 2) goto L64;
        String r4 = r0.getName();     // Catch: IOException -> L66 XmlPullParserException -> L69
        if (this.k == false) goto L14;
        System.out.println("parsing = " + r4);     // Catch: IOException -> L66 XmlPullParserException -> L69
    L14:
        switch(r4.hashCode()) {
            case -1349929691: goto L35;
            case -1239391468: goto L32;
            case 269306229: goto L29;
            case 312750793: goto L26;
            case 327855227: goto L23;
            case 793277014: goto L20;
            case 1382829617: goto L17;
            default: goto L37;
        };     // Catch: IOException -> L66 XmlPullParserException -> L69
    L37:
        r3 = -1;
    L38:
        switch(r3) {
            case 0: goto L62;
            case 1: goto L47;
            case 2: goto L44;
            case 3: goto L43;
            case 4: goto L42;
            case 5: goto L41;
            case 6: goto L40;
            default: goto L64;
        };     // Catch: IOException -> L66 XmlPullParserException -> L69
    L40:
        b.f(r1).add(new h(r9, r0));     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L64
    L41:
        D(r9, r0);     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L64
    L42:
        this.b = new androidx.constraintlayout.widget.d(r9, r0);     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L64
    L43:
        r1.t(r9, r0);     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L64
    L44:
        if (r1 != null) goto L46;
        r9.getResources().getResourceEntryName(r10);     // Catch: IOException -> L66 XmlPullParserException -> L69
        r0.getLineNumber();     // Catch: IOException -> L66 XmlPullParserException -> L69
    L46:
        b.n(r1, new t(r9, this.a, r0));     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L64
    L47:
        ArrayList<b> r5 = this.e;     // Catch: IOException -> L66 XmlPullParserException -> L69
        b r6 = new b(this, r9, r0);     // Catch: IOException -> L66 XmlPullParserException -> L69
        r5.add(r6);     // Catch: IOException -> L66 XmlPullParserException -> L69
        if (this.c != null) goto L55;
        if (b.e(r6) == true) goto L55;
        this.c = r6;     // Catch: IOException -> L66 XmlPullParserException -> L69
        if (b.m(r6) == null) goto L55;
        b.m(this.c).p(this.r);     // Catch: IOException -> L66 XmlPullParserException -> L69
    L55:
        if (b.e(r6) == true) goto L57;
    L61:
        r1 = r6;
        goto L64
    L57:
        if (b.a(r6) != (-1)) goto L59;
        this.f = r6;     // Catch: IOException -> L66 XmlPullParserException -> L69
    L60:
        this.e.remove(r6);     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L61
    L59:
        this.g.add(r6);     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L60
    L62:
        E(r9, r0);     // Catch: IOException -> L66 XmlPullParserException -> L69
        goto L64
    L17:
        if (r4.equals("StateSet") == false) goto L37;
        r3 = 4;
        goto L38
    L20:
        if (r4.equals("MotionScene") == false) goto L37;
        r3 = 0;
        goto L38
    L23:
        if (r4.equals("OnSwipe") == false) goto L37;
        r3 = 2;
        goto L38
    L26:
        if (r4.equals("OnClick") == false) goto L37;
        r3 = 3;
        goto L38
    L29:
        if (r4.equals("Transition") == false) goto L37;
    L32:
        if (r4.equals("KeyFrameSet") == false) goto L37;
        r3 = 6;
        goto L38
    L35:
        if (r4.equals("ConstraintSet") == false) goto L37;
        r3 = 5;
        goto L38
    L85:
        return;
    L66:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private void D(Context r12, XmlPullParser r13) {
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        int r1 = 0;
        r0.J(false);
        int r2 = r13.getAttributeCount();
        int r4 = -1;
        int r5 = -1;
    L3:
        if (r1 >= r2) goto L15;
        String r6 = r13.getAttributeName(r1);
        String r7 = r13.getAttributeValue(r1);
        if (this.k == false) goto L7;
        System.out.println("id string = " + r7);
    L7:
        r6.hashCode();
        if (r6.equals("deriveConstraintsFrom") == false) goto L10;
        r5 = o(r12, r7);
    L14:
        r1 = r1 + 1;
        goto L3
    L10:
        if (r6.equals("id") == false) goto L14;
        r4 = o(r12, r7);
        this.i.put(P(r7), Integer.valueOf(r4));
        goto L14
    L15:
        if (r4 != (-1)) goto L17;
        return;
    L17:
        if (this.a.x == 0) goto L19;
        r0.K(true);
    L19:
        r0.D(r12, r13);
        if (r5 == (-1)) goto L22;
        this.j.put(r4, r5);
    L22:
        this.h.put(r4, r0);
    }

    private void E(Context r5, XmlPullParser r6) {
        TypedArray r7 = r5.obtainStyledAttributes(Xml.asAttributeSet(r6), new int[]{R.attr.defaultDuration, R.attr.layoutDuringTransition});
        int r8 = r7.getIndexCount();
        int r1 = 0;
    L3:
        if (r1 >= r8) goto L11;
        int r2 = r7.getIndex(r1);
        if (r2 != 0) goto L8;
        this.l = r7.getInt(r2, this.l);
    L10:
        r1 = r1 + 1;
        goto L3
    L8:
        if (r2 != 1) goto L10;
        this.m = r7.getInteger(r2, 0);
        goto L10
    L11:
        r7.recycle();
    }

    private void I(int r4) {
        int r0 = this.j.get(r4);
        if (r0 <= 0) goto L10;
        I(this.j.get(r4));
        androidx.constraintlayout.widget.b r1 = this.h.get(r4);
        androidx.constraintlayout.widget.b r2 = this.h.get(r0);
        if (r2 != null) goto L8;
        Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + androidx.constraintlayout.motion.widget.a.b(this.a.getContext(), r0));
        return;
    L8:
        r1.H(r2);
        this.j.put(r4, -1);
        return;
    }

    public static String P(String r1) {
        if (r1 != null) goto L5;
        return "";
    L5:
        int r0 = r1.indexOf(47);
        if (r0 >= 0) goto L9;
        return r1;
    L9:
        return r1.substring(r0 + 1);
    }

    static /* synthetic */ int a(q r0) {
        return r0.m;
    }

    static /* synthetic */ SparseArray b(q r0) {
        return r0.h;
    }

    static /* synthetic */ MotionLayout c(q r0) {
        return r0.a;
    }

    static /* synthetic */ int d(q r0) {
        return r0.l;
    }

    private int o(Context r6, String r7) {
        if (r7.contains("/") == false) goto L7;
        int r8 = r6.getResources().getIdentifier(r7.substring(r7.indexOf(47) + 1), "id", r6.getPackageName());
        if (this.k == false) goto L8;
        System.out.println("id getMap res = " + r8);
    L8:
        if (r8 == (-1)) goto L10;
        return r8;
    L10:
        if (r7.length() > 1) goto L15;
        Log.e("MotionScene", "error in parsing id");
        return r8;
    L15:
        return Integer.parseInt(r7.substring(1));
    L7:
        r8 = -1;
        goto L8
    }

    private int v(int r3) {
        androidx.constraintlayout.widget.d r0 = this.b;
        if (r0 == null) goto L7;
        int r1 = r0.c(r3, -1, -1);
        if (r1 == (-1)) goto L7;
        return r1;
    L7:
        return r3;
    }

    void F(float r2, float r3) {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (b.m(r0) == null) goto L9;
        b.m(this.c).m(r2, r3);
        return;
    }

    void G(float r2, float r3) {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (b.m(r0) == null) goto L9;
        b.m(this.c).n(r2, r3);
        return;
    }

    void H(MotionEvent r13, int r14, MotionLayout r15) {
        RectF r0 = new RectF();
        if (this.q != null) goto L5;
        this.q = this.a.o4();
    L5:
        this.q.b(r13);
        if (r14 == (-1)) goto L47;
        int r4 = r13.getAction();
        boolean r5 = false;
        if (r4 != 0) goto L10;
        this.s = r13.getRawX();
        this.t = r13.getRawY();
        this.n = r13;
        this.o = false;
        if (b.m(this.c) == null) goto L65;
        RectF r16 = b.m(this.c).e(this.a, r0);
        if (r16 != null) goto L35;
    L38:
        RectF r17 = b.m(this.c).j(this.a, r0);
        if (r17 != null) goto L41;
    L43:
        this.p = false;
    L44:
        b.m(this.c).o(this.s, this.t);
        return;
    L41:
        if (r17.contains(this.n.getX(), this.n.getY()) == true) goto L43;
        this.p = true;
        goto L44
    L35:
        if (r16.contains(this.n.getX(), this.n.getY()) == true) goto L38;
        this.n = null;
        this.o = true;
        return;
    L65:
        return;
    L10:
        if (r4 != 2) goto L47;
        if (this.o == true) goto L47;
        float r6 = r13.getRawY() - this.t;
        float r7 = r13.getRawX() - this.s;
        if (r7 == 0.0d) goto L18;
    L19:
        MotionEvent r8 = this.n;
        if (r8 == null) goto L64;
        b r9 = g(r14, r7, r6, r8);
        if (r9 == null) goto L47;
        r15.setTransition(r9);
        RectF r1 = b.m(this.c).j(this.a, r0);
        if (r1 != null) goto L27;
    L29:
        this.p = r5;
        b.m(this.c).q(this.s, this.t);
        goto L47
    L27:
        if (r1.contains(this.n.getX(), this.n.getY()) == true) goto L29;
        r5 = true;
        goto L29
    L64:
        return;
    L18:
        if (r6 != 0.0d) goto L19;
        return;
    L47:
        if (this.o == false) goto L49;
        return;
    L49:
        b r2 = this.c;
        if (r2 != null) goto L52;
    L56:
        this.s = r13.getRawX();
        this.t = r13.getRawY();
        if (r13.getAction() != 1) goto L66;
        MotionLayout.f r18 = this.q;
        if (r18 == null) goto L67;
        r18.a();
        this.q = null;
        int r19 = r15.f;
        if (r19 == (-1)) goto L68;
        f(r15, r19);
        return;
    L68:
        return;
    L67:
        return;
    L66:
        return;
    L52:
        if (b.m(r2) == null) goto L56;
        if (this.p == true) goto L56;
        b.m(this.c).l(r13, this.q, r14, this);
        goto L56
    }

    void J(MotionLayout r5) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r1 >= this.h.size()) goto L11;
        int r2 = this.h.keyAt(r1);
        if (A(r2) == true) goto L7;
        I(r2);
        r1 = r1 + 1;
        goto L4
    L7:
        Log.e("MotionScene", "Cannot be derived from yourself");
        return;
    L11:
        if (r0 >= this.h.size()) goto L13;
        this.h.valueAt(r0).G(r5);
        r0 = r0 + 1;
        goto L11
    }

    public void K(int r2) {
        b r0 = this.c;
        if (r0 == null) goto L5;
        r0.D(r2);
        return;
    L5:
        this.l = r2;
    }

    public void L(boolean r2) {
        this.r = r2;
        b r3 = this.c;
        if (r3 != null) goto L5;
        return;
    L5:
        if (b.m(r3) == null) goto L9;
        b.m(this.c).p(this.r);
        return;
    }

    void M(int r7, int r8) {
        androidx.constraintlayout.widget.d r0 = this.b;
        if (r0 == null) goto L11;
        int r1 = r0.c(r7, -1, -1);
        if (r1 != (-1)) goto L8;
        r1 = r7;
    L8:
        int r2 = this.b.c(r8, -1, -1);
        if (r2 != (-1)) goto L13;
    L12:
        r2 = r8;
    L13:
        Iterator<b> r3 = this.e.iterator();
    L15:
        if (r3.hasNext() == false) goto L30;
        b r4 = r3.next();
        if (b.a(r4) != r2) goto L21;
        if (b.c(r4) != r1) goto L21;
    L24:
        this.c = r4;
        if (r4 != null) goto L27;
        return;
    L27:
        if (b.m(r4) == null) goto L54;
        b.m(this.c).p(this.r);
        return;
    L54:
        return;
    L21:
        if (b.a(r4) != r8) goto L15;
        if (b.c(r4) != r7) goto L15;
    L30:
        b r9 = this.f;
        Iterator<b> r5 = this.g.iterator();
    L32:
        if (r5.hasNext() == false) goto L36;
        b r6 = r5.next();
        if (b.a(r6) != r8) goto L32;
        r9 = r6;
        goto L32
    L36:
        b r10 = new b(this, r9);
        b.d(r10, r1);
        b.b(r10, r2);
        if (r1 == (-1)) goto L39;
        this.e.add(r10);
    L39:
        this.c = r10;
        return;
    L11:
        r1 = r7;
        goto L12
    }

    public void N(b r2) {
        this.c = r2;
        if (r2 != null) goto L5;
        return;
    L5:
        if (b.m(r2) == null) goto L9;
        b.m(this.c).p(this.r);
        return;
    }

    void O() {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (b.m(r0) == null) goto L9;
        b.m(this.c).r();
        return;
    }

    boolean Q() {
        Iterator<b> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (b.m(r0.next()) == null) goto L4;
        return true;
    L8:
        b r1 = this.c;
        if (r1 != null) goto L11;
    L13:
        return false;
    L11:
        if (b.m(r1) == null) goto L13;
        return true;
    }

    public void e(MotionLayout r5, int r6) {
        Iterator<b> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        b r1 = r0.next();
        if (b.p(r1).size() <= 0) goto L4;
        Iterator r2 = b.p(r1).iterator();
    L9:
        if (r2.hasNext() == false) goto L4;
        ((b.a) r2.next()).c(r5);
        goto L9
    L11:
        Iterator<b> r3 = this.g.iterator();
    L13:
        if (r3.hasNext() == false) goto L20;
        b r4 = r3.next();
        if (b.p(r4).size() <= 0) goto L13;
        Iterator r7 = b.p(r4).iterator();
    L18:
        if (r7.hasNext() == false) goto L13;
        ((b.a) r7.next()).c(r5);
        goto L18
    L20:
        Iterator<b> r8 = this.e.iterator();
    L22:
        if (r8.hasNext() == false) goto L29;
        b r9 = r8.next();
        if (b.p(r9).size() <= 0) goto L22;
        Iterator r10 = b.p(r9).iterator();
    L27:
        if (r10.hasNext() == false) goto L22;
        ((b.a) r10.next()).a(r5, r6, r9);
        goto L27
    L29:
        Iterator<b> r11 = this.g.iterator();
    L31:
        if (r11.hasNext() == false) goto L38;
        b r12 = r11.next();
        if (b.p(r12).size() <= 0) goto L31;
        Iterator r13 = b.p(r12).iterator();
    L36:
        if (r13.hasNext() == false) goto L31;
        ((b.a) r13.next()).a(r5, r6, r12);
        goto L36
    }

    boolean f(MotionLayout r8, int r9) {
        if (B() == false) goto L6;
        return false;
    L6:
        if (this.d == false) goto L8;
        return false;
    L8:
        Iterator<b> r0 = this.e.iterator();
    L10:
        if (r0.hasNext() == false) goto L39;
        b r2 = r0.next();
        if (b.r(r2) == 0) goto L10;
        if (this.c == r2) goto L10;
        if (r9 != b.c(r2)) goto L29;
        if (b.r(r2) == 4) goto L23;
        if (b.r(r2) != 2) goto L29;
    L23:
        MotionLayout.TransitionState r10 = MotionLayout.TransitionState.FINISHED;
        r8.setState(r10);
        r8.setTransition(r2);
        if (b.r(r2) != 4) goto L26;
        r8.z4();
        r8.setState(MotionLayout.TransitionState.SETUP);
        r8.setState(MotionLayout.TransitionState.MOVING);
    L27:
        return true;
    L26:
        r8.setProgress(1.0f);
        r8.X3(true);
        r8.setState(MotionLayout.TransitionState.SETUP);
        r8.setState(MotionLayout.TransitionState.MOVING);
        r8.setState(r10);
        r8.p4();
    L29:
        if (r9 != b.a(r2)) goto L10;
        if (b.r(r2) == 3) goto L34;
        if (b.r(r2) != 1) goto L10;
    L34:
        MotionLayout.TransitionState r11 = MotionLayout.TransitionState.FINISHED;
        r8.setState(r11);
        r8.setTransition(r2);
        if (b.r(r2) != 3) goto L37;
        r8.A4();
        r8.setState(MotionLayout.TransitionState.SETUP);
        r8.setState(MotionLayout.TransitionState.MOVING);
    L38:
        return true;
    L37:
        r8.setProgress(0.0f);
        r8.X3(true);
        r8.setState(MotionLayout.TransitionState.SETUP);
        r8.setState(MotionLayout.TransitionState.MOVING);
        r8.setState(r11);
        r8.p4();
        goto L38
    L39:
        return false;
    }

    public b g(int r9, float r10, float r11, MotionEvent r12) {
        if (r9 == (-1)) goto L33;
        List<b> r0 = z(r9);
        float r1 = 0.0f;
        b r2 = null;
        RectF r3 = new RectF();
        Iterator<b> r4 = r0.iterator();
    L6:
        if (r4.hasNext() == false) goto L31;
        b r5 = r4.next();
        if (b.q(r5) == true) goto L6;
        if (b.m(r5) == null) goto L6;
        b.m(r5).p(this.r);
        RectF r6 = b.m(r5).j(this.a, r3);
        if (r6 == null) goto L18;
        if (r12 == null) goto L18;
        if (r6.contains(r12.getX(), r12.getY()) == false) goto L6;
    L18:
        RectF r7 = b.m(r5).j(this.a, r3);
        if (r7 == null) goto L24;
        if (r12 == null) goto L24;
        if (r7.contains(r12.getX(), r12.getY()) == false) goto L6;
    L24:
        float r8 = b.m(r5).a(r10, r11);
        if (b.a(r5) != r9) goto L27;
        float r13 = -1.0f;
    L28:
        float r14 = r8 * r13;
        if (r14 <= r1) goto L6;
        r2 = r5;
        r1 = r14;
        goto L6
    L27:
        r13 = 1.1f;
        goto L28
    L31:
        return r2;
    L33:
        return this.c;
    }

    public int h() {
        b r0 = this.c;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return b.k(r0);
    }

    androidx.constraintlayout.widget.b i(int r2) {
        return j(r2, -1, -1);
    }

    androidx.constraintlayout.widget.b j(int r4, int r5, int r6) {
        if (this.k == false) goto L5;
        System.out.println("id " + r4);
        System.out.println("size " + this.h.size());
    L5:
        androidx.constraintlayout.widget.d r0 = this.b;
        if (r0 == null) goto L11;
        int r7 = r0.c(r4, r5, r6);
        if (r7 == (-1)) goto L11;
        r4 = r7;
    L11:
        if (this.h.get(r4) != null) goto L15;
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + androidx.constraintlayout.motion.widget.a.b(this.a.getContext(), r4) + " In MotionScene");
        SparseArray<androidx.constraintlayout.widget.b> r8 = this.h;
        androidx.constraintlayout.widget.b r9 = r8.get(r8.keyAt(0));
    L14:
        return r9;
    L15:
        r9 = this.h.get(r4);
        goto L14
    }

    public int[] k() {
        int r0 = this.h.size();
        int[] r1 = new int[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = this.h.keyAt(r2);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public ArrayList<b> l() {
        return this.e;
    }

    public int m() {
        b r0 = this.c;
        if (r0 == null) goto L7;
        return b.j(r0);
    L7:
        return this.l;
    }

    int n() {
        b r0 = this.c;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return b.a(r0);
    }

    public Interpolator p() {
        int r0 = b.g(this.c);
        if (r0 == (-2)) goto L30;
        if (r0 == (-1)) goto L28;
        if (r0 == 0) goto L26;
        if (r0 == 1) goto L24;
        if (r0 == 2) goto L22;
        if (r0 == 4) goto L20;
        if (r0 == 5) goto L18;
        return null;
    L18:
        return new BounceInterpolator();
    L20:
        return new AnticipateInterpolator();
    L22:
        return new DecelerateInterpolator();
    L24:
        return new AccelerateInterpolator();
    L26:
        return new AccelerateDecelerateInterpolator();
    L28:
        return new a(this, androidx.constraintlayout.motion.utils.c.c(b.h(this.c)));
    L30:
        return AnimationUtils.loadInterpolator(this.a.getContext(), b.i(this.c));
    }

    public void q(n r3) {
        b r0 = this.c;
        if (r0 != null) goto L11;
        b r1 = this.f;
        if (r1 == null) goto L10;
        Iterator r2 = b.f(r1).iterator();
    L8:
        if (r2.hasNext() == false) goto L18;
        ((h) r2.next()).a(r3);
        goto L8
    L18:
        return;
    L10:
        return;
    L11:
        Iterator r4 = b.f(r0).iterator();
    L13:
        if (r4.hasNext() == false) goto L15;
        ((h) r4.next()).a(r3);
        goto L13
    }

    float r() {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        if (b.m(r0) != null) goto L7;
        return 0.0f;
    L7:
        return b.m(this.c).f();
    }

    float s() {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        if (b.m(r0) != null) goto L7;
        return 0.0f;
    L7:
        return b.m(this.c).g();
    }

    boolean t() {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (b.m(r0) != null) goto L7;
        return false;
    L7:
        return b.m(this.c).h();
    }

    float u(float r2, float r3) {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        if (b.m(r0) != null) goto L7;
        return 0.0f;
    L7:
        return b.m(this.c).i(r2, r3);
    }

    public float w() {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return b.l(r0);
    }

    int x() {
        b r0 = this.c;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return b.c(r0);
    }

    public b y(int r4) {
        Iterator<b> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        b r1 = r0.next();
        if (b.o(r1) != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    public List<b> z(int r5) {
        int r6 = v(r5);
        ArrayList r0 = new ArrayList();
        Iterator<b> r1 = this.e.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        b r2 = r1.next();
        if (b.c(r2) == r6) goto L9;
        if (b.a(r2) != r6) goto L4;
    L9:
        r0.add(r2);
        goto L4
    L10:
        return r0;
    }
}
