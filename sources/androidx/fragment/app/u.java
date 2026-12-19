package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class u extends v {

    class a extends Transition.EpicenterCallback {
        final /* synthetic */ Rect a;
        final /* synthetic */ u b;

        a(u r1, Rect r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition r1) {
            return this.a;
        }
    }

    class b implements Transition.TransitionListener {
        final /* synthetic */ View a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ u c;

        b(u r1, View r2, ArrayList r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition r4) {
            r4.removeListener(this);
            this.a.setVisibility(8);
            int r5 = this.b.size();
            int r1 = 0;
        L3:
            if (r1 >= r5) goto L5;
            ((View) this.b.get(r1)).setVisibility(0);
            r1 = r1 + 1;
            goto L3
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition r1) {
            r1.removeListener(this);
            r1.addListener(this);
        }
    }

    class c implements Transition.TransitionListener {
        final /* synthetic */ Object a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ Object c;
        final /* synthetic */ ArrayList d;
        final /* synthetic */ Object e;
        final /* synthetic */ ArrayList f;
        final /* synthetic */ u g;

        c(u r1, Object r2, ArrayList r3, Object r4, ArrayList r5, Object r6, ArrayList r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition r1) {
            r1.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition r4) {
            Object r5 = this.a;
            if (r5 == null) goto L5;
            this.g.q(r5, this.b, null);
        L5:
            Object r6 = this.c;
            if (r6 == null) goto L8;
            this.g.q(r6, this.d, null);
        L8:
            Object r7 = this.e;
            if (r7 == null) goto L12;
            this.g.q(r7, this.f, null);
            return;
        }
    }

    class d implements Transition.TransitionListener {
        final /* synthetic */ Runnable a;
        final /* synthetic */ u b;

        d(u r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition r1) {
            this.a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition r1) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition r1) {
        }
    }

    class e extends Transition.EpicenterCallback {
        final /* synthetic */ Rect a;
        final /* synthetic */ u b;

        e(u r1, Rect r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition r1) {
            Rect r2 = this.a;
            if (r2 != null) goto L5;
            return null;
        L5:
            if (r2.isEmpty() == false) goto L8;
            return null;
        L8:
            return this.a;
        }
    }

    u() {
    }

    private static boolean C(Transition r1) {
        if (v.l(r1.getTargetIds()) == true) goto L5;
    L10:
        return true;
    L5:
        if (v.l(r1.getTargetNames()) == false) goto L10;
        if (v.l(r1.getTargetTypes()) == false) goto L10;
        return false;
    }

    @Override // androidx.fragment.app.v
    public void A(Object r2, ArrayList<View> r3, ArrayList<View> r4) {
        TransitionSet r5 = (TransitionSet) r2;
        if (r5 == null) goto L6;
        r5.getTargets().clear();
        r5.getTargets().addAll(r4);
        q(r5, r3, r4);
        return;
    }

    @Override // androidx.fragment.app.v
    public Object B(Object r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        TransitionSet r0 = new TransitionSet();
        r0.addTransition((Transition) r2);
        return r0;
    }

    @Override // androidx.fragment.app.v
    public void a(Object r1, View r2) {
        if (r1 == null) goto L5;
        ((Transition) r1).addTarget(r2);
        return;
    }

    @Override // androidx.fragment.app.v
    public void b(Object r4, ArrayList<View> r5) {
        Transition r6 = (Transition) r4;
        if (r6 != null) goto L5;
        return;
    L5:
        int r1 = 0;
        if ((r6 instanceof TransitionSet) == false) goto L11;
        TransitionSet r7 = (TransitionSet) r6;
        int r0 = r7.getTransitionCount();
    L8:
        if (r1 >= r0) goto L21;
        b(r7.getTransitionAt(r1), r5);
        r1 = r1 + 1;
        goto L8
    L21:
        return;
    L11:
        if (C(r6) == false) goto L13;
        return;
    L13:
        if (v.l(r6.getTargets()) == false) goto L20;
        int r2 = r5.size();
    L15:
        if (r1 >= r2) goto L22;
        r6.addTarget(r5.get(r1));
        r1 = r1 + 1;
        goto L15
    L22:
        return;
    }

    @Override // androidx.fragment.app.v
    public void c(ViewGroup r1, Object r2) {
        TransitionManager.beginDelayedTransition(r1, (Transition) r2);
    }

    @Override // androidx.fragment.app.v
    public boolean e(Object r1) {
        return r1 instanceof Transition;
    }

    @Override // androidx.fragment.app.v
    public Object g(Object r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return ((Transition) r1).clone();
    }

    @Override // androidx.fragment.app.v
    public Object m(Object r2, Object r3, Object r4) {
        Transition r5 = (Transition) r2;
        Transition r6 = (Transition) r3;
        Transition r7 = (Transition) r4;
        if (r5 == null) goto L6;
        if (r6 == null) goto L6;
        r5 = new TransitionSet().addTransition(r5).addTransition(r6).setOrdering(1);
    L11:
        if (r7 == null) goto L17;
        TransitionSet r8 = new TransitionSet();
        if (r5 == null) goto L15;
        r8.addTransition(r5);
    L15:
        r8.addTransition(r7);
        return r8;
    L17:
        return r5;
    L6:
        if (r5 != null) goto L11;
        if (r6 == null) goto L10;
        r5 = r6;
        goto L11
    L10:
        r5 = null;
        goto L11
    }

    @Override // androidx.fragment.app.v
    public Object n(Object r2, Object r3, Object r4) {
        TransitionSet r0 = new TransitionSet();
        if (r2 == null) goto L5;
        r0.addTransition((Transition) r2);
    L5:
        if (r3 == null) goto L7;
        r0.addTransition((Transition) r3);
    L7:
        if (r4 == null) goto L9;
        r0.addTransition((Transition) r4);
    L9:
        return r0;
    }

    @Override // androidx.fragment.app.v
    public void p(Object r1, View r2) {
        if (r1 == null) goto L5;
        ((Transition) r1).removeTarget(r2);
        return;
    }

    @Override // androidx.fragment.app.v
    public void q(Object r5, ArrayList<View> r6, ArrayList<View> r7) {
        Transition r8 = (Transition) r5;
        int r1 = 0;
        if ((r8 instanceof TransitionSet) == false) goto L8;
        TransitionSet r9 = (TransitionSet) r8;
        int r0 = r9.getTransitionCount();
    L5:
        if (r1 >= r0) goto L31;
        q(r9.getTransitionAt(r1), r6, r7);
        r1 = r1 + 1;
        goto L5
    L31:
        return;
    L8:
        if (C(r8) == true) goto L23;
        List<View> r2 = r8.getTargets();
        if (r2 != null) goto L12;
        return;
    L12:
        if (r2.size() == r6.size()) goto L14;
        return;
    L14:
        if (r2.containsAll(r6) == false) goto L30;
        if (r7 != null) goto L17;
        int r3 = 0;
    L18:
        if (r1 >= r3) goto L20;
        r8.addTarget(r7.get(r1));
        r1 = r1 + 1;
        goto L18
    L20:
        int r10 = r6.size() - 1;
    L21:
        if (r10 < 0) goto L32;
        r8.removeTarget(r6.get(r10));
        r10 = r10 - 1;
        goto L21
    L32:
        return;
    L17:
        r3 = r7.size();
        goto L18
    L30:
        return;
    }

    @Override // androidx.fragment.app.v
    public void r(Object r2, View r3, ArrayList<View> r4) {
        ((Transition) r2).addListener(new b(this, r3, r4));
    }

    @Override // androidx.fragment.app.v
    public void t(Object r11, Object r12, ArrayList<View> r13, Object r14, ArrayList<View> r15, Object r16, ArrayList<View> r17) {
        ((Transition) r11).addListener(new c(this, r12, r13, r14, r15, r16, r17));
    }

    @Override // androidx.fragment.app.v
    public void u(Object r2, Rect r3) {
        if (r2 == null) goto L5;
        ((Transition) r2).setEpicenterCallback(new e(this, r3));
        return;
    }

    @Override // androidx.fragment.app.v
    public void v(Object r2, View r3) {
        if (r3 == null) goto L5;
        Rect r0 = new Rect();
        k(r3, r0);
        ((Transition) r2).setEpicenterCallback(new a(this, r0));
        return;
    }

    @Override // androidx.fragment.app.v
    public void w(@NonNull Fragment r1, @NonNull Object r2, @NonNull androidx.core.os.a r3, @NonNull Runnable r4) {
        ((Transition) r2).addListener(new d(this, r4));
    }

    @Override // androidx.fragment.app.v
    public void z(Object r5, View r6, ArrayList<View> r7) {
        TransitionSet r8 = (TransitionSet) r5;
        List<View> r0 = r8.getTargets();
        r0.clear();
        int r1 = r7.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        v.d(r0, r7.get(r2));
        r2 = r2 + 1;
        goto L3
    L5:
        r0.add(r6);
        r7.add(r6);
        b(r8, r7);
    }
}
