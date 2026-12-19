package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.b3;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
@RestrictTo
public abstract class v {

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ ArrayList c;
        final /* synthetic */ ArrayList d;
        final /* synthetic */ ArrayList f;
        final /* synthetic */ v g;

        a(v r1, int r2, ArrayList r3, ArrayList r4, ArrayList r5, ArrayList r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = 0;
        L4:
            if (r0 >= this.a) goto L6;
            ViewCompat.Z0((View) this.b.get(r0), (String) this.c.get(r0));
            ViewCompat.Z0((View) this.d.get(r0), (String) this.f.get(r0));
            r0 = r0 + 1;
            goto L4
        }
    }

    class b implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ Map b;
        final /* synthetic */ v c;

        b(v r1, ArrayList r2, Map r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.a.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            View r2 = (View) this.a.get(r1);
            String r3 = ViewCompat.Q(r2);
            if (r3 == null) goto L7;
            ViewCompat.Z0(r2, v.i(this.b, r3));
        L7:
            r1 = r1 + 1;
            goto L3
        }
    }

    class c implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ Map b;
        final /* synthetic */ v c;

        c(v r1, ArrayList r2, Map r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = this.a.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            View r2 = (View) this.a.get(r1);
            String r3 = ViewCompat.Q(r2);
            ViewCompat.Z0(r2, (String) this.b.get(r3));
            r1 = r1 + 1;
            goto L3
        }
    }

    public v() {
    }

    protected static void d(List<View> r6, View r7) {
        int r0 = r6.size();
        if (h(r6, r7, r0) == false) goto L6;
        return;
    L6:
        if (ViewCompat.Q(r7) == null) goto L8;
        r6.add(r7);
    L8:
        int r8 = r0;
    L10:
        if (r8 >= r6.size()) goto L22;
        View r1 = r6.get(r8);
        if ((r1 instanceof ViewGroup) == false) goto L21;
        ViewGroup r2 = (ViewGroup) r1;
        int r3 = r2.getChildCount();
        int r4 = 0;
    L14:
        if (r4 >= r3) goto L21;
        View r5 = r2.getChildAt(r4);
        if (h(r6, r5, r0) == true) goto L20;
        if (ViewCompat.Q(r5) == null) goto L20;
        r6.add(r5);
    L20:
        r4 = r4 + 1;
    L21:
        r8 = r8 + 1;
        goto L10
    }

    private static boolean h(List<View> r3, View r4, int r5) {
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L9;
        if (r3.get(r1) == r4) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    static String i(Map<String, String> r2, String r3) {
        Iterator<Map.Entry<String, String>> r4 = r2.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<String, String> r0 = r4.next();
        if (r3.equals(r0.getValue()) == false) goto L4;
        return r0.getKey();
    L9:
        return null;
    }

    protected static boolean l(List r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public abstract void A(Object r1, ArrayList<View> r2, ArrayList<View> r3);

    public abstract Object B(Object r1);

    public abstract void a(Object r1, View r2);

    public abstract void b(Object r1, ArrayList<View> r2);

    public abstract void c(ViewGroup r1, Object r2);

    public abstract boolean e(Object r1);

    void f(ArrayList<View> r4, View r5) {
        if (r5.getVisibility() != 0) goto L15;
        boolean r0 = r5 instanceof ViewGroup;
        View r6 = r5;
        if (r0 == false) goto L12;
        ViewGroup r7 = (ViewGroup) r5;
        boolean r1 = b3.a(r7);
        r6 = r7;
        if (r1 == true) goto L12;
        int r2 = r7.getChildCount();
        int r3 = 0;
    L10:
        if (r3 >= r2) goto L16;
        f(r4, r7.getChildAt(r3));
        r3 = r3 + 1;
        goto L10
    L16:
        return;
    L12:
        r4.add(r6);
        return;
    }

    public abstract Object g(Object r1);

    void j(Map<String, View> r4, @NonNull View r5) {
        if (r5.getVisibility() != 0) goto L12;
        String r0 = ViewCompat.Q(r5);
        if (r0 == null) goto L8;
        r4.put(r0, r5);
    L8:
        if ((r5 instanceof ViewGroup) == false) goto L14;
        ViewGroup r6 = (ViewGroup) r5;
        int r1 = r6.getChildCount();
        int r2 = 0;
    L10:
        if (r2 >= r1) goto L15;
        j(r4, r6.getChildAt(r2));
        r2 = r2 + 1;
        goto L10
    L15:
        return;
    L14:
        return;
    }

    protected void k(View r5, Rect r6) {
        if (ViewCompat.a0(r5) == true) goto L5;
        return;
    L5:
        RectF r0 = new RectF();
        r0.set(0.0f, 0.0f, r5.getWidth(), r5.getHeight());
        r5.getMatrix().mapRect(r0);
        r0.offset(r5.getLeft(), r5.getTop());
        Object r1 = r5.getParent();
    L7:
        if ((r1 instanceof View) == false) goto L9;
        View r2 = (View) r1;
        r0.offset(-r2.getScrollX(), -r2.getScrollY());
        r2.getMatrix().mapRect(r0);
        r0.offset(r2.getLeft(), r2.getTop());
        r1 = r2.getParent();
        goto L7
    L9:
        int[] r3 = new int[2];
        r5.getRootView().getLocationOnScreen(r3);
        r0.offset(r3[0], r3[1]);
        r6.set(Math.round(r0.left), Math.round(r0.top), Math.round(r0.right), Math.round(r0.bottom));
    }

    public abstract Object m(Object r1, Object r2, Object r3);

    public abstract Object n(Object r1, Object r2, Object r3);

    ArrayList<String> o(ArrayList<View> r6) {
        ArrayList<String> r0 = new ArrayList();
        int r1 = r6.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        View r3 = r6.get(r2);
        r0.add(ViewCompat.Q(r3));
        ViewCompat.Z0(r3, null);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    public abstract void p(Object r1, View r2);

    public abstract void q(Object r1, ArrayList<View> r2, ArrayList<View> r3);

    public abstract void r(Object r1, View r2, ArrayList<View> r3);

    void s(ViewGroup r2, ArrayList<View> r3, Map<String, String> r4) {
        x0.a(r2, new c(this, r3, r4));
    }

    public abstract void t(Object r1, Object r2, ArrayList<View> r3, Object r4, ArrayList<View> r5, Object r6, ArrayList<View> r7);

    public abstract void u(Object r1, Rect r2);

    public abstract void v(Object r1, View r2);

    public void w(@NonNull Fragment r1, @NonNull Object r2, @NonNull androidx.core.os.a r3, @NonNull Runnable r4) {
        r4.run();
    }

    void x(View r2, ArrayList<View> r3, Map<String, String> r4) {
        x0.a(r2, new b(this, r3, r4));
    }

    void y(View r9, ArrayList<View> r10, ArrayList<View> r11, ArrayList<String> r12, Map<String, String> r13) {
        int r2 = r11.size();
        ArrayList r6 = new ArrayList();
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L14;
        View r3 = r10.get(r1);
        String r4 = ViewCompat.Q(r3);
        r6.add(r4);
        if (r4 == null) goto L13;
        ViewCompat.Z0(r3, null);
        String r5 = r13.get(r4);
        int r7 = 0;
    L8:
        if (r7 >= r2) goto L13;
        if (r5.equals(r12.get(r7)) == true) goto L11;
        r7 = r7 + 1;
        goto L8
    L11:
        ViewCompat.Z0(r11.get(r7), r4);
    L13:
        r1 = r1 + 1;
        goto L3
    L14:
        x0.a(r9, new a(this, r2, r11, r12, r10, r6));
    }

    public abstract void z(Object r1, View r2, ArrayList<View> r3);
}
