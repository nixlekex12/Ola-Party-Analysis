package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.b3;
import androidx.core.view.x0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class b extends SpecialEffectsController {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SpecialEffectsController.Operation.State.values().length];
            a = r0;
            r0[SpecialEffectsController.Operation.State.GONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.b$b, reason: collision with other inner class name */
    class RunnableC0063b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ SpecialEffectsController.Operation b;
        final /* synthetic */ b c;

        RunnableC0063b(b r1, List r2, SpecialEffectsController.Operation r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.contains(this.b) == false) goto L6;
            this.a.remove(this.b);
            this.c.s(this.b);
            return;
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;
        final /* synthetic */ boolean c;
        final /* synthetic */ SpecialEffectsController.Operation d;
        final /* synthetic */ k f;
        final /* synthetic */ b g;

        c(b r1, ViewGroup r2, View r3, boolean r4, SpecialEffectsController.Operation r5, k r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.endViewTransition(this.b);
            if (this.c == false) goto L5;
            this.d.e().applyState(this.b);
        L5:
            this.f.a();
        }
    }

    class d implements androidx.core.os.a.b {
        final /* synthetic */ Animator a;
        final /* synthetic */ b b;

        d(b r1, Animator r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.core.os.a.b
        public void onCancel() {
            this.a.end();
        }
    }

    class e implements Animation.AnimationListener {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;
        final /* synthetic */ k c;
        final /* synthetic */ b d;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.a;
                r0.a.endViewTransition(r0.b);
                this.a.c.a();
            }
        }

        e(b r1, ViewGroup r2, View r3, k r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.post(new a(this));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class f implements androidx.core.os.a.b {
        final /* synthetic */ View a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ k c;
        final /* synthetic */ b d;

        f(b r1, View r2, ViewGroup r3, k r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // androidx.core.os.a.b
        public void onCancel() {
            this.a.clearAnimation();
            this.b.endViewTransition(this.a);
            this.c.a();
        }
    }

    class g implements Runnable {
        final /* synthetic */ SpecialEffectsController.Operation a;
        final /* synthetic */ SpecialEffectsController.Operation b;
        final /* synthetic */ boolean c;
        final /* synthetic */ androidx.collection.a d;
        final /* synthetic */ b f;

        g(b r1, SpecialEffectsController.Operation r2, SpecialEffectsController.Operation r3, boolean r4, androidx.collection.a r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.f(this.a.f(), this.b.f(), this.c, this.d, false);
        }
    }

    class h implements Runnable {
        final /* synthetic */ v a;
        final /* synthetic */ View b;
        final /* synthetic */ Rect c;
        final /* synthetic */ b d;

        h(b r1, v r2, View r3, Rect r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.k(this.b, this.c);
        }
    }

    class i implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ b b;

        i(b r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.A(this.a, 4);
        }
    }

    class j implements Runnable {
        final /* synthetic */ m a;
        final /* synthetic */ b b;

        j(b r1, m r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    private static class k extends l {
        private boolean c;
        private boolean d;

        @Nullable
        private androidx.fragment.app.d.C0065d e;

        k(@NonNull SpecialEffectsController.Operation r1, @NonNull androidx.core.os.a r2, boolean r3) {
            super(r1, r2);
            this.c = r3;
        }

        @Nullable
        androidx.fragment.app.d.C0065d e(@NonNull Context r5) {
            if (this.d == true) goto L5;
            Fragment r0 = b().f();
            if (b().e() != SpecialEffectsController.Operation.State.VISIBLE) goto L9;
            boolean r1 = true;
        L10:
            androidx.fragment.app.d.C0065d r6 = androidx.fragment.app.d.c(r5, r0, r1, this.c);
            this.e = r6;
            this.d = true;
            return r6;
        L9:
            r1 = false;
            goto L10
        L5:
            return this.e;
        }
    }

    private static class l {

        @NonNull
        private final SpecialEffectsController.Operation a;

        @NonNull
        private final androidx.core.os.a b;

        l(@NonNull SpecialEffectsController.Operation r1, @NonNull androidx.core.os.a r2) {
            this.a = r1;
            this.b = r2;
        }

        void a() {
            this.a.d(this.b);
        }

        @NonNull
        SpecialEffectsController.Operation b() {
            return this.a;
        }

        @NonNull
        androidx.core.os.a c() {
            return this.b;
        }

        boolean d() {
            SpecialEffectsController.Operation.State r0 = SpecialEffectsController.Operation.State.from(this.a.f().mView);
            SpecialEffectsController.Operation.State r1 = this.a.e();
            if (r0 == r1) goto L9;
            SpecialEffectsController.Operation.State r2 = SpecialEffectsController.Operation.State.VISIBLE;
            if (r0 == r2) goto L8;
            if (r1 != r2) goto L9;
        L8:
            return false;
        L9:
            return true;
        }
    }

    private static class m extends l {

        @Nullable
        private final Object c;
        private final boolean d;

        @Nullable
        private final Object e;

        m(@NonNull SpecialEffectsController.Operation r2, @NonNull androidx.core.os.a r3, boolean r4, boolean r5) {
            super(r2, r3);
            if (r2.e() != SpecialEffectsController.Operation.State.VISIBLE) goto L12;
            Fragment r6 = r2.f();
            if (r4 == false) goto L7;
            Object r7 = r6.getReenterTransition();
        L8:
            this.c = r7;
            Fragment r8 = r2.f();
            if (r4 == false) goto L11;
            boolean r9 = r8.getAllowReturnTransitionOverlap();
        L17:
            this.d = r9;
            if (r5 == false) goto L23;
            Fragment r10 = r2.f();
            if (r4 == false) goto L22;
            Object r11 = r10.getSharedElementReturnTransition();
        L24:
            this.e = r11;
            return;
        L22:
            r11 = r10.getSharedElementEnterTransition();
            goto L24
        L23:
            r11 = null;
            goto L24
        L11:
            r9 = r8.getAllowEnterTransitionOverlap();
            goto L17
        L7:
            r7 = r6.getEnterTransition();
            goto L8
        L12:
            Fragment r12 = r2.f();
            if (r4 == false) goto L15;
            Object r13 = r12.getReturnTransition();
        L16:
            this.c = r13;
            r9 = true;
            goto L17
        L15:
            r13 = r12.getExitTransition();
            goto L16
        }

        @Nullable
        private v f(Object r4) {
            if (r4 != null) goto L5;
            return null;
        L5:
            v r0 = t.b;
            if (r0 != null) goto L8;
        L10:
            v r1 = t.c;
            if (r1 == null) goto L16;
            if (r1.e(r4) == false) goto L16;
            return r1;
        L16:
            throw new IllegalArgumentException("Transition " + r4 + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        L8:
            if (r0.e(r4) == false) goto L10;
            return r0;
        }

        @Nullable
        v e() {
            v r0 = f(this.c);
            v r1 = f(this.e);
            if (r0 == null) goto L9;
            if (r1 == null) goto L9;
            if (r0 == r1) goto L9;
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.c + " which uses a different Transition  type than its shared element transition " + this.e);
        L9:
            if (r0 == null) goto L12;
            return r0;
        L12:
            return r1;
        }

        @Nullable
        public Object g() {
            return this.e;
        }

        @Nullable
        Object h() {
            return this.c;
        }

        public boolean i() {
            if (this.e == null) goto L5;
            return true;
        L5:
            return false;
        }

        boolean j() {
            return this.d;
        }
    }

    b(@NonNull ViewGroup r1) {
        super(r1);
    }

    private void w(@NonNull List<k> r18, @NonNull List<SpecialEffectsController.Operation> r19, boolean r20, @NonNull Map<SpecialEffectsController.Operation, Boolean> r21) {
        ViewGroup r8 = m();
        Context r9 = r8.getContext();
        ArrayList r10 = new ArrayList();
        Iterator<k> r11 = r18.iterator();
        boolean r0 = false;
    L4:
        if (r11.hasNext() == false) goto L26;
        k r14 = r11.next();
        if (r14.d() == true) goto L7;
        androidx.fragment.app.d.C0065d r1 = r14.e(r9);
        if (r1 == null) goto L7;
        Animator r15 = r1.b;
        if (r15 == null) goto L14;
        SpecialEffectsController.Operation r5 = r14.b();
        Fragment r2 = r5.f();
        if (Boolean.TRUE.equals(r21.get(r5)) == true) goto L17;
        if (r5.e() != SpecialEffectsController.Operation.State.GONE) goto L21;
        boolean r4 = true;
    L23:
        if (r4 == false) goto L25;
        r19.remove(r5);
    L25:
        View r3 = r2.mView;
        r8.startViewTransition(r3);
        r15.addListener(new c(this, r8, r3, r4, r5, r14));
        r15.setTarget(r3);
        r15.start();
        r14.c().d(new d(this, r15));
        r0 = true;
        goto L4
    L21:
        r4 = false;
        goto L23
    L17:
        FragmentManager.isLoggingEnabled(2);
        r14.a();
        goto L4
    L14:
        r10.add(r14);
    L7:
        r14.a();
        goto L4
    L26:
        Iterator r6 = r10.iterator();
    L28:
        if (r6.hasNext() == false) goto L39;
        k r7 = (k) r6.next();
        SpecialEffectsController.Operation r12 = r7.b();
        Fragment r13 = r12.f();
        if (r20 == true) goto L31;
        if (r0 == true) goto L31;
        View r16 = r13.mView;
        Animation r17 = (Animation) androidx.core.util.h.g(((androidx.fragment.app.d.C0065d) androidx.core.util.h.g(r7.e(r9))).a);
        if (r12.e() == SpecialEffectsController.Operation.State.REMOVED) goto L37;
        r16.startAnimation(r17);
        r7.a();
    L38:
        r7.c().d(new f(this, r16, r8, r7));
        goto L28
    L37:
        r8.startViewTransition(r16);
        androidx.fragment.app.d.e r22 = new androidx.fragment.app.d.e(r17, r8, r16);
        r22.setAnimationListener(new e(this, r8, r16, r7));
        r16.startAnimation(r22);
    L31:
        FragmentManager.isLoggingEnabled(2);
        r7.a();
        goto L28
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    private Map<SpecialEffectsController.Operation, Boolean> x(@NonNull List<m> r31, @NonNull List<SpecialEffectsController.Operation> r32, boolean r33, @Nullable SpecialEffectsController.Operation r34, @Nullable SpecialEffectsController.Operation r35) {
        SpecialEffectsController.Operation r8 = r34;
        SpecialEffectsController.Operation r9 = r35;
        HashMap r10 = new HashMap();
        Iterator<m> r0 = r31.iterator();
        v r15 = null;
    L4:
        if (r0.hasNext() == false) goto L16;
        m r1 = r0.next();
        if (r1.d() == true) goto L4;
        v r2 = r1.e();
        if (r15 == null) goto L10;
        if (r2 == null) goto L4;
        if (r15 == r2) goto L4;
        throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + r1.b().f() + " returned Transition " + r1.h() + " which uses a different Transition  type than other Fragments.");
    L10:
        r15 = r2;
        goto L4
    L16:
        if (r15 != null) goto L22;
        Iterator<m> r3 = r31.iterator();
    L19:
        if (r3.hasNext() == false) goto L21;
        m r4 = r3.next();
        r10.put(r4.b(), Boolean.FALSE);
        r4.a();
        goto L19
    L21:
        return r10;
    L22:
        View r14 = new View(m().getContext());
        Rect r13 = new Rect();
        ArrayList<View> r12 = new ArrayList();
        ArrayList<View> r5 = new ArrayList();
        androidx.collection.a r6 = new androidx.collection.a();
        Iterator<m> r20 = r31.iterator();
        Object r7 = null;
        View r11 = null;
        boolean r21 = false;
    L24:
        if (r20.hasNext() == false) goto L58;
        m r16 = r20.next();
        if (r16.i() == false) goto L56;
        if (r8 == null) goto L56;
        if (r9 == null) goto L56;
        Object r17 = r15.B(r15.g(r16.g()));
        ArrayList<String> r18 = r35.f().getSharedElementSourceNames();
        ArrayList<String> r19 = r34.f().getSharedElementSourceNames();
        ArrayList<String> r110 = r34.f().getSharedElementTargetNames();
        View r111 = r11;
        int r22 = 0;
    L31:
        if (r22 >= r110.size()) goto L36;
        int r23 = r18.indexOf(r110.get(r22));
        ArrayList<String> r112 = r110;
        if (r23 == (-1)) goto L35;
        r18.set(r23, r19.get(r22));
    L35:
        r22 = r22 + 1;
        r110 = r112;
        goto L31
    L36:
        ArrayList<String> r113 = r35.f().getSharedElementTargetNames();
        Fragment r24 = r34.f();
        if (r33 != 0) goto L39;
        r24.getExitTransitionCallback();
        r35.f().getEnterTransitionCallback();
    L40:
        int r25 = r18.size();
        int r26 = 0;
    L41:
        if (r26 >= r25) goto L43;
        r6.put(r18.get(r26), r113.get(r26));
        r26 = r26 + 1;
        r25 = r25;
        goto L41
    L43:
        androidx.collection.a<String, View> r27 = new androidx.collection.a();
        u(r27, r34.f().mView);
        r27.r(r18);
        r6.r(r27.keySet());
        androidx.collection.a<String, View> r28 = new androidx.collection.a();
        u(r28, r35.f().mView);
        r28.r(r113);
        r28.r(r6.values());
        t.x(r6, r28);
        v(r27, r6.keySet());
        v(r28, r6.values());
        if (r6.isEmpty() == false) goto L46;
        r12.clear();
        r5.clear();
        ArrayList<View> r29 = r5;
        SpecialEffectsController.Operation r30 = r8;
        r11 = r111;
        r7 = null;
        SpecialEffectsController.Operation r114 = r9;
    L57:
        r8 = r30;
        r12 = r12;
        r13 = r13;
        r14 = r14;
        r9 = r114;
        r6 = r6;
        r5 = r29;
        r15 = r15;
        goto L24
    L46:
        t.f(r35.f(), r34.f(), r33, r27, true);
        ArrayList<View> r210 = r5;
        x0.a(m(), new g(this, r35, r34, r33, r28));
        r12.addAll(r27.values());
        if (r18.isEmpty() == true) goto L49;
        View r36 = (View) r27.get(r18.get(0));
        r15.v(r17, r36);
        r11 = r36;
    L50:
        r29 = r210;
        r29.addAll(r28.values());
        if (r113.isEmpty() == true) goto L55;
        View r37 = (View) r28.get(r113.get(0));
        if (r37 == null) goto L55;
        x0.a(m(), new h(this, r15, r37, r13));
        r21 = true;
    L55:
        r15.z(r17, r14, r12);
        r15.t(r17, null, null, null, null, r17, r29);
        Boolean r38 = Boolean.TRUE;
        r30 = r34;
        r10.put(r30, r38);
        r114 = r35;
        r10.put(r114, r38);
        r7 = r17;
        goto L57
    L49:
        r11 = r111;
        goto L50
    L39:
        r24.getEnterTransitionCallback();
        r35.f().getExitTransitionCallback();
    L56:
        r29 = r5;
        r30 = r8;
        r114 = r9;
        r11 = r11;
        goto L57
    L58:
        View r211 = r11;
        androidx.collection.a r212 = r6;
        ArrayList<View> r39 = r5;
        SpecialEffectsController.Operation r40 = r8;
        ArrayList<View> r41 = r12;
        Rect r42 = r13;
        View r43 = r14;
        v r115 = r15;
        SpecialEffectsController.Operation r116 = r9;
        ArrayList r44 = new ArrayList();
        Iterator<m> r213 = r31.iterator();
        Object r117 = null;
        Object r118 = null;
    L60:
        if (r213.hasNext() == false) goto L98;
        m r214 = r213.next();
        if (r214.d() == true) goto L63;
        Object r45 = r115.g(r214.h());
        SpecialEffectsController.Operation r119 = r214.b();
        if (r7 == null) goto L69;
        if (r119 == r40) goto L68;
        if (r119 != r116) goto L69;
    L68:
        boolean r120 = true;
    L70:
        if (r45 != null) goto L74;
        if (r120 == true) goto L73;
        r10.put(r119, Boolean.FALSE);
        r214.a();
    L73:
        ArrayList<View> r215 = r39;
        ArrayList<View> r216 = r41;
        View r217 = r43;
        Object r46 = r117;
        SpecialEffectsController.Operation r47 = r116;
        View r48 = r211;
    L97:
        r116 = r47;
        r117 = r46;
        r211 = r48;
        r43 = r217;
        r41 = r216;
        r39 = r215;
        goto L60
    L74:
        ArrayList<View> r49 = new ArrayList();
        Object r310 = r117;
        t(r49, r119.f().mView);
        if (r120 == false) goto L80;
        if (r119 != r40) goto L78;
        r49.removeAll(r41);
        goto L80
    L78:
        r49.removeAll(r39);
    L80:
        if (r49.isEmpty() == false) goto L82;
        r115.a(r45, r43);
        r215 = r39;
        r216 = r41;
        r217 = r43;
        SpecialEffectsController.Operation r121 = r119;
        Object r50 = r118;
        r47 = r116;
        Object r51 = r310;
    L87:
        if (r121.e() != SpecialEffectsController.Operation.State.VISIBLE) goto L92;
        r44.addAll(r49);
        if (r21 == false) goto L91;
        r115.u(r45, r42);
    L91:
        r48 = r211;
    L93:
        r10.put(r121, Boolean.TRUE);
        if (r214.j() == false) goto L96;
        r118 = r115.n(r50, r45, null);
        r46 = r51;
        goto L97
    L96:
        r46 = r115.n(r51, r45, null);
        r118 = r50;
        goto L97
    L92:
        r48 = r211;
        r115.v(r45, r48);
        goto L93
    L82:
        r115.b(r45, r49);
        r217 = r43;
        r51 = r310;
        r216 = r41;
        r50 = r118;
        r215 = r39;
        r47 = r116;
        r115.t(r45, r45, r49, null, null, null, null);
        if (r119.e() != SpecialEffectsController.Operation.State.GONE) goto L85;
        r121 = r119;
        r32.remove(r121);
        ArrayList<View> r122 = new ArrayList(r49);
        r122.remove(r121.f().mView);
        r115.r(r45, r121.f().mView, r122);
        x0.a(m(), new i(this, r49));
        goto L87
    L85:
        r121 = r119;
    L69:
        r120 = false;
        goto L70
    L63:
        r10.put(r214.b(), Boolean.FALSE);
        r214.a();
        goto L60
    L98:
        ArrayList<View> r218 = r39;
        ArrayList<View> r219 = r41;
        SpecialEffectsController.Operation r52 = r116;
        Object r53 = r115.m(r118, r117, r7);
        Iterator<m> r54 = r31.iterator();
    L100:
        if (r54.hasNext() == false) goto L117;
        m r55 = r54.next();
        if (r55.d() == true) goto L100;
        Object r56 = r55.h();
        SpecialEffectsController.Operation r57 = r55.b();
        if (r7 == null) goto L109;
        if (r57 == r40) goto L108;
        if (r57 != r52) goto L109;
    L108:
        boolean r58 = true;
    L110:
        if (r56 != null) goto L113;
        if (r58 == false) goto L100;
    L113:
        if (ViewCompat.b0(m()) == false) goto L114;
        r115.w(r55.b().f(), r53, r55.c(), new j(this, r55));
        goto L100
    L114:
        FragmentManager.isLoggingEnabled(2);
        r55.a();
    L109:
        r58 = false;
        goto L110
    L117:
        if (ViewCompat.b0(m()) == true) goto L119;
        return r10;
    L119:
        t.A(r44, 4);
        ArrayList<String> r123 = r115.o(r218);
        r115.c(m(), r53);
        r115.y(m(), r219, r218, r123, r212);
        t.A(r44, 0);
        r115.A(r7, r219, r218);
        return r10;
    }

    @Override // androidx.fragment.app.SpecialEffectsController
    void f(@NonNull List<SpecialEffectsController.Operation> r11, boolean r12) {
        Iterator<SpecialEffectsController.Operation> r0 = r11.iterator();
        SpecialEffectsController.Operation r6 = null;
        SpecialEffectsController.Operation r7 = null;
    L4:
        if (r0.hasNext() == false) goto L21;
        SpecialEffectsController.Operation r1 = r0.next();
        SpecialEffectsController.Operation.State r3 = SpecialEffectsController.Operation.State.from(r1.f().mView);
        int r4 = a.a[r1.e().ordinal()];
        if (r4 == 1) goto L18;
        if (r4 == 2) goto L18;
        if (r4 == 3) goto L18;
        if (r4 != 4) goto L4;
        if (r3 == SpecialEffectsController.Operation.State.VISIBLE) goto L4;
        r7 = r1;
    L18:
        if (r3 != SpecialEffectsController.Operation.State.VISIBLE) goto L4;
        if (r6 != null) goto L4;
        r6 = r1;
        goto L4
    L21:
        ArrayList r2 = new ArrayList();
        ArrayList r5 = new ArrayList();
        ArrayList r8 = new ArrayList(r11);
        Iterator<SpecialEffectsController.Operation> r13 = r11.iterator();
    L23:
        if (r13.hasNext() == false) goto L31;
        SpecialEffectsController.Operation r9 = r13.next();
        androidx.core.os.a r10 = new androidx.core.os.a();
        r9.j(r10);
        r2.add(new k(r9, r10, r12));
        androidx.core.os.a r14 = new androidx.core.os.a();
        r9.j(r14);
        boolean r15 = false;
        if (r12 == false) goto L28;
        if (r9 != r6) goto L30;
    L29:
        r15 = true;
    L30:
        r5.add(new m(r9, r14, r12, r15));
        r9.a(new RunnableC0063b(this, r8, r9));
        goto L23
    L28:
        if (r9 != r7) goto L30;
    L31:
        Map<SpecialEffectsController.Operation, Boolean> r16 = x(r5, r8, r12, r6, r7);
        w(r2, r8, r16.containsValue(Boolean.TRUE), r16);
        Iterator<SpecialEffectsController.Operation> r17 = r8.iterator();
    L33:
        if (r17.hasNext() == false) goto L35;
        s(r17.next());
        goto L33
    L35:
        r8.clear();
    }

    void s(@NonNull SpecialEffectsController.Operation r2) {
        View r0 = r2.f().mView;
        r2.e().applyState(r0);
    }

    void t(ArrayList<View> r5, View r6) {
        if ((r6 instanceof ViewGroup) == false) goto L16;
        ViewGroup r0 = (ViewGroup) r6;
        if (b3.a(r0) == true) goto L7;
        int r7 = r0.getChildCount();
        int r1 = 0;
    L10:
        if (r1 >= r7) goto L25;
        View r2 = r0.getChildAt(r1);
        if (r2.getVisibility() != 0) goto L14;
        t(r5, r2);
    L14:
        r1 = r1 + 1;
        goto L10
    L25:
        return;
    L7:
        if (r5.contains(r6) == true) goto L22;
        r5.add(r0);
        return;
    L22:
        return;
    L16:
        if (r5.contains(r6) == true) goto L24;
        r5.add(r6);
        return;
    }

    void u(Map<String, View> r5, @NonNull View r6) {
        String r0 = ViewCompat.Q(r6);
        if (r0 == null) goto L6;
        r5.put(r0, r6);
    L6:
        if ((r6 instanceof ViewGroup) == false) goto L13;
        ViewGroup r7 = (ViewGroup) r6;
        int r1 = r7.getChildCount();
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L17;
        View r3 = r7.getChildAt(r2);
        if (r3.getVisibility() != 0) goto L12;
        u(r5, r3);
    L12:
        r2 = r2 + 1;
        goto L8
    L17:
        return;
    }

    void v(@NonNull androidx.collection.a<String, View> r2, @NonNull Collection<String> r3) {
        Iterator<Map.Entry<String, View>> r4 = r2.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        if (r3.contains(ViewCompat.Q(r4.next().getValue())) == true) goto L4;
        r4.remove();
        goto L4
    }
}
