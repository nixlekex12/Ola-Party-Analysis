package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class l extends c {
    private int g;
    private String h;
    private int i;
    private String j;
    private String k;
    private int l;
    private int m;
    private View n;
    float o;
    private boolean p;
    private boolean q;
    private boolean r;
    private float s;
    private Method t;
    private Method u;
    private Method v;
    private float w;
    private boolean x;
    RectF y;
    RectF z;

    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray r0 = new SparseIntArray();
            a = r0;
            r0.append(0, 8);
            a.append(4, 4);
            a.append(5, 1);
            a.append(6, 2);
            a.append(1, 7);
            a.append(7, 6);
            a.append(9, 5);
            a.append(3, 9);
            a.append(2, 10);
            a.append(8, 11);
        }

        public static void a(l r4, TypedArray r5, Context r6) {
            int r7 = r5.getIndexCount();
            int r0 = 0;
        L3:
            if (r0 >= r7) goto L27;
            int r1 = r5.getIndex(r0);
            switch(a.get(r1)) {
                case 1: goto L24;
                case 2: goto L23;
                case 3: goto L25;
                case 4: goto L22;
                case 5: goto L21;
                case 6: goto L20;
                case 7: goto L12;
                case 8: goto L10;
                case 9: goto L9;
                case 10: goto L8;
                case 11: goto L7;
                default: goto L25;
            };
        L7:
            l.q(r4, r5.getResourceId(r1, l.p(r4)));
            goto L25
        L8:
            l.o(r4, r5.getBoolean(r1, l.n(r4)));
        L26:
            r0 = r0 + 1;
            goto L3
        L9:
            l.m(r4, r5.getResourceId(r1, l.l(r4)));
            goto L26
        L10:
            int r2 = r5.getInteger(r1, r4.a);
            r4.a = r2;
            l.f(r4, (r2 + 0.5f) / 100.0f);
            goto L26
        L20:
            l.k(r4, r5.getResourceId(r1, l.j(r4)));
            goto L26
        L21:
            r4.o = r5.getFloat(r1, r4.o);
            goto L26
        L22:
            l.i(r4, r5.getString(r1));
            goto L26
        L23:
            l.h(r4, r5.getString(r1));
            goto L26
        L24:
            l.g(r4, r5.getString(r1));
        L25:
            Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(r1) + "   " + a.get(r1));
            goto L26
        L12:
            if (MotionLayout.r0 == false) goto L17;
            int r3 = r5.getResourceId(r1, r4.b);
            r4.b = r3;
            if (r3 != (-1)) goto L26;
        L18:
            r4.c = r5.getString(r1);
            goto L26
        L17:
            if (r5.peekValue(r1).type == 3) goto L18;
            r4.b = r5.getResourceId(r1, r4.b);
            goto L26
        }
    }

    public l() {
        this.g = -1;
        int r0 = c.f;
        this.i = r0;
        this.l = r0;
        this.m = r0;
        this.o = 0.1f;
        this.p = true;
        this.q = true;
        this.r = true;
        this.s = Float.NaN;
        this.y = new RectF();
        this.z = new RectF();
        this.d = 5;
        this.e = new HashMap();
    }

    static /* synthetic */ float f(l r0, float r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ String g(l r0, String r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ String h(l r0, String r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ String i(l r0, String r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ int j(l r0) {
        return r0.l;
    }

    static /* synthetic */ int k(l r0, int r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ int l(l r0) {
        return r0.m;
    }

    static /* synthetic */ int m(l r0, int r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean n(l r0) {
        return r0.x;
    }

    static /* synthetic */ boolean o(l r0, boolean r1) {
        r0.x = r1;
        return r1;
    }

    static /* synthetic */ int p(l r0) {
        return r0.i;
    }

    static /* synthetic */ int q(l r0, int r1) {
        r0.i = r1;
        return r1;
    }

    private void s(RectF r2, View r3, boolean r4) {
        r2.top = r3.getTop();
        r2.bottom = r3.getBottom();
        r2.left = r3.getLeft();
        r2.right = r3.getRight();
        if (r4 == false) goto L6;
        r3.getMatrix().mapRect(r2);
        return;
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void a(HashMap<String, r> r1) {
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void b(HashSet<String> r1) {
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void c(Context r2, AttributeSet r3) {
        a.a(this, r2.obtainStyledAttributes(r3, new int[]{R.attr.framePosition, R.attr.motionTarget, R.attr.motion_postLayoutCollision, R.attr.motion_triggerOnCollision, R.attr.onCross, R.attr.onNegativeCross, R.attr.onPositiveCross, R.attr.triggerId, R.attr.triggerReceiver, R.attr.triggerSlack}), r2);
    }

    public void r(float r11, View r12) {
        boolean r2 = true;
        if (this.m == c.f) goto L28;
        if (this.n != null) goto L7;
        this.n = ((ViewGroup) r12.getParent()).findViewById(this.m);
    L7:
        s(this.y, this.n, this.x);
        s(this.z, r12, this.x);
        if (this.y.intersect(this.z) == false) goto L19;
        if (this.p == false) goto L12;
        this.p = false;
        boolean r0 = true;
    L14:
        if (this.r == false) goto L16;
        this.r = false;
        boolean r1 = true;
    L17:
        this.q = true;
        r2 = r1;
        boolean r3 = false;
    L61:
        this.w = r11;
        if (r3 == true) goto L65;
        if (r0 == true) goto L65;
        if (r2 == true) goto L65;
    L67:
        if (this.i == c.f) goto L71;
        r12 = ((MotionLayout) r12.getParent()).findViewById(this.i);
    L71:
        if (r3 == true) goto L73;
    L82:
        if (r2 == true) goto L84;
    L93:
        if (r0 == true) goto L95;
        return;
    L95:
        if (this.h != null) goto L97;
        return;
    L97:
        if (this.t == null) goto L109;
    L107:
        this.t.invoke(r12, new Object[0]);     // Catch: Exception -> L103
        return;
    L103:
        Log.e("KeyTrigger", "Exception in call \"" + this.h + "\"on class " + r12.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.c(r12));
        return;
    L109:
        this.t = r12.getClass().getMethod(this.h, new Class[0]);     // Catch: NoSuchMethodException -> L100
    L100:
        Log.e("KeyTrigger", "Could not find method \"" + this.h + "\"on class " + r12.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.c(r12));
        goto L107
    L84:
        if (this.k == null) goto L93;
        if (this.v == null) goto L115;
    L113:
        this.v.invoke(r12, new Object[0]);     // Catch: Exception -> L92
    L92:
        Log.e("KeyTrigger", "Exception in call \"" + this.k + "\"on class " + r12.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.c(r12));
        goto L93
    L115:
        this.v = r12.getClass().getMethod(this.k, new Class[0]);     // Catch: NoSuchMethodException -> L89
    L89:
        Log.e("KeyTrigger", "Could not find method \"" + this.k + "\"on class " + r12.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.c(r12));
        goto L113
    L73:
        if (this.j == null) goto L82;
        if (this.u != null) goto L111;
        this.u = r12.getClass().getMethod(this.j, new Class[0]);     // Catch: NoSuchMethodException -> L78
    L78:
        Log.e("KeyTrigger", "Could not find method \"" + this.j + "\"on class " + r12.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.c(r12));
    L111:
        this.u.invoke(r12, new Object[0]);     // Catch: Exception -> L81
    L81:
        Log.e("KeyTrigger", "Exception in call \"" + this.j + "\"on class " + r12.getClass().getSimpleName() + " " + androidx.constraintlayout.motion.widget.a.c(r12));
    L65:
        ((MotionLayout) r12.getParent()).d4(this.l, r2, r11);
        goto L67
    L16:
        r1 = false;
        goto L17
    L12:
        r0 = false;
        goto L14
    L19:
        if (this.p == true) goto L21;
        this.p = true;
        r0 = true;
    L23:
        if (this.q == false) goto L25;
        this.q = false;
        r3 = true;
    L26:
        this.r = true;
    L60:
        r2 = false;
        goto L61
    L25:
        r3 = false;
        goto L26
    L21:
        r0 = false;
        goto L23
    L28:
        if (this.p == false) goto L33;
        float r4 = this.s;
        if (((r11 - r4) * (this.w - r4)) >= 0.0f) goto L35;
        this.p = false;
        r0 = true;
    L37:
        if (this.q == false) goto L44;
        float r5 = this.s;
        float r6 = r11 - r5;
        if (((this.w - r5) * r6) < 0.0f) goto L41;
    L46:
        boolean r7 = false;
    L48:
        if (this.r == false) goto L57;
        float r8 = this.s;
        float r9 = r11 - r8;
        if (((this.w - r8) * r9) < 0.0f) goto L52;
    L54:
        r2 = false;
    L55:
        r3 = r7;
        goto L61
    L52:
        if (r9 <= 0.0f) goto L54;
        this.r = false;
        goto L55
    L57:
        if (Math.abs(r11 - this.s) <= this.o) goto L59;
        this.r = true;
    L59:
        r3 = r7;
        goto L60
    L41:
        if (r6 >= 0.0f) goto L46;
        this.q = false;
        r7 = true;
        goto L48
    L44:
        if (Math.abs(r11 - this.s) <= this.o) goto L46;
        this.q = true;
    L35:
        r0 = false;
        goto L37
    L33:
        if (Math.abs(r11 - this.s) <= this.o) goto L35;
        this.p = true;
        goto L35
    }
}
