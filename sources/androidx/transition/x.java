package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class x {
    private static Transition a;
    private static ThreadLocal<WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>>> b;
    static ArrayList<ViewGroup> c;

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        Transition a;
        ViewGroup b;

        /* JADX INFO: renamed from: androidx.transition.x$a$a, reason: collision with other inner class name */
        class C0091a extends w {
            final /* synthetic */ androidx.collection.a a;
            final /* synthetic */ a b;

            C0091a(a r1, androidx.collection.a r2) {
                this.b = r1;
                this.a = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.transition.Transition.g
            public void onTransitionEnd(@NonNull Transition r3) {
                ((ArrayList) this.a.get(this.b.b)).remove(r3);
                r3.removeListener(this);
            }
        }

        a(Transition r1, ViewGroup r2) {
            this.a = r1;
            this.b = r2;
        }

        private void a() {
            this.b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (x.c.remove(this.b) == true) goto L5;
            return true;
        L5:
            androidx.collection.a<ViewGroup, ArrayList<Transition>> r0 = x.c();
            ArrayList<Transition> r2 = r0.get(this.b);
            ArrayList r3 = null;
            if (r2 != null) goto L9;
            r2 = new ArrayList();
            r0.put(this.b, r2);
        L11:
            r2.add(this.a);
            this.a.addListener(new C0091a(this, r0));
            this.a.captureValues(this.b, false);
            if (r3 == null) goto L17;
            Iterator r1 = r3.iterator();
        L15:
            if (r1.hasNext() == false) goto L17;
            ((Transition) r1.next()).resume(this.b);
        L17:
            this.a.playTransition(this.b);
            return true;
        L9:
            if (r2.size() <= 0) goto L11;
            r3 = new ArrayList(r2);
            goto L11
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r1) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r3) {
            a();
            x.c.remove(this.b);
            ArrayList<Transition> r4 = x.c().get(this.b);
            if (r4 != null) goto L5;
        L10:
            this.a.clearValues(true);
            return;
        L5:
            if (r4.size() <= 0) goto L10;
            Iterator<Transition> r5 = r4.iterator();
        L8:
            if (r5.hasNext() == false) goto L10;
            r5.next().resume(this.b);
            goto L8
        }
    }

    static {
        a = new AutoTransition();
        b = new ThreadLocal();
        c = new ArrayList();
    }

    public static void a(@NonNull ViewGroup r1, @Nullable Transition r2) {
        if (c.contains(r1) == false) goto L5;
        return;
    L5:
        if (ViewCompat.b0(r1) == false) goto L12;
        c.add(r1);
        if (r2 != null) goto L9;
        r2 = a;
    L9:
        Transition r3 = r2.clone();
        e(r1, r3);
        t.c(r1, null);
        d(r1, r3);
        return;
    }

    public static void b(ViewGroup r3) {
        c.remove(r3);
        ArrayList<Transition> r0 = c().get(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L11;
        ArrayList r1 = new ArrayList(r0);
        int r2 = r1.size() - 1;
    L7:
        if (r2 < 0) goto L12;
        ((Transition) r1.get(r2)).forceToEnd(r3);
        r2 = r2 - 1;
        goto L7
    L12:
        return;
    }

    static androidx.collection.a<ViewGroup, ArrayList<Transition>> c() {
        WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>> r0 = b.get();
        if (r0 == null) goto L7;
        androidx.collection.a<ViewGroup, ArrayList<Transition>> r1 = r0.get();
        if (r1 == null) goto L7;
        return r1;
    L7:
        androidx.collection.a<ViewGroup, ArrayList<Transition>> r2 = new androidx.collection.a();
        WeakReference<androidx.collection.a<ViewGroup, ArrayList<Transition>>> r3 = new WeakReference(r2);
        b.set(r3);
        return r2;
    }

    private static void d(ViewGroup r1, Transition r2) {
        if (r2 == null) goto L6;
        if (r1 == null) goto L7;
        a r0 = new a(r2, r1);
        r1.addOnAttachStateChangeListener(r0);
        r1.getViewTreeObserver().addOnPreDrawListener(r0);
        return;
    L7:
        return;
    }

    private static void e(ViewGroup r2, Transition r3) {
        ArrayList<Transition> r0 = c().get(r2);
        if (r0 != null) goto L5;
    L10:
        if (r3 == null) goto L12;
        r3.captureValues(r2, true);
    L12:
        t r4 = t.b(r2);
        if (r4 == null) goto L17;
        r4.a();
        return;
    L17:
        return;
    L5:
        if (r0.size() <= 0) goto L10;
        Iterator<Transition> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().pause(r2);
        goto L8
    }
}
