package com.yy.appbase.ui.animator;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import androidx.core.view.f3;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends y {
    private ArrayList<RecyclerView.a0> a;
    private ArrayList<RecyclerView.a0> b;
    private ArrayList<j> c;
    private ArrayList<g> d;
    private ArrayList<ArrayList<RecyclerView.a0>> e;
    private ArrayList<ArrayList<j>> f;
    private ArrayList<ArrayList<g>> g;
    protected ArrayList<RecyclerView.a0> h;
    private ArrayList<RecyclerView.a0> i;
    protected ArrayList<RecyclerView.a0> j;
    private ArrayList<RecyclerView.a0> k;
    protected Interpolator l;

    class a implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ b b;

        a(b r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.a(this.b).remove(this.a) == true) goto L5;
            return;
        L5:
            Iterator r0 = this.a.iterator();
        L7:
            if (r0.hasNext() == false) goto L9;
            j r1 = (j) r0.next();
            b.b(this.b, r1.a, r1.b, r1.c, r1.d, r1.e);
            goto L7
        L9:
            this.a.clear();
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.ui.animator.b$b, reason: collision with other inner class name */
    class RunnableC0770b implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ b b;

        RunnableC0770b(b r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.d(this.b).remove(this.a) == true) goto L5;
            return;
        L5:
            Iterator r0 = this.a.iterator();
        L7:
            if (r0.hasNext() == false) goto L9;
            g r1 = (g) r0.next();
            b.e(this.b, r1);
            goto L7
        L9:
            this.a.clear();
        }
    }

    class c implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ b b;

        c(b r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.f(this.b).remove(this.a) == true) goto L5;
            return;
        L5:
            Iterator r0 = this.a.iterator();
        L7:
            if (r0.hasNext() == false) goto L9;
            RecyclerView.a0 r1 = (RecyclerView.a0) r0.next();
            b.g(this.b, r1);
            goto L7
        L9:
            this.a.clear();
        }
    }

    class d extends k {
        final /* synthetic */ RecyclerView.a0 a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ e3 d;
        final /* synthetic */ b e;

        d(b r1, RecyclerView.a0 r2, int r3, int r4, e3 r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            super(null);
        }

        @Override // com.yy.appbase.ui.animator.b.k, androidx.core.view.f3
        public void a(View r3) {
            if (this.b == 0) goto L6;
            ViewCompat.a1(r3, 0.0f);
        L6:
            if (this.c == 0) goto L9;
            ViewCompat.b1(r3, 0.0f);
            return;
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            this.d.k(null);
            this.e.dispatchMoveFinished(this.a);
            b.h(this.e).remove(this.a);
            b.i(this.e);
        }

        @Override // androidx.core.view.f3
        public void c(View r2) {
            this.e.dispatchMoveStarting(this.a);
        }
    }

    class e extends k {
        final /* synthetic */ g a;
        final /* synthetic */ e3 b;
        final /* synthetic */ b c;

        e(b r1, g r2, e3 r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
            super(null);
        }

        @Override // androidx.core.view.f3
        public void b(View r3) {
            this.b.k(null);
            ViewCompat.B0(r3, 1.0f);
            ViewCompat.a1(r3, 0.0f);
            ViewCompat.b1(r3, 0.0f);
            this.c.dispatchChangeFinished(this.a.a, true);
            b.c(this.c).remove(this.a.a);
            b.i(this.c);
        }

        @Override // androidx.core.view.f3
        public void c(View r3) {
            this.c.dispatchChangeStarting(this.a.a, true);
        }
    }

    class f extends k {
        final /* synthetic */ g a;
        final /* synthetic */ e3 b;
        final /* synthetic */ View c;
        final /* synthetic */ b d;

        f(b r1, g r2, e3 r3, View r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            super(null);
        }

        @Override // androidx.core.view.f3
        public void b(View r3) {
            this.b.k(null);
            ViewCompat.B0(this.c, 1.0f);
            ViewCompat.a1(this.c, 0.0f);
            ViewCompat.b1(this.c, 0.0f);
            this.d.dispatchChangeFinished(this.a.b, false);
            b.c(this.d).remove(this.a.b);
            b.i(this.d);
        }

        @Override // androidx.core.view.f3
        public void c(View r3) {
            this.d.dispatchChangeStarting(this.a.b, false);
        }
    }

    private static class g {
        public RecyclerView.a0 a;
        public RecyclerView.a0 b;
        public int c;
        public int d;
        public int e;
        public int f;

        private g(RecyclerView.a0 r1, RecyclerView.a0 r2) {
            this.a = r1;
            this.b = r2;
        }

        private g(RecyclerView.a0 r1, RecyclerView.a0 r2, int r3, int r4, int r5, int r6) {
            this(r1, r2);
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        /* synthetic */ g(RecyclerView.a0 r1, RecyclerView.a0 r2, int r3, int r4, int r5, int r6, a r7) {
            this(r1, r2, r3, r4, r5, r6);
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.a + ", newHolder=" + this.b + ", fromX=" + this.c + ", fromY=" + this.d + ", toX=" + this.e + ", toY=" + this.f + '}';
        }
    }

    protected class h extends k {
        RecyclerView.a0 a;
        final /* synthetic */ b b;

        public h(b r1, RecyclerView.a0 r2) {
            this.b = r1;
            super(null);
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.animator.b.k, androidx.core.view.f3
        public void a(View r1) {
            com.yy.appbase.animation.d.a(r1);
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            com.yy.appbase.animation.d.a(r2);
            this.b.dispatchAddFinished(this.a);
            this.b.h.remove(this.a);
            b.i(this.b);
        }

        @Override // androidx.core.view.f3
        public void c(View r2) {
            this.b.dispatchAddStarting(this.a);
        }
    }

    protected class i extends k {
        RecyclerView.a0 a;
        final /* synthetic */ b b;

        public i(b r1, RecyclerView.a0 r2) {
            this.b = r1;
            super(null);
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.animator.b.k, androidx.core.view.f3
        public void a(View r1) {
            com.yy.appbase.animation.d.a(r1);
        }

        @Override // androidx.core.view.f3
        public void b(View r2) {
            com.yy.appbase.animation.d.a(r2);
            this.b.dispatchRemoveFinished(this.a);
            this.b.j.remove(this.a);
            b.i(this.b);
        }

        @Override // androidx.core.view.f3
        public void c(View r2) {
            this.b.dispatchRemoveStarting(this.a);
        }
    }

    private static class j {
        public RecyclerView.a0 a;
        public int b;
        public int c;
        public int d;
        public int e;

        private j(RecyclerView.a0 r1, int r2, int r3, int r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        /* synthetic */ j(RecyclerView.a0 r1, int r2, int r3, int r4, int r5, a r6) {
            this(r1, r2, r3, r4, r5);
        }
    }

    private static class k implements f3 {
        private k() {
        }

        /* synthetic */ k(a r1) {
            this();
        }

        @Override // androidx.core.view.f3
        public void a(View r1) {
        }
    }

    public b() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new DecelerateInterpolator();
        setSupportsChangeAnimations(false);
    }

    static /* synthetic */ ArrayList a(b r0) {
        return r0.f;
    }

    private void animateMoveImpl(RecyclerView.a0 r8, int r9, int r10, int r11, int r12) {
        View r0 = r8.itemView;
        int r4 = r11 - r9;
        int r5 = r12 - r10;
        if (r4 == 0) goto L5;
        ViewCompat.e(r0).p(0.0f);
    L5:
        if (r5 == 0) goto L7;
        ViewCompat.e(r0).q(0.0f);
    L7:
        this.i.add(r8);
        e3 r6 = ViewCompat.e(r0);
        r6.i(getMoveDuration()).k(new d(this, r8, r4, r5, r6)).o();
    }

    static /* synthetic */ void b(b r0, RecyclerView.a0 r1, int r2, int r3, int r4, int r5) {
        r0.animateMoveImpl(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ ArrayList c(b r0) {
        return r0.k;
    }

    static /* synthetic */ ArrayList d(b r0) {
        return r0.g;
    }

    private void dispatchFinishedWhenDone() {
        if (isRunning() == true) goto L6;
        dispatchAnimationsFinished();
        return;
    }

    static /* synthetic */ void e(b r0, g r1) {
        r0.j(r1);
    }

    private void endChangeAnimation(List<g> r4, RecyclerView.a0 r5) {
        int r0 = r4.size() - 1;
    L3:
        if (r0 < 0) goto L12;
        g r1 = r4.get(r0);
        if (n(r1, r5) == false) goto L11;
        if (r1.a != null) goto L11;
        if (r1.b != null) goto L11;
        r4.remove(r1);
    L11:
        r0 = r0 - 1;
        goto L3
    }

    static /* synthetic */ ArrayList f(b r0) {
        return r0.e;
    }

    static /* synthetic */ void g(b r0, RecyclerView.a0 r1) {
        r0.k(r1);
    }

    static /* synthetic */ ArrayList h(b r0) {
        return r0.i;
    }

    static /* synthetic */ void i(b r0) {
        r0.dispatchFinishedWhenDone();
    }

    private void j(g r7) {
        RecyclerView.a0 r0 = r7.a;
        View r1 = null;
        if (r0 != null) goto L5;
        View r2 = null;
    L6:
        RecyclerView.a0 r3 = r7.b;
        if (r3 == null) goto L10;
        r1 = r3.itemView;
    L10:
        if (r2 == null) goto L12;
        this.k.add(r0);
        e3 r4 = ViewCompat.e(r2).i(getChangeDuration());
        r4.p(r7.e - r7.c);
        r4.q(r7.f - r7.d);
        r4.b(0.0f).k(new e(this, r7, r4)).o();
    L12:
        if (r1 == null) goto L15;
        this.k.add(r7.b);
        e3 r5 = ViewCompat.e(r1);
        r5.p(0.0f).q(0.0f).i(getChangeDuration()).b(1.0f).k(new f(this, r7, r5, r1)).o();
        return;
    L15:
        return;
    L5:
        r2 = r0.itemView;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k(RecyclerView.a0 r3) {
        if ((r3 instanceof com.yy.appbase.ui.animator.a) == false) goto L5;
        ((com.yy.appbase.ui.animator.a) r3).a(r3, new h(this, r3));
    L6:
        this.h.add(r3);
        return;
    L5:
        animateAddImpl(r3);
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l(RecyclerView.a0 r3) {
        if ((r3 instanceof com.yy.appbase.ui.animator.a) == false) goto L5;
        ((com.yy.appbase.ui.animator.a) r3).d(r3, new i(this, r3));
    L6:
        this.j.add(r3);
        return;
    L5:
        animateRemoveImpl(r3);
        goto L6
    }

    private void m(g r2) {
        RecyclerView.a0 r0 = r2.a;
        if (r0 == null) goto L5;
        n(r2, r0);
    L5:
        RecyclerView.a0 r1 = r2.b;
        if (r1 == null) goto L9;
        n(r2, r1);
        return;
    }

    private boolean n(g r5, RecyclerView.a0 r6) {
        boolean r3 = false;
        if (r5.b != r6) goto L6;
        r5.b = null;
    L8:
        ViewCompat.B0(r6.itemView, 1.0f);
        ViewCompat.a1(r6.itemView, 0.0f);
        ViewCompat.b1(r6.itemView, 0.0f);
        dispatchChangeFinished(r6, r3);
        return true;
    L6:
        if (r5.a != r6) goto L10;
        r5.a = null;
        r3 = true;
        goto L8
    L10:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o(RecyclerView.a0 r2) {
        com.yy.appbase.animation.d.a(r2.itemView);
        if ((r2 instanceof com.yy.appbase.ui.animator.a) == false) goto L5;
        ((com.yy.appbase.ui.animator.a) r2).b(r2);
        return;
    L5:
        p(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void q(RecyclerView.a0 r2) {
        com.yy.appbase.animation.d.a(r2.itemView);
        if ((r2 instanceof com.yy.appbase.ui.animator.a) == false) goto L5;
        ((com.yy.appbase.ui.animator.a) r2).c(r2);
        return;
    L5:
        r(r2);
    }

    @Override // androidx.recyclerview.widget.y
    public boolean animateAdd(RecyclerView.a0 r2) {
        endAnimation(r2);
        o(r2);
        this.b.add(r2);
        return true;
    }

    protected abstract void animateAddImpl(RecyclerView.a0 r1);

    @Override // androidx.recyclerview.widget.y
    public boolean animateChange(RecyclerView.a0 r16, RecyclerView.a0 r17, int r18, int r19, int r20, int r21) {
        if (r16 == r17) goto L5;
        float r2 = ViewCompat.R(r16.itemView);
        float r3 = ViewCompat.S(r16.itemView);
        float r4 = ViewCompat.u(r16.itemView);
        endAnimation(r16);
        int r5 = (int) ((r20 - r18) - r2);
        int r7 = (int) ((r21 - r19) - r3);
        ViewCompat.a1(r16.itemView, r2);
        ViewCompat.b1(r16.itemView, r3);
        ViewCompat.B0(r16.itemView, r4);
        if (r17 != null) goto L9;
    L11:
        this.d.add(new g(r16, r17, r18, r19, r20, r21, null));
        return true;
    L9:
        if (r17.itemView == null) goto L11;
        endAnimation(r17);
        ViewCompat.a1(r17.itemView, -r5);
        ViewCompat.b1(r17.itemView, -r7);
        ViewCompat.B0(r17.itemView, 0.0f);
        goto L11
    L5:
        return animateMove(r16, r18, r19, r20, r21);
    }

    @Override // androidx.recyclerview.widget.y
    public boolean animateMove(RecyclerView.a0 r9, int r10, int r11, int r12, int r13) {
        View r0 = r9.itemView;
        int r3 = (int) (r10 + ViewCompat.R(r0));
        int r4 = (int) (r11 + ViewCompat.S(r9.itemView));
        endAnimation(r9);
        int r14 = r12 - r3;
        int r15 = r13 - r4;
        if (r14 != 0) goto L7;
        if (r15 != 0) goto L7;
        dispatchMoveFinished(r9);
        return false;
    L7:
        if (r14 == 0) goto L9;
        ViewCompat.a1(r0, -r14);
    L9:
        if (r15 == 0) goto L11;
        ViewCompat.b1(r0, -r15);
    L11:
        this.c.add(new j(r9, r3, r4, r12, r13, null));
        return true;
    }

    @Override // androidx.recyclerview.widget.y
    public boolean animateRemove(RecyclerView.a0 r2) {
        endAnimation(r2);
        q(r2);
        this.a.add(r2);
        return true;
    }

    protected abstract void animateRemoveImpl(RecyclerView.a0 r1);

    void cancelAll(List<RecyclerView.a0> r3) {
        int r0 = r3.size() - 1;
    L3:
        if (r0 < 0) goto L5;
        ViewCompat.e(r3.get(r0).itemView).c();
        r0 = r0 - 1;
        goto L3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimation(RecyclerView.a0 r7) {
        View r0 = r7.itemView;
        ViewCompat.e(r0).c();
        int r1 = this.c.size();
    L3:
        r1 = r1 - 1;
        if (r1 < 0) goto L9;
        if (this.c.get(r1).a != r7) goto L3;
        ViewCompat.b1(r0, 0.0f);
        ViewCompat.a1(r0, 0.0f);
        dispatchMoveFinished(r7);
        this.c.remove(r1);
        goto L3
    L9:
        endChangeAnimation(this.d, r7);
        if (this.a.remove(r7) == false) goto L13;
        com.yy.appbase.animation.d.a(r7.itemView);
        dispatchRemoveFinished(r7);
    L13:
        if (this.b.remove(r7) == false) goto L15;
        com.yy.appbase.animation.d.a(r7.itemView);
        dispatchAddFinished(r7);
    L15:
        int r2 = this.g.size() - 1;
    L16:
        if (r2 < 0) goto L21;
        ArrayList<g> r3 = this.g.get(r2);
        endChangeAnimation(r3, r7);
        if (r3.isEmpty() == false) goto L20;
        this.g.remove(r2);
    L20:
        r2 = r2 - 1;
        goto L16
    L21:
        int r4 = this.f.size() - 1;
    L22:
        if (r4 < 0) goto L32;
        ArrayList<j> r5 = this.f.get(r4);
        int r6 = r5.size() - 1;
    L24:
        if (r6 < 0) goto L31;
        if (r5.get(r6).a == r7) goto L27;
        r6 = r6 - 1;
        goto L24
    L27:
        ViewCompat.b1(r0, 0.0f);
        ViewCompat.a1(r0, 0.0f);
        dispatchMoveFinished(r7);
        r5.remove(r6);
        if (r5.isEmpty() == false) goto L31;
        this.f.remove(r4);
    L31:
        r4 = r4 - 1;
        goto L22
    L32:
        int r8 = this.e.size() - 1;
    L33:
        if (r8 < 0) goto L40;
        ArrayList<RecyclerView.a0> r9 = this.e.get(r8);
        if (r9.remove(r7) == false) goto L39;
        com.yy.appbase.animation.d.a(r7.itemView);
        dispatchAddFinished(r7);
        if (r9.isEmpty() == false) goto L39;
        this.e.remove(r8);
    L39:
        r8 = r8 - 1;
        goto L33
    L40:
        this.j.remove(r7);
        this.h.remove(r7);
        this.k.remove(r7);
        this.i.remove(r7);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        int r0 = this.c.size();
    L3:
        r0 = r0 - 1;
        if (r0 < 0) goto L6;
        j r2 = this.c.get(r0);
        View r3 = r2.a.itemView;
        ViewCompat.b1(r3, 0.0f);
        ViewCompat.a1(r3, 0.0f);
        dispatchMoveFinished(r2.a);
        this.c.remove(r0);
        goto L3
    L6:
        int r1 = this.a.size() - 1;
    L7:
        if (r1 < 0) goto L9;
        dispatchRemoveFinished(this.a.get(r1));
        this.a.remove(r1);
        r1 = r1 - 1;
        goto L7
    L9:
        int r4 = this.b.size() - 1;
    L10:
        if (r4 < 0) goto L12;
        RecyclerView.a0 r5 = this.b.get(r4);
        com.yy.appbase.animation.d.a(r5.itemView);
        dispatchAddFinished(r5);
        this.b.remove(r4);
        r4 = r4 - 1;
        goto L10
    L12:
        int r6 = this.d.size() - 1;
    L13:
        if (r6 < 0) goto L15;
        m(this.d.get(r6));
        r6 = r6 - 1;
        goto L13
    L15:
        this.d.clear();
        if (isRunning() == true) goto L18;
        return;
    L18:
        int r7 = this.f.size() - 1;
    L19:
        if (r7 < 0) goto L27;
        ArrayList<j> r8 = this.f.get(r7);
        int r9 = r8.size() - 1;
    L21:
        if (r9 < 0) goto L26;
        j r10 = r8.get(r9);
        View r11 = r10.a.itemView;
        ViewCompat.b1(r11, 0.0f);
        ViewCompat.a1(r11, 0.0f);
        dispatchMoveFinished(r10.a);
        r8.remove(r9);
        if (r8.isEmpty() == false) goto L25;
        this.f.remove(r8);
    L25:
        r9 = r9 - 1;
        goto L21
    L26:
        r7 = r7 - 1;
        goto L19
    L27:
        int r12 = this.e.size() - 1;
    L28:
        if (r12 < 0) goto L39;
        ArrayList<RecyclerView.a0> r13 = this.e.get(r12);
        int r14 = r13.size() - 1;
    L30:
        if (r14 < 0) goto L38;
        RecyclerView.a0 r15 = r13.get(r14);
        ViewCompat.B0(r15.itemView, 1.0f);
        dispatchAddFinished(r15);
        if (r14 >= r13.size()) goto L35;
        r13.remove(r14);
    L35:
        if (r13.isEmpty() == false) goto L37;
        this.e.remove(r13);
    L37:
        r14 = r14 - 1;
        goto L30
    L38:
        r12 = r12 - 1;
        goto L28
    L39:
        int r16 = this.g.size() - 1;
    L40:
        if (r16 < 0) goto L48;
        ArrayList<g> r17 = this.g.get(r16);
        int r18 = r17.size() - 1;
    L42:
        if (r18 < 0) goto L47;
        m(r17.get(r18));
        if (r17.isEmpty() == false) goto L46;
        this.g.remove(r17);
    L46:
        r18 = r18 - 1;
        goto L42
    L47:
        r16 = r16 - 1;
        goto L40
    L48:
        cancelAll(this.j);
        cancelAll(this.i);
        cancelAll(this.h);
        cancelAll(this.k);
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean isRunning() {
        if (this.b.isEmpty() == true) goto L5;
    L26:
        return true;
    L5:
        if (this.d.isEmpty() == false) goto L26;
        if (this.c.isEmpty() == false) goto L26;
        if (this.a.isEmpty() == false) goto L26;
        if (this.i.isEmpty() == false) goto L26;
        if (this.j.isEmpty() == false) goto L26;
        if (this.h.isEmpty() == false) goto L26;
        if (this.k.isEmpty() == false) goto L26;
        if (this.f.isEmpty() == false) goto L26;
        if (this.e.isEmpty() == false) goto L26;
        if (this.g.isEmpty() == false) goto L26;
        return false;
    }

    protected abstract void p(RecyclerView.a0 r1);

    protected abstract void r(RecyclerView.a0 r1);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        boolean r0 = !this.a.isEmpty();
        boolean r1 = !this.c.isEmpty();
        boolean r2 = !this.d.isEmpty();
        boolean r3 = !this.b.isEmpty();
        if (r0 == true) goto L8;
        if (r1 == true) goto L8;
        if (r3 == true) goto L8;
        if (r2 == true) goto L8;
        return;
    L8:
        Iterator<RecyclerView.a0> r4 = this.a.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        l(r4.next());
        goto L10
    L12:
        this.a.clear();
        if (r1 == false) goto L18;
        ArrayList<j> r5 = new ArrayList();
        r5.addAll(this.c);
        this.f.add(r5);
        this.c.clear();
        a r6 = new a(this, r5);
        if (r0 == false) goto L17;
        ViewCompat.q0(r5.get(0).a.itemView, r6, getRemoveDuration());
        goto L18
    L17:
        r6.run();
    L18:
        if (r2 == false) goto L23;
        ArrayList<g> r7 = new ArrayList();
        r7.addAll(this.d);
        this.g.add(r7);
        this.d.clear();
        RunnableC0770b r8 = new RunnableC0770b(this, r7);
        if (r0 == false) goto L22;
        ViewCompat.q0(r7.get(0).a.itemView, r8, getRemoveDuration());
        goto L23
    L22:
        r8.run();
    L23:
        if (r3 == false) goto L42;
        ArrayList<RecyclerView.a0> r9 = new ArrayList();
        r9.addAll(this.b);
        this.e.add(r9);
        this.b.clear();
        c r10 = new c(this, r9);
        if (r0 == true) goto L30;
        if (r1 == true) goto L30;
        if (r2 == true) goto L30;
        r10.run();
        return;
    L30:
        long r11 = 0;
        if (r0 == false) goto L33;
        long r12 = getRemoveDuration();
    L34:
        if (r1 == false) goto L36;
        long r13 = getMoveDuration();
    L37:
        if (r2 == false) goto L39;
        r11 = getChangeDuration();
    L39:
        ViewCompat.q0(r9.get(0).itemView, r10, r12 + Math.max(r13, r11));
        return;
    L36:
        r13 = 0;
        goto L37
    L33:
        r12 = 0;
        goto L34
    }
}
