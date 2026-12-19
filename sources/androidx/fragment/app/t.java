package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class t {
    private static final int[] a = null;
    static final v b = null;
    static final v c = null;

    class a implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ Fragment b;
        final /* synthetic */ androidx.core.os.a c;

        a(g r1, Fragment r2, androidx.core.os.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ ArrayList a;

        b(ArrayList r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.A(this.a, 4);
        }
    }

    class c implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ Fragment b;
        final /* synthetic */ androidx.core.os.a c;

        c(g r1, Fragment r2, androidx.core.os.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, this.c);
        }
    }

    class d implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ v b;
        final /* synthetic */ View c;
        final /* synthetic */ Fragment d;
        final /* synthetic */ ArrayList f;
        final /* synthetic */ ArrayList g;
        final /* synthetic */ ArrayList h;
        final /* synthetic */ Object i;

        d(Object r1, v r2, View r3, Fragment r4, ArrayList r5, ArrayList r6, ArrayList r7, Object r8) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.a;
            if (r0 == null) goto L6;
            this.b.p(r0, this.c);
            ArrayList<View> r1 = t.k(this.b, this.a, this.d, this.f, this.c);
            this.g.addAll(r1);
        L6:
            if (this.h != null) goto L8;
            return;
        L8:
            if (this.i == null) goto L10;
            ArrayList<View> r2 = new ArrayList();
            r2.add(this.c);
            this.b.q(this.i, this.h, r2);
        L10:
            this.h.clear();
            this.h.add(this.c);
        }
    }

    class e implements Runnable {
        final /* synthetic */ Fragment a;
        final /* synthetic */ Fragment b;
        final /* synthetic */ boolean c;
        final /* synthetic */ androidx.collection.a d;
        final /* synthetic */ View f;
        final /* synthetic */ v g;
        final /* synthetic */ Rect h;

        e(Fragment r1, Fragment r2, boolean r3, androidx.collection.a r4, View r5, v r6, Rect r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.f(this.a, this.b, this.c, this.d, false);
            View r0 = this.f;
            if (r0 == null) goto L6;
            this.g.k(r0, this.h);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ v a;
        final /* synthetic */ androidx.collection.a b;
        final /* synthetic */ Object c;
        final /* synthetic */ h d;
        final /* synthetic */ ArrayList f;
        final /* synthetic */ View g;
        final /* synthetic */ Fragment h;
        final /* synthetic */ Fragment i;
        final /* synthetic */ boolean j;
        final /* synthetic */ ArrayList k;
        final /* synthetic */ Object l;
        final /* synthetic */ Rect m;

        f(v r1, androidx.collection.a r2, Object r3, h r4, ArrayList r5, View r6, Fragment r7, Fragment r8, boolean r9, ArrayList r10, Object r11, Rect r12) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
            this.j = r9;
            this.k = r10;
            this.l = r11;
            this.m = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.collection.a<String, View> r0 = t.h(this.a, this.b, this.c, this.d);
            if (r0 == null) goto L5;
            this.f.addAll(r0.values());
            this.f.add(this.g);
        L5:
            t.f(this.h, this.i, this.j, r0, false);
            Object r1 = this.c;
            if (r1 == null) goto L11;
            this.a.A(r1, this.k, this.f);
            View r2 = t.s(r0, this.d, this.l, this.j);
            if (r2 == null) goto L12;
            this.a.k(r2, this.m);
            return;
        L12:
            return;
        }
    }

    interface g {
        void a(@NonNull Fragment r1, @NonNull androidx.core.os.a r2);

        void b(@NonNull Fragment r1, @NonNull androidx.core.os.a r2);
    }

    static class h {
        public Fragment a;
        public boolean b;
        public androidx.fragment.app.a c;
        public Fragment d;
        public boolean e;
        public androidx.fragment.app.a f;

        h() {
        }
    }

    static {
        a = new int[]{0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};
        b = new u();
        c = w();
    }

    static void A(ArrayList<View> r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        int r0 = r2.size() - 1;
    L5:
        if (r0 < 0) goto L7;
        r2.get(r0).setVisibility(r3);
        r0 = r0 - 1;
        goto L5
    }

    static void B(@NonNull Context r7, @NonNull androidx.fragment.app.e r8, ArrayList<androidx.fragment.app.a> r9, ArrayList<Boolean> r10, int r11, int r12, boolean r13, g r14) {
        SparseArray r0 = new SparseArray();
        int r1 = r11;
    L3:
        if (r1 >= r12) goto L10;
        androidx.fragment.app.a r2 = r9.get(r1);
        if (r10.get(r1).booleanValue() == false) goto L7;
        e(r2, r0, r13);
    L8:
        r1 = r1 + 1;
        goto L3
    L7:
        c(r2, r0, r13);
        goto L8
    L10:
        if (r0.size() == 0) goto L22;
        View r3 = new View(r7);
        int r15 = r0.size();
        int r4 = 0;
    L12:
        if (r4 >= r15) goto L31;
        int r5 = r0.keyAt(r4);
        androidx.collection.a<String, String> r6 = d(r5, r9, r10, r11, r12);
        h r16 = (h) r0.valueAt(r4);
        if (r8.d() == false) goto L21;
        ViewGroup r17 = (ViewGroup) r8.c(r5);
        if (r17 == null) goto L21;
        if (r13 == false) goto L20;
        o(r17, r16, r3, r6, r14);
        goto L21
    L20:
        n(r17, r16, r3, r6, r14);
    L21:
        r4 = r4 + 1;
        goto L12
    L31:
        return;
    }

    private static void a(ArrayList<View> r3, androidx.collection.a<String, View> r4, Collection<String> r5) {
        int r0 = r4.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        View r1 = r4.p(r0);
        if (r5.contains(ViewCompat.Q(r1)) == false) goto L7;
        r3.add(r1);
    L7:
        r0 = r0 - 1;
        goto L3
    }

    private static void b(androidx.fragment.app.a r8, s.a r9, SparseArray<h> r10, boolean r11, boolean r12) {
        Fragment r0 = r9.b;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.mContainerId;
        if (r1 != 0) goto L8;
        return;
    L8:
        if (r11 == false) goto L10;
        int r13 = a[r9.a];
    L11:
        boolean r2 = false;
        boolean r3 = true;
        if (r13 != 1) goto L14;
    L63:
        if (r12 == false) goto L66;
        boolean r14 = r0.mIsNewlyAdded;
    L71:
        r2 = r14;
        boolean r15 = false;
    L24:
        boolean r4 = false;
    L72:
        h r5 = r10.get(r1);
        if (r2 == false) goto L76;
        r5 = p(r5, r10, r1);
        r5.a = r0;
        r5.b = r11;
        r5.c = r8;
    L76:
        if (r12 == true) goto L85;
        if (r3 == false) goto L85;
        if (r5 == null) goto L83;
        if (r5.d != r0) goto L83;
        r5.d = null;
    L83:
        if (r8.r == true) goto L85;
        FragmentManager r6 = r8.t;
        p r7 = r6.createOrGetFragmentStateManager(r0);
        r6.getFragmentStore().q(r7);
        r6.moveToState(r0);
    L85:
        if (r4 == false) goto L90;
        if (r5 != null) goto L88;
    L89:
        r5 = p(r5, r10, r1);
        r5.d = r0;
        r5.e = r11;
        r5.f = r8;
        goto L90
    L88:
        if (r5.d == null) goto L89;
    L90:
        if (r12 == true) goto L97;
        if (r15 == false) goto L98;
        if (r5 != null) goto L94;
        return;
    L94:
        if (r5.a != r0) goto L100;
        r5.a = null;
        return;
    L100:
        return;
    L98:
        return;
    L97:
        return;
    L66:
        if (r0.mAdded == false) goto L68;
    L70:
        r14 = false;
        goto L71
    L68:
        if (r0.mHidden == true) goto L70;
    L69:
        r14 = true;
        goto L71
    L14:
        if (r13 != 3) goto L16;
    L47:
        boolean r16 = r0.mAdded;
        if (r12 == false) goto L58;
        if (r16 == true) goto L57;
        View r17 = r0.mView;
        if (r17 == null) goto L57;
        if (r17.getVisibility() != 0) goto L57;
        if (r0.mPostponedAlpha < 0.0f) goto L57;
    L56:
        boolean r18 = true;
    L62:
        r4 = r18;
        r15 = true;
        r3 = false;
    L57:
        r18 = false;
        goto L62
    L58:
        if (r16 == false) goto L57;
        if (r0.mHidden == true) goto L57;
    L16:
        if (r13 != 4) goto L18;
        if (r12 == false) goto L43;
        if (r0.mHiddenChanged == false) goto L57;
        if (r0.mAdded == false) goto L57;
        if (r0.mHidden == false) goto L57;
    L43:
        if (r0.mAdded == false) goto L57;
        if (r0.mHidden == true) goto L57;
    L18:
        if (r13 != 5) goto L20;
        if (r12 == true) goto L27;
        r14 = r0.mHidden;
        goto L71
    L27:
        if (r0.mHiddenChanged == false) goto L70;
        if (r0.mHidden == true) goto L70;
        if (r0.mAdded == false) goto L70;
    L20:
        if (r13 == 6) goto L47;
        if (r13 == 7) goto L63;
        r15 = false;
        r3 = false;
        goto L24
    L10:
        r13 = r9.a;
        goto L11
    }

    public static void c(androidx.fragment.app.a r4, SparseArray<h> r5, boolean r6) {
        int r0 = r4.c.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        b(r4, r4.c.get(r2), r5, false, r6);
        r2 = r2 + 1;
        goto L3
    }

    private static androidx.collection.a<String, String> d(int r9, ArrayList<androidx.fragment.app.a> r10, ArrayList<Boolean> r11, int r12, int r13) {
        androidx.collection.a<String, String> r0 = new androidx.collection.a();
        int r14 = r13 - 1;
    L3:
        if (r14 < r12) goto L21;
        androidx.fragment.app.a r1 = r10.get(r14);
        if (r1.B(r9) == false) goto L20;
        boolean r2 = r11.get(r14).booleanValue();
        ArrayList<String> r3 = r1.p;
        if (r3 == null) goto L20;
        int r4 = r3.size();
        if (r2 == false) goto L12;
        ArrayList<String> r5 = r1.p;
        ArrayList<String> r6 = r1.q;
    L13:
        int r7 = 0;
    L14:
        if (r7 >= r4) goto L20;
        String r8 = r6.get(r7);
        String r15 = r5.get(r7);
        String r16 = r0.remove(r15);
        if (r16 == null) goto L18;
        r0.put(r8, r16);
    L19:
        r7 = r7 + 1;
        goto L14
    L18:
        r0.put(r8, r15);
        goto L19
    L12:
        ArrayList<String> r17 = r1.p;
        r5 = r1.q;
        r6 = r17;
    L20:
        r14 = r14 - 1;
        goto L3
    L21:
        return r0;
    }

    public static void e(androidx.fragment.app.a r3, SparseArray<h> r4, boolean r5) {
        if (r3.t.getContainer().d() == true) goto L5;
        return;
    L5:
        int r0 = r3.c.size() - 1;
    L6:
        if (r0 < 0) goto L8;
        b(r3, r3.c.get(r0), r4, true, r5);
        r0 = r0 - 1;
        goto L6
    }

    static void f(Fragment r0, Fragment r1, boolean r2, androidx.collection.a<String, View> r3, boolean r4) {
        if (r2 == false) goto L4;
        r1.getEnterTransitionCallback();
        return;
    L4:
        r0.getEnterTransitionCallback();
    }

    private static boolean g(v r4, List<Object> r5) {
        int r0 = r5.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (r4.e(r5.get(r2)) == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    static androidx.collection.a<String, View> h(v r3, androidx.collection.a<String, String> r4, Object r5, h r6) {
        Fragment r0 = r6.a;
        View r1 = r0.getView();
        if (r4.isEmpty() == true) goto L15;
        if (r5 == null) goto L15;
        if (r1 == null) goto L15;
        androidx.collection.a<String, View> r7 = new androidx.collection.a();
        r3.j(r7, r1);
        androidx.fragment.app.a r8 = r6.c;
        if (r6.b == false) goto L10;
        r0.getExitTransitionCallback();
        ArrayList<String> r9 = r8.p;
    L11:
        if (r9 == null) goto L13;
        r7.r(r9);
        r7.r(r4.values());
    L13:
        x(r4, r7);
        return r7;
    L10:
        r0.getEnterTransitionCallback();
        r9 = r8.q;
    L15:
        r4.clear();
        return null;
    }

    private static androidx.collection.a<String, View> i(v r2, androidx.collection.a<String, String> r3, Object r4, h r5) {
        if (r3.isEmpty() == true) goto L14;
        if (r4 == null) goto L14;
        Fragment r6 = r5.d;
        androidx.collection.a<String, View> r0 = new androidx.collection.a();
        r2.j(r0, r6.requireView());
        androidx.fragment.app.a r7 = r5.f;
        if (r5.e == false) goto L9;
        r6.getEnterTransitionCallback();
        ArrayList<String> r8 = r7.q;
    L10:
        if (r8 == null) goto L12;
        r0.r(r8);
    L12:
        r3.r(r0.keySet());
        return r0;
    L9:
        r6.getExitTransitionCallback();
        r8 = r7.p;
    L14:
        r3.clear();
        return null;
    }

    private static v j(Fragment r2, Fragment r3) {
        ArrayList r0 = new ArrayList();
        if (r2 == null) goto L13;
        Object r1 = r2.getExitTransition();
        if (r1 == null) goto L7;
        r0.add(r1);
    L7:
        Object r4 = r2.getReturnTransition();
        if (r4 == null) goto L10;
        r0.add(r4);
    L10:
        Object r5 = r2.getSharedElementReturnTransition();
        if (r5 == null) goto L13;
        r0.add(r5);
    L13:
        if (r3 == null) goto L24;
        Object r6 = r3.getEnterTransition();
        if (r6 == null) goto L17;
        r0.add(r6);
    L17:
        Object r7 = r3.getReenterTransition();
        if (r7 == null) goto L20;
        r0.add(r7);
    L20:
        Object r8 = r3.getSharedElementEnterTransition();
        if (r8 == null) goto L24;
        r0.add(r8);
    L24:
        if (r0.isEmpty() == false) goto L26;
        return null;
    L26:
        v r9 = b;
        if (r9 != null) goto L29;
    L31:
        v r10 = c;
        if (r10 != null) goto L34;
    L36:
        if (r9 != null) goto L40;
        if (r10 != null) goto L40;
        return null;
    L40:
        throw new IllegalArgumentException("Invalid Transition types");
    L34:
        if (g(r10, r0) == false) goto L36;
        return r10;
    L29:
        if (g(r9, r0) == false) goto L31;
        return r9;
    }

    static ArrayList<View> k(v r1, Object r2, Fragment r3, ArrayList<View> r4, View r5) {
        if (r2 == null) goto L11;
        ArrayList<View> r0 = new ArrayList();
        View r6 = r3.getView();
        if (r6 == null) goto L6;
        r1.f(r0, r6);
    L6:
        if (r4 == null) goto L9;
        r0.removeAll(r4);
    L9:
        if (r0.isEmpty() == true) goto L13;
        r0.add(r5);
        r1.b(r2, r0);
        return r0;
    L13:
        return r0;
    L11:
        return null;
    }

    private static Object l(v r17, ViewGroup r18, View r19, androidx.collection.a<String, String> r20, h r21, ArrayList<View> r22, ArrayList<View> r23, Object r24, Object r25) {
        Fragment r8 = r21.a;
        Fragment r9 = r21.d;
        if (r8 == null) goto L26;
        if (r9 == null) goto L26;
        boolean r12 = r21.b;
        if (r20.isEmpty() == false) goto L9;
        Object r1 = null;
    L10:
        androidx.collection.a<String, View> r3 = i(r17, r20, r1, r21);
        if (r20.isEmpty() == false) goto L13;
        Object r14 = null;
    L14:
        if (r24 != null) goto L18;
        if (r25 != null) goto L18;
        if (r14 != null) goto L18;
        return null;
    L18:
        f(r8, r9, r12, r3, true);
        if (r14 == null) goto L23;
        Rect r15 = new Rect();
        r17.z(r14, r19, r22);
        z(r17, r14, r25, r3, r21.e, r21.f);
        if (r24 == null) goto L24;
        r17.u(r24, r15);
    L24:
        x0.a(r18, new f(r17, r20, r14, r21, r23, r19, r8, r9, r12, r22, r24, r15));
        return r14;
    L23:
        r15 = null;
        goto L24
    L13:
        r22.addAll(r3.values());
        r14 = r1;
        goto L14
    L9:
        r1 = t(r17, r8, r9, r12);
    L26:
        return null;
    }

    private static Object m(v r15, ViewGroup r16, View r17, androidx.collection.a<String, String> r18, h r19, ArrayList<View> r20, ArrayList<View> r21, Object r22, Object r23) {
        Fragment r9 = r19.a;
        Fragment r10 = r19.d;
        if (r9 == null) goto L6;
        r9.requireView().setVisibility(0);
    L6:
        if (r9 == null) goto L34;
        if (r10 == null) goto L34;
        boolean r11 = r19.b;
        if (r18.isEmpty() == false) goto L12;
        Object r5 = null;
    L13:
        androidx.collection.a<String, View> r12 = i(r15, r18, r5, r19);
        androidx.collection.a<String, View> r13 = h(r15, r18, r5, r19);
        if (r18.isEmpty() == false) goto L20;
        if (r12 == null) goto L17;
        r12.clear();
    L17:
        if (r13 == null) goto L19;
        r13.clear();
    L19:
        Object r14 = null;
    L21:
        if (r22 != null) goto L25;
        if (r23 != null) goto L25;
        if (r14 != null) goto L25;
        return null;
    L25:
        f(r9, r10, r11, r12, true);
        if (r14 == null) goto L31;
        r21.add(r17);
        r15.z(r14, r17, r20);
        z(r15, r14, r23, r12, r19.e, r19.f);
        Rect r0 = new Rect();
        View r1 = s(r13, r19, r22, r11);
        if (r1 == null) goto L30;
        r15.u(r22, r0);
    L30:
        Rect r7 = r0;
        View r6 = r1;
    L32:
        x0.a(r16, new e(r9, r10, r11, r13, r6, r15, r7));
        return r14;
    L31:
        r6 = null;
        r7 = null;
        goto L32
    L20:
        a(r20, r12, r18.keySet());
        a(r21, r13, r18.values());
        r14 = r5;
        goto L21
    L12:
        r5 = t(r15, r9, r10, r11);
    L34:
        return null;
    }

    private static void n(@NonNull ViewGroup r20, h r21, View r22, androidx.collection.a<String, String> r23, g r24) {
        Fragment r14 = r21.a;
        Fragment r15 = r21.d;
        v r8 = j(r15, r14);
        if (r8 != null) goto L5;
        return;
    L5:
        boolean r0 = r21.b;
        boolean r1 = r21.e;
        Object r7 = q(r8, r14, r0);
        Object r6 = r(r8, r15, r1);
        ArrayList r5 = new ArrayList();
        ArrayList<View> r4 = new ArrayList();
        Object r9 = l(r8, r20, r22, r23, r21, r5, r4, r7, r6);
        if (r7 != null) goto L11;
        if (r9 != null) goto L11;
        Object r2 = r6;
        if (r2 != null) goto L12;
        return;
    L12:
        ArrayList<View> r17 = k(r8, r2, r15, r5, r22);
        if (r17 != null) goto L15;
    L16:
        r2 = null;
    L17:
        Object r18 = r2;
        r8.a(r7, r22);
        Object r10 = u(r8, r7, r18, r9, r14, r21.b);
        if (r15 == null) goto L25;
        if (r17 == null) goto L25;
        if (r17.size() <= 0) goto L23;
    L24:
        androidx.core.os.a r3 = new androidx.core.os.a();
        r24.b(r15, r3);
        r8.w(r15, r10, r3, new c(r24, r15, r3));
        goto L25
    L23:
        if (r5.size() > 0) goto L24;
    L25:
        if (r10 == null) goto L28;
        ArrayList<View> r13 = new ArrayList();
        r8.t(r10, r7, r13, r18, r17, r9, r4);
        y(r8, r20, r14, r22, r4, r7, r13, r18, r17);
        r8.x(r20, r4, r23);
        r8.c(r20, r10);
        r8.s(r20, r4, r23);
        return;
    L28:
        return;
    L15:
        if (r17.isEmpty() == false) goto L17;
    L11:
        r2 = r6;
        goto L12
    }

    private static void o(@NonNull ViewGroup r17, h r18, View r19, androidx.collection.a<String, String> r20, g r21) {
        Fragment r11 = r18.a;
        Fragment r12 = r18.d;
        v r13 = j(r12, r11);
        if (r13 != null) goto L5;
        return;
    L5:
        boolean r14 = r18.b;
        boolean r0 = r18.e;
        ArrayList<View> r15 = new ArrayList();
        ArrayList<View> r8 = new ArrayList();
        Object r7 = q(r13, r11, r14);
        Object r6 = r(r13, r12, r0);
        Object r9 = m(r13, r17, r19, r20, r18, r8, r15, r7, r6);
        if (r7 != null) goto L11;
        if (r9 != null) goto L11;
        Object r10 = r6;
        if (r10 != null) goto L12;
        return;
    L12:
        ArrayList<View> r5 = k(r13, r10, r12, r8, r19);
        ArrayList<View> r16 = k(r13, r7, r11, r15, r19);
        A(r16, 4);
        Object r110 = u(r13, r7, r10, r9, r11, r14);
        if (r12 == null) goto L20;
        if (r5 == null) goto L20;
        if (r5.size() <= 0) goto L18;
    L19:
        androidx.core.os.a r1 = new androidx.core.os.a();
        r21.b(r12, r1);
        r13.w(r12, r110, r1, new a(r21, r12, r1));
        goto L20
    L18:
        if (r8.size() > 0) goto L19;
    L20:
        if (r110 == null) goto L23;
        v(r13, r10, r12, r5);
        ArrayList<String> r111 = r13.o(r15);
        r13.t(r110, r7, r16, r10, r5, r9, r15);
        r13.c(r17, r110);
        r13.y(r17, r8, r15, r111, r20);
        A(r16, 0);
        r13.A(r9, r8, r15);
        return;
    L23:
        return;
    L11:
        r10 = r6;
        goto L12
    }

    private static h p(h r0, SparseArray<h> r1, int r2) {
        if (r0 != null) goto L5;
        h r3 = new h();
        r1.put(r2, r3);
        return r3;
    L5:
        return r0;
    }

    private static Object q(v r0, Fragment r1, boolean r2) {
        if (r1 != null) goto L5;
        return null;
    L5:
        if (r2 == false) goto L7;
        Object r3 = r1.getReenterTransition();
    L9:
        return r0.g(r3);
    L7:
        r3 = r1.getEnterTransition();
        goto L9
    }

    private static Object r(v r0, Fragment r1, boolean r2) {
        if (r1 != null) goto L5;
        return null;
    L5:
        if (r2 == false) goto L7;
        Object r3 = r1.getReturnTransition();
    L9:
        return r0.g(r3);
    L7:
        r3 = r1.getExitTransition();
        goto L9
    }

    static View s(androidx.collection.a<String, View> r0, h r1, Object r2, boolean r3) {
        androidx.fragment.app.a r4 = r1.c;
        if (r2 == null) goto L15;
        if (r0 == null) goto L17;
        ArrayList<String> r5 = r4.p;
        if (r5 != null) goto L8;
        return null;
    L8:
        if (r5.isEmpty() == false) goto L10;
        return null;
    L10:
        if (r3 == false) goto L12;
        ArrayList<String> r6 = r4.p;
    L14:
        return r0.get(r6.get(0));
    L12:
        r6 = r4.q;
        goto L14
    L17:
        return null;
    L15:
        return null;
    }

    private static Object t(v r0, Fragment r1, Fragment r2, boolean r3) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L12;
        if (r3 == false) goto L7;
        Object r4 = r2.getSharedElementReturnTransition();
    L9:
        return r0.B(r0.g(r4));
    L7:
        r4 = r1.getSharedElementEnterTransition();
        goto L9
    L12:
        return null;
    L10:
        return null;
    }

    private static Object u(v r0, Object r1, Object r2, Object r3, Fragment r4, boolean r5) {
        if (r1 == null) goto L8;
        if (r2 == null) goto L8;
        if (r4 == null) goto L8;
        if (r5 == false) goto L7;
        boolean r6 = r4.getAllowReturnTransitionOverlap();
    L9:
        if (r6 == false) goto L12;
        return r0.n(r2, r1, r3);
    L12:
        return r0.m(r2, r1, r3);
    L7:
        r6 = r4.getAllowEnterTransitionOverlap();
    L8:
        r6 = true;
        goto L9
    }

    private static void v(v r1, Object r2, Fragment r3, ArrayList<View> r4) {
        if (r3 == null) goto L12;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r3.mAdded == true) goto L7;
        return;
    L7:
        if (r3.mHidden == true) goto L9;
        return;
    L9:
        if (r3.mHiddenChanged == false) goto L16;
        r3.setHideReplaced(true);
        r1.r(r2, r3.getView(), r4);
        x0.a(r3.mContainer, new b(r4));
        return;
    L16:
        return;
    }

    private static v w() {
        return (v) androidx.transition.g.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    L4:
        return null;
    }

    static void x(@NonNull androidx.collection.a<String, String> r2, @NonNull androidx.collection.a<String, View> r3) {
        int r0 = r2.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (r3.containsKey(r2.p(r0)) == true) goto L7;
        r2.n(r0);
    L7:
        r0 = r0 - 1;
        goto L3
    }

    private static void y(v r10, ViewGroup r11, Fragment r12, View r13, ArrayList<View> r14, Object r15, ArrayList<View> r16, Object r17, ArrayList<View> r18) {
        x0.a(r11, new d(r15, r10, r13, r12, r14, r16, r18, r17));
    }

    private static void z(v r1, Object r2, Object r3, androidx.collection.a<String, View> r4, boolean r5, androidx.fragment.app.a r6) {
        ArrayList<String> r0 = r6.p;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == false) goto L7;
        return;
    L7:
        if (r5 == false) goto L9;
        ArrayList<String> r7 = r6.q;
    L10:
        View r8 = r4.get(r7.get(0));
        r1.v(r2, r8);
        if (r3 == null) goto L16;
        r1.v(r3, r8);
        return;
    L16:
        return;
    L9:
        r7 = r6.p;
        goto L10
    }
}
